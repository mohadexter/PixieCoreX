package ma.pixiedust.app.ui;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.hardware.usb.UsbDevice;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;
import android.widget.CheckBox;
import android.widget.RadioGroup;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.progressindicator.LinearProgressIndicator;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import ma.pixiedust.app.PixieApp;
import ma.pixiedust.app.R;
import ma.pixiedust.app.core.Data;
import ma.pixiedust.app.core.ErrorReport;
import ma.pixiedust.app.core.PixieError;
import ma.pixiedust.app.core.Prefs;
import ma.pixiedust.app.core.Repo;
import ma.pixiedust.app.core.RootRadio;
import ma.pixiedust.app.core.RootWifi;
import ma.pixiedust.app.core.UpdateDownloader;
import ma.pixiedust.app.core.UpdateFlow;
import ma.pixiedust.app.databinding.ActivityScanBinding;
import ma.pixiedust.app.usb.Adapters;
import ma.pixiedust.app.usb.UsbOtg;

/** The only entry point: adapter state, live scan list, error card. */
public class ScanActivity extends AppCompatActivity implements Repo.Listener {

    private ActivityScanBinding b;
    private Repo repo;
    private Prefs prefs;
    private UsbOtg usb;
    private ApAdapter adapter;
    private boolean disclaimerLaunched;
    private boolean updatesChecked;

    /** One Telegram invitation a week is plenty. */
    private static final long TELEGRAM_PROMPT_GAP_MS = 7L * 24 * 60 * 60 * 1000;

    /** Root probing shells out to {@code su}; keep it off the UI thread. */
    private static final ExecutorService ROOT_PROBE = Executors.newSingleThreadExecutor();
    private volatile boolean rootProbing;
    /** In "ask" mode: the root-or-OTG question was already shown this launch. */
    private boolean rootPromptShown;
    private boolean rootPromptShowing;

    /** Mirrors the in-app update download in the card below the adapter banner. */
    private final UpdateDownloader.Listener updateListener = this::renderUpdateCard;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        b = ActivityScanBinding.inflate(getLayoutInflater());
        setContentView(b.getRoot());
        Ui.paintSystemBars(this);

        PixieApp app = PixieApp.from(this);
        repo = app.repo();
        prefs = app.prefs();
        usb = app.usb();

        adapter = new ApAdapter(this, this::openDetails);
        adapter.setHasStableIds(true);
        b.list.setLayoutManager(new LinearLayoutManager(this));
        b.list.setAdapter(adapter);
        b.list.setHasFixedSize(true);
        // Rows animate themselves; the default item animator would fade them
        // again on every diff update.
        b.list.setItemAnimator(null);

        b.btnScan.setOnClickListener(v -> scanNow());
        b.btnRetry.setOnClickListener(v -> {
            repo.clearError();
            scanNow();
        });
        b.btnCopyLog.setOnClickListener(v -> copyLog());
        b.btnUpdateAction.setOnClickListener(v -> onUpdateAction());
        b.btnUpdateDismiss.setOnClickListener(v -> onUpdateDismiss());
        b.btnDrivers.setOnClickListener(v -> startActivity(new Intent(this, DriversActivity.class)));
        b.btnHistory.setOnClickListener(v -> startActivity(new Intent(this, HistoryActivity.class)));
        b.btnTools.setOnClickListener(v -> startActivity(new Intent(this, ToolsActivity.class)));
        b.btnSupport.setOnClickListener(v -> {
            try {
                startActivity(new Intent(Intent.ACTION_VIEW,
                        Uri.parse("https://t.me/PixieDustapp")));
            } catch (Exception ignored) {
                Ui.toast(this, R.string.support_no_browser);
            }
        });
        // Heart right next to Telegram: opens the donation page with every coin.
        b.btnDonate.setOnClickListener(v ->
                startActivity(new Intent(this, SupportActivity.class)));

        askForNotificationPermission();
        handleIntent(getIntent());
        if (prefs.isDisclaimerAccepted()) {
            maybeTelegramPrompt();
        }
    }

    /**
     * The Telegram invitation, now and then: at most once a week, only after the
     * disclaimer is behind the user, and always dismissible with one tap.
     */
    private void maybeTelegramPrompt() {
        long now = System.currentTimeMillis();
        long last = prefs.telegramPromptAt();
        if (last > 0L && now - last < TELEGRAM_PROMPT_GAP_MS) {
            return;
        }
        prefs.setTelegramPromptAt(now);
        new MaterialAlertDialogBuilder(this)
                .setIcon(R.drawable.ic_telegram)
                .setTitle(R.string.tg_prompt_title)
                .setMessage(R.string.tg_prompt_body)
                .setPositiveButton(R.string.tg_prompt_join, (dialog, which) -> openTelegram())
                .setNegativeButton(R.string.tg_prompt_later, null)
                .show();
    }

    private void openTelegram() {
        try {
            startActivity(new Intent(Intent.ACTION_VIEW,
                    Uri.parse("https://t.me/PixieDustapp")));
        } catch (Exception ignored) {
            Ui.toast(this, R.string.support_no_browser);
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        repo.addListener(this);
        repo.setForeground(true);
        UpdateDownloader.addListener(updateListener);
        renderUpdateCard(UpdateDownloader.status(this));
        if (!prefs.isDisclaimerAccepted()) {
            if (!disclaimerLaunched) {
                disclaimerLaunched = true;
                startActivity(new Intent(this, DisclaimerActivity.class));
            }
        } else {
            disclaimerLaunched = false;
            RootRadio.Status cachedRoot = usb.findAttached() == null
                    ? RootRadio.cached() : null;
            maybeAskRootMode(cachedRoot);
            autoScanIfReady();
            probeRootIfNeeded();
            if (!updatesChecked) {
                updatesChecked = true;
                UpdateFlow.onLaunch(this);
            }
        }
        render();
    }

    @Override
    protected void onPause() {
        repo.setForeground(false);
        repo.removeListener(this);
        UpdateDownloader.removeListener(updateListener);
        // A fresh foreground visit is a fresh (silent) update check.
        updatesChecked = false;
        super.onPause();
    }

    @Override
    protected void onNewIntent(@NonNull Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        handleIntent(intent);
    }

    private void handleIntent(Intent intent) {
        if (intent != null && intent.getBooleanExtra("rescan", false)) {
            adapter.animateNextSubmit();
            repo.triggerScan(true);
            intent.removeExtra("rescan");
        }
    }

    /**
     * Notifications carry capture progress and the optional update notice. Ask
     * once on Android 13+; a refusal is respected and nothing else changes.
     */
    private void askForNotificationPermission() {
        if (Build.VERSION.SDK_INT < 33 || prefs.notificationAsked()) {
            return;
        }
        if (checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS)
                == PackageManager.PERMISSION_GRANTED) {
            return;
        }
        prefs.setNotificationAsked();
        requestPermissions(new String[]{Manifest.permission.POST_NOTIFICATIONS}, 21);
    }

    /** Opens the adapter without asking for permission, only when one is already granted. */
    private void autoScanIfReady() {
        if (repo.scanning || repo.attacking || repo.capturing || !repo.accessPoints.isEmpty()) {
            return;
        }
        UsbDevice adapter = usb.findAdapter();
        UsbDevice attached = usb.findAttached();
        if (adapter != null && usb.hasPermission(adapter)) {
            repo.triggerScan(false);
            return;
        }
        if (attached != null && attached != adapter && usb.hasPermission(attached)
                && (Adapters.isZeroCdStub(attached.getVendorId(), attached.getProductId())
                || prefs.driverOverride().isManual())) {
            repo.triggerScan(false);
            return;
        }
        if (attached == null && repo.rootAllowedNow()) {
            RootRadio.Status root = RootRadio.cached();
            if (root != null && root.wpsReady()) {
                repo.triggerScan(false);
            }
        }
    }

    private void openDetails(Data.AccessPoint ap) {
        NetworkSheet.show(this, ap);
    }

    /**
     * Checks root and the phone chip's monitor support, automatically and only
     * when no adapter is attached: with an adapter there is nothing to probe.
     * Cached for two minutes, and never on the UI thread because {@code su} may
     * prompt. A phone without root caches a negative result silently. In "OTG
     * only" mode nothing is probed at all.
     */
    private void probeRootIfNeeded() {
        if (rootProbing) {
            return;
        }
        // A cached positive result is reused for two minutes. A missing/negative
        // one is retried on every entry, so granting or revoking root in Magisk
        // takes effect the next time the app comes to the foreground.
        RootRadio.Status cached = RootRadio.cached();
        if (!RootRadio.stale() && cached != null && cached.root) {
            return;
        }
        final String mode = prefs.rootMode();
        if (Prefs.ROOT_MODE_OTG.equals(mode)) {
            return;
        }
        // The su request runs on every entry even when an adapter is attached,
        // so Magisk asks for permission first; the question dialog itself is
        // still skipped when an adapter is present because OTG wins there.
        rootProbing = true;
        ROOT_PROBE.execute(() -> {
            try {
                RootRadio.Status status = RootRadio.probe();
                // With root already allowed and no adapter, turn Wi-Fi on when
                // it is off and probe again so the interface/socket are visible.
                if (status != null && status.root && !status.wpsReady()
                        && usb.findAttached() == null
                        && (Prefs.ROOT_MODE_ROOT.equals(mode) || repo.rootAllowedNow())) {
                    RootWifi.ensureWifiOn(getApplicationContext(), line -> { });
                    RootRadio.forget();
                    status = RootRadio.probe();
                }
            } finally {
                rootProbing = false;
            }
            final RootRadio.Status result = RootRadio.cached();
            runOnUiThread(() -> {
                if (!isFinishing() && !isDestroyed()) {
                    maybeAskRootMode(result);
                    render();
                    autoScanIfReady();
                }
            });
        });
    }

    /**
     * On a rooted phone in "ask" mode, asks once per launch whether to use the
     * phone's own Wi-Fi (root) or USB OTG only. The answer can be remembered,
     * and it can always be changed later in Settings.
     */
    private void maybeAskRootMode(RootRadio.Status root) {
        if (root == null || !root.root) {
            return;
        }
        if (!Prefs.ROOT_MODE_ASK.equals(prefs.rootMode())) {
            return;
        }
        if (rootPromptShown || rootPromptShowing || repo.rootAllowedNow()
                || usb.findAttached() != null) {
            return;
        }
        rootPromptShowing = true;
        View view = getLayoutInflater().inflate(R.layout.dialog_root_mode, null);
        RadioGroup group = view.findViewById(R.id.rootModeGroup);
        CheckBox remember = view.findViewById(R.id.rootModeRemember);
        new MaterialAlertDialogBuilder(this)
                .setTitle(R.string.root_mode_title)
                .setView(view)
                .setOnCancelListener(dialog -> {
                    rootPromptShowing = false;
                    rootPromptShown = true;
                    applyRootChoice(false, false);
                })
                .setPositiveButton(R.string.root_mode_apply, (dialog, which) -> {
                    rootPromptShowing = false;
                    rootPromptShown = true;
                    applyRootChoice(group.getCheckedRadioButtonId() == R.id.rootModeRoot,
                            remember.isChecked());
                })
                .setNegativeButton(R.string.root_mode_later, (dialog, which) -> {
                    rootPromptShowing = false;
                    rootPromptShown = true;
                    applyRootChoice(false, false);
                })
                .show();
    }

    /** Applies the root-or-OTG answer and prepares the phone's Wi-Fi when chosen. */
    private void applyRootChoice(boolean useRoot, boolean remember) {
        if (!useRoot) {
            repo.setRootSessionAllowed(false);
            if (remember) {
                prefs.setRootMode(Prefs.ROOT_MODE_OTG);
            }
            repo.resetRootState();
            render();
            return;
        }
        repo.setRootSessionAllowed(true);
        if (remember) {
            prefs.setRootMode(Prefs.ROOT_MODE_ROOT);
        }
        rootProbing = true;
        ROOT_PROBE.execute(() -> {
            try {
                RootRadio.Status status = RootRadio.cached();
                if (status != null && status.root && !status.wpsReady()) {
                    RootWifi.ensureWifiOn(getApplicationContext(), line -> { });
                    RootRadio.forget();
                    RootRadio.probe();
                }
            } finally {
                rootProbing = false;
            }
            runOnUiThread(() -> {
                if (!isFinishing() && !isDestroyed()) {
                    render();
                    autoScanIfReady();
                }
            });
        });
    }

    /** The raw probe output, so a failing chip can be diagnosed without adb. */
    private void showRootDetails() {
        RootRadio.Status status = RootRadio.cached();
        String body = status == null || status.detail.isEmpty()
                ? getString(R.string.root_probe_pending)
                : status.detail;
        new MaterialAlertDialogBuilder(this)
                .setTitle(R.string.root_dialog_title)
                .setMessage(body)
                .setPositiveButton(R.string.root_dialog_recheck, (dialog, which) -> {
                    RootRadio.forget();
                    probeRootIfNeeded();
                })
                .setNegativeButton(R.string.generic_cancel, null)
                .show();
    }

    /** The "plug an adapter" strip: red with none, amber with an unsupported one, green otherwise. */
    private void paintAdapterBanner(Data.UsbAdapter device) {
        UsbDevice attached = usb.findAttached();
        boolean open = !repo.adapterDescription.isEmpty();
        boolean supported = attached != null
                && Adapters.find(attached.getVendorId(), attached.getProductId()) != null;

        RootRadio.Status root = attached == null && repo.rootAllowedNow()
                ? RootRadio.cached() : null;
        int color;
        if (open || supported) {
            b.adapterBanner.setBackgroundResource(R.drawable.bg_adapter_ok);
            color = ContextCompat.getColor(this, R.color.green);
            String name = open ? repo.adapterDescription
                    : (device != null && !device.productName.isEmpty() ? device.productName : "");
            b.adapterText.setText(name.isEmpty()
                    ? getString(R.string.scan_adapter_none)
                    : getString(R.string.scan_adapter_named, name));
        } else if (attached != null) {
            b.adapterBanner.setBackgroundResource(R.drawable.bg_adapter_warn);
            color = ContextCompat.getColor(this, R.color.amber);
            if (Adapters.isZeroCdStub(attached.getVendorId(), attached.getProductId())) {
                b.adapterText.setText(R.string.err_zerocd);
            } else {
                String name = device == null ? "" : device.productName;
                b.adapterText.setText(name.isEmpty()
                        ? getString(R.string.scan_adapter_unsupported_short)
                        : getString(R.string.scan_adapter_unsupported, name));
            }
        } else {
            if (root != null && root.ready()) {
                b.adapterBanner.setBackgroundResource(R.drawable.bg_adapter_ok);
                color = ContextCompat.getColor(this, R.color.green);
                b.adapterText.setText(R.string.scan_root_ready);
            } else if (root != null && root.wpsReady()) {
                b.adapterBanner.setBackgroundResource(R.drawable.bg_adapter_warn);
                color = ContextCompat.getColor(this, R.color.amber);
                b.adapterText.setText(R.string.scan_root_wps);
            } else if (root != null && root.root) {
                b.adapterBanner.setBackgroundResource(R.drawable.bg_adapter_warn);
                color = ContextCompat.getColor(this, R.color.amber);
                b.adapterText.setText(R.string.scan_root_no_monitor);
            } else {
                // No adapter and no root: the plain empty banner, no root wording.
                b.adapterBanner.setBackgroundResource(R.drawable.bg_adapter_off);
                color = ContextCompat.getColor(this, R.color.red);
                b.adapterText.setText(R.string.scan_adapter_none);
            }
        }
        b.adapterBanner.setOnClickListener(
                root != null && root.root ? v -> showRootDetails() : null);
        b.adapterText.setTextColor(color);
        b.adapterIcon.setColorFilter(color);
    }

    /** A scan the user asked for: the fresh list replays the entrance animation. */
    private void scanNow() {
        if (repo.scanning || repo.attacking || repo.capturing || repo.harvestingPmkid) {
            return;
        }
        adapter.animateNextSubmit();
        repo.triggerScan(true);
    }

    /** Copies the failure plus the engine log, ready to paste in the chat. */
    private void copyLog() {
        String headline = b.errorMessage.getText() == null
                ? "" : b.errorMessage.getText().toString();
        String detail = b.errorDetails.getVisibility() == View.VISIBLE
                && b.errorDetails.getText() != null
                ? b.errorDetails.getText().toString() : "";
        Ui.copy(this, ErrorReport.build(this, repo, headline, detail), R.string.err_copy_done);
    }

    @Override
    public void onState() {
        render();
    }

    private void render() {
        if (b == null) {
            return;
        }
        List<Data.AccessPoint> accessPoints = repo.accessPoints;

        b.subtitleText.setText(accessPoints.isEmpty()
                ? getString(R.string.scan_count_zero)
                : getString(R.string.scan_count_many, accessPoints.size()));

        Data.UsbAdapter device = repo.currentAdapter();
        paintAdapterBanner(device);

        if (repo.scanning) {
            b.countdownText.setText(R.string.scan_btn_scanning);
        } else if (prefs.autoRefresh() && !accessPoints.isEmpty()) {
            b.countdownText.setText(getString(R.string.scan_next_in, repo.countdown));
        } else {
            b.countdownText.setText("");
        }

        // Every network the radio hears is listed, so an empty list really means
        // an empty scan: the "plug an adapter" state is accurate.
        RootRadio.Status root = repo.rootAllowedNow() ? RootRadio.cached() : null;
        b.emptyTitle.setText(R.string.scan_empty_title);
        b.emptyBody.setText(root != null && root.wpsReady()
                ? R.string.scan_empty_body_root : R.string.scan_empty_body_plain);

        b.progress.setVisibility(repo.scanning ? View.VISIBLE : View.GONE);
        b.btnScan.setEnabled(!repo.scanning && !repo.attacking && !repo.capturing);
        b.btnScan.setText(repo.scanning ? R.string.scan_btn_scanning : R.string.scan_btn_scan);

        PixieError error = repo.error;
        boolean showError = error != null && !repo.scanning;
        b.emptyState.setVisibility(
                !repo.scanning && !showError && accessPoints.isEmpty() ? View.VISIBLE : View.GONE);
        b.errorCard.setVisibility(showError ? View.VISIBLE : View.GONE);
        if (showError) {
            b.errorMessage.setText(error.kind == PixieError.Kind.NO_BEACONS
                    ? getString(R.string.err_no_beacons, error.rxFrames)
                    : getString(error.messageRes()));
            String details = error.technicalDetail();
            b.errorDetails.setText(details);
            b.errorDetails.setVisibility(details.isEmpty() ? View.GONE : View.VISIBLE);
        }

        adapter.submit(accessPoints);
        applyKeepScreenOn();
    }

    /** The same in-app update progress the notification shows, kept on the scan screen. */
    private void renderUpdateCard(UpdateDownloader.Status status) {
        if (b == null) {
            return;
        }
        if (status == null || status.state == UpdateDownloader.State.IDLE) {
            b.updateCard.setVisibility(View.GONE);
            return;
        }
        if (status.state == UpdateDownloader.State.READY
                && prefs.dismissedUpdate() >= status.versionCode) {
            // "Later" already hid this ready card; the notification still offers Install.
            b.updateCard.setVisibility(View.GONE);
            return;
        }
        String version = status.versionName == null || status.versionName.isEmpty()
                ? String.valueOf(status.versionCode) : status.versionName;
        switch (status.state) {
            case DOWNLOADING:
                b.updateCard.setVisibility(View.VISIBLE);
                b.updateCardTitle.setText(getString(R.string.update_download_title, version));
                b.updateCardStatus.setVisibility(View.VISIBLE);
                b.updateCardStatus.setTextDirection(View.TEXT_DIRECTION_LTR);
                b.updateCardStatus.setText(UpdateDownloader.progressLine(
                        status.percent, status.done, status.total));
                b.updateCardProgress.setVisibility(View.VISIBLE);
                applyUpdateProgress(b.updateCardProgress, status);
                b.btnUpdateAction.setVisibility(View.VISIBLE);
                b.btnUpdateAction.setText(R.string.generic_cancel);
                b.btnUpdateDismiss.setVisibility(View.GONE);
                break;
            case VERIFYING:
                b.updateCard.setVisibility(View.VISIBLE);
                b.updateCardTitle.setText(getString(R.string.update_download_title, version));
                b.updateCardStatus.setVisibility(View.VISIBLE);
                b.updateCardStatus.setTextDirection(View.TEXT_DIRECTION_LOCALE);
                b.updateCardStatus.setText(R.string.install_verifying);
                b.updateCardProgress.setVisibility(View.VISIBLE);
                if (!b.updateCardProgress.isIndeterminate()) {
                    b.updateCardProgress.setIndeterminate(true);
                }
                b.btnUpdateAction.setVisibility(View.VISIBLE);
                b.btnUpdateAction.setText(R.string.generic_cancel);
                b.btnUpdateDismiss.setVisibility(View.GONE);
                break;
            case READY:
                b.updateCard.setVisibility(View.VISIBLE);
                b.updateCardTitle.setText(R.string.update_ready_title);
                b.updateCardStatus.setVisibility(View.VISIBLE);
                b.updateCardStatus.setTextDirection(View.TEXT_DIRECTION_LOCALE);
                b.updateCardStatus.setText(R.string.update_ready_text);
                b.updateCardProgress.setVisibility(View.GONE);
                b.btnUpdateAction.setVisibility(View.VISIBLE);
                b.btnUpdateAction.setText(R.string.install_install);
                b.btnUpdateDismiss.setVisibility(View.VISIBLE);
                b.btnUpdateDismiss.setText(R.string.update_later);
                break;
            case FAILED:
                b.updateCard.setVisibility(View.VISIBLE);
                b.updateCardTitle.setText(R.string.update_failed_title);
                b.updateCardStatus.setVisibility(View.VISIBLE);
                b.updateCardStatus.setTextDirection(View.TEXT_DIRECTION_LOCALE);
                b.updateCardStatus.setText(status.messageRes != 0
                        ? status.messageRes : R.string.update_failed_text);
                b.updateCardProgress.setVisibility(View.GONE);
                b.btnUpdateAction.setVisibility(
                        UpdateDownloader.canRetry() ? View.VISIBLE : View.GONE);
                b.btnUpdateAction.setText(R.string.update_retry);
                b.btnUpdateDismiss.setVisibility(View.VISIBLE);
                b.btnUpdateDismiss.setText(R.string.generic_close);
                break;
            default:
                b.updateCard.setVisibility(View.GONE);
                break;
        }
    }

    private static void applyUpdateProgress(LinearProgressIndicator bar,
                                            UpdateDownloader.Status status) {
        boolean indeterminate = status.total <= 0L;
        if (bar.isIndeterminate() != indeterminate) {
            bar.setIndeterminate(indeterminate);
        }
        if (!indeterminate) {
            bar.setProgressCompat(status.percent, true);
        }
    }

    private void onUpdateAction() {
        UpdateDownloader.Status status = UpdateDownloader.status(this);
        if (status.active()) {
            UpdateDownloader.cancel(this);
        } else if (status.state == UpdateDownloader.State.READY) {
            startActivity(new Intent(this, InstallActivity.class));
        } else if (status.state == UpdateDownloader.State.FAILED) {
            UpdateDownloader.retry(this);
        }
    }

    private void onUpdateDismiss() {
        UpdateDownloader.Status status = UpdateDownloader.status(this);
        if (status.state == UpdateDownloader.State.READY) {
            prefs.dismissUpdate(status.versionCode);
            b.updateCard.setVisibility(View.GONE);
        } else if (status.state == UpdateDownloader.State.FAILED) {
            UpdateDownloader.dismissFailed(this);
        }
    }

    private void applyKeepScreenOn() {
        if (prefs.keepScreenOn()) {
            getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        } else {
            getWindow().clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        }
    }
}
