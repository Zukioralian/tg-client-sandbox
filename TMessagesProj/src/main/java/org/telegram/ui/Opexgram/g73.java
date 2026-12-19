package org.telegram.ui.Opexgram;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.concurrent.atomic.AtomicLong;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.SharedConfig;
import org.telegram.ui.ActionBar.Theme;

public abstract class g73 {
    public static int h;
    public static final int[] a = {10, 12};
    public static final int[] b = {22, 28};
    public static final int[] c = {4, 4};
    public static final int[] d = {4, 5};
    public static final int[] e = {3, 3};
    private static final Path f = new Path();
    public static final float[] g = new float[8];
    public static final float[] i = {8.0f, 4.0f, 2.0f, 2.0f};
    public static final float[] j = {6.0f, 4.0f, 0.0f, 3.0f};
    public static final float[] k = {4.0f, 12.0f, 0.0f, 3.0f};
    public static final float[] l = {2.0f, 16.0f, 0.0f, 2.0f};
    public static final float[] m = {20.0f, 0.0f, 0.0f, 16.0f};
    public static final float[] n = {0.0f, 3.0f, 0.0f, 2.5f};
    public static final float[] o = {0.0f, 32.0f, 0.0f, 24.0f};
    public static final float[] p = {4.0f, 4.0f, 0.0f, 0.0f};

    public static void a(Canvas canvas, RectF rectF, float f2, float f3, boolean z, Paint paint) {
        float min = Math.min(rectF.height(), rectF.width()) / 2.0f;
        if (min <= 0.0f) {
            return;
        }
        float height = rectF.height() / 2.0f;
        if (!z) {
            canvas.drawRoundRect(rectF, height, height, paint);
            return;
        }
        float min2 = Math.min(height, AndroidUtilities.dpf2(2.0f));
        float min3 = Math.min(min, rectF.left <= f2 + 0.5f ? height : min2);
        if (rectF.right < f3 - 0.5f) {
            height = min2;
        }
        float min4 = Math.min(min, height);
        if (min3 == min4) {
            canvas.drawRoundRect(rectF, min3, min3, paint);
            return;
        }
        float[] fArr = g;
        fArr[7] = min3;
        fArr[6] = min3;
        fArr[1] = min3;
        fArr[0] = min3;
        fArr[5] = min4;
        fArr[4] = min4;
        fArr[3] = min4;
        fArr[2] = min4;
        Path path = f;
        path.rewind();
        path.addRoundRect(rectF, fArr, Path.Direction.CW);
        canvas.drawPath(path, paint);
    }

    public static boolean b() {
        return SharedConfig.foldersStyle == 1;
    }

    public static boolean c() {
        return g() != 0;
    }

    public static boolean d() {
        return g() == 1;
    }

    public static boolean e() {
        return g() == 2;
    }

    public static int f(Theme.ResourcesProvider resourcesProvider) {
        return cw0.f(e() ? 0.18f : 0.14f, e() ? cw0.f(0.07f, Theme.getColor(Theme.key_windowBackgroundWhite, resourcesProvider), Theme.getColor(Theme.key_windowBackgroundWhiteBlackText, resourcesProvider)) : cw0.f(0.55f, Theme.getColor(Theme.key_windowBackgroundWhite, resourcesProvider), Theme.getColor(Theme.key_windowBackgroundGray, resourcesProvider)), Theme.getColor(Theme.key_glass_tabSelected, resourcesProvider));
    }

    public static int g() {
        int i2 = SharedConfig.md3NavigationStyle;
        if (i2 < 0 || i2 >= 3) {
            return 0;
        }
        return i2;
    }

    public static int h(int i2, int i3) {
        return d() ? i2 : (i2 - i3) - AndroidUtilities.dp(o());
    }

    public static int i(int i2, int i3) {
        return (i2 - i3) - AndroidUtilities.dp(o() + n());
    }

    public static int j() {
        if (!k()) {
            return o() + n();
        }
        return m() + (e() ? 12 : 14) + l();
    }

    public static boolean k() {
        if (!e()) {
            return false;
        }
        AtomicLong atomicLong = uf4.a;
        return uf4.i("main_tabs_fab_inline", true);
    }

    public static int l() {
        if (k()) {
            return (((n() - m()) / 2) + o()) - (e() ? 12 : 14);
        }
        return o() + n();
    }

    public static int m() {
        return e() ? 64 : 48;
    }

    public static int n() {
        return (e() || d()) ? 64 : 56;
    }

    public static int o() {
        if (e()) {
            return 12;
        }
        return d() ? 0 : 8;
    }

    public static int p() {
        int n2 = n() / 2;
        if (e()) {
            return n2;
        }
        if (d()) {
            return 0;
        }
        AtomicLong atomicLong = uf4.a;
        return Math.min(n2, of4.h(28, 0, 28, -139949235115560L));
    }

    public static int q() {
        return n() + (o() << 1);
    }

    public static int r(int i2) {
        if (!e() || h <= 0) {
            return i2;
        }
        if (!k()) {
            return Math.min(i2, h);
        }
        int dp = AndroidUtilities.dp(64.0f);
        return Math.min(i2, h + dp + Math.max(AndroidUtilities.dp(12.0f), Math.min(AndroidUtilities.dp(80.0f), ((i2 - h) - dp) / 2)));
    }

    public static int s(int i2) {
        return Theme.isCurrentThemeMonet() ? uh4.i(i2) : AndroidUtilities.computePerceivedBrightness(i2) > 0.721f ? -16777216 : -1;
    }

    public static float t() {
        return Math.max(0, Math.min(40, SharedConfig.md3PlayerWaveSpeed));
    }

    public static boolean u(int i2) {
        return i2 >= 0 && i2 < 4 && n[i2] > 0.0f;
    }

    public static int v(int i2) {
        return SharedConfig.md3Controls ? Math.max(i2, (int) Math.max(uf4.H(uf4.M()), uf4.N())) : i2;
    }

    public static int w(int i2, int i3) {
        return (v(i3) - i3) + i2;
    }

    public static int x(int i2) {
        return SharedConfig.md3Controls ? Math.max(i2, 26) : i2;
    }

    public static int y() {
        return SharedConfig.md3Controls ? 44 : 37;
    }

    public static int z(int i2) {
        return SharedConfig.md3Controls ? i2 - 7 : i2;
    }
}
