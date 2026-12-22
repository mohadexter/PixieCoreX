package ma.pixiedust.app.core;

import android.util.Log;
import android.util.Patterns;

import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

/**
 * Client for the keyless public WPA endpoint of OnlineHashCrack.
 *
 * <p>The endpoint takes a multipart upload with one existing account email and
 * one capture file (.cap/.pcap/.pcapng, up to 100 MB). No API key is involved:
 * the user only types the address of their free OHC account, and OHC extracts
 * the PMKID/EAPOL material server-side. Results land in that account's
 * dashboard and the notification email goes to the same address, so the app
 * never holds a shared secret.
 */
public final class OhcClient {

    /** Public WPA upload; documented without authentication. */
    public static final String ENDPOINT = "https://api.onlinehashcrack.com";
    /** Login / sign-up for the free account whose address is used above. */
    public static final String SITE_URL = "https://app.onlinehashcrack.com/";
    /** Where submitted captures and their status are listed. */
    public static final String TASKS_URL = "https://onlinehashcrack.com/tasks";
    /** Documented limit of the public endpoint. */
    public static final long MAX_BYTES = 100L * 1024L * 1024L;

    private static final int CONNECT_TIMEOUT_MS = 20_000;
    private static final int READ_TIMEOUT_MS = 120_000;
    private static final String TAG = "PixieDust";

    private OhcClient() {
    }

    /** Result of one capture upload. */
    public static final class SubmitResult {
        public boolean ok;
        public int accepted;
        public int skipped;
        public int rejected;
        /** Machine reason of the rejected bucket, e.g. {@code no_hash_found}. */
        public String reason = "";
        /** Human text of the rejected bucket. */
        public String rejectMessage = "";
        /** Pre-flight or HTTP error code, empty on success. */
        public String error = "";
        public String message = "";
    }

    /** Empty when {@code raw} is not a plausible email address. */
    public static String cleanEmail(String raw) {
        if (raw == null) {
            return "";
        }
        String email = raw.trim();
        if (email.length() > 254) {
            return "";
        }
        return Patterns.EMAIL_ADDRESS.matcher(email).matches() ? email : "";
    }

    /** Uploads one capture; {@code email} must belong to an existing OHC account. */
    public static SubmitResult upload(String email, File capture) {
        SubmitResult result = new SubmitResult();
        String address = cleanEmail(email);
        if (address.isEmpty()) {
            result.error = "invalid_email";
            return result;
        }
        if (capture == null || !capture.isFile()) {
            result.error = "no_file";
            return result;
        }
        if (capture.length() <= 0L) {
            result.error = "empty_file";
            return result;
        }
        if (capture.length() > MAX_BYTES) {
            result.error = "file_too_large";
            return result;
        }

        // A public Download path can be visible but not openable under scoped
        // storage; fail as a file error instead of blaming the network later.
        try (InputStream probe = new FileInputStream(capture)) {
            // Readable.
        } catch (Exception e) {
            result.error = "file";
            result.message = describe(e);
            Log.w(TAG, "OHC capture is not readable", e);
            return result;
        }

        String boundary = "----PixieDust" + System.currentTimeMillis();
        String head = "--" + boundary + "\r\n"
                + "Content-Disposition: form-data; name=\"email\"\r\n\r\n"
                + address + "\r\n"
                + "--" + boundary + "\r\n"
                + "Content-Disposition: form-data; name=\"file\"; filename=\""
                + safeName(capture.getName()) + "\"\r\n"
                + "Content-Type: application/octet-stream\r\n\r\n";
        String tail = "\r\n--" + boundary + "--\r\n";
        byte[] headBytes = head.getBytes(StandardCharsets.UTF_8);
        byte[] tailBytes = tail.getBytes(StandardCharsets.UTF_8);
        long total = headBytes.length + capture.length() + tailBytes.length;

        HttpURLConnection connection = null;
        try {
            connection = (HttpURLConnection) new URL(ENDPOINT).openConnection();
            connection.setRequestMethod("POST");
            connection.setConnectTimeout(CONNECT_TIMEOUT_MS);
            connection.setReadTimeout(READ_TIMEOUT_MS);
            connection.setDoOutput(true);
            connection.setRequestProperty("Content-Type",
                    "multipart/form-data; boundary=" + boundary);
            connection.setRequestProperty("Accept", "application/json");
            connection.setRequestProperty("User-Agent", "PixieDust");
            connection.setFixedLengthStreamingMode(total);
            try (OutputStream out = connection.getOutputStream()) {
                out.write(headBytes);
                try (InputStream in = new FileInputStream(capture)) {
                    byte[] buffer = new byte[8192];
                    int read;
                    while ((read = in.read(buffer)) > 0) {
                        out.write(buffer, 0, read);
                    }
                }
                out.write(tailBytes);
            }

            int code = connection.getResponseCode();
            InputStream in = code >= 400
                    ? connection.getErrorStream() : connection.getInputStream();
            String body = read(in);

            JSONObject json = null;
            try {
                json = body.isEmpty() ? null : new JSONObject(body);
            } catch (Exception ignored) {
                // A proxy or Cloudflare page is not the API; reported below.
            }

            if (code < 200 || code >= 300) {
                result.error = code == 401 ? "unknown_email"
                        : code == 413 ? "file_too_large"
                        : code == 429 ? "rate_limit"
                        : "server";
                result.message = json == null ? "" : json.optString("message", "");
                if (result.message.isEmpty()) {
                    result.message = "HTTP " + code;
                }
                return result;
            }
            if (json == null) {
                result.error = "network";
                result.message = "Unexpected response";
                return result;
            }
            if (json.has("success") && !json.optBoolean("success", true)) {
                result.error = "server";
                result.message = json.optString("message", "");
                return result;
            }

            result.ok = true;
            result.accepted = count(json, "accepted");
            result.skipped = count(json, "skipped");
            result.rejected = count(json, "rejected");
            JSONObject rejected = json.optJSONObject("rejected");
            if (rejected != null) {
                result.reason = rejected.optString("reason", "");
                result.rejectMessage = rejected.optString("message", "");
            }
            return result;
        } catch (Exception e) {
            result.error = "network";
            result.message = describe(e);
            Log.w(TAG, "OHC upload failed", e);
            return result;
        } finally {
            if (connection != null) {
                connection.disconnect();
            }
        }
    }

    private static int count(JSONObject json, String name) {
        JSONObject bucket = json.optJSONObject(name);
        return bucket == null ? 0 : bucket.optInt("count", 0);
    }

    /** Short technical cause, kept for the dialog and logcat. */
    private static String describe(Exception e) {
        String message = e.getMessage();
        String name = e.getClass().getSimpleName();
        return message == null || message.trim().isEmpty()
                ? name : name + ": " + message;
    }

    /** The multipart header cannot carry quotes or control characters. */
    private static String safeName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return "capture.pcap";
        }
        return name.replaceAll("[^A-Za-z0-9._-]", "_");
    }

    private static String read(InputStream in) throws Exception {
        if (in == null) {
            return "";
        }
        try (InputStream stream = in) {
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            byte[] buffer = new byte[4096];
            int read;
            while ((read = stream.read(buffer)) > 0) {
                out.write(buffer, 0, read);
            }
            return new String(out.toByteArray(), StandardCharsets.UTF_8);
        }
    }
}
