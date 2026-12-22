package ma.pixiedust.app.core;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.os.Handler;
import android.os.Looper;

import java.io.File;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;

import ma.pixiedust.app.R;
import ma.pixiedust.app.service.UpdateService;

/**
 * Owns the in-app update download state and keeps the UI in sync.
 *
 * <p>The APK is fetched by {@link UpdateService} straight into the app's
 * private files folder with an ordinary HTTPS request: nothing is queued in
 * the system DownloadManager, so no other app or Downloads screen is involved.
 * Progress is shown both in-app and as a notification; once the file matches
 * the published SHA-256 and the installed signing certificate, it is kept for
 * {@code InstallActivity}. If the process restarts, the verified file recorded
 * in {@link Prefs} is restored as READY instead of being downloaded again.
 */
public final class UpdateDownloader {

    public enum State { IDLE, DOWNLOADING, VERIFYING, READY, FAILED }

    /** One immutable snapshot of the updater, safe to hand to the UI thread. */
    public static final class Status {
        public final State state;
        public final int versionCode;
        public final String versionName;
        public final long done;
        public final long total;
        public final int percent;
        public final String path;
        public final int messageRes;

        public Status(State state, int versionCode, String versionName, long done,
                      long total, int percent, String path, int messageRes) {
            this.state = state;
            this.versionCode = versionCode;
            this.versionName = versionName == null ? "" : versionName;
            this.done = done;
            this.total = total;
            this.percent = percent;
            this.path = path == null ? "" : path;
            this.messageRes = messageRes;
        }

        public boolean active() {
            return state == State.DOWNLOADING || state == State.VERIFYING;
        }
    }

    public interface Listener {
        void onUpdateStatus(Status status);
    }

    private static final Object LOCK = new Object();
    private static final Handler MAIN = new Handler(Looper.getMainLooper());
    private static final CopyOnWriteArrayList<Listener> LISTENERS = new CopyOnWriteArrayList<>();
    /** Bumped whenever a download starts, is cancelled or is installed. Events
     *  from an older service worker are ignored even if they were already queued. */
    private static final AtomicLong SESSION = new AtomicLong();
    private static volatile Status current = idle();
    private static volatile UpdateManifest retryManifest;

    private UpdateDownloader() {
    }

    public static Status idle() {
        return new Status(State.IDLE, 0, "", 0L, 0L, 0, "", 0);
    }

    public static Status status(Context context) {
        Status snapshot = current;
        if (snapshot.state != State.IDLE) {
            return snapshot;
        }
        // A previous process may have finished downloading and verifying
        // before it was killed: Prefs still points at the verified APK.
        Prefs prefs = new Prefs(context);
        String path = prefs.pendingUpdatePath();
        if (path == null || path.isEmpty()) {
            return snapshot;
        }
        int code = prefs.pendingUpdateVersionCode();
        File file = new File(path);
        if (code <= installedVersionCode(context)) {
            // That update was already installed: drop the leftover APK.
            deleteQuietly(file);
            prefs.clearPendingUpdate();
            return snapshot;
        }
        if (!file.isFile() || file.length() == 0L) {
            prefs.clearPendingUpdate();
            return snapshot;
        }
        Status ready = new Status(State.READY, code, prefs.pendingUpdateVersionName(),
                file.length(), file.length(), 100, path, 0);
        synchronized (LOCK) {
            if (current.state == State.IDLE) {
                current = ready;
            }
            return current;
        }
    }

    public static void addListener(Listener listener) {
        if (listener != null && !LISTENERS.contains(listener)) {
            LISTENERS.add(listener);
        }
    }

    public static void removeListener(Listener listener) {
        if (listener != null) {
            LISTENERS.remove(listener);
        }
    }

    /**
     * Starts (or adopts) the in-app download for this release. Returns true
     * when it is running, already ready, or was already running for the same
     * version. Only an https URL is ever fetched.
     */
    public static boolean start(Context context, UpdateManifest manifest) {
        if (manifest == null || manifest.url == null || manifest.url.isEmpty()
                || !manifest.url.startsWith("https://")) {
            return false;
        }
        Context app = context.getApplicationContext();
        Status snapshot = status(app);
        if (snapshot.versionCode == manifest.versionCode) {
            if (snapshot.active()) {
                return true;
            }
            if (snapshot.state == State.READY && isReadable(snapshot.path)) {
                return true;
            }
        }
        File dir = updatesDir(app);
        if (!dir.isDirectory() && !dir.mkdirs()) {
            return false;
        }
        // Never keep an old APK or a half-downloaded file around.
        File[] existing = dir.listFiles();
        if (existing != null) {
            for (File file : existing) {
                deleteQuietly(file);
            }
        }
        Prefs prefs = new Prefs(app);
        // The user chose to download now, so the ready card must not stay
        // hidden by an earlier "Later" on the offer.
        prefs.clearDismissedUpdate();
        prefs.clearPendingUpdate();
        File target = target(app, manifest);
        String versionName = manifest.versionName == null || manifest.versionName.isEmpty()
                ? String.valueOf(manifest.versionCode) : manifest.versionName;
        Status initial = new Status(State.DOWNLOADING, manifest.versionCode, versionName,
                0L, Math.max(0L, manifest.size), 0, target.getAbsolutePath(), 0);
        retryManifest = manifest;
        long token = SESSION.incrementAndGet();
        publish(token, initial);
        UpdateNotifier.cancelAvailable(app);
        if (!UpdateService.start(app, manifest, target, token)) {
            publish(token, failed(manifest, versionName, R.string.update_download_failed));
            return false;
        }
        return true;
    }

    /** True while no cancel/restart/install happened since this token was issued. */
    public static boolean isCurrent(long token) {
        return token == SESSION.get();
    }

    public static boolean retry(Context context) {
        UpdateManifest manifest = retryManifest;
        return manifest != null && start(context, manifest);
    }

    public static boolean canRetry() {
        return retryManifest != null;
    }

    /** User cancelled an in-flight download from the in-app progress UI. */
    public static void cancel(Context context) {
        Context app = context.getApplicationContext();
        Status snapshot = current;
        if (!snapshot.active()) {
            return;
        }
        // Invalidating the session immediately drops the worker's queued UI
        // events and notifications; stopService tears the worker down next.
        publish(SESSION.incrementAndGet(), idle());
        new Prefs(app).clearPendingUpdate();
        UpdateNotifier.cancelProgress(app);
        try {
            app.stopService(new Intent(app, UpdateService.class));
        } catch (Exception ignored) {
            // The service is already gone.
        }
    }

    /** User closed a failed download card/dialog; the next release can be offered again. */
    public static void dismissFailed(Context context) {
        if (current.state == State.FAILED) {
            publish(SESSION.incrementAndGet(), idle());
            UpdateNotifier.cancelFailed(context.getApplicationContext());
        }
    }

    /** Removes a leftover verified APK once the version it contains is installed. */
    public static void pruneInstalled(Context context) {
        Prefs prefs = new Prefs(context);
        String path = prefs.pendingUpdatePath();
        int code = prefs.pendingUpdateVersionCode();
        if (code > 0 && code <= installedVersionCode(context)) {
            deleteQuietly(path.isEmpty() ? null : new File(path));
            prefs.clearPendingUpdate();
            synchronized (LOCK) {
                if (current.state == State.READY && current.versionCode == code) {
                    SESSION.incrementAndGet();
                    current = idle();
                }
            }
            if (!current.active()) {
                UpdateNotifier.cancelAll(context);
            }
        }
        if (!current.active()) {
            File[] files = updatesDir(context).listFiles();
            if (files != null) {
                for (File file : files) {
                    if (file.getName().endsWith(".part")) {
                        deleteQuietly(file);
                    }
                }
            }
        }
    }

    /**
     * Called by UpdateService on a background thread. Returns false when the
     * session is stale (the user cancelled, restarted or installed meanwhile),
     * in which case neither the state nor any listener is touched.
     */
    public static boolean publish(long token, Status status) {
        if (status == null || token != SESSION.get()) {
            return false;
        }
        synchronized (LOCK) {
            if (token != SESSION.get()) {
                return false;
            }
            current = status;
        }
        for (Listener listener : LISTENERS) {
            MAIN.post(() -> {
                if (token == SESSION.get()) {
                    listener.onUpdateStatus(status);
                }
            });
        }
        return true;
    }

    public static void clearAfterInstall(Context context) {
        Context app = context.getApplicationContext();
        Prefs prefs = new Prefs(app);
        String path = prefs.pendingUpdatePath();
        if (!path.isEmpty()) {
            deleteQuietly(new File(path));
        }
        prefs.clearPendingUpdate();
        SESSION.incrementAndGet();
        synchronized (LOCK) {
            current = idle();
        }
        UpdateNotifier.cancelAll(app);
    }

    public static File updatesDir(Context context) {
        return new File(context.getFilesDir(), "updates");
    }

    public static File target(Context context, UpdateManifest manifest) {
        String name = manifest.versionName == null || manifest.versionName.isEmpty()
                ? "pixie-" + manifest.versionCode : manifest.versionName;
        // versionName comes from JSON: keep only safe filename characters.
        name = name.replaceAll("[^A-Za-z0-9._-]", "_");
        return new File(updatesDir(context), "pixie-" + name + ".apk");
    }

    public static Status failed(UpdateManifest manifest, String versionName, int messageRes) {
        return new Status(State.FAILED, manifest.versionCode, versionName, 0L,
                Math.max(0L, manifest.size), 0, "", messageRes);
    }

    /** "42%  ·  1.2 MB / 3.5 MB" reads left to right even in an RTL locale. */
    public static String progressLine(int percent, long done, long total) {
        if (total > 0L) {
            return String.format(Locale.US, "%d%%  ·  %s / %s",
                    percent, sizeLabel(Math.max(0L, done)), sizeLabel(total));
        }
        if (done > 0L) {
            return String.format(Locale.US, "%s", sizeLabel(done));
        }
        return "0%";
    }

    public static String sizeLabel(long bytes) {
        if (bytes >= 1024L * 1024L * 1024L) {
            return String.format(Locale.US, "%.1f GB", bytes / (1024.0 * 1024.0 * 1024.0));
        }
        if (bytes >= 1024L * 1024L) {
            return String.format(Locale.US, "%.1f MB", bytes / (1024.0 * 1024.0));
        }
        if (bytes >= 1024L) {
            return String.format(Locale.US, "%.0f KB", bytes / 1024.0);
        }
        return bytes + " B";
    }

    private static int installedVersionCode(Context context) {
        try {
            PackageInfo info = context.getPackageManager()
                    .getPackageInfo(context.getPackageName(), 0);
            return (int) ((android.os.Build.VERSION.SDK_INT >= 28
                    ? info.getLongVersionCode() : info.versionCode) & 0x7fffffffL);
        } catch (Exception ignored) {
            return 0;
        }
    }

    private static boolean isReadable(String path) {
        return path != null && !path.isEmpty() && new File(path).isFile();
    }

    private static void deleteQuietly(File file) {
        if (file != null && file.exists()) {
            //noinspection ResultOfMethodCallIgnored
            file.delete();
        }
    }
}
