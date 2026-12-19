package org.telegram.ui.Opexgram;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.CubicBezierInterpolator;

public final class rb6 {
    public float A;
    public long B;
    public long C;
    public long D;
    public boolean E;
    public float F;
    public int G;
    public float H;
    public int I;
    public long J;
    public float K;
    public int L;
    public float M;
    public float N;
    public float O;
    public float P;
    public float Q;
    public float R;
    public float S;
    public float T;
    public float U;
    public float V;
    public PorterDuffColorFilter W;
    public int X;
    public StaticLayout Y;
    public StaticLayout Z;
    public final View a;
    public int a0;
    public final Theme.ResourcesProvider b;
    public int b0;
    public int c0;
    public long d0;
    public boolean e0;
    public int f0;
    public float g0;
    public final TextPaint h;
    public final Paint i;
    public final Paint j;
    public final ArrayList k;
    public final ArrayList l;
    public final SparseArray m;
    public float[] n;
    public float[] o;
    public float[] p;
    public final h66 q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public int x;
    public float y;
    public float z;
    public final g53 c = new g53(676.0f, 0.85f, 0.001f);
    public final g53 d = new g53(784.0f, 1.0f, 0.5f);
    public final g53 e = new g53(324.0f, 1.0f, 0.004f);
    public final RectF f = new RectF();
    private final Path g = new Path();

    public rb6(View view, Theme.ResourcesProvider resourcesProvider) {
        TextPaint textPaint = new TextPaint(1);
        this.h = textPaint;
        Paint paint = new Paint(1);
        this.i = paint;
        Paint paint2 = new Paint(1);
        this.j = paint2;
        this.k = new ArrayList();
        this.l = new ArrayList();
        this.m = new SparseArray();
        this.n = new float[0];
        this.o = new float[0];
        this.p = new float[0];
        this.q = new h66(this, (byte) 11);
        this.F = AndroidUtilities.dp(40.0f);
        this.I = -1;
        this.L = 1;
        this.T = 1.0f;
        this.U = 1.0f;
        this.V = 1.0f;
        this.a0 = -1;
        this.c0 = 1;
        this.a = view;
        this.b = resourcesProvider;
        textPaint.setTextSize(AndroidUtilities.dp(14.0f));
        textPaint.setTypeface(AndroidUtilities.bold());
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint2.setStyle(style);
    }

    public final void a() {
        int i = this.f0;
        if (i <= 0) {
            i = AndroidUtilities.displaySize.y;
        }
        Theme.ResourcesProvider resourcesProvider = this.b;
        View view = this.a;
        if (resourcesProvider != null) {
            resourcesProvider.applyServiceShaderMatrix(view.getMeasuredWidth(), i, 0.0f, this.g0);
        } else {
            Theme.applyServiceShaderMatrix(view.getMeasuredWidth(), i, 0.0f, this.g0);
        }
    }

    public final void b() {
        this.a.removeCallbacks(this.q);
        this.k.clear();
        this.l.clear();
        this.Y = null;
        this.Z = null;
        this.a0 = -1;
        this.I = -1;
        this.s = false;
        this.t = false;
        this.v = false;
    }

    public final void c(boolean z) {
        int i;
        if (!this.s) {
            d();
            return;
        }
        this.s = false;
        this.t = true;
        this.u = z;
        this.x = this.G;
        this.C = System.currentTimeMillis();
        if (z) {
            this.y = this.P;
            if (this.w) {
                float[] fArr = this.o;
                i = this.x;
                this.z = fArr[i];
                this.A = this.p[i];
            } else {
                float o = o();
                int dp = AndroidUtilities.dp(40.0f) * this.L;
                int i2 = this.x;
                this.z = o + (dp * i2);
                this.A = 1.12f;
                i = i2;
            }
            this.I = i;
            this.J = this.C + 90;
        }
        this.a.invalidate();
    }

    public final void d() {
        if (this.r) {
            this.r = false;
            b();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0407  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x059f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(Canvas canvas, int i, float f) {
        int i2;
        float f2;
        int i3;
        float f3;
        boolean z;
        int i4;
        boolean z2;
        float f4;
        float f5;
        long j;
        boolean z3;
        float f6;
        float interpolation;
        float lerp;
        float lerp2;
        float f7;
        float f8;
        float dp;
        float f9;
        boolean z4;
        float f10;
        float a;
        float f11;
        float interpolation2;
        float f12;
        float f13;
        float a2;
        float f14;
        float f15;
        long j2;
        float f16;
        float f17;
        float f18;
        float interpolation3;
        int i5;
        if (j()) {
            this.f0 = i;
            this.g0 = f;
            long currentTimeMillis = System.currentTimeMillis();
            float a3 = this.D == 0 ? 0.0f : fv8.a((currentTimeMillis - r2) / 1000.0f, 0.0f, 0.05f);
            this.D = currentTimeMillis;
            float f19 = this.t ? 0.0f : 1.0f;
            int i6 = (a3 > 0.0f ? 1 : (a3 == 0.0f ? 0 : -1));
            g53 g53Var = this.e;
            float g = i6 > 0 ? g53Var.g(f19, a3, true) : g53Var.d;
            if (this.t && h(currentTimeMillis)) {
                b();
                return;
            }
            ArrayList arrayList = this.k;
            int size = arrayList.size();
            long j3 = currentTimeMillis - this.B;
            float k = k(currentTimeMillis);
            float dp2 = this.L * AndroidUtilities.dp(40.0f);
            float lerp3 = AndroidUtilities.lerp(this.Q, o(), k);
            float f20 = (!this.t || this.u) ? this.G : 0.0f;
            float f21 = g;
            if (this.s) {
                i2 = i6;
                f20 += fv8.a(this.H - this.G, -0.5f, 0.5f) * 0.3f;
            } else {
                i2 = i6;
            }
            g53 g53Var2 = this.c;
            float g2 = i2 > 0 ? g53Var2.g(f20, a3, true) : g53Var2.d;
            Theme.ResourcesProvider resourcesProvider = this.b;
            boolean z5 = resourcesProvider != null && resourcesProvider.hasGradientService();
            this.K = g2;
            int color = Theme.getColor(Theme.key_chat_serviceIcon, resourcesProvider);
            if (this.W == null || this.X != color) {
                this.X = color;
                this.W = new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN);
            }
            int i7 = size - 1;
            while (i7 >= 0) {
                boolean z6 = i7 == 0;
                boolean z7 = this.u && i7 == this.x;
                if (z6) {
                    f10 = a3;
                    z4 = z7;
                    a = 1.0f;
                    interpolation2 = 1.0f;
                    f11 = 1.0f;
                    f9 = 16.0f;
                } else {
                    f9 = 16.0f;
                    z4 = z7;
                    f10 = a3;
                    a = fv8.a((j3 - ((i7 - 1) * 25)) / 280.0f, 0.0f, 1.0f);
                    f11 = 1.0f;
                    interpolation2 = CubicBezierInterpolator.EASE_OUT_BACK.getInterpolation(a) * f21;
                }
                float f22 = i7;
                float A = yz4.A(dp2, f22, interpolation2, lerp3);
                float f23 = dp2;
                float max = (Math.max(0.0f, f11 - Math.abs(f22 - g2)) * 0.12f * k) + f11;
                if (z6) {
                    f12 = lerp3;
                    f13 = f11;
                    a2 = f13;
                } else {
                    f12 = lerp3;
                    f13 = f11;
                    a2 = fv8.a(a * 2.0f, 0.0f, f13);
                }
                if (z6) {
                    f14 = a2;
                    if (this.u) {
                        float a4 = fv8.a(f21 / 0.4f, 0.0f, 1.0f);
                        f15 = f14 * a4;
                        max = rq5.C(a4, 0.5f, 0.5f, max);
                    }
                    f15 = f14;
                } else {
                    f14 = a2;
                    float a5 = fv8.a(this.t ? f22 * interpolation2 : interpolation2, 0.0f, f13);
                    max = rq5.C(a5, 0.65f, 0.35f, max);
                    if (this.t) {
                        float a6 = fv8.a((a5 - 0.1f) / 0.6f, 0.0f, 1.0f);
                        float f24 = (3.0f - (a6 * 2.0f)) * a6 * a6 * f14;
                        if (!this.u || i7 <= (i5 = this.x)) {
                            f15 = f24;
                        } else {
                            float a7 = fv8.a(((((interpolation2 * f22) - i5) / (i7 - i5)) - 0.1f) / 0.6f, 0.0f, 1.0f);
                            f15 = (3.0f - (a7 * 2.0f)) * a7 * a7 * f24;
                        }
                    }
                    f15 = f14;
                }
                if (z4) {
                    float f25 = this.z;
                    float f26 = this.A;
                    long j4 = currentTimeMillis - this.C;
                    if (j4 < 90) {
                        interpolation3 = 1.0f - (CubicBezierInterpolator.EASE_OUT.getInterpolation(j4 / 90.0f) * 0.12f);
                        f18 = f26;
                    } else {
                        f18 = f26;
                        interpolation3 = 1.0f - ((1.0f - CubicBezierInterpolator.EASE_OUT.getInterpolation(fv8.a((j4 - 90) / 180.0f, 0.0f, 1.0f))) * 0.12f);
                    }
                    j2 = currentTimeMillis;
                    f15 = 1.0f - CubicBezierInterpolator.EASE_IN.getInterpolation(fv8.a(((j2 - this.C) - 150) / 230.0f, 0.0f, 1.0f));
                    f17 = f25;
                    max = interpolation3 * f18;
                    f16 = f15;
                } else {
                    j2 = currentTimeMillis;
                    if (z6) {
                        max = AndroidUtilities.lerp(this.U, max, k);
                        f15 *= AndroidUtilities.lerp(this.T, 1.0f, k);
                        f16 = AndroidUtilities.lerp(this.V * f15, f15, k);
                    } else {
                        f16 = f15;
                    }
                    f17 = A;
                }
                this.o[i7] = f17;
                this.p[i7] = max;
                if (f15 > 0.0f && max > 0.0f) {
                    float f27 = (this.u && i7 == this.x) ? this.y : this.P;
                    this.g.rewind();
                    float f28 = max;
                    this.g.addCircle(f27, f17, AndroidUtilities.dp(f9) * max, Path.Direction.CW);
                    g(canvas, this.g, f16, z5);
                    Drawable drawable = (Drawable) this.l.get(i7);
                    if (drawable != null) {
                        float f29 = this.n[i7] * f28;
                        float intrinsicWidth = (drawable.getIntrinsicWidth() / 2.0f) * f29;
                        float intrinsicHeight = (drawable.getIntrinsicHeight() / 2.0f) * f29;
                        drawable.setColorFilter(this.W);
                        drawable.setAlpha((int) (f15 * 255.0f));
                        drawable.setBounds((int) (f27 - intrinsicWidth), (int) (f17 - intrinsicHeight), (int) (f27 + intrinsicWidth), (int) (f17 + intrinsicHeight));
                        drawable.draw(canvas);
                    }
                }
                i7--;
                a3 = f10;
                dp2 = f23;
                lerp3 = f12;
                currentTimeMillis = j2;
            }
            float f30 = a3;
            long j5 = currentTimeMillis;
            this.w = true;
            if (this.I >= 0) {
                if (j5 >= this.J) {
                    f2 = 1.0f - (((((j5 - r5) * 14.142f) / 1000.0f) + 1.0f) * ((float) Math.exp(-r2)));
                    i3 = this.I;
                    if (i3 >= 0 && i3 < size && f2 < 0.995f && k > 0.0f) {
                        float f31 = (this.u || i3 != this.x) ? this.P : this.y;
                        float f32 = this.o[i3];
                        float f33 = this.p[i3];
                        dp = (1.0f - f2) * AndroidUtilities.dp(2.0f);
                        if (dp > 0.0f) {
                            String a8 = "paintChatActionBackground";
                            Paint paint = resourcesProvider != null ? resourcesProvider.getPaint(a8) : null;
                            if (paint == null) {
                                paint = Theme.getThemePaint(a8);
                            }
                            float dp3 = ((f2 + 1.0f) * (AndroidUtilities.dp(16.0f) * f33)) - (dp / 2.0f);
                            a();
                            int color2 = paint.getColor();
                            f3 = 0.995f;
                            Paint paint2 = this.i;
                            paint2.setColor(color2);
                            paint2.setShader(paint.getShader());
                            paint2.setStrokeWidth(dp);
                            paint2.setAlpha((int) (paint.getAlpha() * k));
                            canvas.drawCircle(f31, f32, dp3, paint2);
                            if (z5) {
                                Paint paint3 = Theme.chat_actionBackgroundGradientDarkenPaint;
                                int color3 = paint3.getColor();
                                Paint paint4 = this.j;
                                paint4.setColor(color3);
                                paint4.setShader(paint3.getShader());
                                paint4.setStrokeWidth(dp);
                                paint4.setAlpha((int) (paint3.getAlpha() * k));
                                canvas.drawCircle(f31, f32, dp3, paint4);
                            }
                            z = this.E;
                            g53 g53Var3 = this.d;
                            if (!z && (i4 = this.G) >= 0 && i4 < arrayList.size()) {
                                if (!this.u) {
                                    f5 = (1.0f - CubicBezierInterpolator.EASE_IN.getInterpolation(fv8.a(((j5 - this.C) - 150) / 230.0f, 0.0f, 1.0f))) * k;
                                    z2 = z5;
                                    f4 = 0.0f;
                                } else if (this.t) {
                                    z2 = z5;
                                    f4 = 0.0f;
                                    f5 = (1.0f - fv8.a((j5 - this.C) / 120.0f, 0.0f, 1.0f)) * k;
                                } else {
                                    z2 = z5;
                                    f4 = 0.0f;
                                    f5 = k;
                                }
                                if (f5 > f4) {
                                    int color4 = Theme.getColor(Theme.key_chat_serviceText, resourcesProvider);
                                    int i8 = this.b0;
                                    TextPaint textPaint = this.h;
                                    if (i8 != color4) {
                                        this.b0 = color4;
                                        textPaint.setColor(color4);
                                    }
                                    int i9 = this.a0;
                                    int i10 = this.G;
                                    if (i9 != i10 || this.Y == null) {
                                        StaticLayout staticLayout = this.Y;
                                        if (staticLayout != null) {
                                            this.Z = staticLayout;
                                            int i11 = this.L;
                                            if (i10 <= i9) {
                                                i11 = -i11;
                                            }
                                            this.c0 = i11;
                                            j = j5;
                                            this.d0 = j;
                                        } else {
                                            j = j5;
                                        }
                                        this.a0 = i10;
                                        String string = LocaleController.getString(((xo4) arrayList.get(i10)).b);
                                        j5 = j;
                                        z3 = z2;
                                        int min = (int) Math.min(AndroidUtilities.dp(160.0f), Math.ceil(textPaint.measureText((CharSequence) string, 0, string.length())));
                                        this.Y = new StaticLayout(string, 0, string.length(), textPaint, Math.max(1, min), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false, TextUtils.TruncateAt.END, Math.max(1, min));
                                    } else {
                                        z3 = z2;
                                    }
                                    if (this.Z == null) {
                                        f6 = 1.0f;
                                        interpolation = 1.0f;
                                    } else {
                                        f6 = 1.0f;
                                        interpolation = CubicBezierInterpolator.EASE_OUT_QUINT.getInterpolation(fv8.a((j5 - this.d0) / 260.0f, 0.0f, 1.0f));
                                    }
                                    if (interpolation >= f6) {
                                        this.Z = null;
                                    }
                                    if (this.u) {
                                        f7 = this.y;
                                        float f34 = this.z;
                                        lerp2 = this.p[this.x];
                                        lerp = f34;
                                    } else {
                                        int size2 = arrayList.size() - 1;
                                        float a9 = fv8.a(g2, 0.0f, size2);
                                        int floor = (int) Math.floor(a9);
                                        int min2 = Math.min(size2, floor + 1);
                                        float f35 = a9 - floor;
                                        float f36 = this.P;
                                        float[] fArr = this.o;
                                        lerp = AndroidUtilities.lerp(fArr[floor], fArr[min2], f35);
                                        float[] fArr2 = this.p;
                                        lerp2 = AndroidUtilities.lerp(fArr2[floor], fArr2[min2], f35);
                                        f7 = f36;
                                    }
                                    float dp4 = AndroidUtilities.dp(20.0f) + this.Y.getWidth();
                                    if (this.e0) {
                                        dp4 = i2 > 0 ? g53Var3.g(dp4, f30, true) : g53Var3.d;
                                    } else {
                                        g53Var3.e(dp4);
                                        this.e0 = true;
                                    }
                                    float dp5 = AndroidUtilities.dp(26.0f);
                                    float y = nv1.y(1.0f, f5, AndroidUtilities.dp(8.0f), (f7 - (AndroidUtilities.dp(16.0f) * lerp2)) - AndroidUtilities.dp(8.0f));
                                    float f37 = dp5 / 2.0f;
                                    RectF rectF = this.f;
                                    rectF.set(y - dp4, lerp - f37, y, lerp + f37);
                                    this.g.rewind();
                                    this.g.addRoundRect(rectF, f37, f37, Path.Direction.CW);
                                    canvas.save();
                                    g(canvas, this.g, f5, z3);
                                    canvas.clipPath(this.g);
                                    StaticLayout staticLayout2 = this.Z;
                                    if (staticLayout2 != null) {
                                        f8 = 1.0f;
                                        f(canvas, staticLayout2, rectF.centerX(), lerp - ((AndroidUtilities.dp(15.0f) * this.c0) * interpolation), (1.0f - interpolation) * f5);
                                    } else {
                                        f8 = 1.0f;
                                    }
                                    f(canvas, this.Y, rectF.centerX(), nv1.y(f8, interpolation, AndroidUtilities.dp(15.0f) * this.c0, lerp), f5 * interpolation);
                                    canvas.restore();
                                }
                            }
                            if (!this.t || j3 < (size * 25) + 280 || k < 1.0f || f2 < f3 || j5 - this.d0 < 260 || !g53Var2.b() || !g53Var3.b()) {
                                this.a.invalidate();
                            }
                            return;
                        }
                    }
                    f3 = 0.995f;
                    z = this.E;
                    g53 g53Var32 = this.d;
                    if (!z) {
                        if (!this.u) {
                        }
                        if (f5 > f4) {
                        }
                    }
                    if (this.t) {
                    }
                    this.a.invalidate();
                }
            }
            f2 = 1.0f;
            i3 = this.I;
            if (i3 >= 0) {
                if (this.u) {
                }
                float f322 = this.o[i3];
                float f332 = this.p[i3];
                dp = (1.0f - f2) * AndroidUtilities.dp(2.0f);
                if (dp > 0.0f) {
                }
            }
            f3 = 0.995f;
            z = this.E;
            g53 g53Var322 = this.d;
            if (!z) {
            }
            if (this.t) {
            }
            this.a.invalidate();
        }
    }

    public final void f(Canvas canvas, StaticLayout staticLayout, float f, float f2, float f3) {
        if (f3 <= 0.0f) {
            return;
        }
        canvas.save();
        of4.s(canvas, staticLayout.getHeight(), 2.0f, f2, f - (staticLayout.getWidth() / 2.0f));
        this.h.setAlpha((int) (fv8.a(f3, 0.0f, 1.0f) * 255.0f));
        staticLayout.draw(canvas);
        canvas.restore();
    }

    public final void g(Canvas canvas, Path path, float f, boolean z) {
        a();
        String a = "paintChatActionBackground";
        Theme.ResourcesProvider resourcesProvider = this.b;
        Paint paint = resourcesProvider != null ? resourcesProvider.getPaint(a) : null;
        if (paint == null) {
            paint = Theme.getThemePaint(a);
        }
        int alpha = paint.getAlpha();
        paint.setAlpha((int) (alpha * f));
        canvas.drawPath(path, paint);
        paint.setAlpha(alpha);
        if (z) {
            Paint paint2 = Theme.chat_actionBackgroundGradientDarkenPaint;
            int alpha2 = paint2.getAlpha();
            paint2.setAlpha((int) (alpha2 * f));
            canvas.drawPath(path, paint2);
            paint2.setAlpha(alpha2);
        }
    }

    public final boolean h(long j) {
        g53 g53Var = this.e;
        if (g53Var.e == 0.0f && g53Var.b()) {
            return !this.u || j - this.C >= 440;
        }
        return false;
    }

    public final float i() {
        if (j()) {
            return (this.t && !this.u && h(System.currentTimeMillis())) ? 0.0f : 1.0f;
        }
        return 0.0f;
    }

    public final boolean j() {
        if (this.k.isEmpty()) {
            return false;
        }
        return this.s || this.t;
    }

    public final float k(long j) {
        if (!this.t) {
            return CubicBezierInterpolator.EASE_OUT_QUINT.getInterpolation(fv8.a((j - this.B) / 220.0f, 0.0f, 1.0f));
        }
        if (this.u) {
            return 1.0f;
        }
        return fv8.a(this.e.d, 0.0f, 1.0f);
    }

    public final void l(float f) {
        if (this.r) {
            this.N = f;
            if (Math.abs(f - this.M) > AndroidUtilities.dp(6.0f)) {
                n();
                return;
            }
            return;
        }
        if (this.s) {
            float f2 = ((f - this.O) * this.L) / this.F;
            this.H = f2;
            int b = fv8.b(Math.round(f2), 0, this.k.size() - 1);
            int i = this.G;
            View view = this.a;
            if (b != i && Math.abs(f2 - i) >= 0.62f) {
                this.G = b;
                this.I = b;
                this.J = System.currentTimeMillis();
                view.performHapticFeedback(9, 2);
                view.invalidate();
            }
            view.invalidate();
        }
    }

    public final boolean m(ArrayList arrayList, float f, float f2, float f3, float f4) {
        if (arrayList.size() < 2) {
            return false;
        }
        Runnable runnable = this.q;
        View view = this.a;
        view.removeCallbacks(runnable);
        ArrayList arrayList2 = this.k;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        ArrayList arrayList3 = this.l;
        arrayList3.clear();
        int size = arrayList2.size();
        if (this.o.length < size) {
            this.o = new float[size];
            this.p = new float[size];
            this.n = new float[size];
        }
        int i = 0;
        while (true) {
            Drawable drawable = null;
            if (i >= size) {
                break;
            }
            xo4 xo4Var = (xo4) arrayList2.get(i);
            int i2 = xo4Var.d;
            SparseArray sparseArray = this.m;
            Drawable drawable2 = (Drawable) sparseArray.get(i2);
            if (drawable2 == null) {
                try {
                    drawable = view.getContext().getResources().getDrawable(i2).mutate();
                    sparseArray.put(i2, drawable);
                } catch (Throwable unused) {
                }
            } else {
                drawable = drawable2;
            }
            arrayList3.add(drawable);
            this.n[i] = xo4Var.e;
            i++;
        }
        this.E = yo4.a();
        this.F = (yo4.l() * AndroidUtilities.dp(40.0f)) / 100.0f;
        this.Y = null;
        this.Z = null;
        this.a0 = -1;
        this.e0 = false;
        this.G = 0;
        this.H = 0.0f;
        this.I = -1;
        this.K = 0.0f;
        this.P = f;
        this.Q = f2;
        this.R = f3;
        this.S = f4;
        float dp = AndroidUtilities.dp(16.0f) * 1.12f;
        float dp2 = (AndroidUtilities.dp(40.0f) * (size - 1)) + dp + AndroidUtilities.dp(10.0f);
        float a = fv8.a(f2, f3 + dp, f4 - dp);
        this.L = (a + dp2 <= f4 || a - dp2 < f3) ? 1 : -1;
        this.r = false;
        this.s = false;
        this.t = false;
        this.u = false;
        this.v = false;
        this.w = false;
        this.x = 0;
        this.D = 0L;
        this.c.e(0.0f);
        g53 g53Var = this.d;
        g53Var.g = false;
        g53Var.f = 0.0f;
        this.e.e(1.0f);
        return true;
    }

    public final void n() {
        if (this.r) {
            this.r = false;
            Runnable runnable = this.q;
            View view = this.a;
            view.removeCallbacks(runnable);
            this.s = true;
            this.v = true;
            this.O = this.N;
            this.B = System.currentTimeMillis();
            view.invalidate();
        }
    }

    public final float o() {
        float dp = AndroidUtilities.dp(16.0f) * 1.12f;
        float dp2 = AndroidUtilities.dp(40.0f) * (this.k.size() - 1);
        float f = this.R;
        float f2 = f + dp;
        float f3 = this.S;
        float f4 = f3 - dp;
        int i = this.L;
        if (i > 0) {
            f4 -= dp2;
        } else {
            f2 += dp2;
        }
        return f2 > f4 ? i > 0 ? f + dp : f3 - dp : fv8.a(this.Q, f2, f4);
    }
}
