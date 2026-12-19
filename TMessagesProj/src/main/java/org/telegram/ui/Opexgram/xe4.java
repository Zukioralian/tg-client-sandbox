package org.telegram.ui.Opexgram;
import android.content.SharedPreferences;
import org.telegram.messenger.ApplicationLoader;

public abstract class xe4 {
    public static SharedPreferences a;
    public static boolean b;
    public static boolean c;
    public static int d;
    public static boolean e;
    public static int f;
    public static int g;

    static {
        c = false;
        d = 0;
        e = true;
        f = 0;
        g = 40;
    }

    public static boolean a() {
        d();
        if (!c) {
            return false;
        }
        d();
        return d == 1;
    }

    public static int b(int i, int i2, int i3) {
        return i < i2 ? i2 : i > i3 ? i3 : i;
    }

    public static boolean c() {
        d();
        return c;
    }

    public static synchronized void d() {
        synchronized (xe4.class) {
            if (b) {
                return;
            }
            b = true;
            try {
                SharedPreferences e2 = e();
                c = e2.getBoolean("enabled", false);
                d = b(e2.getInt("style", 0), 0, 1);
                e = e2.getBoolean("animations", true);
                f = b(e2.getInt("motion", 0), 0, 1);
                g = b(e2.getInt("contrast", 40), 5, 100);
            } catch (Throwable unused) {
            }
        }
    }

    public static synchronized SharedPreferences e() {
        SharedPreferences sharedPreferences;
        synchronized (xe4.class) {
            sharedPreferences = a;
            if (sharedPreferences == null) {
                sharedPreferences = ApplicationLoader.applicationContext.getSharedPreferences("opexgram_chat_box", 0);
                a = sharedPreferences;
            }
        }
        return sharedPreferences;
    }

    public static synchronized void f() {
        synchronized (xe4.class) {
            d();
            c = false;
            d = 0;
            e = true;
            f = 0;
            g = 40;
            g().clear().apply();
        }
    }

    public static SharedPreferences.Editor g() {
        return e().edit();
    }

    public static synchronized void h(int i) {
        synchronized (xe4.class) {
            d();
            int b2 = b(i, 0, 1);
            if (d == b2) {
                return;
            }
            d = b2;
            g().putInt("style", b2).apply();
        }
    }

    public static int i() {
        d();
        if (!c) {
            return 0;
        }
        d();
        return d == 1 ? 2 : 1;
    }
}
