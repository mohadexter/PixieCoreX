package ma.pixiedust.app.core;

import android.content.Context;
import android.os.Build;
import android.util.Log;

import com.chaquo.python.Python;
import com.chaquo.python.android.AndroidPlatform;

import java.util.Arrays;

/**
 * Single gate for Chaquopy startup.
 *
 * <p>{@code AndroidPlatform}'s constructor can throw before {@code Python.start}
 * has recorded anything (for example a native library that did not load, an
 * ABI the APK does not carry, or a build.json/asset read failure). The old
 * {@code PixieApp} swallowed that exception and every later
 * {@code Python.getInstance()} call reported the misleading
 * "Cannot use GenericPlatform on Android" error. This class keeps the real
 * exception and retries constructor failures; a failure inside
 * {@code Python.start} itself is permanent for this process, as Chaquopy
 * forbids retrying it.
 */
public final class PythonRuntime {

    private static final String TAG = "PixieDust";
    private static final int MAX_CONSTRUCTOR_ATTEMPTS = 3;

    private static final Object LOCK = new Object();
    private static Context appContext;
    private static String failure;
    private static boolean startFailed;
    private static int constructorAttempts;

    private PythonRuntime() {
    }

    public static void attach(Context context) {
        if (context == null) {
            return;
        }
        synchronized (LOCK) {
            if (appContext == null) {
                Context app = context.getApplicationContext();
                appContext = app == null ? context : app;
            }
        }
    }

    /** Starts Python without crashing Application.onCreate; failures stay recorded. */
    public static void start(Context context) {
        attach(context);
        try {
            ensureStarted();
        } catch (Throwable ignored) {
            // ensureStarted() already recorded and logged the real cause.
        }
    }

    /**
     * Starts Python on a dedicated background thread so a slow first start
     * (native library load, asset extraction on older phones) never blocks the
     * main thread and triggers an ANR. Every caller still funnels through
     * {@link #ensureStarted()}, which waits on the same lock.
     */
    public static void startAsync(Context context) {
        attach(context);
        Thread thread = new Thread(() -> start(context), "pixie-python-start");
        thread.setDaemon(true);
        thread.start();
    }

    /** Returns the running Python instance, starting it first if needed. */
    public static Python get() {
        return ensureStarted();
    }

    public static Python ensureStarted() {
        synchronized (LOCK) {
            if (Python.isStarted()) {
                failure = null;
                constructorAttempts = 0;
                return Python.getInstance();
            }
            if (startFailed) {
                throw new IllegalStateException("Python startup failed: " + safeFailure());
            }
            if (appContext == null) {
                failure = "application context is not attached";
                throw new IllegalStateException("Python engine could not initialize: " + failure);
            }
            if (constructorAttempts >= MAX_CONSTRUCTOR_ATTEMPTS) {
                throw new IllegalStateException("Python engine could not initialize: " + safeFailure());
            }
            constructorAttempts++;

            AndroidPlatform platform;
            try {
                platform = new AndroidPlatform(appContext);
            } catch (Throwable t) {
                failure = describe(t);
                Log.e(TAG, "AndroidPlatform init failed (attempt " + constructorAttempts
                        + "/" + MAX_CONSTRUCTOR_ATTEMPTS + "), abis="
                        + Arrays.toString(Build.SUPPORTED_ABIS), t);
                throw new IllegalStateException(
                        "Python engine could not initialize: " + failure, t);
            }

            try {
                Python.start(platform);
                failure = null;
                constructorAttempts = 0;
                return Python.getInstance();
            } catch (Throwable t) {
                startFailed = true;
                failure = describe(t);
                Log.e(TAG, "Python.start failed, abis="
                        + Arrays.toString(Build.SUPPORTED_ABIS), t);
                throw new IllegalStateException("Python engine could not start: " + failure, t);
            }
        }
    }

    /** Real startup failure while Python is not running, or {@code null}. */
    public static String failure() {
        synchronized (LOCK) {
            if (Python.isStarted()) {
                return null;
            }
            return failure;
        }
    }

    /**
     * User-initiated retry: lets the next ensureStarted() try the
     * AndroidPlatform constructor again after the automatic attempts were used.
     * A failure inside Python.start itself still cannot be retried.
     */
    public static void retry() {
        synchronized (LOCK) {
            if (!Python.isStarted() && !startFailed) {
                constructorAttempts = 0;
                failure = null;
            }
        }
    }

    private static String safeFailure() {
        return failure == null || failure.trim().isEmpty() ? "unknown error" : failure;
    }

    private static String describe(Throwable t) {
        if (t == null) {
            return "unknown error";
        }
        String name = t.getClass().getSimpleName();
        if (name.isEmpty()) {
            name = t.getClass().getName();
        }
        String message = t.getMessage();
        String base = message == null || message.trim().isEmpty()
                ? name : name + ": " + message;
        Throwable cause = t.getCause();
        if (cause == null || cause == t) {
            return base;
        }
        String causeName = cause.getClass().getSimpleName();
        if (causeName.isEmpty()) {
            causeName = cause.getClass().getName();
        }
        String causeMessage = cause.getMessage();
        String causeText = causeMessage == null || causeMessage.trim().isEmpty()
                ? causeName : causeName + ": " + causeMessage;
        if (base.contains(causeText)) {
            return base;
        }
        if (causeMessage != null && !causeMessage.trim().isEmpty()
                && base.contains(causeMessage)) {
            return base;
        }
        return base + " (" + causeText + ")";
    }
}
