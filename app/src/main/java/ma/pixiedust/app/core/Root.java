package ma.pixiedust.app.core;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

/**
 * The only place that talks to {@code su}. Root is optional: every call here
 * fails softly when the device is not rooted, so nothing else has to care.
 */
public final class Root {

    /** Output of one {@code su -c} run. */
    public static final class Result {
        public final boolean ok;
        public final int code;
        public final String output;

        Result(boolean ok, int code, String output) {
            this.ok = ok;
            this.code = code;
            this.output = output;
        }
    }

    private Root() {
    }

    /** Null until the first master-namespace call decides which form works. */
    private static volatile Boolean mountMaster;

    /**
     * Runs {@code su -c command} and waits for it. The timeout covers the
     * permission prompt too: a refusal simply surfaces as a failed result.
     */
    public static Result exec(String command, int timeoutMs) {
        return run(command, timeoutMs, false);
    }

    /**
     * Same, but inside the global mount namespace ({@code su -mm}). Needed
     * whenever the script mounts something that another process (init) must
     * see; Magisk otherwise gives the app a private namespace.
     */
    public static Result execMaster(String command, int timeoutMs) {
        if (mountMaster == null) {
            Result probe = run("id -u", 15_000, true);
            mountMaster = probe.ok && "0".equals(probe.output.trim());
        }
        return run(command, timeoutMs, Boolean.TRUE.equals(mountMaster));
    }

    /**
     * Some ROMs expose a {@code su} in PATH that cannot be executed from an
     * app, or Magisk's binary lives in a folder missing from PATH. Try the
     * usual locations, but only fall through while the binary itself fails to
     * start, so a Magisk permission prompt is never requested twice.
     */
    private static final String[] SU_BINARIES = {
            "su", "/system/bin/su", "/system/xbin/su", "/sbin/su",
            "/su/bin/su", "/debug_ramdisk/su"
    };

    private static Result run(String command, int timeoutMs, boolean master) {
        Process process = null;
        StringBuilder startErrors = new StringBuilder();
        for (String su : SU_BINARIES) {
            try {
                ProcessBuilder builder = master
                        ? new ProcessBuilder(su, "-mm", "-c", command)
                        : new ProcessBuilder(su, "-c", command);
                process = builder.redirectErrorStream(true).start();
                break;
            } catch (Throwable t) {
                if (startErrors.length() > 0) {
                    startErrors.append("; ");
                }
                startErrors.append(su).append(": ")
                        .append(t.getMessage() == null
                                ? t.getClass().getSimpleName() : t.getMessage());
            }
        }
        if (process == null) {
            return new Result(false, -1, "cannot run su (" + startErrors + ")");
        }
        try {
            process.getOutputStream().close();

            final Process running = process;
            final ByteArrayOutputStream buffer = new ByteArrayOutputStream();
            Thread reader = new Thread(() -> {
                try (InputStream in = running.getInputStream()) {
                    byte[] chunk = new byte[4096];
                    int read;
                    while ((read = in.read(chunk)) > 0) {
                        synchronized (buffer) {
                            if (buffer.size() < 128 * 1024) {
                                buffer.write(chunk, 0, read);
                            }
                        }
                    }
                } catch (Throwable ignored) {
                    // The process was destroyed on timeout.
                }
            }, "pixie-su");
            reader.setDaemon(true);
            reader.start();

            long deadline = System.currentTimeMillis() + Math.max(1000, timeoutMs);
            boolean finished = false;
            while (System.currentTimeMillis() < deadline) {
                try {
                    process.exitValue();
                    finished = true;
                    break;
                } catch (IllegalThreadStateException alive) {
                    try {
                        Thread.sleep(50L);
                    } catch (InterruptedException interrupted) {
                        Thread.currentThread().interrupt();
                        break;
                    }
                }
            }

            int code = -1;
            if (finished) {
                try {
                    code = process.exitValue();
                } catch (Throwable ignored) {
                    // Keep -1.
                }
            }
            try {
                reader.join(800L);
            } catch (InterruptedException interrupted) {
                Thread.currentThread().interrupt();
            }
            String output;
            synchronized (buffer) {
                output = new String(buffer.toByteArray(), StandardCharsets.UTF_8).trim();
            }
            return new Result(finished && code == 0, code, output);
        } catch (Throwable t) {
            // The process may have started and then failed to read; report it
            // instead of retrying another binary and risking a second prompt.
            String message = t.getMessage() == null ? t.getClass().getSimpleName() : t.getMessage();
            return new Result(false, -1, message);
        } finally {
            if (process != null) {
                process.destroy();
            }
        }
    }
}
