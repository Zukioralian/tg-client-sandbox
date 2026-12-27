package org.telegram.ui.Opexgram;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.SweepGradient;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.view.RoundedCorner;
import android.view.View;
import android.view.WindowInsets;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.WeakHashMap;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.SharedConfig;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.CubicBezierInterpolator;

public final class d52 extends Drawable {
    public static final float[] I = {2.0f, 2.0f, 3.0f, 3.0f, 3.0f, 4.0f, 4.0f, 5.0f, 5.0f, 6.0f};
    public static final float[] J = {0.9f, 0.5f, 0.36f, 0.27f, 0.2f, 0.15f, 0.11f, 0.08f, 0.05f, 0.03f};
    public static final WeakHashMap K = new WeakHashMap();
    public int A;
    public boolean B;
    public long C;
    public long D;
    public long E;
    public boolean F;
    public int G;
    public float H;
    public final WeakReference a;
    public final c52 b;
    public final Paint c;
    public final int[] d;
    public final int[] e;
    public final int[] f;
    public final float[] g;
    public final Matrix h;
    public final RectF i;
    public final RectF j;
    public final RectF k;
    public final float[] l;
    public final float[] m;
    public final mn1 n;
    public final b52 o;
    public SweepGradient p;
    public wv0 q;
    public Paint r;
    public int s;
    public int t;
    public int u;
    public float v;
    public int w;
    public float x;
    public float y;
    public float z;

    public d52(View view) {
        Paint paint = new Paint(1);
        this.c = paint;
        this.d = new int[4];
        this.e = new int[5];
        this.f = new int[25];
        this.g = new float[25];
        this.h = new Matrix();
        this.i = new RectF();
        this.j = new RectF();
        this.k = new RectF();
        this.l = new float[8];
        this.m = new float[8];
        this.n = new mn1((Object) this, (byte) 24);
        this.o = new b52(this, (byte) 0);
        this.a = new WeakReference(view);
        float[] fArr = fh4.a;
        c52 b = (Build.VERSION.SDK_INT < 33 || SharedConfig.getDevicePerformanceClass() == 0) ? null : c52.b();
        this.b = b;
        if (b != null) {
            paint.setShader(b.a);
        } else {
            paint.setStyle(Paint.Style.STROKE);
        }
    }

    public final void a() {
        View view = (View) this.a.get();
        WindowInsets rootWindowInsets = view == null ? null : view.getRootWindowInsets();
        if (rootWindowInsets != null) {
            this.G = l77.h(view, rootWindowInsets).a.f(8).d;
        }
    }

    public final void b() {
        if (this.A != 1) {
            this.p = new SweepGradient(this.t / 2.0f, this.u / 2.0f, this.e, (float[]) null);
            return;
        }
        int i = 0;
        while (true) {
            int[] iArr = this.f;
            float[] fArr = this.g;
            if (i >= 25) {
                this.p = new SweepGradient(this.t / 2.0f, this.u / 2.0f, iArr, fArr);
                return;
            }
            float f = i / 24.0f;
            fArr[i] = f;
            float f2 = 4.0f * f;
            int i2 = (int) f2;
            int[] iArr2 = this.d;
            int f3 = cw0.f(f2 - i2, iArr2[i2 % 4], iArr2[(i2 + 1) % 4]);
            float min = Math.min(Math.abs(f - 0.25f), Math.abs(f - 0.75f)) / 0.12f;
            iArr[i] = cw0.o(f3, (int) rq5.C((float) Math.exp((-min) * min), 0.78f, 0.22f, 255.0f));
            i++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x00d8  */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void draw(Canvas canvas) {
        float w;
        float f;
        int i;
        Paint paint;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        int i2;
        View view = (View) this.a.get();
        if (view == null || !this.F) {
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        long j = this.E;
        long min = j == 0 ? 16L : Math.min(64L, uptimeMillis - j);
        this.E = uptimeMillis;
        int i3 = this.w;
        float f8 = this.x;
        float f9 = 0.0f;
        if (i3 > 0) {
            w = nv1.u(min, 450.0f, f8, 1.0f);
        } else {
            w = nv1.w(min, this.B ? 320L : (this.A != 2 || this.q == null) ? 650L : 1000L, f8, 0.0f);
        }
        this.x = w;
        if (w <= 0.0f && this.w == 0) {
            view.post(this.n);
            return;
        }
        int width = view.getWidth();
        int height = view.getHeight();
        int i4 = this.t;
        c52 c52Var = this.b;
        RectF rectF = this.i;
        RectF rectF2 = this.j;
        if (width == i4 && height == this.u) {
            i = 0;
        } else {
            this.t = width;
            this.u = height;
            if (Build.VERSION.SDK_INT >= 31) {
                WindowInsets rootWindowInsets = view.getRootWindowInsets();
                RoundedCorner roundedCorner = rootWindowInsets == null ? null : rootWindowInsets.getRoundedCorner(0);
                if (roundedCorner != null) {
                    f = roundedCorner.getRadius();
                    this.v = f;
                    setBounds(0, 0, width, height);
                    float dp = AndroidUtilities.dp(20.0f);
                    float f10 = 3.5f * dp;
                    float f11 = width;
                    float f12 = height;
                    rectF.set(0.0f, 0.0f, f11, f12);
                    i = 0;
                    rectF2.set(f10, f10, f11 - f10, f12 - f10);
                    Arrays.fill(this.l, this.v);
                    Arrays.fill(this.m, Math.max(0.0f, this.v - f10));
                    if (c52Var == null) {
                        c52Var.d(f11, f12, this.v, dp);
                    } else {
                        b();
                    }
                }
            }
            f = 0.0f;
            this.v = f;
            setBounds(0, 0, width, height);
            float dp2 = AndroidUtilities.dp(20.0f);
            float f102 = 3.5f * dp2;
            float f112 = width;
            float f122 = height;
            rectF.set(0.0f, 0.0f, f112, f122);
            i = 0;
            rectF2.set(f102, f102, f112 - f102, f122 - f102);
            Arrays.fill(this.l, this.v);
            Arrays.fill(this.m, Math.max(0.0f, this.v - f102));
            if (c52Var == null) {
            }
        }
        if (this.t > 0 && this.u > 0) {
            float interpolation = CubicBezierInterpolator.EASE_OUT.getInterpolation(this.x);
            float clamp = this.B ? Utilities.clamp(1.0f - (this.x / this.z), 1.0f, 0.0f) : 0.0f;
            float f13 = (uptimeMillis - this.C) / 1000.0f;
            int i5 = this.A;
            if (i5 != 2 || this.q == null) {
                float f14 = clamp;
                Paint paint2 = this.c;
                if (c52Var == null) {
                    float f15 = this.y;
                    if (this.p != null) {
                        float C = i5 == 1 ? rq5.C(f15, 0.42f, 0.16f, 360.0f) : 36.0f;
                        Matrix matrix = this.h;
                        matrix.setRotate(f13 * C, this.t / 2.0f, this.u / 2.0f);
                        this.p.setLocalMatrix(matrix);
                        paint2.setShader(this.p);
                        float sin = (((float) Math.sin(f13 * 2.1f)) * 0.12f) + 0.88f;
                        float max = Math.max(1.0f - f14, 0.04f);
                        float C2 = rq5.C(interpolation, 0.65f, 0.35f, max);
                        float f16 = (f15 * 0.3f) + 1.0f;
                        float sqrt = (float) Math.sqrt(f14);
                        if (sqrt > 0.01f) {
                            if (this.r == null) {
                                Paint paint3 = new Paint(1);
                                this.r = paint3;
                                paint3.setStyle(Paint.Style.STROKE);
                            }
                            this.r.setColor(this.s);
                            paint = this.r;
                        } else {
                            paint = null;
                        }
                        int i6 = i;
                        float f17 = 0.0f;
                        while (i6 < 10) {
                            float dp3 = AndroidUtilities.dp(I[i6]) * (i6 == 0 ? max : C2);
                            float f18 = (dp3 / 2.0f) + f17;
                            float max2 = Math.max(0.0f, this.v - f18);
                            int i7 = i6;
                            float min2 = Math.min(1.0f, J[i6] * f16) * 255.0f * interpolation * sin;
                            float f19 = f16;
                            float f20 = sin;
                            RectF rectF3 = this.k;
                            rectF3.set(f18, f18, this.t - f18, this.u - f18);
                            paint2.setStrokeWidth(dp3);
                            paint2.setAlpha((int) ((1.0f - sqrt) * min2));
                            canvas.drawRoundRect(rectF3, max2, max2, paint2);
                            if (paint != null) {
                                paint.setStrokeWidth(dp3);
                                paint.setAlpha((int) (min2 * sqrt));
                                canvas.drawRoundRect(rectF3, max2, max2, paint);
                            }
                            f17 += dp3;
                            i6 = i7 + 1;
                            f16 = f19;
                            sin = f20;
                        }
                    }
                } else if (rectF2.width() > 0.0f && rectF2.height() > 0.0f) {
                    this.b.c(canvas, paint2, rectF, this.l, rectF2, this.m, f13, interpolation, this.y, f14, this.A == 1 ? 1.0f : 0.0f);
                }
            } else {
                float f21 = this.H;
                this.H = nv1.y(1.0f, (float) Math.exp((-min) / 90.0f), this.G - f21, f21);
                float clamp2 = 1.0f - Utilities.clamp((uptimeMillis - this.C) / 800.0f, 1.0f, 0.0f);
                float f22 = clamp;
                wv0 wv0Var = this.q;
                int i8 = this.t;
                int i9 = this.u;
                float f23 = this.v;
                float f24 = i9 - this.H;
                float f25 = this.y;
                float f26 = this.D == 0 ? -1.0f : (uptimeMillis - this.D) / 1000.0f;
                float b = nv1.b(clamp2, clamp2, clamp2, 1.0f);
                Paint paint4 = (Paint) wv0Var.b;
                float f27 = 0.5f;
                if (f26 < 0.0f) {
                    f4 = (interpolation * 0.7f) + 0.3f;
                    f2 = 0.15f;
                    f5 = 1.0f;
                    f3 = 0.0f;
                } else {
                    float f28 = f26 - 0.15f;
                    f2 = 0.15f;
                    float exp = (float) Math.exp(((-f28) * f28) / 0.02f);
                    f3 = 0.0f;
                    float clamp3 = Utilities.clamp(f26, 1.0f, 0.0f);
                    float f29 = ((3.0f - (clamp3 * 2.0f)) * clamp3 * clamp3 * 0.5f) + 1.0f;
                    f9 = exp;
                    f4 = f29;
                    f5 = 1.0f;
                }
                float max3 = Math.max(f5 - f22, f3) * f4;
                if (((a52) wv0Var.a) != null) {
                    ((a52) wv0Var.a).c(canvas, paint4, i8, i9, f23, f24, AndroidUtilities.dpf2(36.0f) + (AndroidUtilities.dpf2(((100.0f * f25) + 150.0f) * 1.6f) * max3), f13, interpolation, f25, f22, f26, b);
                } else {
                    float f30 = f13;
                    RadialGradient[] radialGradientArr = (RadialGradient[]) wv0Var.d;
                    if (radialGradientArr[i] != null && max3 > 0.0f) {
                        float f31 = (0.8f * f25) + 1.0f;
                        float dpf2 = AndroidUtilities.dpf2((f25 * 100.0f) + 150.0f) * max3;
                        float min3 = Math.min(1.0f, ((f9 * 0.35f) + 1.0f) * interpolation);
                        float f32 = i8;
                        float f33 = f32 / 2.0f;
                        float dpf22 = (AndroidUtilities.dpf2(90.0f) + f33) * b;
                        paint4.setColorFilter(f22 > 0.5f ? (PorterDuffColorFilter) wv0Var.e : null);
                        int i10 = i;
                        while (i10 < 3) {
                            float f34 = f27;
                            wv0Var = wv0Var;
                            wv0Var.f(canvas, radialGradientArr[(i10 + 2) % radialGradientArr.length], ((wv0.c((f30 * f31 * 0.02f * (i10 % 2 == 0 ? 1.0f : -1.0f)) + wv0.c((0.618034f * i10) + 0.2f)) * 0.7f) + f2) * f32, f24, Math.min(dpf22, AndroidUtilities.dpf2(150.0f)), rq5.C((((float) Math.sin((i10 * 2.3f) + (0.6f * f30 * f31))) * f27) + f27, f34, 1.0f, dpf2), 0.22f * min3);
                            i10++;
                            dpf2 = dpf2;
                            dpf22 = dpf22;
                            f32 = f32;
                            min3 = min3;
                            f27 = f34;
                            f30 = f30;
                            f2 = f2;
                            b = b;
                        }
                        float f35 = min3;
                        float f36 = b;
                        float f37 = f2;
                        float f38 = dpf2;
                        float f39 = f30;
                        float f40 = f27;
                        float f41 = f32;
                        float f42 = dpf22;
                        float f43 = 0.4f;
                        wv0Var.f(canvas, radialGradientArr[i], f33, f24, Math.min(f42, 1.3f * f33), rq5.C(max3, 0.4f, 0.6f, AndroidUtilities.dpf2(30.0f)), f35 * 0.6f);
                        float dpf23 = AndroidUtilities.dpf2(40.0f);
                        int i11 = i;
                        while (i11 < 10) {
                            float c = wv0.c(i11 * 0.618034f);
                            float c2 = (((dpf23 * 2.0f) + f41) * wv0.c(((f39 * f31) * (((wv0.c(7.31f * c) * 0.012f) + 0.01f) * (i11 % 2 == 0 ? 1.0f : -1.0f))) + c)) - dpf23;
                            if (Math.abs(c2 - f33) > f42) {
                                i2 = i11;
                                f6 = f43;
                                f7 = f42;
                            } else {
                                f6 = f43;
                                f7 = f42;
                                float sin2 = ((((float) Math.sin((i11 * 2.1f) + (1.2f * f39 * f31))) * f40) + f40) * 0.3f;
                                i2 = i11;
                                wv0Var.f(canvas, radialGradientArr[i11 % radialGradientArr.length], c2, f24, AndroidUtilities.dpf2((wv0.c(c * 3.3f) * 26.0f) + 28.0f), rq5.C((((float) Math.sin(((f39 * 0.6f) * f31) - (c2 / AndroidUtilities.dpf2(60.0f)))) * f40) + f40, 0.25f, 0.45f + sin2, f38), (sin2 + 0.35f) * f35);
                            }
                            i11 = i2 + 1;
                            f42 = f7;
                            f43 = f6;
                        }
                        float C3 = rq5.C((float) Math.sin(f39 * 2.4f * f31), f37, f40, Utilities.clamp((f36 - 0.6f) / f43, 1.0f, 0.0f) * f35);
                        float dpf24 = (AndroidUtilities.dpf2(80.0f) + f38) * 2.2f;
                        wv0Var.f(canvas, radialGradientArr[1], 0.0f, f24, AndroidUtilities.dpf2(14.0f), dpf24, C3);
                        wv0Var.f(canvas, radialGradientArr[2], f41, f24, AndroidUtilities.dpf2(14.0f), dpf24, C3);
                        paint4.setColorFilter(null);
                    }
                }
            }
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
