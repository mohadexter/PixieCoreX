package ma.pixiedust.app.service;

import android.app.Notification;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.IBinder;
import android.os.PowerManager;
import android.os.SystemClock;

import androidx.core.content.ContextCompat;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

import ma.pixiedust.app.R;
import ma.pixiedust.app.core.ApkVerifier;
import ma.pixiedust.app.core.Prefs;
import ma.pixiedust.app.core.UpdateDownloader;
import ma.pixiedust.app.core.UpdateManifest;
import ma.pixiedust.app.core.UpdateNotifier;

/**
 * Downloads the optional update inside the app's own process: one foreground
 * service, one HTTPS request straight into app-private storage, one progress
 * notification. The system DownloadManager is deliberately not used, so no
 * entry is created in the Downloads app and vendor download managers cannot
 * break the update.
 */
public class UpdateService extends Service {

    private static final String ACTION_START = "ma.pixiedust.app.action.UPDATE_START";
    private static final String EXTRA_URL = "update_url";
    private static final String EXTRA_SHA256 = "update_sha256";
    private static final String EXTRA_PATH = "update_path";
    private static final String EXTRA_VERSION_CODE = "update_version_code";
    private static final String EXTRA_VERSION_NAME = "update_version_name";
    private static final String EXTRA_SIZE = "update_size";
    private static final String EXTRA_SESSION = "update_session";

    private static final long WAKELOCK_TIMEOUT_MS = 30L * 60L * 1000L;
    private static final long PROGRESS_INTERVAL_MS = 400L;

    private volatile int generation;
    private volatile HttpURLConnection activeConnection;
    private volatile File activePart;
    private Thread worker;
    private PowerManager.WakeLock wakeLock;

    public static boolean start(Context context, UpdateManifest manifest, File target,
                                long session) {
        Intent intent = new Intent(context, UpdateService.class)
                .setAction(ACTION_START)
                .putExtra(EXTRA_URL, manifest.url)
                .putExtra(EXTRA_SHA256, manifest.sha256)
                .putExtra(EXTRA_PATH, target.getAbsolutePath())
                .putExtra(EXTRA_VERSION_CODE, manifest.versionCode)
                .putExtra(EXTRA_VERSION_NAME, manifest.versionName)
                .putExtra(EXTRA_SIZE, manifest.size)
                .putExtra(EXTRA_SESSION, session);
        try {
            ContextCompat.startForegroundService(context, intent);
            return true;
        } catch (Exception ignored) {
            return false;
        }
    }

    private interface Progress {
        void onProgress(int percent, long done, long total);
    }

    private static final class DownloadFailure extends Exception {
        final int messageRes;

        DownloadFailure(int messageRes) {
            this.messageRes = messageRes;
        }
    }

    @Override
    public void onCreate() {
        super.onCreate();
        UpdateNotifier.ensureChannel(this);
        PowerManager power = (PowerManager) getSystemService(Context.POWER_SERVICE);
        if (power != null) {
            wakeLock = power.newWakeLock(PowerManager.PARTIAL_WAKE_LOCK, "PixieDust:update");
            wakeLock.setReferenceCounted(false);
        }
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        if (intent == null || !ACTION_START.equals(intent.getAction())) {
            cancelRunning();
            stopSelf();
            return START_NOT_STICKY;
        }

        String url = intent.getStringExtra(EXTRA_URL);
        String sha256 = intent.getStringExtra(EXTRA_SHA256);
        String path = intent.getStringExtra(EXTRA_PATH);
        int versionCode = intent.getIntExtra(EXTRA_VERSION_CODE, 0);
        String versionName = intent.getStringExtra(EXTRA_VERSION_NAME);
        long size = intent.getLongExtra(EXTRA_SIZE, 0L);
        long session = intent.getLongExtra(EXTRA_SESSION, -1L);
        if (url == null || !url.startsWith("https://") || sha256 == null || sha256.isEmpty()
                || path == null || path.isEmpty() || versionCode <= 0) {
            stopSelf();
            return START_NOT_STICKY;
        }
        if (versionName == null || versionName.isEmpty()) {
            versionName = String.valueOf(versionCode);
        }

        // A newer start replaces any previous worker (e.g. retry after cancel).
        int gen = ++generation;
        disconnectActive();
        if (worker != null) {
            worker.interrupt();
        }
        final File target = new File(path);
        final File part = new File(target.getParentFile(), target.getName() + ".part");
        File parent = target.getParentFile();
        if (parent != null && !parent.isDirectory()) {
            //noinspection ResultOfMethodCallIgnored
            parent.mkdirs();
        }
        //noinspection ResultOfMethodCallIgnored
        part.delete();
        activePart = part;

        Notification initial = UpdateNotifier.buildProgress(this, versionName, 0, 0L, size);
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                startForeground(UpdateNotifier.ID_PROGRESS, initial,
                        ServiceInfo.FOREGROUND_SERVICE_TYPE_DATA_SYNC);
            } else {
                startForeground(UpdateNotifier.ID_PROGRESS, initial);
            }
        } catch (Exception ignored) {
            if (gen == generation) {
                UpdateDownloader.publish(session, new UpdateDownloader.Status(
                        UpdateDownloader.State.FAILED, versionCode, versionName, 0L,
                        Math.max(0L, size), 0, target.getAbsolutePath(),
                        R.string.update_download_failed));
                UpdateNotifier.failed(this);
                stopSelf();
            }
            return START_NOT_STICKY;
        }

        if (wakeLock != null) {
            try {
                if (wakeLock.isHeld()) {
                    wakeLock.release();
                }
                wakeLock.acquire(WAKELOCK_TIMEOUT_MS);
            } catch (Exception ignored) {
                // The download still runs while the CPU is awake.
            }
        }

        final String finalName = versionName;
        worker = new Thread(() -> runDownload(gen, session, url, sha256, target, part,
                versionCode, finalName, size), "pixie-update-download");
        worker.start();
        return START_NOT_STICKY;
    }

    private void runDownload(int gen, long session, String url, String sha256,
                             File target, File part, int versionCode,
                             String versionName, long size) {
        Prefs prefs = new Prefs(this);
        try {
            download(gen, url, part, size, versionName, (percent, done, total) -> {
                if (gen != generation) {
                    return;
                }
                if (!UpdateDownloader.publish(session, new UpdateDownloader.Status(
                        UpdateDownloader.State.DOWNLOADING, versionCode, versionName,
                        done, total, percent, target.getAbsolutePath(), 0))) {
                    return;
                }
                UpdateNotifier.progress(this, versionName, percent, done, total);
            });
            if (gen != generation) {
                return;
            }
            if (!UpdateDownloader.publish(session, new UpdateDownloader.Status(
                    UpdateDownloader.State.VERIFYING, versionCode, versionName,
                    part.length(), part.length(), 100, target.getAbsolutePath(), 0))) {
                return;
            }
            UpdateNotifier.verifying(this, versionName);
            ApkVerifier.Result result = ApkVerifier.verify(this, part, sha256);
            if (gen != generation) {
                return;
            }
            if (result != ApkVerifier.Result.OK) {
                throw new DownloadFailure(R.string.update_failed_text);
            }
            if (!UpdateDownloader.isCurrent(session)) {
                return;
            }
            if (target.exists()) {
                //noinspection ResultOfMethodCallIgnored
                target.delete();
            }
            if (!part.renameTo(target)) {
                copy(part, target);
                //noinspection ResultOfMethodCallIgnored
                part.delete();
                if (!target.isFile() || target.length() == 0L) {
                    //noinspection ResultOfMethodCallIgnored
                    target.delete();
                    throw new DownloadFailure(R.string.update_failed_text);
                }
            }
            if (gen != generation || !UpdateDownloader.isCurrent(session)) {
                //noinspection ResultOfMethodCallIgnored
                target.delete();
                return;
            }
            prefs.setPendingUpdate(sha256, target.getAbsolutePath(), versionCode, versionName);
            if (!UpdateDownloader.publish(session, new UpdateDownloader.Status(
                    UpdateDownloader.State.READY, versionCode, versionName,
                    target.length(), target.length(), 100, target.getAbsolutePath(), 0))) {
                // Cancelled between the check above and the commit: undo it.
                //noinspection ResultOfMethodCallIgnored
                target.delete();
                prefs.clearPendingUpdate();
                return;
            }
            UpdateNotifier.ready(this);
        } catch (Exception exc) {
            if (gen == generation) {
                //noinspection ResultOfMethodCallIgnored
                part.delete();
                //noinspection ResultOfMethodCallIgnored
                target.delete();
                prefs.clearPendingUpdate();
                if (UpdateDownloader.isCurrent(session)) {
                    int message = exc instanceof DownloadFailure
                            ? ((DownloadFailure) exc).messageRes : R.string.update_failed_text;
                    if (UpdateDownloader.publish(session, new UpdateDownloader.Status(
                            UpdateDownloader.State.FAILED, versionCode, versionName, 0L,
                            Math.max(0L, size), 0, target.getAbsolutePath(), message))) {
                        UpdateNotifier.failed(this);
                    }
                }
            }
        } finally {
            if (gen == generation) {
                UpdateNotifier.cancelProgress(this);
                stopForegroundCompat();
                stopSelf();
            }
        }
    }

    private void download(int gen, String url, File dest, long declaredSize,
                          String versionName, Progress listener) throws Exception {
        HttpURLConnection conn = (HttpURLConnection) new URL(url).openConnection();
        activeConnection = conn;
        conn.setConnectTimeout(20_000);
        conn.setReadTimeout(60_000);
        conn.setInstanceFollowRedirects(true);
        conn.setRequestProperty("User-Agent", "PixieCoreX/" + versionName);
        conn.setRequestProperty("Accept", "application/octet-stream");
        // Keep the byte count and Content-Length in lockstep for the bar.
        conn.setRequestProperty("Accept-Encoding", "identity");
        try {
            int code = conn.getResponseCode();
            if (code != HttpURLConnection.HTTP_OK) {
                throw new IOException("HTTP " + code);
            }
            long contentLength = Build.VERSION.SDK_INT >= Build.VERSION_CODES.N
                    ? conn.getContentLengthLong() : conn.getContentLength();
            long total = contentLength > 0L ? contentLength : Math.max(0L, declaredSize);
            listener.onProgress(0, 0L, total);
            try (InputStream in = conn.getInputStream();
                 FileOutputStream out = new FileOutputStream(dest)) {
                byte[] buffer = new byte[64 * 1024];
                long done = 0L;
                int lastPercent = -1;
                long lastPublish = 0L;
                int read;
                while ((read = in.read(buffer)) > 0) {
                    if (gen != generation) {
                        throw new InterruptedIOException("update_cancelled");
                    }
                    out.write(buffer, 0, read);
                    done += read;
                    int percent = total > 0L
                            ? (int) Math.min(100L, done * 100L / total) : 0;
                    long now = SystemClock.elapsedRealtime();
                    if (percent != lastPercent || now - lastPublish >= PROGRESS_INTERVAL_MS) {
                        lastPercent = percent;
                        lastPublish = now;
                        listener.onProgress(percent, done, total);
                    }
                }
                out.flush();
                if (gen != generation) {
                    throw new InterruptedIOException("update_cancelled");
                }
                if (contentLength > 0L && done != contentLength) {
                    throw new IOException("update_incomplete");
                }
                listener.onProgress(total > 0L ? 100 : 0, done, total);
            }
        } finally {
            if (activeConnection == conn) {
                activeConnection = null;
            }
            conn.disconnect();
        }
    }

    private static void copy(File source, File dest) throws IOException {
        try (InputStream in = new FileInputStream(source);
             OutputStream out = new FileOutputStream(dest)) {
            byte[] buffer = new byte[64 * 1024];
            int read;
            while ((read = in.read(buffer)) > 0) {
                out.write(buffer, 0, read);
            }
        }
    }

    private void cancelRunning() {
        generation++;
        disconnectActive();
        if (worker != null) {
            worker.interrupt();
        }
        File part = activePart;
        activePart = null;
        if (part != null) {
            //noinspection ResultOfMethodCallIgnored
            part.delete();
        }
        UpdateNotifier.cancelProgress(this);
        releaseWakeLock();
    }

    private void disconnectActive() {
        HttpURLConnection conn = activeConnection;
        activeConnection = null;
        if (conn != null) {
            try {
                conn.disconnect();
            } catch (Exception ignored) {
                // Already closed.
            }
        }
    }

    private void stopForegroundCompat() {
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
                stopForeground(STOP_FOREGROUND_REMOVE);
            } else {
                //noinspection deprecation
                stopForeground(true);
            }
        } catch (Exception ignored) {
            // Service is already going away.
        }
    }

    private void releaseWakeLock() {
        if (wakeLock != null && wakeLock.isHeld()) {
            wakeLock.release();
        }
    }

    @Override
    public void onDestroy() {
        generation++;
        disconnectActive();
        if (worker != null) {
            worker.interrupt();
            worker = null;
        }
        File part = activePart;
        activePart = null;
        if (part != null) {
            //noinspection ResultOfMethodCallIgnored
            part.delete();
        }
        UpdateNotifier.cancelProgress(this);
        releaseWakeLock();
        super.onDestroy();
    }

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }
}
