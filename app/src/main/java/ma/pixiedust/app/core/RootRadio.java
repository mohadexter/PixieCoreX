package ma.pixiedust.app.core;

import android.text.TextUtils;

import java.util.ArrayList;
import java.util.List;

/**
 * Root-only capability check for the phone's own Wi-Fi chip.
 *
 * <p>Root does not create monitor mode by itself: the chip driver must list
 * {@code monitor} among its supported interface modes, and adding a monitor
 * virtual interface must succeed. Even when it does not, Android's
 * {@code wpa_supplicant} can still be driven through {@code wpa_cli} for a
 * managed scan and for WPS, without any OTG adapter. This probe reports all of
 * it so the UI can tell the truth about what the internal radio can do.</p>
 */
public final class RootRadio {

    /** One snapshot of what root can do on this device. */
    public static final class Status {
        public boolean root;
        public String iw = "";
        public String wpaCli = "";
        public String iface = "";
        /** Control-socket folder the running supplicant uses. */
        public String sock = "";
        /** Resolved wpa_supplicant binary, when one could be found. */
        public String supplicant = "";
        public boolean monitorSupported;
        /** The trial monitor interface was created, brought up and removed again. */
        public boolean monitorWorks;
        public final List<String> tools = new ArrayList<>();
        public String detail = "";
        /** The bundled wpa_cli/tcpdump helpers are packaged with the app. */
        public boolean bundledTools;

        /** Monitor-mode capture can run (handshake, PMKID, deauth, PixieDust). */
        public boolean ready() {
            return root && monitorWorks;
        }

        /** WPS through the phone's supplicant can run (managed scan + PBC/PIN). */
        public boolean wpsReady() {
            return root && (!wpaCli.isEmpty() || bundledTools)
                    && !iface.isEmpty() && !sock.isEmpty();
        }
    }

    private static final long CACHE_MS = 120_000L;

    private static volatile String libDir = "";

    /** The APK's native library folder, where the bundled helpers live. */
    public static void setLibraryDir(String dir) {
        libDir = dir == null ? "" : dir;
    }

    public static String libDir() {
        return libDir;
    }

    private static volatile Status cached;
    private static volatile long cachedAt;

    private RootRadio() {
    }

    public static Status cached() {
        return cached;
    }

    public static boolean stale() {
        Status status = cached;
        return status == null || System.currentTimeMillis() - cachedAt > CACHE_MS;
    }

    /** Force the next {@link #stale()} check to probe again. */
    public static void forget() {
        cached = null;
    }

    /** Blocking: call from a worker thread, never from the UI thread. */
    public static synchronized Status probe() {
        Status status = new Status();

        // Long timeout: the first call can open Magisk's permission prompt and
        // wait for the user's answer before the question dialog is shown.
        Root.Result id = Root.exec("id", 60_000);
        status.root = id.ok && id.output.contains("uid=0");
        status.detail = "su id: " + id.code + (id.output.isEmpty() ? "" : " " + id.output);
        if (!status.root) {
            status.detail += "\nNo root shell (su refused or missing).";
            return remember(status);
        }

        Root.Result wpaCli = Root.exec(
                "command -v wpa_cli 2>/dev/null || which wpa_cli 2>/dev/null", 5000);
        status.wpaCli = firstLine(wpaCli.output);
        // A missing `which` prints "which: not found" into the merged output;
        // only an absolute path is a usable binary.
        if (!status.wpaCli.startsWith("/")) {
            status.wpaCli = "";
        }
        String dir = libDir;
        status.bundledTools = !dir.isEmpty()
                && new java.io.File(dir, "libpixie_wpa.so").isFile()
                && new java.io.File(dir, "libpixie_cap.so").isFile();
        status.detail += "\nwpa_cli: "
                + (!status.wpaCli.isEmpty() ? status.wpaCli
                : status.bundledTools ? "bundled helper" : "not installed");

        Root.Result which = Root.exec(
                "command -v iw 2>/dev/null || which iw 2>/dev/null", 5000);
        status.iw = firstLine(which.output);
        if (!status.iw.startsWith("/")) {
            status.iw = "";
        }
        status.detail += "\niw: " + (status.iw.isEmpty() ? "not installed" : status.iw);

        status.iface = stationInterface(status.iw);
        status.detail += "\ninterface: " + (status.iface.isEmpty() ? "not found" : status.iface);

        // Android 10+ keeps the control sockets under /data/vendor, so probe
        // for the live folder instead of assuming the Android 5-9 one.
        String iface = status.iface.matches("[A-Za-z0-9_.-]+") ? status.iface : "wlan0";
        Root.Result socket = Root.exec("for d in " + OneShot.SOCKET_DIRS + "; do"
                + " [ -S \"$d/" + iface + "\" ] && { echo \"$d\"; break; }; done", 6000);
        status.sock = firstLine(socket.output);
        if (status.sock.isEmpty()) {
            Root.Result fallback = Root.exec("for d in " + OneShot.SOCKET_DIRS + "; do"
                    + " [ -d \"$d\" ] && { echo \"$d\"; break; }; done", 6000);
            status.sock = firstLine(fallback.output);
        }
        if (status.sock.isEmpty()) {
            status.sock = "/data/misc/wifi/sockets";
        }
        status.detail += "\nsocket: " + status.sock;
        Root.Result bin = Root.exec("p=$(pidof wpa_supplicant 2>/dev/null);"
                + " if [ -z \"$p\" ]; then for d in /proc/[0-9]*; do"
                + " [ \"$(cat \"$d/comm\" 2>/dev/null)\" = \"wpa_supplicant\" ]"
                + " && { p=${d##*/}; break; }; done; fi;"
                + " [ -n \"$p\" ] && readlink /proc/$p/exe 2>/dev/null;"
                + " command -v wpa_supplicant 2>/dev/null;"
                + " for b in /system/bin/wpa_supplicant /vendor/bin/wpa_supplicant"
                + " /vendor/bin/hw/wpa_supplicant /system/xbin/wpa_supplicant"
                + " /apex/com.android.wifi/bin/wpa_supplicant; do"
                + " [ -x \"$b\" ] && echo \"$b\"; done", 8000);
        status.supplicant = firstLine(bin.output);
        if (!status.supplicant.isEmpty()) {
            status.detail += "\nsupplicant: " + status.supplicant;
        }

        // External tools some rooted ROMs already ship: useful for the details
        // line, and later for a capture backend when the chip allows it.
        Root.Result tools = Root.exec(
                "for t in tcpdump aireplay-ng hcxdumptool reaver wash; do"
                        + " command -v $t 2>/dev/null; done", 8000);
        for (String line : tools.output.split("\n")) {
            String tool = line.trim();
            if (!tool.isEmpty()) {
                status.tools.add(tool);
            }
        }
        if (!status.tools.isEmpty()) {
            status.detail += "\ntools: " + TextUtils.join(", ", status.tools);
        }

        if (status.iw.isEmpty() || status.iface.isEmpty()) {
            return remember(status);
        }

        Root.Result list = Root.exec(status.iw + " list", 15_000);
        status.monitorSupported = monitorListed(list.output);
        status.detail += "\nmonitor listed by driver: " + status.monitorSupported;
        if (!status.monitorSupported) {
            status.detail += "\n" + monitorBlock(list.output);
            return remember(status);
        }

        // Try a real monitor vif: some drivers list monitor but refuse to create
        // it while the station interface is connected.
        Root.exec(status.iw + " dev pixie_mon del", 5000);
        Root.Result add = Root.exec(status.iw + " dev " + status.iface
                + " interface add pixie_mon type monitor", 10_000);
        String tail = "add monitor: " + add.code
                + (add.output.isEmpty() ? "" : " " + add.output);
        if (add.ok) {
            Root.Result up = Root.exec("ip link set pixie_mon up", 5000);
            if (!up.ok) {
                up = Root.exec("ifconfig pixie_mon up", 5000);
            }
            Root.Result after = Root.exec(status.iw + " dev", 6000);
            status.monitorWorks = after.output.contains("Interface pixie_mon");
            tail += "\nup: " + up.code + "\nvif visible: " + status.monitorWorks;
            Root.exec(status.iw + " dev pixie_mon del", 5000);
        }
        status.detail += "\n" + tail;
        return remember(status);
    }

    private static Status remember(Status status) {
        cached = status;
        cachedAt = System.currentTimeMillis();
        return status;
    }

    private static String stationInterface(String iw) {
        if (!iw.isEmpty()) {
            Root.Result dev = Root.exec(iw + " dev", 8000);
            String found = firstStationInterface(dev.output);
            if (!found.isEmpty()) {
                return found;
            }
        }
        // Fallback: the framework property, then any wlan* device the kernel
        // exposes (some vendor builds leave the property empty).
        Root.Result prop = Root.exec("getprop wifi.interface", 5000);
        String name = firstLine(prop.output);
        if (!name.isEmpty()) {
            return name;
        }
        Root.Result net = Root.exec("for d in /sys/class/net/*; do"
                + " b=${d##*/}; case \"$b\" in wlan*|wifi*) echo \"$b\"; break;; esac; done", 6000);
        return firstLine(net.output);
    }

    private static String firstLine(String text) {
        for (String line : text.split("\n")) {
            String trimmed = line.trim();
            if (!trimmed.isEmpty()) {
                return trimmed;
            }
        }
        return "";
    }

    /** The managed station interface from {@code iw dev}, never a p2p device. */
    private static String firstStationInterface(String devOutput) {
        String fallback = "";
        String[] lines = devOutput.split("\n");
        for (int i = 0; i < lines.length; i++) {
            String line = lines[i].trim();
            if (!line.startsWith("Interface ")) {
                continue;
            }
            String name = line.substring("Interface ".length()).trim();
            if (name.startsWith("p2p")) {
                continue;
            }
            boolean managed = false;
            for (int j = i + 1; j < Math.min(lines.length, i + 8); j++) {
                String next = lines[j].trim();
                if (next.startsWith("Interface ")) {
                    break;
                }
                if ("type managed".equals(next)) {
                    managed = true;
                    break;
                }
            }
            if (managed) {
                return name;
            }
            if (fallback.isEmpty() && name.startsWith("wlan")) {
                fallback = name;
            }
        }
        return fallback;
    }

    private static boolean monitorListed(String listOutput) {
        for (String line : listOutput.split("\n")) {
            String trimmed = line.trim();
            if (trimmed.startsWith("* monitor") || trimmed.equals("monitor")) {
                return true;
            }
        }
        return false;
    }

    /** The supported-interface-modes block, trimmed, for the details dialog. */
    private static String monitorBlock(String listOutput) {
        StringBuilder block = new StringBuilder();
        boolean inside = false;
        for (String line : listOutput.split("\n")) {
            String trimmed = line.trim();
            if (trimmed.startsWith("Supported interface modes")) {
                inside = true;
            }
            if (inside) {
                block.append(trimmed).append('\n');
                if (block.length() > 400) {
                    break;
                }
            }
        }
        return block.toString().trim();
    }
}
