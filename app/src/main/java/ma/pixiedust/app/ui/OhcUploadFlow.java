package ma.pixiedust.app.ui;

import android.app.Activity;
import android.content.ContentUris;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.InputType;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;

import androidx.appcompat.app.AlertDialog;
import androidx.core.content.ContextCompat;

import com.google.android.material.dialog.MaterialAlertDialogBuilder;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Locale;

import ma.pixiedust.app.PixieApp;
import ma.pixiedust.app.R;
import ma.pixiedust.app.core.ErrorReport;
import ma.pixiedust.app.core.OhcClient;
import ma.pixiedust.app.core.Prefs;
import ma.pixiedust.app.core.Repo;

/**
 * One shared OnlineHashCrack upload flow used by the handshake screen, its
 * success sheet, the PMKID flow and the handshake history.
 *
 * <p>Every upload asks for the account email again (prefilled from the saved
 * address when there is one) with an optional "remember this email" checkbox
 * underneath; nothing is sent until the user confirms. A readable copy of the
 * capture is staged from its content URI when scoped storage blocks the public
 * path, then the server verdict is shown with a green check mark when at least
 * one hash was accepted or already submitted.
 */
public final class OhcUploadFlow {

    /** The capture offered for upload plus how to describe it in dialogs/logs. */
    public static final class Target {
        public final String name;
        public final String bssid;
        public final int channel;
        public final String path;
        public final String uri;
        public final int missingRes;
        public final String extraLog;

        public Target(String name, String bssid, int channel, String path, String uri,
                      int missingRes, String extraLog) {
            this.name = name == null ? "" : name;
            this.bssid = bssid == null ? "" : bssid;
            this.channel = channel;
            this.path = path == null ? "" : path.trim();
            this.uri = uri == null ? "" : uri.trim();
            this.missingRes = missingRes;
            this.extraLog = extraLog == null ? "" : extraLog;
        }

        boolean hasCapture() {
            return !path.isEmpty() || !uri.isEmpty();
        }
    }

    private static final class Staged {
        final File file;
        final boolean temp;

        Staged(File file, boolean temp) {
            this.file = file;
            this.temp = temp;
        }
    }

    private final Activity activity;
    private final Prefs prefs;
    private final Repo repo;

    private OhcUploadFlow(Activity activity) {
        this.activity = activity;
        this.prefs = PixieApp.from(activity).prefs();
        this.repo = PixieApp.from(activity).repo();
    }

    /** Entry point: checks the capture exists and always asks for the email first. */
    public static void upload(Activity activity, Target target) {
        if (activity == null || target == null) {
            return;
        }
        new OhcUploadFlow(activity).start(target);
    }

    private void start(Target target) {
        if (!target.hasCapture()) {
            Ui.toast(activity, target.missingRes);
            return;
        }
        askEmail(target);
    }

    /**
     * Email prompt shown on every upload. The field is prefilled from the saved
     * address (if any), and the checkbox below decides whether the typed
     * address is kept for next time or cleared.
     */
    private void askEmail(final Target target) {
        final EditText input = new EditText(activity);
        input.setSingleLine(true);
        input.setInputType(InputType.TYPE_CLASS_TEXT
                | InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS);
        input.setHint(R.string.settings_ohc_hint);
        input.setText(prefs.ohcEmail());
        input.setSelection(input.getText().length());

        final CheckBox remember = new CheckBox(activity);
        remember.setText(R.string.ohc_remember_email);
        remember.setChecked(!prefs.ohcEmail().isEmpty());

        int pad = (int) Ui.dp(activity, 20f);
        LinearLayout box = new LinearLayout(activity);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(pad, pad / 2, pad, 0);
        box.addView(input, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        LinearLayout.LayoutParams rememberParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        rememberParams.topMargin = (int) Ui.dp(activity, 8f);
        box.addView(remember, rememberParams);

        final AlertDialog dialog = new MaterialAlertDialogBuilder(activity)
                .setTitle(R.string.settings_ohc_title)
                .setMessage(R.string.ohc_email_note)
                .setView(box)
                .setNeutralButton(R.string.ohc_open_site, null)
                .setNegativeButton(R.string.generic_cancel, null)
                .setPositiveButton(R.string.ohc_email_continue, null)
                .create();
        dialog.show();
        dialog.getButton(AlertDialog.BUTTON_NEUTRAL).setOnClickListener(v -> openUrl(OhcClient.SITE_URL));
        dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(v -> {
            String email = OhcClient.cleanEmail(input.getText().toString());
            if (email.isEmpty()) {
                input.setError(activity.getString(R.string.ohc_error_invalid_email));
                Ui.toast(activity, R.string.settings_ohc_invalid);
                return;
            }
            prefs.setOhcEmail(remember.isChecked() ? email : "");
            dialog.dismiss();
            confirm(target, email);
        });
    }

    private void confirm(final Target target, final String email) {
        new MaterialAlertDialogBuilder(activity)
                .setTitle(R.string.ohc_confirm_title)
                .setMessage(activity.getString(R.string.ohc_confirm_body,
                        target.name, target.bssid, email))
                .setNegativeButton(R.string.generic_cancel, null)
                .setPositiveButton(R.string.ohc_confirm_accept,
                        (dialog, which) -> submit(target, email))
                .show();
    }

    private void submit(final Target target, final String email) {
        final AlertDialog progress = new MaterialAlertDialogBuilder(activity)
                .setTitle(R.string.ohc_result_title)
                .setMessage(R.string.ohc_uploading)
                .setCancelable(false)
                .create();
        progress.show();
        new Thread(() -> {
            Staged staged = null;
            OhcClient.SubmitResult result;
            try {
                staged = stageCapture(target);
                if (staged == null) {
                    result = new OhcClient.SubmitResult();
                    result.error = "missing_capture";
                } else {
                    result = OhcClient.upload(email, staged.file);
                }
            } catch (Exception e) {
                result = new OhcClient.SubmitResult();
                result.error = "file";
                result.message = e.getClass().getSimpleName()
                        + (e.getMessage() == null ? "" : ": " + e.getMessage());
            } finally {
                if (staged != null && staged.temp) {
                    //noinspection ResultOfMethodCallIgnored
                    staged.file.delete();
                }
            }
            final OhcClient.SubmitResult done = result;
            activity.runOnUiThread(() -> {
                if (activity.isFinishing() || activity.isDestroyed()) {
                    return;
                }
                progress.dismiss();
                showResult(done, target, email);
            });
        }, "pixie-ohc").start();
    }

    private void showResult(final OhcClient.SubmitResult result, final Target target,
                            final String email) {
        boolean acceptedAny = result.ok && (result.accepted > 0 || result.skipped > 0);
        SpannableStringBuilder message = new SpannableStringBuilder();
        if (!result.ok) {
            appendError(message, result);
            if (("network".equals(result.error) || "file".equals(result.error))
                    && result.message != null && !result.message.trim().isEmpty()) {
                message.append("\n\n").append(result.message.trim());
            }
        } else {
            if (acceptedAny) {
                appendCheck(message);
                message.append(activity.getString(R.string.ohc_result_success))
                        .append("\n\n");
            } else {
                message.append(activity.getString(R.string.ohc_result_no_accept))
                        .append("\n\n");
            }
            if (result.accepted > 0) {
                message.append(activity.getString(R.string.ohc_result_accepted, result.accepted))
                        .append('\n');
            }
            if (result.skipped > 0) {
                message.append(activity.getString(R.string.ohc_result_skipped, result.skipped))
                        .append('\n');
            }
            if (result.rejected > 0) {
                String reason = result.rejectMessage.isEmpty()
                        ? result.reason : result.rejectMessage;
                message.append(activity.getString(R.string.ohc_result_rejected, result.rejected,
                        Ui.orDash(reason))).append('\n');
            }
            message.append('\n').append(activity.getString(R.string.ohc_result_email));
        }

        MaterialAlertDialogBuilder builder = new MaterialAlertDialogBuilder(activity)
                .setTitle(R.string.ohc_result_title)
                .setMessage(message)
                .setPositiveButton(R.string.generic_close, null);
        if (!result.ok && ("unknown_email".equals(result.error)
                || "invalid_email".equals(result.error))) {
            builder.setNeutralButton(R.string.ohc_enter_email,
                    (dialog, which) -> askEmail(target));
        } else if (!result.ok || !acceptedAny) {
            builder.setNeutralButton(R.string.err_copy_log,
                    (dialog, which) -> copyLog(result, target, email));
        } else {
            builder.setNeutralButton(R.string.ohc_open_dashboard,
                    (dialog, which) -> openUrl(OhcClient.TASKS_URL));
        }
        builder.show();
    }

    /** Green bold check mark in front of the success line. */
    private void appendCheck(SpannableStringBuilder message) {
        int start = message.length();
        message.append("✓");
        int end = message.length();
        message.setSpan(new ForegroundColorSpan(
                        ContextCompat.getColor(activity, R.color.green)),
                start, end, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
        message.setSpan(new StyleSpan(Typeface.BOLD), start, end,
                Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
        message.append(' ');
    }

    /** Copies the upload failure plus the engine log, ready to paste in the chat. */
    private void copyLog(OhcClient.SubmitResult result, Target target, String email) {
        StringBuilder extra = new StringBuilder();
        extra.append("ohc: ").append(result.ok ? "ok" : Ui.orDash(result.error)).append('\n');
        extra.append("email: ").append(email == null ? "" : email).append('\n');
        extra.append("accepted: ").append(result.accepted)
                .append(" skipped: ").append(result.skipped)
                .append(" rejected: ").append(result.rejected).append('\n');
        if (!result.reason.isEmpty()) {
            extra.append("reason: ").append(result.reason).append('\n');
        }
        if (!result.rejectMessage.isEmpty()) {
            extra.append("reject: ").append(result.rejectMessage).append('\n');
        }
        if (target != null) {
            extra.append("target: ").append(target.name)
                    .append(" (").append(target.bssid).append(") ch ")
                    .append(target.channel).append('\n');
            extra.append("capture: ").append(target.path).append('\n');
            extra.append("uri: ").append(target.uri).append('\n');
            if (!target.extraLog.isEmpty()) {
                extra.append(target.extraLog);
                if (!target.extraLog.endsWith("\n")) {
                    extra.append('\n');
                }
            }
        }
        String headline = activity.getString(R.string.ohc_result_title) + ": "
                + (result.ok ? "rejected" : Ui.orDash(result.error));
        Ui.copy(activity, ErrorReport.build(activity, repo, headline,
                result.message == null ? "" : result.message, extra.toString()),
                R.string.err_copy_done);
    }

    private void appendError(SpannableStringBuilder message, OhcClient.SubmitResult result) {
        String error = result.error;
        if ("invalid_email".equals(error)) {
            message.append(activity.getString(R.string.ohc_error_invalid_email));
        } else if ("unknown_email".equals(error)) {
            message.append(activity.getString(R.string.ohc_error_no_account));
        } else if ("file_too_large".equals(error)) {
            message.append(activity.getString(R.string.ohc_error_too_large));
        } else if ("rate_limit".equals(error)) {
            message.append(activity.getString(R.string.ohc_error_rate));
        } else if ("missing_capture".equals(error)) {
            message.append(activity.getString(R.string.ohc_capture_missing));
        } else if ("no_file".equals(error) || "empty_file".equals(error)
                || "file".equals(error)) {
            message.append(activity.getString(R.string.ohc_error_file));
        } else if ("network".equals(error)) {
            message.append(activity.getString(R.string.ohc_error_network));
        } else {
            message.append(result.message == null || result.message.isEmpty()
                    ? Ui.orDash(error) : result.message);
        }
    }

    /**
     * Returns the capture as a plain readable file for the multipart body. A
     * readable path (private cache or app-owned download) is reused; otherwise
     * the content URI is copied to the cache, because Android 10+ refuses to
     * open the public Download path directly. Older history entries without a
     * stored URI are resolved through MediaStore by name and relative folder.
     */
    private Staged stageCapture(Target target) throws IOException {
        if (!target.path.isEmpty()) {
            File local = new File(target.path);
            if (local.isFile() && local.length() > 0L) {
                try (InputStream probe = new FileInputStream(local)) {
                    // Readable: upload it as-is.
                    return new Staged(local, false);
                } catch (Exception ignored) {
                    // Scoped storage: fall through to the content URI below.
                }
            }
        }
        String uri = target.uri;
        if (uri.isEmpty() && !target.path.isEmpty()) {
            uri = lookupDownloadsUri(target.path);
        }
        if (uri.isEmpty()) {
            return null;
        }
        File temp;
        try (InputStream in = activity.getContentResolver().openInputStream(Uri.parse(uri))) {
            if (in == null) {
                return null;
            }
            temp = File.createTempFile("ohc-upload-", suffixOf(target.path),
                    activity.getCacheDir());
            try (OutputStream out = new FileOutputStream(temp)) {
                byte[] buffer = new byte[8192];
                int read;
                while ((read = in.read(buffer)) > 0) {
                    out.write(buffer, 0, read);
                }
            }
        } catch (Exception e) {
            throw e instanceof IOException ? (IOException) e : new IOException(e);
        }
        if (temp.length() <= 0L) {
            //noinspection ResultOfMethodCallIgnored
            temp.delete();
            return null;
        }
        return new Staged(temp, true);
    }

    /** Resolves an app-owned Download file to its MediaStore URI on Android 10+. */
    private String lookupDownloadsUri(String path) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.Q) {
            return "";
        }
        try {
            File root = Environment.getExternalStorageDirectory();
            String prefix = root.getAbsolutePath() + File.separator;
            if (!path.startsWith(prefix)) {
                return "";
            }
            String relative = path.substring(prefix.length());
            int slash = relative.lastIndexOf('/');
            if (slash <= 0 || slash >= relative.length() - 1) {
                return "";
            }
            String relativePath = relative.substring(0, slash + 1);
            String displayName = relative.substring(slash + 1);
            String[] projection = {MediaStore.MediaColumns._ID};
            String selection = MediaStore.MediaColumns.DISPLAY_NAME + "=? AND "
                    + MediaStore.MediaColumns.RELATIVE_PATH + "=?";
            try (Cursor cursor = activity.getContentResolver().query(
                    MediaStore.Downloads.EXTERNAL_CONTENT_URI, projection, selection,
                    new String[]{displayName, relativePath}, null)) {
                if (cursor != null && cursor.moveToFirst()) {
                    long id = cursor.getLong(0);
                    return ContentUris.withAppendedId(
                            MediaStore.Downloads.EXTERNAL_CONTENT_URI, id).toString();
                }
            }
        } catch (Exception ignored) {
            // Not resolvable: reported as a missing capture.
        }
        return "";
    }

    private static String suffixOf(String path) {
        String p = path == null ? "" : path.toLowerCase(Locale.US);
        int query = p.lastIndexOf('?');
        if (query >= 0) {
            p = p.substring(0, query);
        }
        if (p.endsWith(".pcapng")) {
            return ".pcapng";
        }
        if (p.endsWith(".pcap")) {
            return ".pcap";
        }
        if (p.endsWith(".cap")) {
            return ".cap";
        }
        return ".pcap";
    }

    private void openUrl(String url) {
        try {
            activity.startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url)));
        } catch (Exception ignored) {
            Ui.toast(activity, R.string.ohc_open_failed);
        }
    }
}
