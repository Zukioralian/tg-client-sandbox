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

public final class e53 extends Drawable {
    public final Paint a;
    private final Path b;
    public final float[] c;
    public final float[] d;
    public int e;
    public float f;
    public float g;
    public int h;
    public long i;
    public int j;
    public short k;
    public boolean l;
    public float m;
    public float n;
    public long o;
    public boolean p;

    public e53(int i, int i2) {
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Path();
        this.c = new float[720];
        float[] fArr = new float[720];
        this.d = fArr;
        this.e = -1;
        this.f = 1.0f;
        this.g = 1.0f;
        this.h = 0;
        this.j = 1;
        this.k = (short) 400;
        this.m = 14000.0f;
        paint.setStyle(Paint.Style.FILL);
        this.h = i;
        this.e = i2;
        System.arraycopy(f53.e(i), 0, fArr, 0, 720);
    }

    public final float[] a(float f) {
        float[] e = f53.e(this.h);
        int i = 0;
        while (true) {
            float[] fArr = this.c;
            if (i >= 720) {
                return fArr;
            }
            fArr[i] = f >= 1.0f ? e[i] : AndroidUtilities.lerp(this.d[i], e[i], f);
            i++;
        }
    }

    public final void b(Canvas canvas, float f, float f2, float f3) {
        Paint paint = this.a;
        float f4 = this.g * f3;
        if (f4 <= 0.0f || this.f <= 0.0f) {
            this.p = false;
            return;
        }
        float c = c();
        double radians = Math.toRadians(d(SystemClock.elapsedRealtime()));
        if (c >= 1.0f) {
            Path path = this.b;
            int i = this.h;
            float[] fArr = f53.i;
            if (fArr == null) {
                f53.b();
                fArr = f53.i;
            }
            float f5 = f4 / fArr[f53.k(i) ? i : 0];
            if (radians == 0.0d) {
                f53.d(path, i, f, f2, f5);
            } else {
                float[][] fArr2 = f53.h;
                if (fArr2 == null) {
                    f53.b();
                    fArr2 = f53.h;
                }
                if (!f53.k(i)) {
                    i = 0;
                }
                float[] fArr3 = fArr2[i];
                float cos = ((float) Math.cos(radians)) * f5;
                float sin = ((float) Math.sin(radians)) * f5;
                path.rewind();
                float f6 = fArr3[0];
                float f7 = fArr3[1];
                path.moveTo(((f6 * cos) + f) - (f7 * sin), (f7 * cos) + (f6 * sin) + f2);
                int i2 = 2;
                while (true) {
                    int i3 = i2 + 5;
                    if (i3 >= fArr3.length) {
                        break;
                    }
                    float f8 = fArr3[i2];
                    float f9 = fArr3[i2 + 1];
                    float f10 = ((f8 * cos) + f) - (f9 * sin);
                    float f11 = (f9 * cos) + (f8 * sin) + f2;
                    float f12 = fArr3[i2 + 2];
                    float f13 = fArr3[i2 + 3];
                    float f14 = ((f12 * cos) + f) - (f13 * sin);
                    float f15 = (f13 * cos) + (f12 * sin) + f2;
                    float f16 = fArr3[i2 + 4];
                    float f17 = fArr3[i3];
                    path.cubicTo(f10, f11, f14, f15, ((f16 * cos) + f) - (f17 * sin), (f17 * cos) + (f16 * sin) + f2);
                    i2 += 6;
                }
                path.close();
            }
        } else {
            float[] a = a(c);
            int min = Math.min(f53.g(f4, this.h), this.j);
            for (int i4 = 0; i4 < 720; i4++) {
                a[i4] = a[i4] * f4;
            }
            f53.c(this.b, a, f, f2, radians, min);
        }
        paint.setColor(this.e);
        paint.setAlpha((int) (Color.alpha(this.e) * this.f));
        canvas.drawPath(this.b, paint);
        boolean z = this.l || c < 1.0f;
        this.p = z;
        if (z) {
            invalidateSelf();
        }
    }

    public final float c() {
        if (this.i == 0 || this.k <= 0) {
            return 1.0f;
        }
        float elapsedRealtime = SystemClock.elapsedRealtime() - this.i;
        float f = this.k;
        if (elapsedRealtime < f) {
            return CubicBezierInterpolator.EASE_OUT_QUINT.getInterpolation(elapsedRealtime / f);
        }
        return 1.0f;
    }

    public final float d(long j) {
        if (this.l) {
            float f = this.m;
            if (f > 0.0f) {
                return ((((j - this.o) % f) * 360.0f) / f) + this.n;
            }
        }
        return this.n;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        b(canvas, bounds.centerX(), bounds.centerY(), Math.min(bounds.width(), bounds.height()) / 2.0f);
    }

    public final void e(int i) {
        if (this.e != i) {
            this.e = i;
            invalidateSelf();
        }
    }

    public final void f(int i, boolean z) {
        if (this.h == i) {
            return;
        }
        float[] fArr = this.d;
        if (!z || this.k <= 0) {
            System.arraycopy(f53.e(i), 0, fArr, 0, 720);
            this.i = 0L;
        } else {
            float c = c();
            System.arraycopy(a(c), 0, fArr, 0, 720);
            this.j = c >= 1.0f ? f53.h(this.h) : Math.min(this.j, f53.h(this.h));
            this.i = SystemClock.elapsedRealtime();
        }
        this.h = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.f = i / 255.0f;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.a.setColorFilter(colorFilter);
    }
}
