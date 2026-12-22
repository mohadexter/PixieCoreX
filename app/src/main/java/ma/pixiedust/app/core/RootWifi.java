package ma.pixiedust.app.core;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import ma.pixiedust.app.core.Data.AccessPoint;
import ma.pixiedust.app.core.Data.Pbc;
import ma.pixiedust.app.core.Data.ScanOutcome;

/**
 * The phone's own Wi-Fi, driven through Android's {@code wpa_supplicant} with
 * root. No OTG adapter and no monitor mode: the supplicant performs a normal
 * managed scan (its results even carry the WPS flag), and it can run one WPS
 * Push-Button exchange. Traffic capture, injection and PMKID still need a
 * monitor-mode adapter.
 */
public final class RootWifi {

    public interface Log {
        void line(String text);
    }

    private RootWifi() {
    }

    private static volatile String liveSock;
    private static volatile String liveIface;

    /**
     * The control-socket folder the running supplicant actually uses. Android
     * 10 moved it from {@code /data/misc/wifi/sockets} to
     * {@code /data/vendor/wifi}, so probe instead of assuming; the probe is
     * repeated until it finds a real socket, because Wi-Fi may be on later.
     *
     * <p>Some ROMs name the station interface differently from the framework
     * property (or expose p2p first), so a real {@code wlan*}/{@code wifi*}
     * socket also fixes the interface name.</p>
     */
    private static synchronized void discover() {
        if (liveSock != null) {
            return;
        }
        String wanted = iface();
        Root.Result probe = Root.exec(
                "for d in " + OneShot.SOCKET_DIRS + "; do"
                        + " [ -S \"$d/" + wanted + "\" ] && { echo \"$d|" + wanted + "\"; exit 0; }; done;"
                        + " for d in " + OneShot.SOCKET_DIRS + "; do"
                        + " for s in \"$d\"/wlan* \"$d\"/wifi*; do"
                        + " [ -S \"$s\" ] || continue;"
                        + " echo \"$d|${s##*/}\"; exit 0; done; done", 9000);
        String found = firstLine(probe.output);
        int bar = found.indexOf('|');
        if (bar > 0) {
            liveSock = found.substring(0, bar);
            liveIface = found.substring(bar + 1);
            return;
        }
        RootRadio.Status status = RootRadio.cached();
        liveSock = status != null && status.sock != null && !status.sock.isEmpty()
                ? status.sock : "/data/misc/wifi/sockets";
        liveIface = wanted;
    }

    private static String sock() {
        discover();
        return liveSock;
    }

    /** Drops the resolved socket and staged helper so the next call re-probes. */
    static synchronized void forget() {
        liveSock = null;
        liveIface = null;
        stagedCli = null;
    }

    private static String iface() {
        String live = liveIface;
        if (live != null && !live.isEmpty()) {
            return live;
        }
        RootRadio.Status status = RootRadio.cached();
        String iface = status == null ? "" : status.iface;
        if (iface.isEmpty()) {
            // The cached probe may not have run yet; ask the property and the
            // kernel directly instead of falling back to a name that may not
            // exist on this vendor ROM.
            Root.Result probe = Root.exec("IF=$(getprop wifi.interface 2>/dev/null);"
                    + " if [ -z \"$IF\" ] || [ ! -d \"/sys/class/net/$IF\" ]; then"
                    + " IF=; for d in /sys/class/net/*; do b=${d##*/};"
                    + " case \"$b\" in wlan*|wifi*) IF=$b; break;; esac; done; fi;"
                    + " [ -n \"$IF\" ] && echo \"$IF\"", 6000);
            iface = firstLine(probe.output);
        }
        return iface.matches("[A-Za-z0-9_.-]+") && !iface.isEmpty() ? iface : "wlan0";
    }

    private static volatile String stagedCli;

    /**
     * A {@code wpa_cli} this phone can actually run. The bundled helper is
     * preferred because most rooted ROMs ship none and some vendor binaries are
     * broken; a working system {@code wpa_cli} is the fallback (for ABIs the
     * APK does not carry).
     */
    private static String wpaCli() {
        if (stagedCli == null) {
            stagedCli = stageBundled();
        }
        if (!stagedCli.isEmpty()) {
            return stagedCli;
        }
        RootRadio.Status status = RootRadio.cached();
        if (status != null && status.wpaCli != null && !status.wpaCli.isEmpty()) {
            return status.wpaCli;
        }
        return "";
    }

    /** True once the bundled helper proved it cannot be executed on this ROM. */
    private static volatile boolean bundledBroken;

    /** Copies the bundled helper into the root work folder. */
    private static String stageBundled() {
        if (bundledBroken) {
            return "";
        }
        String dir = RootRadio.libDir();
        if (dir.isEmpty()) {
            return "";
        }
        String safe = dir.replace("\r", "").replace("\n", "").replace("'", "'\\''");
        Root.Result staged = Root.exec("mkdir -p /data/local/tmp/pixiedust;"
                // Overwrite every time: after an app update the old copy is stale.
                + " cp -f '" + safe + "/libpixie_wpa.so'"
                + " /data/local/tmp/pixiedust/wpa_cli 2>/dev/null;"
                + " chmod 755 /data/local/tmp/pixiedust/wpa_cli 2>/dev/null;"
                + " [ -x /data/local/tmp/pixiedust/wpa_cli ] && echo ok", 25_000);
        return firstLine(staged.output).equals("ok")
                ? "/data/local/tmp/pixiedust/wpa_cli" : "";
    }

    private static String cli() {
        String bin = wpaCli();
        if (bin.isEmpty()) {
            return "";
        }
        return bin + " -p " + sock() + " -i " + iface();
    }

    /** Runs one ctrl command through the helper with a short connect timeout. */
    private static String command(String args, int timeoutMs) {
        String bin = cli();
        if (bin.isEmpty()) {
            return "";
        }
        Root.Result result = Root.exec(
                "PIXIE_WPA_TIMEOUT_MS=4000 " + bin + " " + args, timeoutMs);
        String output = result.output;
        if (bin.startsWith("/data/local/tmp/") && cannotExecute(output)) {
            // noexec or an SELinux denial: the copy can never work, so stop
            // retrying it and let wpaCli() fall back to a system binary.
            bundledBroken = true;
            stagedCli = null;
        }
        return output;
    }

    /** Shell/linker messages that mean the staged helper itself did not start. */
    private static boolean cannotExecute(String output) {
        String text = output == null ? "" : output;
        return text.contains("CANNOT LINK")
                || text.contains("Exec format error")
                || text.contains("not executable")
                || text.contains("wpa_cli: not found")
                || text.contains("wpa_cli: Permission denied");
    }

    /** True once a PING proved the supplicant can answer this root process. */
    private static volatile boolean ctrlOpen;
    /** When a policy attempt last failed; retry after a short cooldown. */
    private static volatile long ctrlFailedAt;

    /**
     * Android 10+ runs {@code wpa_supplicant} in its own SELinux domain. A root
     * shell lives in {@code magisk}/{@code su}, and the supplicant is not
     * allowed to send a reply to a socket owned by that domain: the socket
     * opens, but every command times out. Add the one missing rule with the
     * root manager's live policy tool, then prove it with PING. This is a
     * narrow reply-direction rule for the control socket, not a permissive
     * policy.
     */
    private static synchronized boolean ensureCtrlAccess(Log log) {
        if (ctrlOpen) {
            return true;
        }
        if (System.currentTimeMillis() - ctrlFailedAt < 120_000L) {
            return false;
        }
        String bin = cli();
        if (bin.isEmpty()) {
            return false;
        }
        Root.Result ping = Root.exec("PIXIE_WPA_TIMEOUT_MS=3000 " + bin + " ping", 9000);
        if (ping.output.toUpperCase(Locale.US).contains("PONG")) {
            ctrlOpen = true;
            return true;
        }
        if (!looksLikeCtrlBlock(ping.output)) {
            // Wi-Fi is off, the socket is gone, or the helper failed to start:
            // a policy rule cannot fix any of those, and the caller will
            // report the real error. Do not cache this as a policy failure.
            return false;
        }
        // A socket that does not exist yet (Wi-Fi still starting) cannot be a
        // policy problem either; let the next scan try again.
        Root.Result exists = Root.exec(
                "[ -S '" + sock() + "/" + iface() + "' ] && echo ok", 5000);
        if (!"ok".equals(firstLine(exists.output))) {
            return false;
        }
        String domains = rootAndSupplicantDomains();
        if (domains.isEmpty()) {
            ctrlFailedAt = System.currentTimeMillis();
            return false;
        }
        int bar = domains.indexOf('|');
        String rootType = domains.substring(0, bar);
        String suppType = domains.substring(bar + 1);
        String tool = policyTool();
        if (tool.isEmpty()) {
            log.line("supplicant: SELinux blocks the control socket"
                    + " and the root manager has no live-policy tool");
            ctrlFailedAt = System.currentTimeMillis();
            return false;
        }
        String rule = "allow " + suppType + " " + rootType
                + " unix_dgram_socket sendto";
        Root.Result patch = Root.exec(tool + " --live '" + rule + "'", 20_000);
        String patchText = firstLine(patch.output);
        if (!patchText.isEmpty()) {
            // magiskpolicy is silent on success; surface a syntax error.
            log.line("supplicant: " + patchText);
        }
        ping = Root.exec("PIXIE_WPA_TIMEOUT_MS=3000 " + bin + " ping", 9000);
        ctrlOpen = ping.output.toUpperCase(Locale.US).contains("PONG");
        if (ctrlOpen) {
            log.line("supplicant: control socket opened");
        } else {
            ctrlFailedAt = System.currentTimeMillis();
            log.line("supplicant: control socket still blocked"
                    + (firstLine(ping.output).isEmpty()
                    ? "" : " (" + firstLine(ping.output) + ")"));
        }
        return ctrlOpen;
    }

    /** A timeout/denial that the supplicant policy rule can explain. */
    private static boolean looksLikeCtrlBlock(String output) {
        String text = output == null ? "" : output.toLowerCase(Locale.US);
        return text.contains("timeout waiting for")
                || text.contains("command timed out")
                || text.contains("permission denied")
                || text.contains("connect /")
                || text.contains("bind /");
    }

    /**
     * Returns {@code rootType|supplicantType}, for example
     * {@code magisk|hal_wifi_supplicant_default}. Both are read from
     * {@code /proc/.../attr/current}; no assumption about the root manager.
     */
    private static String rootAndSupplicantDomains() {
        Root.Result probe = Root.exec(
                "C=$(cat /proc/self/attr/current 2>/dev/null);"
                        + " R=${C#*:r:}; R=${R%%:*};"
                        + " P=;"
                        + " for d in /proc/[0-9]*; do"
                        + " [ \"$(cat \"$d/comm\" 2>/dev/null)\" = wpa_supplicant ]"
                        + " && { P=${d##*/}; break; };"
                        + " done;"
                        + " S=;"
                        + " [ -n \"$P\" ] && { C2=$(cat /proc/$P/attr/current 2>/dev/null);"
                        + " S=${C2#*:r:}; S=${S%%:*}; };"
                        + " [ -n \"$R\" ] && [ -n \"$S\" ] && echo \"$R|$S\"", 15_000);
        String line = firstLine(probe.output);
        int bar = line.indexOf('|');
        if (bar <= 0) {
            return "";
        }
        String rootType = line.substring(0, bar);
        String suppType = line.substring(bar + 1);
        if (!rootType.matches("[A-Za-z0-9_]+")
                || !suppType.matches("[A-Za-z0-9_]+")) {
            return "";
        }
        return rootType + "|" + suppType;
    }

    /** A live SELinux policy tool shipped by the root manager, if any. */
    private static String policyTool() {
        Root.Result which = Root.exec(
                "command -v magiskpolicy 2>/dev/null"
                        + " || command -v supolicy 2>/dev/null", 8000);
        String tool = firstLine(which.output);
        if (tool.startsWith("/") && !tool.contains(" ")) {
            return tool;
        }
        for (String candidate : new String[]{
                "/data/adb/magisk/magiskpolicy",
                "/sbin/magiskpolicy",
                "/system/xbin/magiskpolicy",
                "/system/bin/magiskpolicy",
                "/su/bin/supolicy"}) {
            Root.Result exists = Root.exec(
                    "[ -x '" + candidate + "' ] && echo ok", 5000);
            if ("ok".equals(firstLine(exists.output))) {
                return candidate;
            }
        }
        return "";
    }

    /**
     * Turns Wi-Fi on through root when it is off, so the phone's own radio can
     * scan. Returns true only when it actually switched Wi-Fi on.
     */
    public static boolean ensureWifiOn(android.content.Context context, Log log) {
        android.net.wifi.WifiManager wifi = (android.net.wifi.WifiManager)
                context.getApplicationContext().getSystemService(
                        android.content.Context.WIFI_SERVICE);
        if (wifi != null && wifi.isWifiEnabled()) {
            return false;
        }
        Root.Result state = Root.exec("settings get global wifi_on 2>/dev/null", 4000);
        if ("1".equals(firstLine(state.output))) {
            return false;
        }
        log.line("Wi-Fi is off; turning it on with root.");
        Root.exec("svc wifi enable 2>/dev/null", 8000);
        if (waitWifiOn(wifi, 9000L)) {
            log.line("Wi-Fi turned on.");
            return true;
        }
        // Android 10+ also accepts the framework shell command; some vendor
        // builds ignore svc wifi while this one works.
        Root.exec("cmd wifi set-wifi-enabled enabled 2>/dev/null", 8000);
        if (waitWifiOn(wifi, 9000L)) {
            log.line("Wi-Fi turned on.");
            return true;
        }
        log.line("Wi-Fi did not turn on.");
        return false;
    }

    private static boolean waitWifiOn(android.net.wifi.WifiManager wifi, long timeoutMs) {
        long deadline = System.currentTimeMillis() + timeoutMs;
        while (System.currentTimeMillis() < deadline) {
            if (wifi != null && wifi.isWifiEnabled()) {
                return true;
            }
            Root.Result state = Root.exec("settings get global wifi_on 2>/dev/null", 4000);
            if ("1".equals(firstLine(state.output))) {
                return true;
            }
            sleep(700L);
        }
        return false;
    }

    /**
     * A managed scan through Android's Wi-Fi service. Android 5.x has no
     * {@code wpa_cli}, and SELinux stops the stock supplicant from answering a
     * root-created control socket, so the framework is the only clean source of
     * the network list on those ROMs. It needs no root and no location
     * permission before Android 6.
     */
    // Only reachable on SDK <= 22, where the permission model is install-time
    // and no location permission is needed; newer builds scan the supplicant.
    @android.annotation.SuppressLint("MissingPermission")
    public static ScanOutcome scanFramework(android.content.Context context,
                                            int timeoutSeconds, Log log) {
        ScanOutcome out = new ScanOutcome();
        out.rootRadio = true;
        android.net.wifi.WifiManager wifi = (android.net.wifi.WifiManager)
                context.getApplicationContext().getSystemService(
                        android.content.Context.WIFI_SERVICE);
        if (wifi == null) {
            out.diagnostic = "root_empty";
            out.detail = "the Wi-Fi service is not available";
            return out;
        }
        if (!wifi.isWifiEnabled()) {
            out.diagnostic = "root_empty";
            out.detail = "Wi-Fi is off";
            return out;
        }
        boolean started;
        try {
            started = wifi.startScan();
        } catch (SecurityException denied) {
            out.diagnostic = "root_empty";
            out.detail = "the system denied the Wi-Fi scan";
            return out;
        }
        log.line("framework scan: " + (started ? "started" : "busy"));

        int waitSeconds = Math.max(4, Math.min(12, timeoutSeconds));
        long deadline = System.currentTimeMillis() + waitSeconds * 1000L;
        List<android.net.wifi.ScanResult> results = null;
        int polls = 0;
        while (System.currentTimeMillis() < deadline) {
            sleep(1_200L);
            List<android.net.wifi.ScanResult> now;
            try {
                now = wifi.getScanResults();
            } catch (SecurityException denied) {
                break;
            }
            if (now != null && !now.isEmpty()) {
                results = now;
                break;
            }
            // Some builds throttle startScan(); re-ask every few seconds so the
            // list does not stay empty when the first request was dropped.
            if (++polls % 3 == 0) {
                try {
                    wifi.startScan();
                } catch (SecurityException denied) {
                    break;
                }
            }
        }
        if (results == null || results.isEmpty()) {
            out.diagnostic = "root_empty";
            out.detail = "The framework returned no networks";
            return out;
        }

        Map<String, AccessPoint> byBssid = new LinkedHashMap<>();
        for (android.net.wifi.ScanResult result : results) {
            AccessPoint ap = fromScanResult(result);
            if (ap == null) {
                continue;
            }
            AccessPoint previous = byBssid.get(ap.bssid);
            if (previous == null || ap.rssi > previous.rssi) {
                byBssid.put(ap.bssid, ap);
            }
        }
        out.aps = new ArrayList<>(byBssid.values());
        out.rootRadio = true;
        out.diagnostic = out.aps.isEmpty() ? "root_empty" : "ok";
        out.detail = "framework managed scan";
        log.line("framework scan: " + out.aps.size() + " networks");
        return out;
    }

    private static AccessPoint fromScanResult(android.net.wifi.ScanResult result) {
        if (result == null || result.BSSID == null
                || !result.BSSID.matches("(?i)[0-9a-f]{2}(:[0-9a-f]{2}){5}")) {
            return null;
        }
        AccessPoint ap = new AccessPoint();
        ap.rootRadio = true;
        ap.bssid = result.BSSID.toUpperCase(Locale.US);
        ap.ssid = result.SSID == null ? "" : result.SSID;
        ap.rssi = result.level;
        String flags = result.capabilities == null ? "" : result.capabilities;
        ap.channel = channelOf(frequencyOf(result));
        ap.wps = flags.contains("[WPS]") || flags.contains("WPS");
        ap.wpsVersion = "";
        ap.pmfCapable = flags.contains("MFPC");
        ap.pmfRequired = flags.contains("MFPR");
        ap.locked = false;
        ap.clients = 0;
        ap.pbcActive = false;
        ap.vendor = "";
        ap.model = "";
        applySecurity(ap, flags);
        return ap;
    }

    /**
     * {@code ScanResult.frequency} only became public in API 23; the field is
     * still present on Android 5.x, so read it reflectively and fall back to
     * the object's text form.
     */
    private static int frequencyOf(android.net.wifi.ScanResult result) {
        try {
            return android.net.wifi.ScanResult.class.getField("frequency")
                    .getInt(result);
        } catch (Throwable ignored) {
            // Try the hidden field, then the textual form.
        }
        try {
            java.lang.reflect.Field field =
                    android.net.wifi.ScanResult.class.getDeclaredField("frequency");
            field.setAccessible(true);
            return field.getInt(result);
        } catch (Throwable ignored) {
            // Fall through to toString().
        }
        java.util.regex.Matcher matcher = java.util.regex.Pattern
                .compile("(?:frequency|freq)\\s*[:=]\\s*(\\d{4,5})")
                .matcher(result.toString());
        return matcher.find() ? parseInt(matcher.group(1), 0) : 0;
    }

    /** One managed scan through the supplicant, mapped to the app's model. */
    public static ScanOutcome scan(int timeoutSeconds, Log log) {
        ScanOutcome out = new ScanOutcome();
        out.rootRadio = true;

        if (cli().isEmpty()) {
            out.diagnostic = "root_empty";
            out.detail = "No runnable wpa_cli helper on this device";
            log.line("wpa_cli: no runnable helper");
            return out;
        }
        // Android 10+ may block the supplicant's reply until the root manager
        // adds one SELinux rule. Do it before the first command so the user
        // does not wait for a 14-second timeout.
        ensureCtrlAccess(log);

        int waitSeconds = Math.max(5, Math.min(12, timeoutSeconds));
        long deadline = System.currentTimeMillis() + waitSeconds * 1000L;
        String text = "";
        String triggerLine = "";

        // Two passes: the first uses the cached socket, the second re-discovers
        // it after Wi-Fi was toggled or the helper was restaged. A refused
        // trigger (FAIL-BUSY, or a framework scan already running) is not
        // fatal: the supplicant still returns the last completed scan.
        for (int pass = 0; pass < 2 && !hasBssLine(text); pass++) {
            if (pass > 0) {
                forget();
                // Wi-Fi may have moved the control socket; check the new path
                // before spending another timeout on it.
                ensureCtrlAccess(log);
            }
            triggerLine = firstLine(command("scan", 14_000));
            log.line("wpa_cli scan: " + (triggerLine.isEmpty() ? "no answer" : triggerLine));
            long passDeadline = System.currentTimeMillis()
                    + Math.max(1_500L, (deadline - System.currentTimeMillis()) / 2);
            while (System.currentTimeMillis() < passDeadline) {
                sleep(700L);
                text = command("scan_results", 14_000);
                if (hasBssLine(text)) {
                    break;
                }
            }
        }

        if (!hasBssLine(text)) {
            out.diagnostic = "root_empty";
            out.detail = "Wi-Fi is off or the supplicant returned no networks"
                    + (triggerLine.isEmpty() ? "" : " (" + triggerLine + ")");
            log.line("wpa_cli: no networks" + (triggerLine.isEmpty() ? "" : ", " + triggerLine));
            // Some rooted ROMs block the control socket for every helper and
            // provide no policy tool. Android 10+ still exposes a framework
            // scan to root through `cmd wifi`, so use it as the last source.
            if (android.os.Build.VERSION.SDK_INT >= 29) {
                ScanOutcome shell = scanShell(Math.min(8, waitSeconds), log);
                if (!shell.aps.isEmpty()) {
                    return shell;
                }
            }
            return out;
        }

        Map<String, AccessPoint> byBssid = new LinkedHashMap<>();
        for (String line : text.split("\n")) {
            AccessPoint ap = parseResult(line);
            if (ap == null) {
                continue;
            }
            AccessPoint previous = byBssid.get(ap.bssid);
            if (previous == null || ap.rssi > previous.rssi) {
                byBssid.put(ap.bssid, ap);
            }
        }
        out.aps = new ArrayList<>(byBssid.values());
        out.rootRadio = true;
        out.diagnostic = out.aps.isEmpty() ? "root_empty" : "ok";
        out.detail = "wpa_cli managed scan";
        log.line("wpa_cli: " + out.aps.size() + " networks");
        return out;
    }

    /**
     * Last-resort scan through the framework's shell command. Android 10+
     * exposes {@code cmd wifi start-scan} / {@code list-scan-results} to root,
     * and its output carries the same WPS flag. Used only when the supplicant
     * control socket cannot be used at all, for example when the root manager
     * has no live-policy tool.
     */
    public static ScanOutcome scanShell(int timeoutSeconds, Log log) {
        ScanOutcome out = new ScanOutcome();
        out.rootRadio = true;
        if (android.os.Build.VERSION.SDK_INT < 29) {
            out.diagnostic = "root_empty";
            out.detail = "cmd wifi is not available before Android 10";
            return out;
        }
        Root.Result start = Root.exec("cmd wifi start-scan 2>/dev/null", 12_000);
        String startText = start.output == null ? "" : start.output;
        if (startText.toLowerCase(Locale.US).contains("not found")) {
            out.diagnostic = "root_empty";
            out.detail = "cmd wifi is not available on this ROM";
            return out;
        }
        log.line("framework scan: "
                + (startText.isEmpty() ? "started" : firstLine(startText)));

        int waitSeconds = Math.max(4, Math.min(12, timeoutSeconds));
        long deadline = System.currentTimeMillis() + waitSeconds * 1000L;
        String text = "";
        int polls = 0;
        while (System.currentTimeMillis() < deadline) {
            sleep(1_200L);
            text = Root.exec("cmd wifi list-scan-results 2>/dev/null", 12_000).output;
            if (hasBssLine(text)) {
                break;
            }
            // start-scan is throttled on some builds; ask again periodically
            // so a dropped first request does not keep the list empty.
            if (++polls % 3 == 0) {
                Root.exec("cmd wifi start-scan 2>/dev/null", 12_000);
            }
        }
        if (!hasBssLine(text)) {
            out.diagnostic = "root_empty";
            out.detail = "the framework returned no networks";
            log.line("framework scan: no networks");
            return out;
        }

        Map<String, AccessPoint> byBssid = new LinkedHashMap<>();
        for (String line : text.split("\n")) {
            AccessPoint ap = parseShellResult(line);
            if (ap == null) {
                continue;
            }
            AccessPoint previous = byBssid.get(ap.bssid);
            if (previous == null || ap.rssi > previous.rssi) {
                byBssid.put(ap.bssid, ap);
            }
        }
        out.aps = new ArrayList<>(byBssid.values());
        out.diagnostic = out.aps.isEmpty() ? "root_empty" : "ok";
        out.detail = "framework Wi-Fi shell scan";
        log.line("framework scan: " + out.aps.size() + " networks");
        return out;
    }

    /** One line of {@code cmd wifi list-scan-results}. */
    private static AccessPoint parseShellResult(String line) {
        if (line == null) {
            return null;
        }
        String text = line.trim();
        java.util.regex.Matcher matcher = java.util.regex.Pattern.compile(
                "(?i)^([0-9a-f]{2}(?::[0-9a-f]{2}){5})"
                        + "\\s+(\\d+)\\s+(-?\\d+)\\s+([\\d,]+)\\s+(.*)$")
                .matcher(text);
        if (!matcher.matches()) {
            return null;
        }
        String rest = matcher.group(5);
        int bracket = rest.indexOf('[');
        String ssid = bracket >= 0 ? rest.substring(0, bracket).trim() : rest.trim();
        String flags = bracket >= 0 ? rest.substring(bracket).trim() : "";
        AccessPoint ap = new AccessPoint();
        ap.rootRadio = true;
        ap.bssid = matcher.group(1).toUpperCase(Locale.US);
        ap.ssid = ssid;
        ap.rssi = parseInt(matcher.group(3), -70);
        ap.channel = channelOf(parseInt(matcher.group(2), 0));
        ap.wps = flags.contains("[WPS]") || flags.contains("WPS");
        ap.wpsVersion = "";
        ap.pmfCapable = flags.contains("MFPC");
        ap.pmfRequired = flags.contains("MFPR");
        ap.locked = false;
        ap.clients = 0;
        ap.pbcActive = false;
        ap.vendor = "";
        ap.model = "";
        applySecurity(ap, flags);
        return ap;
    }

    /**
     * One WPS Push-Button exchange on the internal radio. A temporary network
     * profile is created for the target, selected, and removed again; the
     * previous connection is restored at the end. The PSK is read from the
     * supplicant only after a successful exchange.
     */
    public static Pbc pbc(String bssid, String ssid, float timeoutSeconds, Log log) {
        Pbc out = new Pbc();
        String cli = cli();
        if (cli.isEmpty()) {
            out.error = "No runnable wpa_cli helper on this device";
            return out;
        }
        if (!ensureCtrlAccess(log)) {
            out.error = "Cannot reach the wpa_supplicant control socket";
            out.detail = "Wi-Fi is off or SELinux blocks the reply from the supplicant.";
            return out;
        }
        int oldNetwork = currentNetwork(Root.exec(cli + " list_networks", 8000).output);
        log.line("Previous network id: " + (oldNetwork < 0 ? "none" : oldNetwork));

        int network = -1;
        try {
            Root.Result add = Root.exec(cli + " add_network", 8000);
            network = parseInt(firstLine(add.output), -1);
            if (network < 0) {
                out.error = "wpa_supplicant refused add_network";
                out.detail = add.output;
                return out;
            }
            log.line("Temporary network id: " + network);

            Root.exec(cli + " set_network " + network + " ssid '"
                    + quotedSsid(ssid) + "'", 8000);
            Root.exec(cli + " set_network " + network + " bssid " + bssid, 8000);
            Root.exec(cli + " set_network " + network + " key_mgmt WPA-PSK", 8000);
            Root.exec(cli + " set_network " + network + " psk '\\\"\\\"'", 8000);
            Root.exec(cli + " enable_network " + network, 8000);
            Root.exec(cli + " select_network " + network, 8000);

            Root.Result start = Root.exec(cli + " wps_pbc " + bssid, 12_000);
            String startText = start.output.trim();
            log.line("wps_pbc: " + (startText.isEmpty() ? "no response" : startText));
            if (!start.ok || !startText.toUpperCase(Locale.US).contains("OK")) {
                out.error = "WPS PBC could not be started";
                out.detail = startText;
                return out;
            }

            long deadline = System.currentTimeMillis()
                    + (long) (Math.max(10f, timeoutSeconds) * 1000L);
            String psk = "";
            while (System.currentTimeMillis() < deadline) {
                if (Thread.currentThread().isInterrupted()) {
                    out.error = "cancelled";
                    return out;
                }
                sleep(2_000L);
                String state = state(Root.exec(cli + " status", 8000).output);
                psk = storedPsk(Root.exec(cli + " get_network " + network + " psk", 8000).output);
                if (!psk.isEmpty()) {
                    out.ok = true;
                    out.psk = psk;
                    out.detail = "WPS PBC completed";
                    log.line("WPS completed; the password was read from the supplicant.");
                    return out;
                }
                if ("COMPLETED".equals(state) && !psk.isEmpty()) {
                    out.ok = true;
                    out.psk = psk;
                    out.detail = "WPS PBC completed";
                    return out;
                }
                if ("DISCONNECTED".equals(state) && System.currentTimeMillis()
                        > deadline - (long) (Math.max(10f, timeoutSeconds) * 500L)) {
                    break;
                }
            }
            out.detail = "no WPS PBC window answered within "
                    + Math.round(Math.max(10f, timeoutSeconds)) + " s";
            log.line("No PSK: " + out.detail);
            return out;
        } catch (Throwable t) {
            out.error = t.getMessage() == null ? t.getClass().getSimpleName() : t.getMessage();
            return out;
        } finally {
            Root.exec(cli + " wps_cancel", 6000);
            if (network >= 0) {
                Root.exec(cli + " remove_network " + network, 6000);
            }
            if (oldNetwork >= 0) {
                log.line("Restoring previous network id " + oldNetwork + ".");
                Root.exec(cli + " enable_network " + oldNetwork, 6000);
                Root.exec(cli + " select_network " + oldNetwork, 6000);
            }
        }
    }

    /** Escapes an SSID for the supplicant's quoted-string parser. */
    private static String quotedSsid(String ssid) {
        String value = ssid == null ? "" : ssid;
        value = value.replace("\\", "\\\\").replace("\"", "\\\"");
        return "\"" + value.replace("'", "'\\''") + "\"";
    }

    /** True once {@code scan_results} carries at least one BSSID line. */
    private static boolean hasBssLine(String text) {
        if (text == null) {
            return false;
        }
        for (String line : text.split("\n")) {
            // Match the leading BSSID whatever the column separator is; a
            // tab-only test misses vendor builds that pad with spaces.
            if (line.trim().matches("(?i)[0-9a-f]{2}(:[0-9a-f]{2}){5}(\\s.*)?")) {
                return true;
            }
        }
        return false;
    }

    private static AccessPoint parseResult(String line) {
        if (line == null || line.startsWith("bssid /")) {
            return null;
        }
        String[] parts = line.split("\t");
        if (parts.length < 4) {
            // Rare vendor builds pad with spaces; the first four columns never
            // contain one, so the remainder of the line is the SSID.
            parts = line.trim().split("\\s+", 5);
        }
        if (parts.length < 4) {
            return null;
        }
        String bssid = parts[0].trim();
        if (!bssid.matches("(?i)[0-9a-f]{2}(:[0-9a-f]{2}){5}")) {
            return null;
        }
        AccessPoint ap = new AccessPoint();
        ap.rootRadio = true;
        ap.bssid = bssid.toUpperCase(Locale.US);
        ap.rssi = parseInt(parts[2].trim(), -70);
        ap.channel = channelOf(parseInt(parts[1].trim(), 0));
        String flags = parts[3].trim();
        String ssid = parts.length > 4 ? parts[4] : "";
        ap.ssid = ssid == null ? "" : ssid;
        ap.clients = 0;
        ap.pbcActive = false;
        ap.locked = false;
        ap.vendor = "";
        ap.model = "";
        ap.wps = flags.contains("[WPS]");
        ap.wpsVersion = "";
        ap.pmfCapable = flags.contains("MFPC");
        ap.pmfRequired = flags.contains("MFPR");
        applySecurity(ap, flags);
        return ap;
    }

    private static void applySecurity(AccessPoint ap, String flags) {
        boolean enterprise = flags.contains("EAP") || flags.contains("IEEE8021X")
                || flags.contains("SUITE-B");
        if (flags.contains("OWE")) {
            ap.encryption = "OWE";
            ap.wpa3 = true;
            return;
        }
        if (flags.contains("SAE")) {
            ap.wpa3 = true;
            if (flags.contains("WPA2") || flags.contains("PSK")) {
                ap.encryption = enterprise ? "WPA3-EAP" : "WPA2/WPA3-PSK+SAE";
                ap.transition = !enterprise;
            } else {
                ap.encryption = enterprise ? "WPA3-EAP" : "WPA3-SAE";
            }
            return;
        }
        if (flags.contains("WPA2")) {
            ap.encryption = enterprise ? "WPA2-EAP" : "WPA2-PSK";
            return;
        }
        if (flags.contains("WPA")) {
            ap.encryption = enterprise ? "WPA-EAP" : "WPA-PSK";
            return;
        }
        if (flags.contains("WEP")) {
            ap.encryption = "WEP";
            return;
        }
        ap.encryption = "OPEN";
    }

    private static int channelOf(int frequency) {
        if (frequency >= 2412 && frequency <= 2484) {
            return (frequency - 2407) / 5;
        }
        if (frequency >= 5000 && frequency < 5925) {
            return (frequency - 5000) / 5;
        }
        if (frequency >= 5955 && frequency <= 7125) {
            return (frequency - 5950) / 5;
        }
        return 0;
    }

    private static int currentNetwork(String listOutput) {
        for (String line : listOutput.split("\n")) {
            if (line.contains("[CURRENT]")) {
                String[] parts = line.split("\t");
                return parseInt(parts[0].trim(), -1);
            }
        }
        return -1;
    }

    private static String state(String statusOutput) {
        for (String line : statusOutput.split("\n")) {
            String trimmed = line.trim();
            if (trimmed.startsWith("wpa_state=")) {
                return trimmed.substring("wpa_state=".length()).trim();
            }
        }
        return "";
    }

    private static String storedPsk(String getNetworkOutput) {
        for (String line : getNetworkOutput.split("\n")) {
            String trimmed = line.trim();
            if (trimmed.startsWith("psk=")) {
                String value = trimmed.substring("psk=".length()).trim();
                if (value.startsWith("\"") && value.endsWith("\"") && value.length() >= 2) {
                    value = value.substring(1, value.length() - 1);
                }
                return value;
            }
        }
        return "";
    }

    private static String firstLine(String text) {
        if (text == null) {
            return "";
        }
        for (String line : text.split("\n")) {
            String trimmed = line.trim();
            if (!trimmed.isEmpty()) {
                return trimmed;
            }
        }
        return "";
    }

    private static int parseInt(String value, int fallback) {
        try {
            return Integer.parseInt(value.trim());
        } catch (Throwable ignored) {
            return fallback;
        }
    }

    private static void sleep(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException interrupted) {
            Thread.currentThread().interrupt();
        }
    }
}
