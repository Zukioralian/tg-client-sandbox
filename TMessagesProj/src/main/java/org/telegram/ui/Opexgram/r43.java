package org.telegram.ui.Opexgram;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.ui.Components.CubicBezierInterpolator;

public final class r43 {
    public final Paint a;
    public final RectF b;
    private final Path c;
    public int d;
    public float e;
    public float f;
    public float g;
    public float h;
    public float i;
    public float j;

    public r43() {
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new RectF();
        this.c = new Path();
        this.d = -1;
        this.e = -1.0f;
        this.f = 1.0f;
        this.j = -1.0f;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
    }

    public final void a(Canvas canvas, float f, float f2, float f3, float f4) {
        RectF rectF;
        float f5 = 0.0f;
        if (f3 <= 0.0f || this.f <= 0.0f) {
            return;
        }
        float f6 = this.e;
        if (f6 < 0.0f) {
            CubicBezierInterpolator cubicBezierInterpolator = x43.a;
            f6 = AndroidUtilities.dpf2(4.0f);
        }
        float min = Math.min(f6, f3);
        Paint paint = this.a;
        paint.setStrokeWidth(min);
        RectF rectF2 = this.b;
        rectF2.set(f - f3, f2 - f3, f + f3, f2 + f3);
        float max = Math.max((float) Math.toDegrees(min / f3), Math.max(0.0f, Math.min(1.0f, f4)) * 360.0f);
        float f7 = this.j;
        if (f7 < 0.0f) {
            CubicBezierInterpolator cubicBezierInterpolator2 = x43.a;
            f7 = AndroidUtilities.dpf2(4.0f);
        }
        float degrees = (float) Math.toDegrees((f7 + min) / f3);
        float f8 = 2.0f;
        float f9 = (360.0f - max) - (degrees * 2.0f);
        if (f9 > 0.0f) {
            int i = this.d;
            CubicBezierInterpolator cubicBezierInterpolator3 = x43.a;
            int alpha = Color.alpha(i);
            if (alpha > 0) {
                i = cw0.o(i, (int) ((alpha / 255.0f) * 76.5f));
            }
            paint.setColor(i);
            paint.setAlpha((int) (Color.alpha(i) * this.f));
            rectF = rectF2;
            canvas.drawArc(rectF, (max - 90.0f) + degrees, f9, false, paint);
        } else {
            rectF = rectF2;
        }
        paint.setColor(this.d);
        paint.setAlpha((int) (Color.alpha(this.d) * this.f));
        if (this.g <= 0.0f || this.h <= 0.0f) {
            canvas.drawArc(rectF, -90.0f, Math.min(max, 360.0f), false, paint);
            return;
        }
        Path path = this.c;
        float min2 = Math.min(max, 360.0f);
        float f10 = this.g;
        float f11 = this.h;
        float f12 = this.i;
        path.rewind();
        if (f3 > 0.0f && min2 > 0.0f) {
            float circumference = (float) (6.283185307179586d * f3);
            float max2 = circumference / Math.max(1, Math.round(circumference / Math.max(1.0f, f11)));
            int max3 = Math.max(8, Math.round(min2 / 2.0f));
            float f13 = min2 / max3;
            int i2 = 0;
            float f14 = 0.0f;
            while (i2 <= max3) {
                float f15 = f8;
                float f16 = f12;
                double radians = Math.toRadians((i2 * f13) - 90.0f);
                float sin = (((float) Math.sin(((((float) (radians * f3)) + f16) / max2) * 3.141592653589793d * 2.0d)) * f10) + f3;
                int i3 = max3;
                float f17 = f13;
                float cos = (((float) Math.cos(radians)) * sin) + f;
                float f18 = f10;
                float sin2 = (((float) Math.sin(radians)) * sin) + f2;
                if (i2 == 0) {
                    path.moveTo(cos, sin2);
                } else if (i2 == 1) {
                    path.lineTo((f5 + cos) / f15, (f14 + sin2) / f15);
                } else {
                    path.quadTo(f5, f14, (f5 + cos) / f15, (f14 + sin2) / f15);
                }
                i2++;
                f5 = cos;
                f14 = sin2;
                max3 = i3;
                f13 = f17;
                f12 = f16;
                f10 = f18;
                f8 = f15;
            }
            path.lineTo(f5, f14);
        }
        canvas.drawPath(this.c, paint);
    }
}
