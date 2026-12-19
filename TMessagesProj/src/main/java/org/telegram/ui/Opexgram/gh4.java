package org.telegram.ui.Opexgram;
import android.content.SharedPreferences;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ApplicationLoader;

public abstract class gh4 {
    public static SharedPreferences a;
    public static SharedPreferences.Editor b;
    public static volatile boolean c;
    public static boolean d;
    public static int e;
    public static final tf4 f;

    static {
        d = true;
        f = new tf4((byte) 5);
    }

    public static void a() {
        if (c) {
            return;
        }
        synchronized (gh4.class) {
            if (c) {
                return;
            }
            try {
                d = c().getBoolean("highlights", true);
            } catch (Throwable unused) {
            }
            c = true;
        }
    }

    public static synchronized void b() {
        synchronized (gh4.class) {
            AndroidUtilities.cancelRunOnUIThread(f);
            SharedPreferences.Editor editor = b;
            if (editor != null) {
                editor.apply();
                b = null;
            }
        }
    }

    public static synchronized SharedPreferences c() {
        SharedPreferences sharedPreferences;
        synchronized (gh4.class) {
            sharedPreferences = a;
            if (sharedPreferences == null) {
                sharedPreferences = ApplicationLoader.applicationContext.getSharedPreferences("opexgram_glass", 0);
                a = sharedPreferences;
            }
        }
        return sharedPreferences;
    }

    public static void d() {
        a();
        synchronized (gh4.class) {
            d = true;
            b = null;
        }
        AndroidUtilities.cancelRunOnUIThread(f);
        e++;
        try {
            c().edit().clear().apply();
        } catch (Throwable unused) {
        }
    }

    public static void e() {
        SharedPreferences.Editor editor;
        a();
        d = !d;
        synchronized (gh4.class) {
            editor = b;
            if (editor == null) {
                editor = c().edit();
                b = editor;
            }
        }
        editor.putBoolean("highlights", d);
        e++;
        tf4 tf4Var = f;
        AndroidUtilities.cancelRunOnUIThread(tf4Var);
        AndroidUtilities.runOnUIThread(tf4Var, 250L);
    }
}
