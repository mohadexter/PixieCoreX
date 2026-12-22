package ma.pixiedust.app.core;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInstaller;

/**
 * Receives the PackageInstaller session callback and the Cancel action from
 * the update notification. Downloads themselves happen in UpdateService, not
 * through the system DownloadManager.
 */
public class UpdateReceiver extends BroadcastReceiver {

    /** The in-app installer's session callback, sent back to this receiver. */
    public static final String ACTION_INSTALL_COMMIT = "ma.pixiedust.app.action.INSTALL_COMMIT";
    /** Cancel button on the update progress notification. */
    public static final String ACTION_CANCEL_DOWNLOAD =
            "ma.pixiedust.app.action.CANCEL_UPDATE_DOWNLOAD";
    public static final String EXTRA_SESSION_ID = "install_session_id";

    @Override
    public void onReceive(Context context, Intent intent) {
        if (intent == null || intent.getAction() == null) {
            return;
        }
        String action = intent.getAction();
        if (ACTION_INSTALL_COMMIT.equals(action)) {
            onInstallStatus(context, intent);
        } else if (ACTION_CANCEL_DOWNLOAD.equals(action)) {
            UpdateDownloader.cancel(context.getApplicationContext());
        }
    }

    /**
     * PackageInstaller's answer: either the user still has to confirm (we open
     * the system sheet ourselves) or the session ended.
     */
    private void onInstallStatus(Context context, Intent intent) {
        int status = intent.getIntExtra(PackageInstaller.EXTRA_STATUS,
                PackageInstaller.STATUS_FAILURE);
        if (status == PackageInstaller.STATUS_PENDING_USER_ACTION) {
            // The system hands us the confirmation activity intent (not an
            // IntentSender): open it so its confirmation sheet covers this app.
            Object extra = intent.getParcelableExtra(Intent.EXTRA_INTENT);
            if (!(extra instanceof Intent)) {
                UpdateNotifier.ready(context);
                return;
            }
            Intent confirm = new Intent((Intent) extra);
            confirm.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            try {
                context.startActivity(confirm);
            } catch (Exception ignored) {
                // Do not lose the verified APK if the sheet could not open.
                UpdateNotifier.ready(context);
            }
            return;
        }
        if (status == PackageInstaller.STATUS_SUCCESS) {
            // The package manager replaces this process; clean up what we can
            // now, and pruneInstalled() drops anything left on next launch.
            UpdateDownloader.clearAfterInstall(context);
            return;
        }
        UpdateNotifier.failed(context);
    }
}
