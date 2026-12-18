package org.telegram.ui.Opexgram;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.SystemClock;
import java.util.Arrays;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.R;
import org.telegram.ui.Components.CubicBezierInterpolator;

public final class ca4 {
    public static final int[] k = {
        R.string.OpexgramAvatarShapeCircle,
        R.string.OpexgramAvatarShapeSquare,
        R.string.OpexgramAvatarShapeSlanted,
        R.string.OpexgramAvatarShapeArch,
        R.string.OpexgramAvatarShapeFan,
        R.string.OpexgramAvatarShapeArrow,
        R.string.OpexgramAvatarShapeSemicircle,
        R.string.OpexgramAvatarShapeOval,
        R.string.OpexgramAvatarShapePill,
        R.string.OpexgramAvatarShapeTriangle,
        R.string.OpexgramAvatarShapeDiamond,
        R.string.OpexgramAvatarShapeClamShell,
        R.string.OpexgramAvatarShapePentagon,
        R.string.OpexgramAvatarShapeGem,
        R.string.OpexgramAvatarShapeVerySunny,
        R.string.OpexgramAvatarShapeSunny,
        R.string.OpexgramAvatarShapeCookie4,
        R.string.OpexgramAvatarShapeCookie6,
        R.string.OpexgramAvatarShapeCookie7,
        R.string.OpexgramAvatarShapeCookie9,
        R.string.OpexgramAvatarShapeCookie12,
        R.string.OpexgramAvatarShapeGhostish,
        R.string.OpexgramAvatarShapeClover4,
        R.string.OpexgramAvatarShapeClover8,
        R.string.OpexgramAvatarShapeBurst,
        R.string.OpexgramAvatarShapeSoftBurst,
        R.string.OpexgramAvatarShapeBoom,
        R.string.OpexgramAvatarShapeFlower,
        R.string.OpexgramAvatarShapePuffy,
        R.string.OpexgramAvatarShapePuffyDiamond,
        R.string.OpexgramAvatarShapePixelCircle,
        R.string.OpexgramAvatarShapeBun,
        R.string.OpexgramAvatarShapeHeart,
        R.string.OpexgramAvatarShapeSoftBoom,
        R.string.OpexgramAvatarShapePixelTriangle
    };
    public static final float[] l = new float[720];
    public static final float[] m = new float[720];
    public static final aa4 n;
    public static final aa4 o;
    public static final Paint p;
    public static final aa4 q;
    public static final aa4 r;
    public static final aa4 s;
    public final float[] a = new float[720];
    public final float[] b;
    private final Path c = new Path();
    public final Paint d;
    public int e;
    public int f;
    public long g;
    public int h;
    public long i;
    public boolean j;

    static {
        for (int i = 0; i < 720; i++) {
            double d = i * 0.008726646259971648d;
            l[i] = (float) Math.cos(d);
            m[i] = (float) Math.sin(d);
        }
        n = new aa4((byte) 0);
        o = new aa4((byte) 1);
        Paint paint = new Paint(1);
        p = paint;
        paint.setColor(-16777216);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        q = new aa4((byte) 2);
        r = new aa4((byte) 3);
        s = new aa4((byte) 4);
    }

    public ca4(int i) {
        float[] fArr = new float[720];
        this.b = fArr;
        Paint paint = new Paint(1);
        this.d = paint;
        this.e = 0;
        this.h = 1;
        this.f = i;
        paint.setColor(-16777216);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        System.arraycopy(f53.a(this.e), 0, fArr, 0, 720);
        g(false);
    }

    public static int b(Canvas canvas, float f, float f2, float f3, float f4) {
        Rect rect = (Rect) n.get();
        if (canvas.getClipBounds(rect)) {
            f = Math.max(f, rect.left);
            f2 = Math.max(f2, rect.top);
            f3 = Math.min(f3, rect.right);
            f4 = Math.min(f4, rect.bottom);
        }
        float f5 = f;
        float f6 = f2;
        return canvas.saveLayer(f5, f6, Math.max(f5, f3), Math.max(f6, f4), null);
    }

    public static boolean e(Canvas canvas, RectF rectF, int i, Paint paint) {
        Path k2 = k(rectF, i);
        if (k2 == null) {
            return false;
        }
        canvas.drawPath(k2, paint);
        return true;
    }

    public static boolean f(RectF rectF) {
        float width = rectF.width();
        float height = rectF.height();
        float min = Math.min(width, height);
        return min >= ((float) AndroidUtilities.dp(8.0f)) && Math.abs(width - height) <= min * 0.12f;
    }

    public static int i(int i) {
        return f53.k(i) ? k[i] : R.string.OpexgramAvatarShapeCircle;
    }

    public static Path k(RectF rectF, int i) {
        float min = Math.min(rectF.width(), rectF.height()) / 2.0f;
        if (min <= 0.0f) {
            return null;
        }
        Matrix matrix = (Matrix) r.get();
        matrix.setScale(min, min);
        matrix.postTranslate(rectF.centerX(), rectF.centerY());
        Path path = (Path) q.get();
        path.rewind();
        ba4 ba4Var = (ba4) o.get();
        ga4.a();
        long j = ga4.i;
        if (ba4Var.b != j) {
            ba4Var.b = j;
            ba4Var.a.clear();
        }
        Path path2 = (Path) ba4Var.a.get(i);
        if (path2 == null) {
            path2 = new Path();
            f53.d(path2, ga4.g(i), 0.0f, 0.0f, 1.0f);
            ba4Var.a.put(i, path2);
        }
        path2.transform(matrix, path);
        return path;
    }

    public static boolean n(float f) {
        ga4.a();
        return ga4.f && f > 0.01f;
    }

    public static void o(Path path, float[] fArr, float f, float f2, float f3, float f4, float f5, int i) {
        path.rewind();
        path.setFillType(Path.FillType.WINDING);
        float min = Math.min(360.0f, Math.abs(f5));
        float f6 = f5 < 0.0f ? f4 - min : f4;
        int max = Math.max(1, Math.round((min / 360.0f) * (720.0f / i)));
        double radians = Math.toRadians(min / max);
        double radians2 = Math.toRadians(f6);
        float cos = (float) Math.cos(radians2);
        double d = 6.283185307179586d;
        double d2 = (radians2 / 6.283185307179586d) * 720.0d;
        int round = ((int) Math.round(d2)) % 720;
        if (round < 0) {
            round += 720;
        }
        float a = yz4.A(fArr[round], cos, f, f2);
        float sin = (float) Math.sin(radians2);
        int round2 = ((int) Math.round(d2)) % 720;
        if (round2 < 0) {
            round2 += 720;
        }
        path.moveTo(a, yz4.A(fArr[round2], sin, f, f3));
        int i2 = 1;
        while (i2 <= max) {
            double d3 = (i2 * radians) + radians2;
            float cos2 = (float) Math.cos(d3);
            double d4 = (d3 / d) * 720.0d;
            int round3 = ((int) Math.round(d4)) % 720;
            if (round3 < 0) {
                round3 += 720;
            }
            float a2 = yz4.A(fArr[round3], cos2, f, f2);
            float sin2 = (float) Math.sin(d3);
            int round4 = ((int) Math.round(d4)) % 720;
            if (round4 < 0) {
                round4 += 720;
            }
            path.lineTo(a2, yz4.A(fArr[round4], sin2, f, f3));
            i2++;
            d = 6.283185307179586d;
        }
        if (min >= 359.99f) {
            path.close();
        }
    }

    public final Path a(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        float h = h();
        float f9 = f3 - f;
        float f10 = f4 - f2;
        l(f9, f10, f5, f6, h);
        int g = f53.g(Math.max(f9, f10) / 2.0f, this.e);
        if (h < 1.0f) {
            g = Math.min(g, this.h);
        }
        o(this.c, this.a, 1.0f, (f + f3) / 2.0f, (f2 + f4) / 2.0f, f7, f8, g);
        return this.c;
    }

    public final void c(float f) {
        float[] a = f53.a(this.e);
        for (int i = 0; i < 720; i++) {
            this.a[i] = f >= 1.0f ? a[i] : AndroidUtilities.lerp(this.b[i], a[i], f);
        }
    }

    public final void d(Canvas canvas, int i, float f, float f2, float f3, float f4, float f5, float f6) {
        Path j = j(f, f2, f3, f4, f5, f6);
        j.setFillType(Path.FillType.INVERSE_WINDING);
        canvas.drawPath(j, this.d);
        j.setFillType(Path.FillType.WINDING);
        canvas.restoreToCount(i);
    }

    public final void g(boolean z) {
        ga4.a();
        long j = ga4.i;
        if (this.i == j) {
            return;
        }
        this.i = j;
        m(ga4.g(this.f), z);
    }

    public final float h() {
        if (this.g == 0) {
            this.j = false;
            return 1.0f;
        }
        float elapsedRealtime = SystemClock.elapsedRealtime() - this.g;
        if (elapsedRealtime < 420.0f) {
            this.j = true;
            return CubicBezierInterpolator.EASE_OUT_QUINT.getInterpolation(elapsedRealtime / 420.0f);
        }
        this.g = 0L;
        this.j = false;
        return 1.0f;
    }

    public final Path j(float f, float f2, float f3, float f4, float f5, float f6) {
        ca4 ca4Var;
        int i;
        float f7 = f3 - f;
        float f8 = f4 - f2;
        float h = h();
        if (h < 1.0f || f6 < 1.0f || f7 <= 0.0f || Math.abs(f7 - f8) > 0.5f) {
            ca4Var = this;
            ca4Var.l(f7, f8, f5, f6, h);
            if (f6 >= 1.0f) {
                i = f53.g(Math.max(f7, f8) / 2.0f, ca4Var.e);
                if (h < 1.0f) {
                    i = Math.min(i, ca4Var.h);
                }
            } else {
                i = 1;
            }
            f53.c(ca4Var.c, ca4Var.a, (f + f3) / 2.0f, (f2 + f4) / 2.0f, 0.0d, i);
        } else {
            f53.d(this.c, this.e, (f + f3) / 2.0f, (f2 + f4) / 2.0f, Math.min(f7, f8) / 2.0f);
            ca4Var = this;
        }
        ca4Var.c.setFillType(Path.FillType.WINDING);
        return ca4Var.c;
    }

    public final void l(float f, float f2, float f3, float f4, float f5) {
        float f6 = f / 2.0f;
        float f7 = f2 / 2.0f;
        float max = Math.max(0.0f, Math.min(f3, Math.min(f6, f7)));
        c(f5);
        float[] fArr = this.a;
        if (f6 <= 0.0f || f7 <= 0.0f) {
            Arrays.fill(fArr, 0.0f);
            return;
        }
        for (int i = 0; i < 720; i++) {
            float f8 = l[i];
            float f9 = m[i];
            float f10 = f7 * f8;
            float f11 = f6 * f9;
            float sqrt = ((fArr[i] * f6) * f7) / ((float) Math.sqrt((f11 * f11) + (f10 * f10)));
            if (f4 < 1.0f) {
                float abs = Math.abs(f8);
                float abs2 = Math.abs(f9);
                float f12 = abs > 1.0E-4f ? f6 / abs : Float.MAX_VALUE;
                if (abs2 > 1.0E-4f) {
                    f12 = Math.min(f12, f7 / abs2);
                }
                float f13 = f6 - max;
                float f14 = f7 - max;
                if (Math.abs(f12 * f8) > f13 && Math.abs(f12 * f9) > f14) {
                    float signum = Math.signum(f8) * f13;
                    float signum2 = Math.signum(f9) * f14;
                    float dot = (f9 * signum2) + (f8 * signum);
                    f12 = dot + ((float) Math.sqrt(Math.max(0.0f, (max * max) + ((dot * dot) - ((signum2 * signum2) + (signum * signum))))));
                }
                sqrt = AndroidUtilities.lerp(f12, sqrt, f4);
            }
            fArr[i] = sqrt;
        }
    }

    public final void m(int i, boolean z) {
        if (this.e == i) {
            return;
        }
        float[] fArr = this.b;
        if (z) {
            c(h());
            System.arraycopy(this.a, 0, fArr, 0, 720);
            this.h = this.g == 0 ? f53.h(this.e) : Math.min(this.h, f53.h(this.e));
            this.g = SystemClock.elapsedRealtime();
        } else {
            System.arraycopy(f53.a(i), 0, fArr, 0, 720);
            this.g = 0L;
        }
        this.e = i;
    }
}
