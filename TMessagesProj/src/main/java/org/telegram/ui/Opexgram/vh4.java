package org.telegram.ui.Opexgram;
import android.content.SharedPreferences;
import org.telegram.messenger.ApplicationLoader;

public abstract class vh4 {
    public static SharedPreferences a;
    public static volatile boolean b;
    public static int c;
    public static int d;
    public static int e;

    static {
        c = 0;
        d = 0;
        e = -10006364;
    }

    public static void a() {
        if (b) {
            return;
        }
        synchronized (vh4.class) {
            if (b) {
                return;
            }
            try {
                SharedPreferences b2 = b();
                int i = 0;
                int i2 = b2.getInt("mode", 0);
                if (i2 < 0 || i2 > 2) {
                    i2 = 0;
                }
                c = i2;
                int i3 = b2.getInt("source", 0);
                if (i3 >= 0 && i3 <= 2) {
                    i = i3;
                }
                d = i;
                e = b2.getInt("custom_color", -10006364);
                b = true;
            } catch (Throwable unused) {
            }
        }
    }

    public static synchronized SharedPreferences b() {
        SharedPreferences sharedPreferences;
        synchronized (vh4.class) {
            sharedPreferences = a;
            if (sharedPreferences == null) {
                sharedPreferences = ApplicationLoader.applicationContext.getSharedPreferences("opexgram_icon_colors", 0);
                a = sharedPreferences;
            }
        }
        return sharedPreferences;
    }

    public static void c() {
        a();
        c = 0;
        d = 0;
        e = -10006364;
        try {
            b().edit().putInt("mode", c).putInt("source", d).putInt("custom_color", e).apply();
        } catch (Throwable unused) {
        }
        uh4.e();
    }

    public static void c(int i) {
        a();
        c = i;
        try {
            b().edit().putInt("mode", c).apply();
        } catch (Throwable unused) {
        }
        uh4.e();
    }

    public static void d(int i) {
        a();
        d = i;
        try {
            b().edit().putInt("source", d).apply();
        } catch (Throwable unused) {
        }
        uh4.e();
    }

    public static void e(int i) {
        a();
        e = i;
        try {
            b().edit().putInt("custom_color", e).apply();
        } catch (Throwable unused) {
        }
        uh4.e();
    }

    public static void d(int i, String str) {
        try {
            b().edit().putInt(str, i).apply();
        } catch (Throwable unused) {
        }
        uh4.e();
    }
}
