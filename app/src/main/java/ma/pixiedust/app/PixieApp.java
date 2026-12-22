package ma.pixiedust.app;

import android.app.Application;
import android.content.Context;

import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.os.LocaleListCompat;

import ma.pixiedust.app.core.Prefs;
import ma.pixiedust.app.core.PythonRuntime;
import ma.pixiedust.app.core.Repo;
import ma.pixiedust.app.core.WpaCracker;
import ma.pixiedust.app.usb.UsbOtg;

public class PixieApp extends Application {

    private static PixieApp instance;

    private Prefs prefs;
    private Repo repo;
    private UsbOtg usb;
    private WpaCracker cracker;

    @Override
    public void onCreate() {
        super.onCreate();
        instance = this;

        // The design is deliberately light-only so contrast stays predictable.
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);

        // Start the bundled Python engine once on a worker thread; failures are
        // recorded and the real cause is surfaced by PythonRuntime / Bridge
        // instead of being swallowed and replaced by Chaquopy's GenericPlatform
        // message. Keeping it off the main thread avoids a cold-start ANR on
        // slow phones.
        PythonRuntime.startAsync(this);

        prefs = new Prefs(this);
        String language = prefs.language();
        if (!language.isEmpty()) {
            AppCompatDelegate.setApplicationLocales(
                    LocaleListCompat.forLanguageTags(language));
        }
        usb = new UsbOtg(this);
        repo = new Repo(this, usb, prefs);
        cracker = new WpaCracker();
        usb.register();
        repo.start();
    }

    public static PixieApp from(Context context) {
        return (PixieApp) context.getApplicationContext();
    }

    public Prefs prefs() {
        return prefs;
    }

    public Repo repo() {
        return repo;
    }

    public UsbOtg usb() {
        return usb;
    }

    public WpaCracker cracker() {
        return cracker;
    }
}
