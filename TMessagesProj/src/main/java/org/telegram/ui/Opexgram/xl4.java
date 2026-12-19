package org.telegram.ui.Opexgram;
import android.content.SharedPreferences;
import java.util.concurrent.atomic.AtomicLong;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ApplicationLoader;

public abstract class xl4 {
    public static final int[] a;
    public static final int[] b;
    public static final AtomicLong c;
    public static SharedPreferences d;
    public static SharedPreferences.Editor e;
    public static volatile boolean f;
    public static boolean g;
    public static boolean h;
    public static int i;
    public static final boolean[] j;
    public static final int[] k;
    public static final int[] l;
    public static final tf4 m;

    static {
        a = new int[]{0, 25, 45, 100};
        b = new int[]{0, 8, 14, 32};
        c = new AtomicLong(1L);
        h = false;
        i = 45;
        j = new boolean[6];
        k = new int[6];
        l = new int[6];
        m = new tf4((byte) 14);
        for (int i2 = 0; i2 < 6; i2++) {
            j[i2] = true;
            k[i2] = i;
        }
        p();
    }

    public static int a(int i2, int i3) {
        h();
        return (!g || i3 <= 0 || i2 < 0 || i2 >= 6) ? i3 : Math.round(b(i3, i2));
    }

    public static float b(float f2, int i2) {
        h();
        if (!g || f2 <= 0.0f || i2 < 0 || i2 >= 6) {
            return f2;
        }
        int i3 = l[i2];
        if (!h) {
            return (f2 * i3) / 100.0f;
        }
        float dpf2 = AndroidUtilities.dpf2(i3);
        return (i2 != 0 || i3 >= 32) ? Math.min(f2, dpf2) : Math.min(dpf2, f2 * 0.75f);
    }

    public static void c(int i2) {
        h();
        int[] iArr = h ? b : a;
        if (i2 < 0 || i2 >= iArr.length) {
            return;
        }
        i = e(iArr[i2]);
        SharedPreferences.Editor g2 = g();
        g2.putInt("global", i);
        for (int i3 = 0; i3 < 6; i3++) {
            j[i3] = true;
            k[i3] = i;
            g2.putBoolean("cat_follow_" + i3, true);
            g2.putInt("cat_value_" + i3, i);
        }
        d();
    }

    public static void d() {
        c.incrementAndGet();
        p();
        tf4 tf4Var = m;
        AndroidUtilities.cancelRunOnUIThread(tf4Var);
        AndroidUtilities.runOnUIThread(tf4Var, 250L);
    }

    public static int e(int i2) {
        return Math.max(0, Math.min(l(h ? 1 : 0), i2));
    }

    public static int f() {
        h();
        for (int i2 = 0; i2 < 6; i2++) {
            if (!j[i2]) {
                return 4;
            }
        }
        int[] iArr = h ? b : a;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            if (iArr[i3] == i) {
                return i3;
            }
        }
        return 4;
    }

    public static synchronized SharedPreferences.Editor g() {
        SharedPreferences.Editor editor;
        synchronized (xl4.class) {
            editor = e;
            if (editor == null) {
                editor = m().edit();
                e = editor;
            }
        }
        return editor;
    }

    public static void h() {
        if (f) {
            return;
        }
        synchronized (xl4.class) {
            if (f) {
                return;
            }
            try {
                SharedPreferences m2 = m();
                g = m2.getBoolean("enabled", false);
                h = m2.getInt("mode", 0) == 1;
                i = e(m2.getInt("global", h ? 14 : 45));
                for (int i2 = 0; i2 < 6; i2++) {
                    j[i2] = m2.getBoolean("cat_follow_" + i2, true);
                    k[i2] = e(m2.getInt("cat_value_" + i2, i));
                }
                f = true;
                p();
            } catch (Throwable unused) {
            }
        }
    }

    public static synchronized void i() {
        synchronized (xl4.class) {
            AndroidUtilities.cancelRunOnUIThread(m);
            SharedPreferences.Editor editor = e;
            if (editor != null) {
                editor.apply();
                e = null;
            }
        }
    }

    public static int j(int i2) {
        h();
        return (i2 < 0 || i2 >= 6) ? i : l[i2];
    }

    public static boolean k(int i2) {
        h();
        return i2 < 0 || i2 >= 6 || j[i2];
    }

    public static int l(int i2) {
        return i2 == 1 ? 32 : 100;
    }

    public static synchronized SharedPreferences m() {
        SharedPreferences sharedPreferences;
        synchronized (xl4.class) {
            sharedPreferences = d;
            if (sharedPreferences == null) {
                sharedPreferences = ApplicationLoader.applicationContext.getSharedPreferences("opexgram_rounding", 0);
                d = sharedPreferences;
            }
        }
        return sharedPreferences;
    }

    public static int n(int i2) {
        h();
        int[] iArr = h ? b : a;
        return iArr[Math.max(0, Math.min(iArr.length - 1, i2))];
    }

    public static void o() {
        h();
        h = false;
        i = 45;
        SharedPreferences.Editor g2 = g();
        g2.putInt("mode", h ? 1 : 0);
        g2.putInt("global", i);
        for (int i2 = 0; i2 < 6; i2++) {
            j[i2] = true;
            k[i2] = i;
            g2.putBoolean("cat_follow_" + i2, true);
            g2.putInt("cat_value_" + i2, i);
        }
        d();
        i();
    }

    public static void p() {
        for (int i2 = 0; i2 < 6; i2++) {
            l[i2] = j[i2] ? i : k[i2];
        }
    }

    public static void q(boolean z) {
        h();
        if (g == z) {
            return;
        }
        g = z;
        g().putBoolean("enabled", z);
        d();
    }

    public static void r(int i2) {
        h();
        if (i2 < 0 || i2 >= 6) {
            return;
        }
        boolean[] zArr = j;
        if (!zArr[i2]) {
            zArr[i2] = true;
            g().putBoolean("cat_follow_" + i2, true);
            d();
        }
    }

    public static void s(int i2) {
        h();
        int e2 = e(i2);
        if (i == e2) {
            return;
        }
        i = e2;
        g().putInt("global", i);
        d();
    }
}
