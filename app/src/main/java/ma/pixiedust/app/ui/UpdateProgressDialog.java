package ma.pixiedust.app.ui;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;

import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.progressindicator.LinearProgressIndicator;

import ma.pixiedust.app.R;
import ma.pixiedust.app.core.Prefs;
import ma.pixiedust.app.core.UpdateDownloader;

/**
 * In-app progress for the optional update. It mirrors
 * {@link UpdateDownloader} while it is showing; dismissing it leaves the
 * foreground download and its notification running, and the scan screen card
 * keeps showing progress when the user returns.
 */
public final class UpdateProgressDialog {

    private UpdateProgressDialog() {
    }

    public static void show(Activity activity) {
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        View view = LayoutInflater.from(activity).inflate(R.layout.dialog_update_progress, null);
        TextView statusText = view.findViewById(R.id.updateDialogStatus);
        LinearProgressIndicator progress = view.findViewById(R.id.updateDialogProgress);

        AlertDialog dialog = new MaterialAlertDialogBuilder(activity)
                .setView(view)
                .setNegativeButton(R.string.generic_cancel, null)
                .setPositiveButton(R.string.install_install, null)
                .create();

        final UpdateDownloader.Listener[] holder = new UpdateDownloader.Listener[1];
        UpdateDownloader.Listener listener = status -> {
            if (activity.isFinishing() || activity.isDestroyed()) {
                UpdateDownloader.removeListener(holder[0]);
                return;
            }
            render(activity, dialog, statusText, progress, status);
        };
        holder[0] = listener;
        dialog.setOnDismissListener(d -> UpdateDownloader.removeListener(listener));
        dialog.show();

        Button negative = dialog.getButton(DialogInterface.BUTTON_NEGATIVE);
        if (negative != null) {
            negative.setOnClickListener(v -> {
                UpdateDownloader.Status status = UpdateDownloader.status(activity);
                if (status.active()) {
                    UpdateDownloader.cancel(activity);
                } else if (status.state == UpdateDownloader.State.READY) {
                    // "Later": hide the ready card too, but keep the ready
                    // notification so the update is still one tap away.
                    new Prefs(activity).dismissUpdate(status.versionCode);
                }
                dialog.dismiss();
            });
        }
        Button positive = dialog.getButton(DialogInterface.BUTTON_POSITIVE);
        if (positive != null) {
            positive.setOnClickListener(v -> {
                UpdateDownloader.Status status = UpdateDownloader.status(activity);
                if (status.state == UpdateDownloader.State.READY) {
                    dialog.dismiss();
                    try {
                        activity.startActivity(new Intent(activity, InstallActivity.class));
                    } catch (Exception ignored) {
                        // The ready notification stays available as a fallback.
                    }
                } else if (status.state == UpdateDownloader.State.FAILED) {
                    UpdateDownloader.retry(activity);
                }
            });
        }

        UpdateDownloader.addListener(listener);
        render(activity, dialog, statusText, progress, UpdateDownloader.status(activity));
    }

    private static void render(Activity activity, AlertDialog dialog, TextView statusText,
                               LinearProgressIndicator progress, UpdateDownloader.Status status) {
        if (status == null || status.state == UpdateDownloader.State.IDLE) {
            if (dialog.isShowing()) {
                dialog.dismiss();
            }
            return;
        }
        String version = status.versionName == null || status.versionName.isEmpty()
                ? String.valueOf(status.versionCode) : status.versionName;
        switch (status.state) {
            case DOWNLOADING:
                dialog.setTitle(activity.getString(R.string.update_download_title, version));
                statusText.setTextDirection(View.TEXT_DIRECTION_LTR);
                statusText.setText(UpdateDownloader.progressLine(
                        status.percent, status.done, status.total));
                progress.setVisibility(View.VISIBLE);
                applyProgress(progress, status);
                setButton(dialog, DialogInterface.BUTTON_NEGATIVE, R.string.generic_cancel, true);
                setButton(dialog, DialogInterface.BUTTON_POSITIVE, 0, false);
                break;
            case VERIFYING:
                dialog.setTitle(activity.getString(R.string.update_download_title, version));
                statusText.setTextDirection(View.TEXT_DIRECTION_LOCALE);
                statusText.setText(R.string.install_verifying);
                progress.setVisibility(View.VISIBLE);
                if (!progress.isIndeterminate()) {
                    progress.setIndeterminate(true);
                }
                setButton(dialog, DialogInterface.BUTTON_NEGATIVE, R.string.generic_cancel, true);
                setButton(dialog, DialogInterface.BUTTON_POSITIVE, 0, false);
                break;
            case READY:
                dialog.setTitle(R.string.update_ready_title);
                statusText.setTextDirection(View.TEXT_DIRECTION_LOCALE);
                statusText.setText(R.string.update_ready_text);
                progress.setVisibility(View.GONE);
                setButton(dialog, DialogInterface.BUTTON_NEGATIVE, R.string.update_later, true);
                setButton(dialog, DialogInterface.BUTTON_POSITIVE, R.string.install_install, true);
                break;
            case FAILED:
                dialog.setTitle(R.string.update_failed_title);
                statusText.setTextDirection(View.TEXT_DIRECTION_LOCALE);
                statusText.setText(status.messageRes != 0
                        ? status.messageRes : R.string.update_failed_text);
                progress.setVisibility(View.GONE);
                setButton(dialog, DialogInterface.BUTTON_NEGATIVE, R.string.generic_close, true);
                setButton(dialog, DialogInterface.BUTTON_POSITIVE,
                        R.string.update_retry, UpdateDownloader.canRetry());
                break;
            default:
                break;
        }
    }

    private static void applyProgress(LinearProgressIndicator bar, UpdateDownloader.Status status) {
        boolean indeterminate = status.total <= 0L;
        if (bar.isIndeterminate() != indeterminate) {
            bar.setIndeterminate(indeterminate);
        }
        if (!indeterminate) {
            bar.setProgressCompat(status.percent, true);
        }
    }

    private static void setButton(AlertDialog dialog, int which, int textRes, boolean visible) {
        Button button = dialog.getButton(which);
        if (button == null) {
            return;
        }
        button.setVisibility(visible ? View.VISIBLE : View.GONE);
        if (visible && textRes != 0) {
            button.setText(textRes);
        }
    }
}
