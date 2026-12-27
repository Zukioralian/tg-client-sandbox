package org.telegram.ui.Opexgram;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.concurrent.atomic.AtomicLong;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.Components.CubicBezierInterpolator;

public final class bl4 {
    public static final PathInterpolator t = new PathInterpolator(0.1f, 0.1f, 0.0f, 1.0f);
    public final ActionBarLayout a;
    private final Path b = new Path();
    public final RectF c = new RectF();
    public final Paint d = new Paint();
    public View e;
    public boolean f;
    public boolean g;
    public boolean h;
    public float i;
    public float j;
    public float k;
    public float l;
    public float m;
    public float n;
    public float o;
    public float p;
    public float q;
    public float r;
    public int s;

    public bl4(ActionBarLayout actionBarLayout) {
        this.a = actionBarLayout;
    }

    public static float a(float f) {
        if (f < 0.0f) {
            return 0.0f;
        }
        return Math.min(f, 1.0f);
    }

    public static boolean c() {
        if (Build.VERSION.SDK_INT < 34) {
            return false;
        }
        AtomicLong atomicLong = uf4.a;
        return uf4.i("predictive_back", true);
    }

    public static float d(float f, float f2, float f3) {
        return nv1.y(f2, f, f3, f);
    }

    public static void e(boolean z, ValueAnimator valueAnimator) {
        AtomicLong atomicLong = uf4.a;
        if (of4.h(1, 0, 1, -144355871561256L) != 1) {
            valueAnimator.setInterpolator(CubicBezierInterpolator.EmphasizedDecelerate);
            valueAnimator.setDuration(z ? 260L : 400L);
        } else {
            h53 interpolator = z ? new h53(800.0f, 0.6f, 0.0f) : new h53(380.0f, 0.8f, 0.0f);
            valueAnimator.setInterpolator(interpolator);
            valueAnimator.setDuration(Math.round(interpolator.a * 1000.0f));
        }
    }

    public final void b(Canvas canvas, View view, float f) {
        float left = view.getLeft();
        float top = view.getTop();
        float right = view.getRight();
        float bottom = view.getBottom();
        RectF rectF = this.c;
        rectF.set(left, top, right, bottom);
        this.b.rewind();
        this.b.addRoundRect(rectF, f, f, Path.Direction.CW);
        canvas.clipPath(this.b);
    }
}
