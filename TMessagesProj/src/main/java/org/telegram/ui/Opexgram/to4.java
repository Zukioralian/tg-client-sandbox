package org.telegram.ui.Opexgram;
import android.content.SharedPreferences;
import org.telegram.messenger.ApplicationLoader;

public abstract class to4 {
    public static SharedPreferences a;
    public static volatile boolean b;
    public static boolean c;
    public static boolean d;
    public static boolean e;

    static {
    }

    public static void a() {
        if (b) {
            return;
        }
        synchronized (to4.class) {
            if (b) {
                return;
            }
            try {
                SharedPreferences c2 = c();
                c = c2.getBoolean("hide_list", false);
                d = c2.getBoolean("hide_profile", false);
                e = c2.getBoolean("hide_posting", false);
            } catch (Throwable unused) {
            }
            b = true;
        }
    }

    public static boolean b() {
        a();
        return e;
    }

    public static synchronized SharedPreferences c() {
        SharedPreferences sharedPreferences;
        synchronized (to4.class) {
            sharedPreferences = a;
            if (sharedPreferences == null) {
                sharedPreferences = ApplicationLoader.applicationContext.getSharedPreferences("opexgram_stories", 0);
                a = sharedPreferences;
            }
        }
        return sharedPreferences;
    }

    public static void d(String str, boolean z) {
        try {
            c().edit().putBoolean(str, z).apply();
        } catch (Throwable unused) {
        }
    }
}
