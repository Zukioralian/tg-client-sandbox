package org.telegram.ui.Opexgram;
import android.content.SharedPreferences;
import org.telegram.messenger.ApplicationLoader;

public abstract class ga4 {
    public static final String[] a;
    public static final int[] b;
    public static final int[] c;
    public static final int[] d;
    public static volatile boolean e;
    public static volatile boolean f;
    public static volatile boolean g;
    public static final int[] h;
    public static volatile long i;

    static {
        a = new String[]{"shape_user", "shape_bot", "shape_group", "shape_channel", "shape_forum"};
        b = new int[]{25, 19, 12, 8, 15, 16, 7, 0, 25, 1, 11, 9, 10, 17, 20, 22, 24, 3, 4, 13};
        c = new int[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 33, 27, 28, 29, 30, 34, 31, 32};
        d = new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 33, 27, 28, 29, 30, 34, 31, 32};
        h = new int[5];
        i = 1L;
        int i2 = 0;
        while (true) {
            int[] iArr = h;
            if (i2 >= iArr.length) {
                return;
            }
            iArr[i2] = 1;
            i2++;
        }
    }

    public static void a() {
        Exception e = null;
        if (e) {
            return;
        }
        synchronized (ga4.class) {
            if (e) {
                return;
            }
            try {
                int i2 = 0;
                SharedPreferences sharedPreferences = ApplicationLoader.applicationContext.getSharedPreferences("opexgram_avatar_shape", 0);
                int i3 = sharedPreferences.getInt("version", 1);
                int c2 = sharedPreferences.contains("shape") ? c(sharedPreferences.getInt("shape", 0), i3) : 0;
                f = sharedPreferences.contains("enabled") ? sharedPreferences.getBoolean("enabled", false) : c2 != 0;
                g = sharedPreferences.getBoolean("everywhere", false);
                int h2 = h(c2);
                SharedPreferences.Editor edit = sharedPreferences.edit();
                while (true) {
                    int[] iArr = h;
                    if (i2 >= iArr.length) {
                        break;
                    }
                    String[] strArr = a;
                    int h3 = h(sharedPreferences.contains(strArr[i2]) ? c(sharedPreferences.getInt(strArr[i2], h2), i3) : h2);
                    iArr[i2] = h3;
                    edit.putInt(strArr[i2], h3);
                    i2++;
                }
                e = true;
                edit.putInt("version", 3).putBoolean("enabled", f).putBoolean("everywhere", g).apply();
            } catch (Throwable unused) {
            }
        }
    }

    public static boolean b() {
        a();
        return f && g;
    }

    public static int c(int i2, int i3) {
        if (i3 < 2) {
            if (i2 >= 0) {
                int[] iArr = b;
                if (i2 < iArr.length) {
                    return iArr[i2];
                }
            }
            return 1;
        }
        if (i3 >= 3) {
            return i2;
        }
        if (i2 >= 0) {
            int[] iArr2 = c;
            if (i2 < iArr2.length) {
                return iArr2[i2];
            }
        }
        return 1;
    }

    public static void d(boolean z) {
        a();
        if (f != z) {
            f = z;
            i++;
            try {
                ApplicationLoader.applicationContext.getSharedPreferences("opexgram_avatar_shape", 0).edit().putBoolean("enabled", z).apply();
            } catch (Throwable unused) {
            }
        }
    }

    public static void e(boolean z) {
        a();
        if (g != z) {
            g = z;
            i++;
            try {
                ApplicationLoader.applicationContext.getSharedPreferences("opexgram_avatar_shape", 0).edit().putBoolean("everywhere", z).apply();
            } catch (Throwable unused) {
            }
        }
    }

    public static void f(int i2, int i3) {
        int h2;
        a();
        if (i2 >= 0) {
            int[] iArr = h;
            if (i2 >= iArr.length || iArr[i2] == (h2 = h(i3))) {
                return;
            }
            iArr[i2] = h2;
            i++;
            try {
                ApplicationLoader.applicationContext.getSharedPreferences("opexgram_avatar_shape", 0).edit().putInt(a[i2], h2).apply();
            } catch (Throwable unused) {
            }
        }
    }

    public static int g(int i2) {
        a();
        int[] iArr = h;
        if (i2 < 0 || i2 >= iArr.length) {
            i2 = 0;
        }
        return iArr[i2];
    }

    public static int h(int i2) {
        for (int i3 : d) {
            if (i3 == i2) {
                return i2;
            }
        }
        return 1;
    }
}
