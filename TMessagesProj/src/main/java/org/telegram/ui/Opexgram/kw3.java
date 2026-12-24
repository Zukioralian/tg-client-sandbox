package org.telegram.ui.Opexgram;

import org.telegram.messenger.R;
import android.R;
import android.app.WallpaperColors;
import android.app.WallpaperManager;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Build;
import java.lang.reflect.Array;
import java.util.WeakHashMap;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.BuildVars;
import org.telegram.messenger.FileLog;

public abstract class kw3 {
    public static int[] c;
    public static int[] d;
    public static int[] e;
    public static int[] f;
    public static int[] g;
    public static int[] h;
    public static int[] i;
    public static boolean k;
    public static final int[][] l;
    public static final int[] a = {0, 10, 20, 30, 40, 50, 60, 70, 80, 90, 95, 99, 100};
    public static final WeakHashMap b = new WeakHashMap();
    public static int j = -10006364;

    static {
        l = Build.VERSION.SDK_INT >= 31 ? new int[][]{new int[]{R.color.system_accent1_1000, R.color.system_accent1_900, R.color.system_accent1_800, R.color.system_accent1_700, R.color.system_accent1_600, R.color.system_accent1_500, R.color.system_accent1_400, R.color.system_accent1_300, R.color.system_accent1_200, R.color.system_accent1_100, R.color.system_accent1_50, R.color.system_accent1_10, R.color.system_accent1_0}, new int[]{R.color.system_accent2_1000, R.color.system_accent2_900, R.color.system_accent2_800, R.color.system_accent2_700, R.color.system_accent2_600, R.color.system_accent2_500, R.color.system_accent2_400, R.color.system_accent2_300, R.color.system_accent2_200, R.color.system_accent2_100, R.color.system_accent2_50, R.color.system_accent2_10, R.color.system_accent2_0}, new int[]{R.color.system_accent3_1000, R.color.system_accent3_900, R.color.system_accent3_800, R.color.system_accent3_700, R.color.system_accent3_600, R.color.system_accent3_500, R.color.system_accent3_400, R.color.system_accent3_300, R.color.system_accent3_200, R.color.system_accent3_100, R.color.system_accent3_50, R.color.system_accent3_10, R.color.system_accent3_0}, new int[]{R.color.system_neutral1_1000, R.color.system_neutral1_900, R.color.system_neutral1_800, R.color.system_neutral1_700, R.color.system_neutral1_600, R.color.system_neutral1_500, R.color.system_neutral1_400, R.color.system_neutral1_300, R.color.system_neutral1_200, R.color.system_neutral1_100, R.color.system_neutral1_50, R.color.system_neutral1_10, R.color.system_neutral1_0}, new int[]{R.color.system_neutral2_1000, R.color.system_neutral2_900, R.color.system_neutral2_800, R.color.system_neutral2_700, R.color.system_neutral2_600, R.color.system_neutral2_500, R.color.system_neutral2_400, R.color.system_neutral2_300, R.color.system_neutral2_200, R.color.system_neutral2_100, R.color.system_neutral2_50, R.color.system_neutral2_10, R.color.system_neutral2_0}} : (int[][]) Array.newInstance((Class<?>) Integer.TYPE, 5, 0);
    }

    public static synchronized int a(int i2) {
        int g2;
        synchronized (kw3.class) {
            e();
            g2 = g(i2, c);
        }
        return g2;
    }

    public static synchronized int b(int i2) {
        int g2;
        synchronized (kw3.class) {
            e();
            g2 = g(i2, d);
        }
        return g2;
    }

    public static synchronized int c(int i2) {
        int g2;
        synchronized (kw3.class) {
            e();
            g2 = g(i2, e);
        }
        return g2;
    }

    public static int[] d(double d2, double d3) {
        jw3 jw3Var = new jw3(d2, d3);
        int[] iArr = new int[13];
        int i2 = 0;
        while (true) {
            int[] iArr2 = a;
            if (i2 >= 13) {
                WeakHashMap weakHashMap = b;
                synchronized (weakHashMap) {
                    weakHashMap.put(iArr, jw3Var);
                }
                return iArr;
            }
            int i3 = iArr2[i2];
            int[] iArr3 = jw3Var.c;
            int i4 = iArr3[i3];
            if (i4 == 0) {
                i4 = hw3.g(jw3Var.a, jw3Var.b, i3);
                iArr3[i3] = i4;
            }
            iArr[i2] = i4;
            i2++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void e() {
        boolean z;
        int i2;
        double[] e2;
        WallpaperManager wallpaperManager;
        WallpaperColors wallpaperColors;
        Context context = ApplicationLoader.applicationContext;
        if (c != null && (!k || context == null)) {
            return;
        }
        k = context == null;
        if (context != null && Build.VERSION.SDK_INT >= 31) {
            try {
                Resources resources = context.getResources();
                c = m(resources, 0);
                d = m(resources, 1);
                e = m(resources, 2);
                f = m(resources, 3);
                g = m(resources, 4);
                j = g(40, c);
                z = true;
            } catch (Throwable th) {
                FileLog.e(th);
                c = null;
            }
            if (c == null) {
                if (context != null && Build.VERSION.SDK_INT >= 27) {
                    try {
                        wallpaperManager = WallpaperManager.getInstance(context);
                    } catch (Throwable th2) {
                        FileLog.e(th2);
                    }
                    if (wallpaperManager != null && (wallpaperColors = wallpaperManager.getWallpaperColors(1)) != null && wallpaperColors.getPrimaryColor() != null) {
                        i2 = wallpaperColors.getPrimaryColor().toArgb() | (-16777216);
                        j = i2;
                        e2 = hw3.e(i2);
                        if (e2[1] < 5.0d) {
                            e2 = hw3.e(-10006364);
                            j = -10006364;
                        }
                        double d2 = e2[2];
                        c = d(d2, Math.max(e2[1], 48.0d));
                        d = d(d2, 16.0d);
                        e = d((60.0d + d2) % 360.0d, 24.0d);
                        f = d(d2, 4.0d);
                        g = d(d2, 8.0d);
                    }
                }
                i2 = -10006364;
                j = i2;
                e2 = hw3.e(i2);
                if (e2[1] < 5.0d) {
                }
                double d22 = e2[2];
                c = d(d22, Math.max(e2[1], 48.0d));
                d = d(d22, 16.0d);
                e = d((60.0d + d22) % 360.0d, 24.0d);
                f = d(d22, 4.0d);
                g = d(d22, 8.0d);
            }
            int g2 = g(40, c);
            h = d(hw3.e(zd2.d(hw3.g(25.0d, 84.0d, 40.0d), g2))[2], 84.0d);
            i = d(hw3.e(zd2.d(-11751600, g2))[2], hw3.e(-11751600)[1]);
            if (BuildVars.LOGS_ENABLED) {
                return;
            }
            FileLog.d(String.format("monet palette loaded, seed = #%08X, system = %s", Integer.valueOf(j), Boolean.valueOf(z)));
            return;
        }
        z = false;
        if (c == null) {
        }
        int g22 = g(40, c);
        h = d(hw3.e(zd2.d(hw3.g(25.0d, 84.0d, 40.0d), g22))[2], 84.0d);
        i = d(hw3.e(zd2.d(-11751600, g22))[2], hw3.e(-11751600)[1]);
        if (BuildVars.LOGS_ENABLED) {
        }
    }

    public static synchronized int f(int i2) {
        int g2;
        synchronized (kw3.class) {
            e();
            g2 = g(i2, h);
        }
        return g2;
    }

    public static int g(int i2, int[] iArr) {
        if (iArr == null) {
            return -16777216;
        }
        int length = iArr.length;
        int[] iArr2 = a;
        if (length != 13) {
            return -16777216;
        }
        WeakHashMap weakHashMap = b;
        synchronized (weakHashMap) {
            jw3 jw3Var = (jw3) weakHashMap.get(iArr);
            if (jw3Var != null) {
                int max = Math.max(0, Math.min(100, i2));
                int[] iArr3 = jw3Var.c;
                int i3 = iArr3[max];
                if (i3 == 0) {
                    i3 = hw3.g(jw3Var.a, jw3Var.b, max);
                    iArr3[max] = i3;
                }
                return i3;
            }
            if (i2 <= iArr2[0]) {
                return iArr[0];
            }
            if (i2 >= iArr2[12]) {
                return iArr[12];
            }
            for (int i4 = 1; i4 <= 12; i4++) {
                int[] iArr4 = a;
                int i5 = iArr4[i4];
                if (i2 <= i5) {
                    int i6 = i4 - 1;
                    int i7 = iArr4[i6];
                    if (i2 == i5) {
                        return iArr[i4];
                    }
                    return cw0.f((i2 - i7) / (i5 - i7), iArr[i6], iArr[i4]);
                }
            }
            return iArr[12];
        }
    }

    public static double h(double d2) {
        return d2 > 0.008856451679035631d ? Math.cbrt(d2) : (d2 * 7.787037037037037d) + 0.13793103448275862d;
    }

    public static double i(double d2) {
        return d2 > 0.20689655172413793d ? d2 * d2 * d2 : (d2 - 0.13793103448275862d) * 0.12841854934601665d;
    }

    public static int j(double d2, double d3, double d4, boolean z) {
        double d5 = (d2 + 16.0d) / 116.0d;
        double d6 = d5 - (d4 / 200.0d);
        double i2 = i((d3 / 500.0d) + d5) * 0.95047d;
        double i3 = i(d5) * 1.0d;
        double i4 = i(d6) * 1.08883d;
        double d7 = ((-0.4985314d) * i4) + ((-1.5371385d) * i3) + (3.2404542d * i2);
        double d8 = (0.041556d * i4) + (1.8760108d * i3) + ((-0.969266d) * i2);
        double d9 = i4 * 1.0572252d;
        double d10 = d9 + (i3 * (-0.2040259d)) + (i2 * 0.0556434d);
        if (z && (l(d7) || l(d8) || l(d10))) {
            return 0;
        }
        return Color.argb(255, q(d7), q(d8), q(d10));
    }

    public static synchronized int k(int i2) {
        int g2;
        synchronized (kw3.class) {
            e();
            g2 = g(i2, g);
        }
        return g2;
    }

    public static boolean l(double d2) {
        return d2 < -1.0E-4d || d2 > 1.0001d;
    }

    public static int[] m(Resources resources, int i2) {
        int[] iArr = l[i2];
        int[] iArr2 = new int[13];
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr2[i3] = resources.getColor(iArr[i3], null) | (-16777216);
        }
        return iArr2;
    }

    public static double[] n(int i2) {
        double p = p(Color.red(i2) / 255.0d);
        double p2 = p(Color.green(i2) / 255.0d);
        double p3 = p(Color.blue(i2) / 255.0d);
        double d2 = (0.1804375d * p3) + (0.3575761d * p2) + (0.4124564d * p);
        double d3 = (0.072175d * p3) + (0.7151522d * p2) + (0.2126729d * p);
        double d4 = (p3 * 0.9503041d) + (p2 * 0.119192d) + (p * 0.0193339d);
        double h2 = h(d2 / 0.95047d);
        double h3 = h(d3 / 1.0d);
        double d5 = (116.0d * h3) - 16.0d;
        double d6 = (h2 - h3) * 500.0d;
        double h4 = (h3 - h(d4 / 1.08883d)) * 200.0d;
        double degrees = Math.toDegrees(Math.atan2(h4, d6));
        if (degrees < 0.0d) {
            degrees += 360.0d;
        }
        return new double[]{d5, Math.sqrt((h4 * h4) + (d6 * d6)), degrees};
    }

    public static synchronized int o(int i2) {
        int g2;
        synchronized (kw3.class) {
            e();
            g2 = g(i2, i);
        }
        return g2;
    }

    public static double p(double d2) {
        return d2 <= 0.04045d ? d2 / 12.92d : Math.pow((d2 + 0.055d) / 1.055d, 2.4d);
    }

    public static int q(double d2) {
        return Math.max(0, Math.min(255, (int) Math.round((d2 <= 0.0031308d ? d2 * 12.92d : (Math.pow(d2, 0.4166666666666667d) * 1.055d) - 0.055d) * 255.0d)));
    }
}
