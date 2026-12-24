package org.telegram.ui.Opexgram;
import android.content.SharedPreferences;
import java.util.concurrent.atomic.AtomicLong;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ApplicationLoader;

public abstract class ql4 {
    public static SharedPreferences a;
    public static SharedPreferences.Editor b;
    public static volatile boolean c;
    public static final AtomicLong d;
    public static int e;
    public static int f;
    public static int g;
    public static int h;
    public static boolean i;
    public static final tf4 j;

    static {
        d = new AtomicLong(1L);
        e = 0;
        f = -15261397;
        h = 0;
        i = false;
        j = new tf4((byte) 13);
    }

    public static void a() {
        d.incrementAndGet();
        tf4 tf4Var = j;
        AndroidUtilities.cancelRunOnUIThread(tf4Var);
        AndroidUtilities.runOnUIThread(tf4Var, 250L);
    }

    public static synchronized SharedPreferences.Editor b() {
        SharedPreferences.Editor editor;
        synchronized (ql4.class) {
            editor = b;
            if (editor == null) {
                editor = e().edit();
                b = editor;
            }
        }
        return editor;
    }

    public static void c() {
        Exception e = null;
        if (c) {
            return;
        }
        synchronized (ql4.class) {
            if (c) {
                return;
            }
            try {
                SharedPreferences e2 = e();
                int i2 = e2.getInt("background", 0);
                if (i2 < 0 || i2 >= 3) {
                    i2 = 0;
                }
                e = i2;
                f = e2.getInt("background_color", -15261397) | (-16777216);
                g = e2.getInt("hidden", 0) & 63;
                int i3 = e2.getInt("mask", 0);
                if (i3 < 0 || i3 >= 4) {
                    i3 = 0;
                }
                h = i3;
                i = e2.getInt("selection_button", 0) == 1;
                c = true;
            } catch (Throwable unused) {
            }
        }
    }

    public static synchronized void d() {
        synchronized (ql4.class) {
            AndroidUtilities.cancelRunOnUIThread(j);
            SharedPreferences.Editor editor = b;
            if (editor != null) {
                editor.apply();
                b = null;
            }
        }
    }

    public static synchronized SharedPreferences e() {
        SharedPreferences sharedPreferences;
        synchronized (ql4.class) {
            sharedPreferences = a;
            if (sharedPreferences == null) {
                sharedPreferences = ApplicationLoader.applicationContext.getSharedPreferences("opexgram_quote", 0);
                a = sharedPreferences;
            }
        }
        return sharedPreferences;
    }

    public static void f(int i2) {
        c();
        g = (g ^ i2) & 63;
        b().putInt("hidden", g);
        a();
    }
}
