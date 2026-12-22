package ma.pixiedust.app.core;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;

import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;

import ma.pixiedust.app.R;
import ma.pixiedust.app.ui.InstallActivity;
import ma.pixiedust.app.ui.ScanActivity;

/** Low-priority notifications for the optional update channel. */
public final class UpdateNotifier {

    public static final String CHANNEL = "pixie_update";
    public static final int ID_PROGRESS = 44;

    private static final int ID_AVAILABLE = 41;
    private static final int ID_READY = 42;
    private static final int ID_FAILED = 43;

    private UpdateNotifier() {
    }

    public static void ensureChannel(Context context) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) {
            return;
        }
        NotificationManager manager =
                (NotificationManager) context.getSystemService(Context.NOTIFICATION_SERVICE);
        if (manager == null || manager.getNotificationChannel(CHANNEL) != null) {
            return;
        }
        NotificationChannel channel = new NotificationChannel(
                CHANNEL,
                context.getString(R.string.update_channel_name),
                NotificationManager.IMPORTANCE_LOW);
        channel.setDescription(context.getString(R.string.update_channel_name));
        channel.setShowBadge(false);
        manager.createNotificationChannel(channel);
    }

    /** Initial foreground-service notification and every progress update. */
    public static Notification buildProgress(Context context, String versionName,
                                             int percent, long done, long total) {
        boolean indeterminate = total <= 0L;
        return progressBuilder(context, versionName)
                .setProgress(100, indeterminate ? 0 : percent, indeterminate)
                .setContentText(UpdateDownloader.progressLine(percent, done, total))
                .build();
    }

    /** Re-posts the progress notification while the download runs. */
    public static void progress(Context context, String versionName,
                                int percent, long done, long total) {
        notifyProgress(context, buildProgress(context, versionName, percent, done, total));
    }

    public static void verifying(Context context, String versionName) {
        Notification notification = progressBuilder(context, versionName)
                .setProgress(0, 0, true)
                .setContentText(context.getString(R.string.install_verifying))
                .build();
        notifyProgress(context, notification);
    }

    private static NotificationCompat.Builder progressBuilder(Context context, String versionName) {
        ensureChannel(context);
        Intent open = new Intent(context, ScanActivity.class)
                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);
        PendingIntent tap = PendingIntent.getActivity(context, 4, open,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
        Intent cancel = new Intent(context, UpdateReceiver.class)
                .setAction(UpdateReceiver.ACTION_CANCEL_DOWNLOAD);
        PendingIntent cancelTap = PendingIntent.getBroadcast(context, 5, cancel,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
        return new NotificationCompat.Builder(context, CHANNEL)
                .setSmallIcon(R.drawable.ic_download)
                .setContentTitle(context.getString(R.string.update_download_title, versionName))
                .setContentIntent(tap)
                .addAction(0, context.getString(R.string.generic_cancel), cancelTap)
                .setOngoing(true)
                .setOnlyAlertOnce(true)
                .setSilent(true)
                .setShowWhen(false)
                .setCategory(NotificationCompat.CATEGORY_PROGRESS)
                .setPriority(NotificationCompat.PRIORITY_LOW)
                .setForegroundServiceBehavior(NotificationCompat.FOREGROUND_SERVICE_IMMEDIATE);
    }

    private static void notifyProgress(Context context, Notification notification) {
        try {
            NotificationManagerCompat manager = NotificationManagerCompat.from(context);
            if (manager.areNotificationsEnabled()) {
                manager.notify(ID_PROGRESS, notification);
            }
        } catch (Exception ignored) {
            // A refused notification must never break the download.
        }
    }

    public static void cancelProgress(Context context) {
        cancel(context, ID_PROGRESS);
    }

    public static void cancelAvailable(Context context) {
        cancel(context, ID_AVAILABLE);
    }

    public static void cancelFailed(Context context) {
        cancel(context, ID_FAILED);
    }

    public static void cancelAll(Context context) {
        cancel(context, ID_PROGRESS);
        cancel(context, ID_AVAILABLE);
        cancel(context, ID_READY);
        cancel(context, ID_FAILED);
    }

    private static void cancel(Context context, int id) {
        try {
            NotificationManagerCompat.from(context).cancel(id);
        } catch (Exception ignored) {
            // Nothing to cancel.
        }
    }

    public static void available(Context context, UpdateManifest manifest) {
        Intent open = new Intent(context, ScanActivity.class)
                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);
        PendingIntent tap = PendingIntent.getActivity(context, 0, open,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, CHANNEL)
                .setSmallIcon(R.drawable.ic_download)
                .setContentTitle(context.getString(R.string.update_note_title, manifest.versionName))
                .setContentText(context.getString(R.string.update_note_text))
                .setStyle(new NotificationCompat.BigTextStyle()
                        .bigText(context.getString(R.string.update_note_text)))
                .setContentIntent(tap)
                .setAutoCancel(true)
                .setPriority(NotificationCompat.PRIORITY_LOW);
        cancelFailed(context);
        post(context, ID_AVAILABLE, builder);
    }

    /** The verified APK is on disk: one tap opens the in-app installer. */
    public static void ready(Context context) {
        cancelProgress(context);
        cancelAvailable(context);
        Intent install = new Intent(context, InstallActivity.class)
                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);
        PendingIntent tap = PendingIntent.getActivity(context, 1, install,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, CHANNEL)
                .setSmallIcon(R.drawable.ic_download)
                .setContentTitle(context.getString(R.string.update_ready_title))
                .setContentText(context.getString(R.string.update_ready_text))
                .setContentIntent(tap)
                .setAutoCancel(true)
                .setPriority(NotificationCompat.PRIORITY_DEFAULT);
        post(context, ID_READY, builder);
    }

    public static void failed(Context context) {
        cancelProgress(context);
        cancelAvailable(context);
        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, CHANNEL)
                .setSmallIcon(R.drawable.ic_warning)
                .setContentTitle(context.getString(R.string.update_failed_title))
                .setContentText(context.getString(R.string.update_failed_text))
                .setAutoCancel(true)
                .setPriority(NotificationCompat.PRIORITY_LOW);
        post(context, ID_FAILED, builder);
    }

    // On Android 13+ a denied POST_NOTIFICATIONS silently drops this; notify()
    // itself does not throw, which is why no runtime permission check is needed.
    @SuppressLint("MissingPermission")
    private static void post(Context context,
                             int id,
                             NotificationCompat.Builder builder) {
        ensureChannel(context);
        try {
            NotificationManagerCompat manager = NotificationManagerCompat.from(context);
            if (!manager.areNotificationsEnabled()) {
                return;
            }
            manager.notify(id, builder.build());
        } catch (Exception ignored) {
            // A refused notification must never break the caller.
        }
    }
}
