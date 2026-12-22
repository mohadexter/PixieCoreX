package ma.pixiedust.app.core;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import android.widget.Toast;

import com.google.android.material.dialog.MaterialAlertDialogBuilder;

import ma.pixiedust.app.R;
import ma.pixiedust.app.ui.InstallActivity;
import ma.pixiedust.app.ui.UpdateProgressDialog;
import ma.pixiedust.app.ui.WhatsNewDialog;

/**
 * Glue for the optional update channel. It never blocks a scan, never forces an
 * install, and keeps working offline: a failed check simply says nothing.
 */
public final class UpdateFlow {

    private static boolean dialogShowing;
    private static Integer lastShownVersion;

    private UpdateFlow() {
    }

    /** Called once per launch from the scan screen, after the disclaimer.
     *  With a connection, this asks GitHub on every launch; the check is
     *  non-blocking, silent when offline, and never forces an install. */
    public static void onLaunch(Activity activity) {
        Prefs prefs = new Prefs(activity);
        UpdateNotifier.ensureChannel(activity);
        // A verified update installed from the in-app flow leaves its APK
        // behind for the next launch; drop it once that version is current.
        UpdateDownloader.pruneInstalled(activity);
        int current = versionCode(activity);
        int seen = prefs.seenVersion();

        if (prefs.pendingWhatsNew() == current) {
            // The in-app updater installed this build: show its notes even offline.
            prefs.clearPendingWhatsNew();
            prefs.setSeenVersion(current);
            WhatsNewDialog.showForVersion(activity, current);
        } else if (seen > 0 && seen < current) {
            // Updated by hand (APK from the release page): same offline notes.
            prefs.setSeenVersion(current);
            WhatsNewDialog.showForVersion(activity, current);
        } else if (seen == 0) {
            // First install: there is no "previous version" to compare with.
            prefs.setSeenVersion(current);
        }

        if (hasInternet(activity)) {
            check(activity, true, false);
        }
    }

    /** True when Android reports a network that can reach the internet. */
    private static boolean hasInternet(Context context) {
        try {
            ConnectivityManager cm = (ConnectivityManager)
                    context.getSystemService(Context.CONNECTIVITY_SERVICE);
            if (cm == null) {
                return false;
            }
            if (Build.VERSION.SDK_INT < Build.VERSION_CODES.M) {
                //noinspection deprecation
                NetworkInfo info = cm.getActiveNetworkInfo();
                return info != null && info.isConnected();
            }
            Network network = cm.getActiveNetwork();
            if (network == null) {
                return false;
            }
            NetworkCapabilities caps = cm.getNetworkCapabilities(network);
            return caps != null
                    && caps.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET);
        } catch (Exception ignored) {
            return false;
        }
    }

    /** Settings &gt; Updates &gt; Check for updates: always talks to GitHub, always answers. */
    public static void checkManually(Activity activity) {
        Toast.makeText(activity, R.string.update_checking, Toast.LENGTH_SHORT).show();
        check(activity, true, true);
    }

    public static int versionCode(Activity activity) {
        try {
            PackageInfo info = activity.getPackageManager()
                    .getPackageInfo(activity.getPackageName(), 0);
            return (int) ((Build.VERSION.SDK_INT >= 28
                    ? info.getLongVersionCode() : info.versionCode) & 0x7fffffffL);
        } catch (Exception ignored) {
            return 0;
        }
    }

    private static void check(Activity activity, boolean force, boolean interactive) {
        UpdateChecker.checkAsync(activity, force, manifest -> {
            if (activity.isFinishing() || activity.isDestroyed()) {
                return;
            }
            int current = versionCode(activity);
            if (manifest == null) {
                if (interactive) {
                    Toast.makeText(activity, R.string.update_check_failed,
                            Toast.LENGTH_LONG).show();
                }
                return;
            }
            if (!manifest.hasUpdate(current)) {
                if (interactive) {
                    Toast.makeText(activity, R.string.update_check_current,
                            Toast.LENGTH_SHORT).show();
                }
                return;
            }

            UpdateDownloader.Status status = UpdateDownloader.status(activity);
            boolean sameRelease = status.versionCode == manifest.versionCode;
            if (sameRelease && (status.active()
                    || status.state == UpdateDownloader.State.READY)) {
                // Already downloading, verifying or downloaded: no second
                // "update available" prompt; the in-app card and the
                // notification already carry the progress/install action.
                if (interactive) {
                    if (status.state == UpdateDownloader.State.READY) {
                        openInstall(activity);
                    } else {
                        UpdateProgressDialog.show(activity);
                    }
                }
                return;
            }

            Prefs prefs = new Prefs(activity);
            if (!interactive && prefs.dismissedUpdate() >= manifest.versionCode) {
                return;
            }
            // Foreground checks run often; don't nag with the same release twice
            // in one process. A genuinely newer version still shows up.
            if (!interactive && lastShownVersion != null
                    && lastShownVersion == manifest.versionCode) {
                return;
            }
            if (!interactive && sameRelease && status.state == UpdateDownloader.State.FAILED) {
                // The failed card and its Retry button are already on screen;
                // don't replace the failure notification or re-offer the update
                // on every foreground entry. A new process starts fresh.
                return;
            }
            lastShownVersion = manifest.versionCode;
            UpdateNotifier.available(activity, manifest);
            showAvailable(activity, manifest, current);
        });
    }

    private static void showAvailable(Activity activity,
                                      UpdateManifest manifest,
                                      int current) {
        if (dialogShowing) {
            return;
        }
        dialogShowing = true;
        String installed = installedName(activity);
        new MaterialAlertDialogBuilder(activity)
                .setTitle(R.string.update_title)
                .setMessage(activity.getString(R.string.update_body,
                        manifest.versionName, installed))
                .setNeutralButton(R.string.update_whats_new,
                        (dialog, which) -> WhatsNewDialog.showAfter(activity, manifest, current))
                .setNegativeButton(R.string.update_later, (dialog, which) ->
                        new Prefs(activity).dismissUpdate(manifest.versionCode))
                .setPositiveButton(R.string.update_download, (dialog, which) -> {
                    if (UpdateDownloader.start(activity, manifest)) {
                        UpdateProgressDialog.show(activity);
                    } else {
                        Toast.makeText(activity, R.string.update_download_failed,
                                Toast.LENGTH_LONG).show();
                    }
                })
                .setOnDismissListener(dialog -> dialogShowing = false)
                .show();
    }

    private static void openInstall(Activity activity) {
        try {
            activity.startActivity(new Intent(activity, InstallActivity.class));
        } catch (Exception ignored) {
            // The ready notification stays available as a fallback.
        }
    }

    private static String installedName(Activity activity) {
        try {
            PackageInfo info = activity.getPackageManager()
                    .getPackageInfo(activity.getPackageName(), 0);
            return info.versionName == null ? "" : info.versionName;
        } catch (Exception ignored) {
            return "";
        }
    }
}
