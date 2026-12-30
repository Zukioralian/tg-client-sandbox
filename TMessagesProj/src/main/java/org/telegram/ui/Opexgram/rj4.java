package org.telegram.ui.Opexgram;
import android.content.SharedPreferences;
import java.util.concurrent.atomic.AtomicLong;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ApplicationLoader;

public abstract class rj4 {
    public static final AtomicLong a;
    public static SharedPreferences b;
    public static SharedPreferences.Editor c;
    public static volatile boolean d;
    public static boolean e;
    public static boolean f;
    public static int g;
    public static final tf4 h;

    static {
        a = new AtomicLong(1L);
        e = true;
        f = true;
        g = 1;
        h = new tf4((byte) 10);
    }

    public static void a() {
        a.incrementAndGet();
        tf4 tf4Var = h;
        AndroidUtilities.cancelRunOnUIThread(tf4Var);
        AndroidUtilities.runOnUIThread(tf4Var, 250L);
    }

    public static synchronized SharedPreferences.Editor b() {
        SharedPreferences.Editor editor;
        synchronized (rj4.class) {
            editor = c;
            if (editor == null) {
                editor = d().edit();
                c = editor;
            }
        }
        return editor;
    }

    public static void c() {
        if (d) {
            return;
        }
        synchronized (rj4.class) {
            if (d) {
                return;
            }
            try {
                SharedPreferences d2 = d();
                e = d2.getBoolean("lift", true);
                f = d2.getBoolean("blur", true);
                int i = d2.getInt("menu_style", 1);
                if (i != 0 && i != 1 && i != 2) {
                    i = 1;
                }
                g = i;
                d = true;
            } catch (Throwable unused) {
            }
        }
    }

    public static synchronized SharedPreferences d() {
        SharedPreferences sharedPreferences;
        synchronized (rj4.class) {
            sharedPreferences = b;
            if (sharedPreferences == null) {
                sharedPreferences = ApplicationLoader.applicationContext.getSharedPreferences("opexgram_message_focus", 0);
                b = sharedPreferences;
            }
        }
        return sharedPreferences;
    }

    public static void d(int style) {
        if (style != 0 && style != 1 && style != 2) {
            style = 1;
        }
        c();
        if (g != style) {
            g = style;
            b().putInt("menu_style", style);
            a();
        }
    }

    public static void e() {
        c();
        e = true;
        f = true;
        g = 1;
        b().remove("lift").remove("blur").remove("menu_style");
        a();
    }
}
