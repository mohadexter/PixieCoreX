package ma.pixiedust.app.core;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;

import java.util.ArrayList;
import java.util.List;

/**
 * Plain-text diagnostic block the user can copy after a failure and paste in
 * the support chat. It carries only what is needed to reproduce the problem:
 * app/Android/device, the attached adapter, the stage, the target and the tail
 * of the engine log. PIN and PSK are already masked by {@link Repo#logs}.
 */
public final class ErrorReport {

    /** Enough context for a USB/driver failure without a giant clipboard entry. */
    private static final int MAX_LOG_LINES = 200;
    private static final int MAX_LOG_CHARS = 16_000;

    private ErrorReport() {
    }

    public static String build(Context context, Repo repo, String headline, String detail) {
        return build(context, repo, headline, detail, "");
    }

    public static String build(Context context, Repo repo, String headline, String detail,
                               String extra) {
        StringBuilder out = new StringBuilder(4096);
        out.append("=== PixieDust diagnostics ===\n");
        out.append("app: ").append(version(context)).append('\n');
        out.append("android: ").append(orDash(Build.VERSION.RELEASE))
                .append(" (SDK ").append(Build.VERSION.SDK_INT).append(")\n");
        out.append("device: ").append(orDash(Build.MANUFACTURER)).append(' ')
                .append(orDash(Build.MODEL));
        if (Build.SUPPORTED_ABIS.length > 0) {
            out.append(" · ").append(Build.SUPPORTED_ABIS[0]);
        }
        out.append('\n');

        if (repo != null) {
            Data.UsbAdapter adapter = repo.currentAdapter();
            out.append("adapter: ");
            if (adapter == null) {
                out.append("none attached");
            } else {
                String name = adapter.productName == null || adapter.productName.trim().isEmpty()
                        ? adapter.chipset : adapter.productName;
                out.append(orDash(name))
                        .append(" · ").append(adapter.vidPid())
                        .append(" · ").append(orDash(adapter.chipset))
                        .append(" · ").append(orDash(adapter.driverModule))
                        .append(adapter.supported ? " · supported" : " · unknown")
                        .append(adapter.hasPermission ? " · permission ok" : " · no permission");
            }
            out.append('\n');
            out.append("stage: ").append(repo.stage == null ? "-" : repo.stage.name()).append('\n');

            Data.AccessPoint target = repo.target;
            if (target != null && target.bssid != null && !target.bssid.trim().isEmpty()) {
                out.append("target: ").append(orDash(target.ssid))
                        .append(" (").append(target.bssid).append(')');
                if (target.channel > 0) {
                    out.append(" ch ").append(target.channel);
                }
                out.append('\n');
            }
            if (!repo.adapterDescription.isEmpty()) {
                out.append("session: ").append(repo.adapterDescription).append('\n');
            }
        }

        appendSection(out, "error", headline);
        appendSection(out, "detail", detail);
        appendSection(out, "extra", extra);

        out.append("--- log ---\n");
        List<String> tail = repo == null ? new ArrayList<>() : tail(repo.logs);
        if (tail.isEmpty()) {
            out.append("(empty)\n");
        } else {
            for (String line : tail) {
                out.append(line == null ? "" : line).append('\n');
            }
        }
        out.append("=== end ===");
        return out.toString();
    }

    private static void appendSection(StringBuilder out, String name, String value) {
        if (value == null || value.trim().isEmpty()) {
            return;
        }
        out.append("--- ").append(name).append(" ---\n").append(value.trim()).append('\n');
    }

    /** Last lines that fit both limits, oldest first, so the order stays readable. */
    private static List<String> tail(List<String> logs) {
        List<String> lines = new ArrayList<>();
        if (logs == null) {
            return lines;
        }
        int start = Math.max(0, logs.size() - MAX_LOG_LINES);
        int chars = 0;
        for (int i = logs.size() - 1; i >= start; i--) {
            String line = logs.get(i);
            int length = line == null ? 0 : line.length() + 1;
            if (chars + length > MAX_LOG_CHARS) {
                break;
            }
            chars += length;
            lines.add(0, line == null ? "" : line);
        }
        return lines;
    }

    private static String version(Context context) {
        try {
            PackageInfo info = context.getPackageManager()
                    .getPackageInfo(context.getPackageName(), 0);
            String name = info.versionName == null ? "?" : info.versionName;
            return name + " (" + info.versionCode + ")";
        } catch (Exception ignored) {
            return "?";
        }
    }

    private static String orDash(String value) {
        return value == null || value.trim().isEmpty() ? "-" : value.trim();
    }
}
