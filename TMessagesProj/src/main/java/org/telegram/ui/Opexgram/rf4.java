package org.telegram.ui.Opexgram;
import android.content.SharedPreferences;
import java.util.Random;
import org.telegram.messenger.ApplicationLoader;

public abstract class rf4 {
    public static final Random a;
    public static SharedPreferences b;
    public static volatile boolean c;
    public static long d;
    public static boolean e;
    public static boolean f;

    static {
        a = new Random();
    }

    public static void a() {
        if (c) {
            return;
        }
        synchronized (rf4.class) {
            if (c) {
                return;
            }
            try {
                SharedPreferences c2 = c();
                d = c2.getLong("next_show", 0L);
                e = c2.getBoolean("joined", false);
                f = c2.getBoolean("muted", false);
                c = true;
            } catch (Throwable unused) {
            }
        }
    }

    public static void b() {
        a();
        if (e) {
            return;
        }
        e = true;
        c().edit().putBoolean("joined", true).apply();
    }

    public static synchronized SharedPreferences c() {
        SharedPreferences sharedPreferences;
        synchronized (rf4.class) {
            sharedPreferences = b;
            if (sharedPreferences == null) {
                sharedPreferences = ApplicationLoader.applicationContext.getSharedPreferences("opexgram_community", 0);
                b = sharedPreferences;
            }
        }
        return sharedPreferences;
    }

    public static void d(boolean z) {
        a();
        a();
        if (z == (!f)) {
            return;
        }
        f = !z;
        if (z) {
            e = false;
            d = 0L;
        }
        c().edit().putBoolean("muted", f).putBoolean("joined", e).putLong("next_show", d).apply();
    }
}
