package org.telegram.ui.Opexgram;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.ui.Components.CubicBezierInterpolator;

public final class v43 extends Drawable {
    public final Paint a;
    public final Paint b;
    private final Path c;
    public final float[] d;
    public float e;
    public int f;
    public int g;
    public float h;
    public float i;
    public final float j;
    public long k;

    public v43(float f) {
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        this.c = new Path();
        this.d = new float[720];
        this.f = -1;
        this.h = 1.0f;
        this.j = 1.0f;
        this.k = -1L;
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint2.setStyle(style);
        this.e = f;
        this.f = -1;
    }

    public final void a(Canvas canvas, float f, float f2, float f3) {
        float f4;
        float f5;
        float sin;
        if (this.e <= 0.0f || this.h <= 0.0f) {
            return;
        }
        if (this.k < 0) {
            this.k = SystemClock.elapsedRealtime();
        }
        float f6 = this.e;
        float f7 = (f6 / 2.0f) * f3;
        int[] iArr = f53.a;
        int[] iArr2 = f6 >= ((float) AndroidUtilities.dp(24.0f)) ? f53.a : f6 >= ((float) AndroidUtilities.dp(16.0f)) ? f53.b : f53.c;
        long max = Math.max(0L, (long) ((SystemClock.elapsedRealtime() - this.k) * this.j));
        int i = this.g;
        if (i != 0) {
            Paint paint = this.b;
            paint.setColor(i);
            paint.setAlpha((int) (Color.alpha(this.g) * this.h));
            f4 = f;
            f5 = f2;
            canvas.drawCircle(f4, f5, 1.2631578f * f7, paint);
        } else {
            f4 = f;
            f5 = f2;
        }
        long step = max / 650;
        int length = (int) (step % iArr2.length);
        float[] e = f53.e(iArr2[length]);
        int i2 = length + 1;
        float[] e2 = f53.e(iArr2[i2 % iArr2.length]);
        float f8 = (max % 650) / 1000.0f;
        CubicBezierInterpolator cubicBezierInterpolator = x43.a;
        if (f8 <= 0.0f) {
            sin = 0.0f;
        } else {
            double d = f8;
            double d2 = 11.313708498984761d * d;
            sin = (float) (1.0d - (((Math.sin(d2) * 0.7499999999999999d) + Math.cos(d2)) * Math.exp((-8.48528137423857d) * d)));
        }
        int i3 = 0;
        while (i3 < 720) {
            this.d[i3] = AndroidUtilities.lerp(e[i3], e2[i3], sin) * f7;
            i3++;
            max = max;
        }
        f53.c(this.c, this.d, f4, f5, Math.toRadians(this.i + (((max % 4666) * 360.0f) / 4666.0f) + (((step % 4) + sin) * 90.0f)), Math.min(f53.g(f7, iArr2[length]), f53.g(f7, iArr2[i2 % iArr2.length])));
        int i4 = this.f;
        Paint paint2 = this.a;
        paint2.setColor(i4);
        paint2.setAlpha((int) (Color.alpha(this.f) * this.h));
        canvas.drawPath(this.c, paint2);
    }

    public final void b(float f) {
        if (this.e == f) {
            return;
        }
        this.e = f;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        a(canvas, bounds.centerX(), bounds.centerY(), 1.0f);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        int i = this.g;
        float f = this.e;
        if (i != 0) {
            f *= 1.2631578f;
        }
        return (int) f;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.h = i / 255.0f;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.a.setColorFilter(colorFilter);
        this.b.setColorFilter(colorFilter);
    }

    public v43() {
        this(AndroidUtilities.dp(38.0f));
    }
}
