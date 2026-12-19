package org.telegram.ui.Opexgram;
import android.content.SharedPreferences;
import org.telegram.messenger.ApplicationLoader;

public abstract class hh4 {
    public static SharedPreferences a;
    public static volatile boolean b;
    public static boolean c;
    public static int d;
    public static boolean e;

    static {
        d = 55;
        e = true;
    }

    public static void a() {
        if (b) {
            return;
        }
        synchronized (hh4.class) {
            if (b) {
                return;
            }
            try {
                SharedPreferences b2 = b();
                c = b2.getBoolean("enabled", false);
                d = Math.max(10, Math.min(100, b2.getInt("transparency", 55)));
                e = b2.getBoolean("border", true);
                b = true;
            } catch (Throwable unused) {
            }
        }
    }

    public static synchronized SharedPreferences b() {
        SharedPreferences sharedPreferences;
        synchronized (hh4.class) {
            sharedPreferences = a;
            if (sharedPreferences == null) {
                sharedPreferences = ApplicationLoader.applicationContext.getSharedPreferences("opexgram_glass_messages", 0);
                a = sharedPreferences;
            }
        }
        return sharedPreferences;
    }
}
