package ma.pixiedust.app.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;

import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.dialog.MaterialAlertDialogBuilder;

import ma.pixiedust.app.PixieApp;
import ma.pixiedust.app.R;
import ma.pixiedust.app.core.Data;
import ma.pixiedust.app.core.Prefs;
import ma.pixiedust.app.core.Repo;
import ma.pixiedust.app.databinding.ActivityAttackBinding;
import ma.pixiedust.app.service.AttackService;

/** Drives exactly one Pixie Dust attempt and shows its live terminal. */
public class AttackActivity extends AppCompatActivity implements Repo.Listener {

    private ActivityAttackBinding b;
    private Repo repo;
    private Data.AccessPoint ap;
    private String lastLog = "";
    private boolean navigated;
    private boolean stopped;
    private boolean vibrated;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        b = ActivityAttackBinding.inflate(getLayoutInflater());
        setContentView(b.getRoot());
        Ui.paintSystemBars(this);

        PixieApp app = PixieApp.from(this);
        repo = app.repo();
        Prefs prefs = app.prefs();

        ap = Ui.getAp(getIntent());
        if (ap == null) {
            finish();
            return;
        }

        b.targetText.setText(ap.displayName(getString(R.string.scan_hidden)));
        b.btnStop.setOnClickListener(v -> confirmStop());
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                confirmStop();
            }
        });

        boolean deep = getIntent().getBooleanExtra("deep", prefs.deepMode());
        boolean verify = getIntent().getBooleanExtra("verify", prefs.liveVerify());

        // A configuration change must never start a second WPS attempt.
        boolean alreadyRunning = repo.attacking
                && repo.target != null
                && ap.bssid.equalsIgnoreCase(repo.target.bssid);
        if (!alreadyRunning) {
            if (savedInstanceState != null) {
                // The system recreated this screen after killing the app. The
                // consent the user gave belonged to the old process, so a new
                // attempt is never started from a restore; leave instead.
                finish();
                return;
            }
            repo.startAttack(ap, deep, verify);
        }
        AttackService.start(this);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
    }

    @Override
    protected void onResume() {
        super.onResume();
        repo.addListener(this);
        repo.setForeground(true);
        render();
    }

    @Override
    protected void onPause() {
        repo.setForeground(false);
        repo.removeListener(this);
        super.onPause();
    }

    @Override
    protected void onDestroy() {
        getWindow().clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        super.onDestroy();
    }

    private void confirmStop() {
        new MaterialAlertDialogBuilder(this)
                .setTitle(R.string.attack_cancel_confirm)
                .setMessage(R.string.attack_cancel_body)
                .setNegativeButton(R.string.generic_cancel, null)
                .setPositiveButton(R.string.attack_cancel, (dialog, which) -> {
                    // Stop means stop: the posted state update below must never
                    // push the result screen after this one is closed.
                    stopped = true;
                    repo.cancelAttack();
                    AttackService.stop(this);
                    finish();
                })
                .show();
    }

    @Override
    public void onState() {
        render();
    }

    private void render() {
        if (b == null || stopped || isFinishing() || isDestroyed()) {
            return;
        }
        Data.Stage stage = repo.stage;
        boolean failed = stage == Data.Stage.FAILED;
        boolean done = stage == Data.Stage.DONE;
        b.btnStop.setEnabled(repo.attacking);

        // Success is only announced when the engine really produced a value.
        Data.Crack crack = repo.crack;
        Data.Verify verify = repo.verify;
        boolean recovered = done && ((crack != null && crack.pin != null && !crack.pin.isEmpty())
                || (verify != null && verify.hasPsk()));
        if (recovered && !vibrated) {
            vibrated = true;
            Ui.vibrateSuccess(this);
        }

        String logs = TerminalLog.plain(repo.logs, repo.attacking);
        if (!logs.equals(lastLog)) {
            lastLog = logs;
            b.logText.setText(TerminalLog.render(this, repo.logs, repo.attacking));
            b.logScroll.post(() -> b.logScroll.fullScroll(View.FOCUS_DOWN));
        }

        if (!navigated && !repo.attacking && (done || failed)) {
            navigated = true;
            AttackService.stop(this);
            Intent intent = new Intent(this, ResultActivity.class);
            Ui.putAp(intent, ap);
            startActivity(intent);
            finish();
        }
    }
}
