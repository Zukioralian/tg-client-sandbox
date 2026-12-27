package org.telegram.ui.Opexgram;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.util.LongSparseArray;
import android.util.SparseIntArray;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.ui.ActionBar.Theme;

public abstract class uh4 {
    public static int[] c;
    public static int d;
    public static boolean f;
    public static boolean g;
    public static double h;
    public static double i;
    public static double j;
    public static final LongSparseArray a = new LongSparseArray();
    public static final SparseIntArray b = new SparseIntArray();
    public static int e = -1;
    public static int k = 255;

    public static int a(int i2, int i3, int i4, int i5) {
        vh4.a();
        int i6 = vh4.c;
        if (i6 == 0) {
            return i2;
        }
        if (i6 != 1) {
            return d(i2, i3);
        }
        synchronized (uh4.class) {
            if (Color.alpha(i2) == 0) {
                return i2;
            }
            b();
            if (f) {
                i4 = i5;
            }
            int[] iArr = c;
            return (((Color.alpha(i2) * k) / 255) << 24) | ((iArr == null ? kw3.a(i4) : kw3.g((int) Math.round(i4 + j), iArr)) & 16777215);
        }
    }

    public static void b() {
        int color;
        int[] d2;
        double d3;
        vh4.a();
        int i2 = vh4.d;
        if (i2 == 1) {
            color = Theme.getColor(Theme.key_windowBackgroundWhiteBlueIcon) | (-16777216);
        } else if (i2 != 2) {
            color = kw3.a(40);
        } else {
            vh4.a();
            color = vh4.e;
        }
        boolean isCurrentThemeDark = Theme.isCurrentThemeDark();
        if (g && i2 == e && color == d && isCurrentThemeDark == f) {
            return;
        }
        e = i2;
        d = color;
        f = isCurrentThemeDark;
        boolean z = i2 == 2;
        k = z ? Color.alpha(color) : 255;
        if (z) {
            int[] iArr = kw3.a;
            double[] e2 = hw3.e(color);
            c = kw3.d(e2[2], e2[1]);
            d3 = kw3.n(color)[0] - (isCurrentThemeDark ? 65 : 47);
            j = d3;
        } else {
            if (i2 == 0) {
                d2 = null;
            } else {
                int[] iArr2 = kw3.a;
                double[] e3 = hw3.e(color);
                if (e3[1] < 5.0d) {
                    e3 = hw3.e(-10006364);
                }
                d2 = kw3.d(e3[2], Math.max(e3[1], 48.0d));
            }
            c = d2;
            d3 = 0.0d;
            j = 0.0d;
        }
        int[] iArr3 = c;
        double[] n = kw3.n(iArr3 == null ? kw3.a(50) : kw3.g((int) Math.round(50.0d + d3), iArr3));
        h = n[2];
        i = n[1];
        a.clear();
        g = true;
    }

    public static int c(int i2, int i3) {
        return f() ? Theme.getColor(Theme.key_chats_actionIcon) : n(i2, i3);
    }

    public static synchronized int d(int i2, int i3) {
        double d2;
        int j2;
        synchronized (uh4.class) {
            if (Color.alpha(i2) == 0) {
                return i2;
            }
            b();
            long j3 = (i3 << 32) | (i2 & 4294967295L);
            Integer num = (Integer) a.get(j3);
            if (num != null) {
                return num.intValue();
            }
            double[] n = kw3.n(i2);
            if (i < 5.0d) {
                d2 = 0.0d;
            } else {
                d2 = ((((h - kw3.n(i3)[2]) + 540.0d) % 360.0d) - 180.0d) * 0.550000011920929d;
            }
            double d3 = (n[2] + d2) % 360.0d;
            if (d3 < 0.0d) {
                d3 += 360.0d;
            }
            double d4 = n[1];
            double d5 = ((i - d4) * 0.3499999940395355d) + d4;
            double d6 = n[0];
            double radians = Math.toRadians(d3);
            while (true) {
                if (d5 <= 0.0d) {
                    j2 = kw3.j(d6, 0.0d, 0.0d, false);
                    break;
                }
                j2 = kw3.j(d6, Math.cos(radians) * d5, Math.sin(radians) * d5, true);
                if (j2 != 0) {
                    break;
                }
                d5 -= 0.5d;
            }
            int alpha = (((Color.alpha(i2) * k) / 255) << 24) | (j2 & 16777215);
            a.put(j3, Integer.valueOf(alpha));
            return alpha;
        }
    }

    public static synchronized void e() {
        synchronized (uh4.class) {
            g = false;
            c = null;
            a.clear();
            b.clear();
        }
    }

    public static boolean f() {
        if (!Theme.isCurrentThemeMonet()) {
            return false;
        }
        vh4.a();
        int i2 = vh4.c;
        if (i2 != 0) {
            if (i2 == 1) {
                vh4.a();
                if (vh4.d != 0) {
                }
            }
            return false;
        }
        return true;
    }

    public static int g(Theme.ResourcesProvider resourcesProvider) {
        if (Theme.isCurrentThemeMonet(resourcesProvider)) {
            return Theme.getColor(Theme.key_chats_actionIcon, resourcesProvider);
        }
        return -1;
    }

    public static PorterDuffColorFilter h(Theme.ResourcesProvider resourcesProvider) {
        if (Theme.isCurrentThemeMonet(resourcesProvider)) {
            return new PorterDuffColorFilter(g(resourcesProvider), PorterDuff.Mode.SRC_IN);
        }
        return null;
    }

    public static int i(int i2) {
        int i3;
        if (!Theme.isCurrentThemeMonet()) {
            return AndroidUtilities.computePerceivedBrightness(i2) > 0.721f ? -15066598 : -1;
        }
        int o = cw0.o(i2, 255);
        synchronized (uh4.class) {
            SparseIntArray sparseIntArray = b;
            int indexOfKey = sparseIntArray.indexOfKey(o);
            if (indexOfKey >= 0) {
                i3 = sparseIntArray.valueAt(indexOfKey);
            } else {
                if (sparseIntArray.size() >= 64) {
                    sparseIntArray.clear();
                }
                double[] e2 = hw3.e(o);
                int g2 = hw3.g(e2[2], e2[1], 20.0d);
                sparseIntArray.put(o, g2);
                i3 = g2;
            }
            double g3 = cw0.g(i3, o);
            double g4 = cw0.g(-1, o);
            if (Theme.isCurrentThemeDark()) {
                return (g3 >= 3.0d || g3 >= g4) ? i3 : -1;
            }
            if (g4 < 3.0d && g4 < g3) {
                return i3;
            }
            return -1;
        }
    }

    public static int j(int i2) {
        vh4.a();
        if (vh4.c == 0) {
            return Theme.getColor(i2, (Theme.ResourcesProvider) null);
        }
        int i3 = Theme.getDefaultColors()[i2];
        return a(i3, i3, 52, 70);
    }

    public static PorterDuffColorFilter k() {
        int i2 = Theme.getDefaultColors()[Theme.key_premiumGradient2];
        vh4.a();
        int c2 = vh4.c == 0 ? c(i2, i2) : n(i2, i2);
        if (c2 == -1) {
            return null;
        }
        return new PorterDuffColorFilter(c2, PorterDuff.Mode.SRC_IN);
    }

    public static int l(int i2) {
        boolean z = i2 == Theme.key_premiumStarGradient1;
        if (z || i2 == Theme.key_premiumStarGradient2) {
            vh4.a();
            if (vh4.c != 0) {
                return z ? a(-4826625, -4826625, 52, 70) : a(-10388225, -4826625, 42, 60);
            }
        }
        return Theme.getColor(i2);
    }

    public static int m(int i2) {
        return f() ? Theme.getColor(Theme.key_chats_actionBackground) : a(i2, i2, 47, 65);
    }

    public static int n(int i2, int i3) {
        vh4.a();
        if (vh4.c == 0) {
            return -1;
        }
        return i(cw0.k(cw0.f(0.5f, a(i2, i2, 52, 70), a(i3, i2, 42, 60)), Theme.getColor(Theme.key_windowBackgroundWhite)));
    }
}
