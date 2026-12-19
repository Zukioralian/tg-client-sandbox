package org.telegram.ui.Opexgram;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import org.telegram.messenger.AndroidUtilities;

public abstract class eh5 {
    public static final aa4 a = new aa4((byte) 6);

    public static void a(Path path, float f, float f2, float f3, float f4) {
        if (f4 >= f3) {
            path.addCircle(f, f2, f3, Path.Direction.CW);
            return;
        }
        RectF rectF = (RectF) a.get();
        rectF.set(f - f3, f2 - f3, f + f3, f2 + f3);
        path.addRoundRect(rectF, f4, f4, Path.Direction.CW);
    }

    public static float b(float f) {
        int[] iArr = ca4.k;
        ga4.a();
        return ga4.f ? f : xl4.b(f, 0);
    }

    public static boolean c() {
        xl4.h();
        if (xl4.g) {
            int[] iArr = ca4.k;
            ga4.a();
            if (!ga4.f) {
                int j = xl4.j(0);
                xl4.h();
                if (j < xl4.l(xl4.h ? 1 : 0)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void d(Canvas canvas, float f, float f2, float f3, Paint paint) {
        float b = b(f3);
        if (b >= f3) {
            canvas.drawCircle(f, f2, f3, paint);
            return;
        }
        RectF rectF = (RectF) a.get();
        rectF.set(f - f3, f2 - f3, f + f3, f2 + f3);
        canvas.drawRoundRect(rectF, b, b, paint);
    }

    public static float e() {
        return xl4.b(AndroidUtilities.dpf2(22.0f), 2) / AndroidUtilities.density;
    }

    public static int f(int i) {
        xl4.h();
        return !xl4.g ? i : g();
    }

    public static int g() {
        xl4.h();
        return !xl4.g ? AndroidUtilities.dp(10.0f) : xl4.a(4, AndroidUtilities.dp(22.0f));
    }

    public static float h(float f) {
        xl4.h();
        return !xl4.g ? f : g() / AndroidUtilities.density;
    }
}
