package org.telegram.ui.Opexgram;
import android.content.SharedPreferences;
import org.telegram.messenger.ApplicationLoader;

public abstract class vp4 {
    public static SharedPreferences a;
    public static volatile boolean b;
    public static boolean c;
    public static String d;

    static {
        c = true;
    }

    public static void a() {
        if (b) {
            return;
        }
        synchronized (vp4.class) {
            if (b) {
                return;
            }
            try {
                SharedPreferences b2 = b();
                c = b2.getBoolean("enabled", true);
                d = b2.getString("dismissed_version", null);
                b = true;
            } catch (Throwable unused) {
            }
        }
    }

    public static synchronized SharedPreferences b() {
        SharedPreferences sharedPreferences;
        synchronized (vp4.class) {
            sharedPreferences = a;
            if (sharedPreferences == null) {
                sharedPreferences = ApplicationLoader.applicationContext.getSharedPreferences("opexgram_updates", 0);
                a = sharedPreferences;
            }
        }
        return sharedPreferences;
    }
}
