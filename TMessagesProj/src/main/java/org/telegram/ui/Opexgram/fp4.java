package org.telegram.ui.Opexgram;
import android.content.SharedPreferences;
import java.util.concurrent.atomic.AtomicLong;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ApplicationLoader;

public abstract class fp4 {
    public static final int[] a;
    public static final int[] b;
    public static final int[] c;
    public static final String[] d;
    public static final boolean[] e;
    public static final String[] f;
    public static final int[] g;
    public static final int[] h;
    public static final AtomicLong i;
    public static SharedPreferences j;
    public static SharedPreferences.Editor k;
    public static volatile boolean l;
    public static volatile ep4 m;
    public static final boolean[] n;
    public static final int[] o;
    public static final tf4 p;

    static {
        a = new int[]{180, 300, 450, 650};
        b = new int[]{3, 5, 8, 12};
        c = new int[]{12, 25, 45, 70};
        d = new String[]{"enabled", "blur", "slide", "scale", "rotate", "ghosts", "particles", "haptic", "caret", "blink", "liquid", "selection", "trail"};
        boolean[] zArr = {true, true, true, false, false, true, true, false, true, true, false, true, false};
        e = zArr;
        f = new String[]{"speed", "curve", "style", "amount", "caret_pace", "caret_shape", "caret_tint", "scope"};
        g = new int[]{4, 6, 5, 4, 4, 5, 3, 2};
        int[] iArr = {1, 0, 0, 1, 1, 0, 0, 0};
        h = iArr;
        i = new AtomicLong(1L);
        n = (boolean[]) zArr.clone();
        o = (int[]) iArr.clone();
        p = new tf4((byte) 17);
    }

    public static int a(String str) {
        int i2 = 0;
        while (true) {
            String[] strArr = f;
            if (i2 >= strArr.length) {
                i2 = -1;
                break;
            }
            if (strArr[i2].equals(str)) {
                break;
            }
            i2++;
        }
        if (i2 < 0) {
            return 0;
        }
        c();
        return o[i2];
    }

    public static synchronized SharedPreferences.Editor b() {
        SharedPreferences.Editor editor;
        synchronized (fp4.class) {
            editor = k;
            if (editor == null) {
                editor = f().edit();
                k = editor;
            }
        }
        return editor;
    }

    public static void c() {
        if (l) {
            return;
        }
        synchronized (fp4.class) {
            if (l) {
                return;
            }
            try {
                SharedPreferences f2 = f();
                int i2 = 0;
                while (true) {
                    String[] strArr = d;
                    if (i2 >= strArr.length) {
                        break;
                    }
                    n[i2] = f2.getBoolean(strArr[i2], e[i2]);
                    i2++;
                }
                int i3 = 0;
                while (true) {
                    String[] strArr2 = f;
                    if (i3 >= strArr2.length) {
                        break;
                    }
                    o[i3] = Math.max(0, Math.min(g[i3] - 1, f2.getInt(strArr2[i3], h[i3])));
                    i3++;
                }
                if (f2.contains("send_burst")) {
                    f2.edit().remove("send_burst").apply();
                }
                l = true;
            } catch (Throwable unused) {
            }
        }
    }

    public static boolean d(String str) {
        int i2 = 0;
        while (true) {
            String[] strArr = d;
            if (i2 >= strArr.length) {
                i2 = -1;
                break;
            }
            if (strArr[i2].equals(str)) {
                break;
            }
            i2++;
        }
        if (i2 < 0) {
            return false;
        }
        c();
        return n[i2];
    }

    public static synchronized void e() {
        synchronized (fp4.class) {
            AndroidUtilities.cancelRunOnUIThread(p);
            SharedPreferences.Editor editor = k;
            if (editor != null) {
                editor.apply();
                k = null;
            }
        }
    }

    public static synchronized SharedPreferences f() {
        SharedPreferences sharedPreferences;
        synchronized (fp4.class) {
            sharedPreferences = j;
            if (sharedPreferences == null) {
                sharedPreferences = ApplicationLoader.applicationContext.getSharedPreferences("opexgram_text_animation", 0);
                j = sharedPreferences;
            }
        }
        return sharedPreferences;
    }

    public static void g() {
        c();
        synchronized (fp4.class) {
            System.arraycopy(e, 0, n, 0, d.length);
            System.arraycopy(h, 0, o, 0, f.length);
            k = null;
        }
        try {
            f().edit().clear().apply();
        } catch (Throwable unused) {
        }
        i.incrementAndGet();
    }
}
