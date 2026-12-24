package org.telegram.ui.Opexgram;
import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LiteMode;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.MonetTheme;
import org.telegram.ui.ActionBar.Theme;

public abstract class fh4 {
    public static int e;
    public static y43 f;
    public static final float[] a = {0.0f, 55.0f, 115.0f, 175.0f};
    public static final float[] b = {0.0f, 18.0f, -14.0f, 8.0f};
    public static final float[] c = {0.0f, -0.12f, 0.05f, -0.05f};
    public static final int[] d = new int[2];
    public static final RectF g = new RectF();

    public static boolean a() {
        SharedPreferences sharedPreferences = p74.a;
        if (p74.h("fx") && LiteMode.isEnabled(ConnectionsManager.RequestFlagSmallDownload)) {
            return Build.VERSION.SDK_INT < 26 || ValueAnimator.areAnimatorsEnabled();
        }
        return false;
    }

    public static eh4 b(View view, Theme.ResourcesProvider resourcesProvider) {
        Exception e = null;
        int i;
        int[] iArr;
        if (view == null || !a()) {
            eh4 eh4Var = new eh4(null, null, 0);
            eh4Var.h = true;
            return eh4Var;
        }
        int color = Theme.getColor(Theme.key_featuredStickers_addButton, resourcesProvider);
        boolean isDark = resourcesProvider != null ? resourcesProvider.isDark() : Theme.isCurrentThemeDark();
        try {
            i = p74.n().getInt("fx_colors", 0);
        } catch (Throwable unused) {
            i = 0;
        }
        byte b2 = 2;
        if (i == 1) {
            int currentVariant = MonetTheme.currentVariant();
            y43 y43Var = fk7.a;
            if (currentVariant < 0) {
                int i2 = color | (-16777216);
                y43 y43Var2 = f;
                if (y43Var2 == null || e != i2) {
                    int[] iArr2 = kw3.a;
                    double[] e2 = hw3.e(i2);
                    double d2 = e2[1];
                    wv0 wv0Var = d2 >= 8.0d ? new wv0(e2[2], d2) : null;
                    if (wv0Var != null) {
                        y43Var = wv0Var;
                    }
                    f = y43Var;
                    e = i2;
                } else {
                    y43Var = y43Var2;
                }
            }
            int i3 = isDark ? 75 : 55;
            int i4 = i3 - 15;
            iArr = new int[]{y43Var.b(0, i3), y43Var.b(0, i4), y43Var.b(2, i3), y43Var.b(2, i4)};
        } else {
            float[] fArr = new float[3];
            Color.colorToHSV(color, fArr);
            float f2 = fArr[1];
            float f3 = f2 < 0.15f ? 215.0f : fArr[0];
            float clamp = Utilities.clamp(f2, 0.85f, 0.7f);
            int[] iArr3 = new int[4];
            for (int i5 = 0; i5 < 4; i5++) {
                fArr[0] = (a[i5] + f3) % 360.0f;
                fArr[1] = clamp;
                fArr[2] = isDark ? 1.0f : 0.95f;
                iArr3[i5] = Color.HSVToColor(fArr);
            }
            iArr = iArr3;
        }
        eh4 eh4Var2 = new eh4(view, iArr, Theme.getColor(Theme.key_color_red, resourcesProvider));
        AndroidUtilities.runOnUIThread(eh4Var2.d, 180000L);
        if (view.isAttachedToWindow()) {
            eh4Var2.a();
            return eh4Var2;
        }
        ja0 ja0Var = new ja0(eh4Var2, b2);
        eh4Var2.e = ja0Var;
        view.addOnAttachStateChangeListener(ja0Var);
        return eh4Var2;
    }
}
