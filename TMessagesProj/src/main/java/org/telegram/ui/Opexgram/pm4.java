package org.telegram.ui.Opexgram;
import android.content.SharedPreferences;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ApplicationLoader;

public abstract class pm4 {
    public static SharedPreferences a;
    public static SharedPreferences.Editor b;
    public static volatile boolean c;
    public static boolean d;
    public static int e;
    public static final tf4 f;

    static {
        f = new tf4((byte) 16);
    }

    public static synchronized SharedPreferences.Editor a() {
        SharedPreferences.Editor editor;
        synchronized (pm4.class) {
            editor = b;
            if (editor == null) {
                editor = c().edit();
                b = editor;
            }
        }
        return editor;
    }

    public static void b() {
        if (c) {
            return;
        }
        synchronized (pm4.class) {
            if (c) {
                return;
            }
            try {
                SharedPreferences c2 = c();
                d = c2.getBoolean("edge_scale", false);
                e = c2.getInt("edge_style", 0);
            } catch (Throwable unused) {
            }
            c = true;
        }
    }

    public static synchronized SharedPreferences c() {
        SharedPreferences sharedPreferences;
        synchronized (pm4.class) {
            sharedPreferences = a;
            if (sharedPreferences == null) {
                sharedPreferences = ApplicationLoader.applicationContext.getSharedPreferences("opexgram_scroll_motion", 0);
                a = sharedPreferences;
            }
        }
        return sharedPreferences;
    }

    public static void d() {
        b();
        synchronized (pm4.class) {
            d = false;
            e = 0;
            b = null;
        }
        AndroidUtilities.cancelRunOnUIThread(f);
        try {
            c().edit().clear().apply();
        } catch (Throwable unused) {
        }
    }
}
