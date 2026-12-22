package ma.pixiedust.app.ui;

import android.content.Intent;
import android.os.Bundle;
import android.text.InputType;
import android.widget.EditText;
import android.widget.FrameLayout;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.os.LocaleListCompat;

import com.google.android.material.dialog.MaterialAlertDialogBuilder;

import java.util.List;

import ma.pixiedust.app.PixieApp;
import ma.pixiedust.app.R;
import ma.pixiedust.app.core.OhcClient;
import ma.pixiedust.app.core.Prefs;
import ma.pixiedust.app.core.Repo;
import ma.pixiedust.app.core.UpdateFlow;
import ma.pixiedust.app.databinding.ActivitySettingsBinding;
import ma.pixiedust.app.usb.Adapters;

/** Scan rhythm, run defaults, language, handshake storage and the driver override. */
public class SettingsActivity extends AppCompatActivity {

    private ActivitySettingsBinding b;
    private Prefs prefs;
    private Repo repo;
    private boolean binding = true;

    /** System folder picker: the chosen tree becomes the handshake folder. */
    private final ActivityResultLauncher<android.net.Uri> folderPicker = registerForActivityResult(
            new ActivityResultContracts.OpenDocumentTree(), uri -> {
                if (uri == null) {
                    return;
                }
                try {
                    getContentResolver().takePersistableUriPermission(uri,
                            Intent.FLAG_GRANT_READ_URI_PERMISSION
                                    | Intent.FLAG_GRANT_WRITE_URI_PERMISSION);
                } catch (Exception ignored) {
                    // Some providers grant only read access; the write test below decides.
                }
                prefs.setHandshakeTreeUri(uri.toString());
                updateFolderLabel();
                Ui.toast(this, R.string.settings_folder_saved);
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        b = ActivitySettingsBinding.inflate(getLayoutInflater());
        setContentView(b.getRoot());
        Ui.paintSystemBars(this);
        repo = PixieApp.from(this).repo();
        prefs = PixieApp.from(this).prefs();

        b.btnBack.setOnClickListener(v -> finish());
        b.btnDrivers.setOnClickListener(v -> startActivity(new Intent(this, DriversActivity.class)));
        b.btnAbout.setOnClickListener(v -> startActivity(new Intent(this, AboutActivity.class)));
        b.btnCheckUpdates.setOnClickListener(v -> UpdateFlow.checkManually(this));
        b.btnSettingsSupport.setOnClickListener(v ->
                startActivity(new Intent(this, SupportActivity.class)));

        bindSliders();
        bindSwitches();
        bindLanguage();
        bindChipset();
        bindStorage();
        bindOhc();
        bindRoot();

        binding = false;
        updateChipsetLabel();
        updateLanguageLabel();
        updateFolderLabel();
        updateOhcLabel();
        updateRootLabel();
    }

    private void bindSliders() {
        b.scanTimeoutSlider.setValue(prefs.scanTimeout());
        b.refreshSlider.setValue(prefs.refreshInterval());
        updateTimeoutLabel(prefs.scanTimeout());
        updateRefreshLabel(prefs.refreshInterval());

        b.scanTimeoutSlider.addOnChangeListener((slider, value, fromUser) -> {
            int seconds = (int) value;
            updateTimeoutLabel(seconds);
            if (!binding && fromUser) {
                prefs.setScanTimeout(seconds);
            }
        });
        b.refreshSlider.addOnChangeListener((slider, value, fromUser) -> {
            int seconds = (int) value;
            updateRefreshLabel(seconds);
            if (!binding && fromUser) {
                prefs.setRefreshInterval(seconds);
            }
        });
    }

    private void updateTimeoutLabel(int seconds) {
        b.scanTimeoutValue.setText(getString(R.string.settings_seconds, seconds));
    }

    private void updateRefreshLabel(int seconds) {
        b.refreshValue.setText(getString(R.string.settings_seconds, seconds));
    }

    private void bindSwitches() {
        b.switchAuto.setChecked(prefs.autoRefresh());
        b.switchKeepOn.setChecked(prefs.keepScreenOn());
        b.switchDeep.setChecked(prefs.deepMode());
        b.switchVerify.setChecked(prefs.liveVerify());

        b.switchAuto.setOnCheckedChangeListener((v, checked) -> prefs.setAutoRefresh(checked));
        b.switchKeepOn.setOnCheckedChangeListener((v, checked) -> prefs.setKeepScreenOn(checked));
        b.switchDeep.setOnCheckedChangeListener((v, checked) -> prefs.setDeepMode(checked));
        b.switchVerify.setOnCheckedChangeListener((v, checked) -> prefs.setLiveVerify(checked));
    }

    private void bindLanguage() {
        b.btnLanguage.setOnClickListener(v -> {
            final String[] tags = {"", "en", "fr", "ar", "es", "pt", "ru", "zh-CN", "tr",
                    "de", "it", "ja", "id"};
            final int[] labelRes = {
                    R.string.settings_language_system,
                    R.string.lang_en,
                    R.string.lang_fr,
                    R.string.lang_ar,
                    R.string.lang_es,
                    R.string.lang_pt,
                    R.string.lang_ru,
                    R.string.lang_zh,
                    R.string.lang_tr,
                    R.string.lang_de,
                    R.string.lang_it,
                    R.string.lang_ja,
                    R.string.lang_id
            };
            String[] labels = new String[labelRes.length];
            for (int i = 0; i < labelRes.length; i++) {
                labels[i] = getString(labelRes[i]);
            }
            int checked = 0;
            for (int i = 0; i < tags.length; i++) {
                if (tags[i].equals(prefs.language())) {
                    checked = i;
                    break;
                }
            }
            new MaterialAlertDialogBuilder(this)
                    .setTitle(R.string.settings_language_section)
                    .setSingleChoiceItems(labels, checked, (dialog, which) -> {
                        applyLanguage(tags[which]);
                        dialog.dismiss();
                    })
                    .setNegativeButton(R.string.generic_cancel, null)
                    .show();
        });
    }

    private void applyLanguage(String tag) {
        prefs.setLanguage(tag);
        AppCompatDelegate.setApplicationLocales(tag.isEmpty()
                ? LocaleListCompat.getEmptyLocaleList()
                : LocaleListCompat.forLanguageTags(tag));
        updateLanguageLabel();
    }

    private void updateLanguageLabel() {
        String tag = prefs.language();
        if (tag.isEmpty()) {
            b.languageValue.setText(R.string.settings_language_system);
        } else if ("fr".equals(tag)) {
            b.languageValue.setText(R.string.lang_fr);
        } else if ("ar".equals(tag)) {
            b.languageValue.setText(R.string.lang_ar);
        } else if ("es".equals(tag)) {
            b.languageValue.setText(R.string.lang_es);
        } else if ("pt".equals(tag)) {
            b.languageValue.setText(R.string.lang_pt);
        } else if ("ru".equals(tag)) {
            b.languageValue.setText(R.string.lang_ru);
        } else if ("zh-CN".equals(tag) || "zh".equals(tag)) {
            b.languageValue.setText(R.string.lang_zh);
        } else if ("tr".equals(tag)) {
            b.languageValue.setText(R.string.lang_tr);
        } else if ("de".equals(tag)) {
            b.languageValue.setText(R.string.lang_de);
        } else if ("it".equals(tag)) {
            b.languageValue.setText(R.string.lang_it);
        } else if ("ja".equals(tag)) {
            b.languageValue.setText(R.string.lang_ja);
        } else if ("id".equals(tag)) {
            b.languageValue.setText(R.string.lang_id);
        } else {
            b.languageValue.setText(R.string.lang_en);
        }
    }

    // ------------------------------------------------------ phone Wi-Fi / root

    private void bindRoot() {
        b.btnRootMode.setOnClickListener(v -> chooseRootMode());
    }

    private void chooseRootMode() {
        final String[] modes = {Prefs.ROOT_MODE_ASK, Prefs.ROOT_MODE_ROOT,
                Prefs.ROOT_MODE_OTG};
        final int[] labelRes = {R.string.settings_root_mode_ask,
                R.string.settings_root_mode_root, R.string.settings_root_mode_otg};
        String[] labels = new String[labelRes.length];
        for (int i = 0; i < labelRes.length; i++) {
            labels[i] = getString(labelRes[i]);
        }
        int checked = 0;
        String current = prefs.rootMode();
        for (int i = 0; i < modes.length; i++) {
            if (modes[i].equals(current)) {
                checked = i;
                break;
            }
        }
        new MaterialAlertDialogBuilder(this)
                .setTitle(R.string.settings_root_section)
                .setSingleChoiceItems(labels, checked, (dialog, which) -> {
                    prefs.setRootMode(modes[which]);
                    repo.setRootSessionAllowed(false);
                    repo.resetRootState();
                    updateRootLabel();
                    dialog.dismiss();
                })
                .setNegativeButton(R.string.generic_cancel, null)
                .show();
    }

    private void updateRootLabel() {
        String mode = prefs.rootMode();
        if (Prefs.ROOT_MODE_ROOT.equals(mode)) {
            b.rootModeValue.setText(R.string.settings_root_mode_root);
        } else if (Prefs.ROOT_MODE_OTG.equals(mode)) {
            b.rootModeValue.setText(R.string.settings_root_mode_otg);
        } else {
            b.rootModeValue.setText(R.string.settings_root_mode_ask);
        }
    }

    // ------------------------------------------------------ handshake storage

    private void bindStorage() {
        b.btnHandshakeFolder.setOnClickListener(v -> chooseFolder());
    }

    private void updateFolderLabel() {
        b.handshakePathValue.setText(repo.handshakeFolder());
    }

    private void chooseFolder() {
        String[] items = {
                getString(R.string.settings_folder_default),
                getString(R.string.settings_folder_pick),
                getString(R.string.settings_folder_custom)
        };
        new MaterialAlertDialogBuilder(this)
                .setTitle(R.string.settings_storage_section)
                .setItems(items, (dialog, which) -> {
                    if (which == 0) {
                        prefs.setHandshakeTreeUri("");
                        prefs.setHandshakeFolderName(Prefs.DEFAULT_HANDSHAKE_FOLDER);
                        updateFolderLabel();
                    } else if (which == 1) {
                        try {
                            folderPicker.launch(null);
                        } catch (Exception e) {
                            Ui.toast(this, R.string.settings_folder_pick_failed);
                        }
                    } else {
                        askFolderName();
                    }
                })
                .setNegativeButton(R.string.generic_cancel, null)
                .show();
    }

    private void askFolderName() {
        EditText input = new EditText(this);
        input.setSingleLine(true);
        input.setInputType(InputType.TYPE_CLASS_TEXT);
        input.setText(prefs.handshakeFolderName());
        input.setSelection(input.getText().length());
        int pad = (int) Ui.dp(this, 20f);
        FrameLayout box = new FrameLayout(this);
        box.setPadding(pad, pad / 2, pad, 0);
        box.addView(input);
        new MaterialAlertDialogBuilder(this)
                .setTitle(R.string.settings_folder_name_title)
                .setView(box)
                .setNegativeButton(R.string.generic_cancel, null)
                .setPositiveButton(R.string.settings_folder_save, (dialog, which) -> {
                    String name = input.getText().toString().trim();
                    if (name.isEmpty()
                            || name.contains("/")
                            || name.contains("\\")
                            || name.contains("..")) {
                        Ui.toast(this, R.string.settings_folder_invalid);
                        return;
                    }
                    prefs.setHandshakeTreeUri("");
                    prefs.setHandshakeFolderName(name);
                    updateFolderLabel();
                })
                .show();
    }

    // ------------------------------------------------------ OnlineHashCrack

    private void bindOhc() {
        b.btnOhcEmail.setOnClickListener(v -> askOhcEmail());
    }

    private void updateOhcLabel() {
        String email = prefs.ohcEmail();
        if (email == null || email.isEmpty()) {
            b.ohcEmailValue.setText(R.string.settings_ohc_not_set);
            return;
        }
        b.ohcEmailValue.setText(email);
    }

    private void askOhcEmail() {
        EditText input = new EditText(this);
        input.setSingleLine(true);
        input.setInputType(InputType.TYPE_CLASS_TEXT
                | InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS);
        input.setHint(R.string.settings_ohc_hint);
        input.setText(prefs.ohcEmail());
        input.setSelection(input.getText().length());
        int pad = (int) Ui.dp(this, 20f);
        FrameLayout box = new FrameLayout(this);
        box.setPadding(pad, pad / 2, pad, 0);
        box.addView(input);
        new MaterialAlertDialogBuilder(this)
                .setTitle(R.string.settings_ohc_title)
                .setMessage(R.string.settings_ohc_dialog_note)
                .setView(box)
                .setNeutralButton(R.string.settings_ohc_open, (dialog, which) -> openOhc())
                .setNegativeButton(R.string.generic_cancel, null)
                .setPositiveButton(R.string.settings_folder_save, (dialog, which) -> {
                    String raw = input.getText().toString().trim();
                    if (raw.isEmpty()) {
                        prefs.setOhcEmail("");
                        updateOhcLabel();
                        return;
                    }
                    String email = OhcClient.cleanEmail(raw);
                    if (email.isEmpty()) {
                        Ui.toast(this, R.string.settings_ohc_invalid);
                        return;
                    }
                    prefs.setOhcEmail(email);
                    updateOhcLabel();
                    Ui.toast(this, R.string.settings_ohc_saved);
                })
                .show();
    }

    private void openOhc() {
        try {
            startActivity(new Intent(Intent.ACTION_VIEW,
                    android.net.Uri.parse(OhcClient.SITE_URL)));
        } catch (Exception ignored) {
            Ui.toast(this, R.string.ohc_open_failed);
        }
    }

    private void bindChipset() {
        b.btnChipset.setOnClickListener(v -> chooseChipset());
        b.btnReset.setOnClickListener(v -> {
            prefs.resetDriverOverride();
            updateChipsetLabel();
            Ui.toast(this, R.string.settings_chipset_auto);
        });
    }

    private void chooseChipset() {
        final List<String> chipsets = Adapters.chipsets();
        String[] labels = new String[chipsets.size() + 1];
        labels[0] = getString(R.string.settings_chipset_auto);
        int checked = 0;
        String current = prefs.driverOverride().chipset;
        for (int i = 0; i < chipsets.size(); i++) {
            labels[i + 1] = chipsets.get(i);
            if (chipsets.get(i).equalsIgnoreCase(current == null ? "" : current)) {
                checked = i + 1;
            }
        }
        new MaterialAlertDialogBuilder(this)
                .setTitle(R.string.settings_chipset)
                .setSingleChoiceItems(labels, checked, (dialog, which) -> {
                    if (which == 0) {
                        prefs.setChipsetOverride(null);
                    } else {
                        prefs.setChipsetOverride(chipsets.get(which - 1));
                    }
                    updateChipsetLabel();
                    dialog.dismiss();
                })
                .setNegativeButton(R.string.generic_cancel, null)
                .show();
    }

    private void updateChipsetLabel() {
        String chipset = prefs.driverOverride().chipset;
        b.btnChipset.setText(chipset == null || chipset.isEmpty()
                ? getString(R.string.settings_chipset_auto)
                : chipset);
    }
}
