package org.telegram.ui.Opexgram;
import android.content.Context;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.R;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.AnimatedFloat;
import org.telegram.ui.Components.CubicBezierInterpolator;
import org.telegram.ui.Components.LoadingDrawable;

public final class o43 extends View {
    public static final float[] s1 = {0.86f, 0.62f, 0.78f, 0.45f, 0.7f, 0.55f};
    public boolean A0;
    public float B0;
    public float C0;
    public int D0;
    public boolean E;
    public final AnimatedFloat E0;
    public int F;
    public final int F0;
    public b43 G;
    public final int G0;
    public MessageObject H;
    public final int H0;
    public int I;
    public int I0;
    public int J;
    public int J0;
    public int K;
    public final int K0;
    public final AnimatedFloat L;
    public final int L0;
    public float[] M;
    public final int[] M0;
    public float N;
    public final LinearGradient[] N0;
    public int O;
    public int O0;
    public float[] P;
    public final Matrix P0;
    public long[] Q;
    public boolean Q0;
    public float[] R1;
    public LinearGradient R0;
    public float[] S;
    public int S0;
    public int[] T;
    public int T0;
    public int U;
    public LinearGradient U0;
    public int V;
    public int V0;
    public int[] W;
    public final Matrix W0;
    public final BlurMaskFilter[] X0;
    public final float[] Y0;
    public int Z0;
    public final Theme.ResourcesProvider a;
    public float[] a0;
    public BlurMaskFilter a1;
    public final TextPaint b;
    public float[] b0;
    public final Paint b1;
    public final TextPaint c;
    public int[] c0;
    public StaticLayout c1;
    public final TextPaint d;
    public float[] d0;
    public StaticLayout d1;
    public final TextPaint e;
    public int e0;
    public Drawable e1;
    public final TextPaint f;
    public int f0;
    public int f1;
    public int g0;
    public int g1;
    public StaticLayout[] h;
    public long h0;
    public int h1;
    public long i0;
    public LoadingDrawable i1;
    public boolean j0;
    public final RectF j1;
    public float k0;
    public int k1;
    public int[] l;
    public boolean l0;
    public boolean l1;
    public int m0;
    public fi4 m1;
    public int[] n;
    public long n0;
    public Utilities.Callback n1;
    public boolean o0;
    public Utilities.Callback o1;
    public long[] p;
    public float p0;
    public Utilities.Callback p1;
    public long q0;
    public Utilities.Callback q1;
    public StaticLayout r;
    public long r0;
    public Runnable r1;
    public int s;
    public boolean s0;
    public int t;
    public boolean t0;
    public float u0;
    public int v;
    public float v0;
    public int w;
    public boolean w0;
    public int x;
    public final OverScroller x0;
    public float y;
    public VelocityTracker y0;
    public float z;
    public final ScaleGestureDetector z0;

    public o43(Context context, Theme.ResourcesProvider resourcesProvider) {
        super(context);
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        this.c = new TextPaint(1);
        this.d = new TextPaint(1);
        this.e = new TextPaint(1);
        this.f = new TextPaint(1);
        this.I = 0;
        this.J = -1;
        this.K = -1;
        this.L = new AnimatedFloat(this, 0L, 300L, CubicBezierInterpolator.DEFAULT);
        this.O = -1;
        this.V = -1;
        this.k0 = 1.0f;
        this.m0 = -1;
        this.B0 = 1.0f;
        this.C0 = 1.0f;
        this.E0 = new AnimatedFloat(1.0f, this, 0L, 200L, CubicBezierInterpolator.EASE_OUT_QUINT);
        this.M0 = new int[4];
        this.N0 = new LinearGradient[4];
        this.P0 = new Matrix();
        this.W0 = new Matrix();
        this.X0 = new BlurMaskFilter[4];
        this.Y0 = new float[4];
        this.b1 = new Paint(1);
        this.f1 = -1;
        this.j1 = new RectF();
        this.a = resourcesProvider;
        this.x0 = new OverScroller(context);
        this.K0 = AndroidUtilities.dp(24.0f);
        this.L0 = AndroidUtilities.dp(64.0f);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.F0 = viewConfiguration.getScaledTouchSlop();
        this.G0 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.H0 = viewConfiguration.getScaledMaximumFlingVelocity();
        textPaint.setTypeface(AndroidUtilities.bold());
        d(hi4.a());
        this.z0 = new ScaleGestureDetector(context, new n43(this));
        s();
    }

    public static float n(int i, int i2) {
        if (i2 < 0 || i == i2) {
            return 0.0f;
        }
        return i < i2 ? -1.0f : 1.0f;
    }

    private void setDetached(boolean z) {
        if (this.t0 != z) {
            this.t0 = z;
            Utilities.Callback callback = this.o1;
            if (callback != null) {
                callback.run(Boolean.valueOf(z));
            }
        }
    }

    private void setState(int i) {
        if (this.I == i) {
            return;
        }
        this.I = i;
        Utilities.Callback callback = this.q1;
        if (callback != null) {
            callback.run(Integer.valueOf(i));
        }
        invalidate();
    }

    public static float x(int i, int i2) {
        if (i2 < 0) {
            return 0.0f;
        }
        int abs = Math.abs(i - i2);
        if (abs == 0) {
            return 1.0f;
        }
        if (abs == 1) {
            return 0.34f;
        }
        return abs == 2 ? 0.22f : 0.14f;
    }

    public final float a(int i, long j) {
        if (!this.o0) {
            return 1.0f;
        }
        float clamp01 = Utilities.clamp01(((j - this.n0) - (Math.min(i, 14) * 26)) / 280.0f);
        if (i != 0 || j - this.n0 <= 644) {
            return CubicBezierInterpolator.EASE_OUT_QUINT.getInterpolation(clamp01);
        }
        this.o0 = false;
        return 1.0f;
    }

    public final void b(TextPaint textPaint, int i) {
        LinearGradient linearGradient;
        if (!this.Q0) {
            textPaint.setColor(i);
            return;
        }
        int i2 = 0;
        while (true) {
            LinearGradient[] linearGradientArr = this.N0;
            int length = linearGradientArr.length;
            int[] iArr = this.M0;
            if (i2 >= length) {
                int length2 = (this.O0 + 1) % linearGradientArr.length;
                this.O0 = length2;
                iArr[length2] = i;
                linearGradientArr[length2] = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, i & 16777215, i, Shader.TileMode.CLAMP);
                linearGradient = linearGradientArr[this.O0];
                break;
            }
            linearGradient = linearGradientArr[i2];
            if (linearGradient != null && iArr[i2] == i) {
                break;
            } else {
                i2++;
            }
        }
        linearGradient.setLocalMatrix(this.P0);
        textPaint.setShader(linearGradient);
        textPaint.setColor(-1);
    }

    public final void c(float f, float f2) {
        float w = f - w();
        float u = u() - f2;
        int i = this.L0;
        Matrix matrix = this.P0;
        if (w <= u) {
            matrix.setScale(1.0f, i);
            matrix.postTranslate(0.0f, w() - f);
        } else {
            matrix.setScale(1.0f, -i);
            matrix.postTranslate(0.0f, u() - f);
        }
        this.Q0 = true;
    }

    public final void d(int i) {
        float f = i / 100.0f;
        this.b.setTextSize(AndroidUtilities.dp(19.0f) * f);
        this.c.setTextSize(AndroidUtilities.dp(16.0f) * f);
        this.f.setTextSize(AndroidUtilities.dp(13.0f) * f);
        this.d.setTextSize(AndroidUtilities.dp(15.0f));
        this.e.setTextSize(AndroidUtilities.dp(13.0f));
    }

    public final void e(Canvas canvas, StaticLayout staticLayout, String str, int i, float f, float f2, TextPaint textPaint) {
        float D;
        float lineBaseline = staticLayout.getLineBaseline(this.c0[i]);
        float f3 = f - this.d0[i];
        float textSize = this.b.getTextSize();
        if (f3 < 0.0f) {
            float clamp01 = Utilities.clamp01((f3 / (textSize * 1.3f)) + 1.0f);
            D = rq5.D(clamp01, 2.0f, 3.0f, clamp01 * clamp01);
        } else {
            float f4 = 0.9f * textSize;
            if (f3 <= f4) {
                D = 1.0f;
            } else {
                float clamp012 = Utilities.clamp01(1.0f - ((f3 - f4) / (textSize * 2.2f)));
                D = rq5.D(clamp012, 2.0f, 3.0f, clamp012 * clamp012);
            }
        }
        float round = ((Math.round(D * 16.0f) / 16.0f) * f2) + 1.0f;
        canvas.save();
        canvas.scale(round, round, (this.a0[i] + this.b0[i]) / 2.0f, lineBaseline);
        int[] iArr = this.W;
        int i2 = i << 1;
        canvas.drawText(str, iArr[i2], iArr[i2 + 1], this.a0[i], lineBaseline, (Paint) textPaint);
        canvas.restore();
    }

    public final void f(Canvas canvas, float f, float f2, int i, float f3, float f4) {
        float D;
        float f5 = (this.x / 2.0f) + f;
        float clamp01 = f4 < 0.0f ? 1.0f : 1.0f - Utilities.clamp01((f4 - 0.88f) / 0.12f);
        float f6 = this.L0;
        float clamp012 = ((Utilities.clamp01(f2) * 0.6f) + 0.4f) * Utilities.clamp01(Math.min((f5 - w()) / f6, (u() - f5) / f6)) * clamp01 * f3;
        if (clamp012 > 0.01f) {
            int multAlpha = Theme.multAlpha(i, 0.3f);
            for (int i2 = 0; i2 < 3; i2++) {
                if (f4 < 0.0f) {
                    D = 0.0f;
                } else {
                    float clamp013 = Utilities.clamp01((f4 * 3.0f) - i2);
                    D = rq5.D(clamp013, 2.0f, 3.0f, clamp013 * clamp013);
                }
                int multAlpha2 = Theme.multAlpha(cw0.f(D, multAlpha, i), clamp012);
                Paint paint = this.b1;
                paint.setColor(multAlpha2);
                float f7 = this.K0;
                float f8 = this.y;
                canvas.drawCircle((i2 * this.z) + f7 + f8, f5, rq5.C(D, 0.28f, 1.0f, f8), paint);
            }
        }
    }

    public final void g(Canvas canvas, StaticLayout staticLayout, TextPaint textPaint, int i, float f, float f2, float f3, float f4) {
        b(textPaint, i);
        canvas.save();
        canvas.clipRect(f, f2, f3, f4);
        staticLayout.draw(canvas);
        canvas.restore();
    }

    public b43 getLyrics() {
        return this.G;
    }

    public int getState() {
        return this.I;
    }

    public final void h(Canvas canvas) {
        int measuredWidth = getMeasuredWidth();
        int i = this.K0;
        int i2 = measuredWidth - (i << 1);
        if (i2 > 0) {
            int color = Theme.getColor(Theme.key_player_actionBarTitle, this.a);
            LoadingDrawable loadingDrawable = this.i1;
            if (loadingDrawable == null || this.k1 != color) {
                this.k1 = color;
                if (loadingDrawable == null) {
                    LoadingDrawable loadingDrawable2 = new LoadingDrawable();
                    this.i1 = loadingDrawable2;
                    loadingDrawable2.setRadiiDp(8.0f);
                }
                this.i1.setColors(Theme.multAlpha(color, 0.1f), Theme.multAlpha(color, 0.24f));
            }
            this.l1 = true;
            float a = hi4.a() / 100.0f;
            float dp = AndroidUtilities.dp(22.0f) * a;
            float dp2 = (AndroidUtilities.dp(20.0f) * a) + dp;
            float v = ((v() * 0.38f) + w()) - (2.0f * dp2);
            for (int i3 = 0; i3 < 6; i3++) {
                float f = i;
                RectF rectF = this.j1;
                rectF.set(f, v, (i2 * s1[i3]) + f, v + dp);
                this.i1.setBounds(rectF);
                this.i1.draw(canvas);
                v += dp2;
            }
        }
    }

    public final int i(float f) {
        int length = this.l.length - 1;
        int i = 0;
        int i2 = 0;
        while (i <= length) {
            int i3 = (i + length) >>> 1;
            if (this.l[i3] + this.n[i3] >= f) {
                length = i3 - 1;
                i2 = i3;
            } else {
                i = i3 + 1;
            }
        }
        return i2;
    }

    public final void j(b43 b43Var, int i) {
        LoadingDrawable loadingDrawable;
        this.m1 = null;
        if (b43Var == null) {
            setState(i == 2 ? 3 : 2);
            return;
        }
        this.G = b43Var;
        this.p = su8.a(b43Var);
        this.v = 0;
        this.l0 = true;
        setState(1);
        this.n0 = SystemClock.elapsedRealtime();
        this.o0 = true;
        invalidate();
        if (this.l1 && (loadingDrawable = this.i1) != null) {
            loadingDrawable.disappear();
        }
        Utilities.Callback callback = this.p1;
        if (callback != null) {
            callback.run(b43Var);
        }
        requestLayout();
    }

    public final float k() {
        b43 b43Var = this.G;
        return Math.max(l(), this.t - ((b43Var == null || !b43Var.a()) ? v() - this.L0 : v() * 0.62f));
    }

    public final float l() {
        b43 b43Var = this.G;
        int i = this.L0;
        if (b43Var == null || !b43Var.a()) {
            return -i;
        }
        return Math.min(this.E ? this.F - i : 0.0f, (-v()) * 0.38f);
    }

    public final long m() {
        if (!this.j0 || this.i0 == 0) {
            return this.h0;
        }
        return this.h0 + ((long) (Math.min(1500L, SystemClock.elapsedRealtime() - this.i0) * this.k0));
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x01f3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o(int i) {
        float f;
        String str;
        String string = null;
        int i2;
        int i3;
        float f2;
        int i4;
        int[] iArr;
        int i5;
        int[] iArr2;
        int a = hi4.a();
        int i6 = i - (this.K0 << 1);
        if (i6 > 0) {
            if (this.v == i && this.w == a && this.h != null) {
                return;
            }
            int[] iArr3 = this.l;
            int i7 = (iArr3 == null || iArr3.length == 0) ? -1 : i((v() * 0.38f) + this.p0);
            float f3 = i7 >= 0 ? this.l[i7] - this.p0 : 0.0f;
            d(a);
            float f4 = a / 100.0f;
            this.v = i;
            this.w = a;
            this.r = null;
            this.E = false;
            this.t = 0;
            this.x = (int) (AndroidUtilities.dp(26.0f) * f4);
            this.y = AndroidUtilities.dpf2(4.0f) * f4;
            this.z = AndroidUtilities.dpf2(15.0f) * f4;
            if (this.G == null) {
                this.h = null;
                this.l = null;
                this.n = null;
            } else {
                int dp = (int) (AndroidUtilities.dp(20.0f) * f4);
                boolean a2 = this.G.a();
                b43 b43Var = this.G;
                float f5 = 1.1f;
                if (a2) {
                    int size = b43Var.a.size();
                    this.h = new StaticLayout[size];
                    this.l = new int[size];
                    this.n = new int[size];
                    int i8 = 0;
                    while (i8 < size) {
                        a43 a43Var = (a43) this.G.a.get(i8);
                        this.l[i8] = this.t;
                        if (TextUtils.isEmpty(a43Var.c)) {
                            long[] jArr = this.p;
                            if (jArr == null || i8 >= jArr.length) {
                                i4 = size;
                            } else {
                                i4 = size;
                                if (jArr[i8] - ((a43) this.G.a.get(i8)).a >= 3000) {
                                    int[] iArr4 = this.n;
                                    int i9 = this.x;
                                    iArr4[i8] = i9;
                                    this.t = i9 + dp + this.t;
                                }
                            }
                            i3 = i8;
                            i2 = i4;
                            f2 = f5;
                        } else {
                            i2 = size;
                            i3 = i8;
                            StaticLayout staticLayout = new StaticLayout(a43Var.c, this.b, i6, Layout.Alignment.ALIGN_NORMAL, f5, 0.0f, false);
                            f2 = f5;
                            this.h[i3] = staticLayout;
                            this.n[i3] = staticLayout.getHeight();
                            this.t = staticLayout.getHeight() + dp + this.t;
                        }
                        i8 = i3 + 1;
                        size = i2;
                        f5 = f2;
                    }
                    f = f5;
                    this.E = size > 0 && ((a43) this.G.a.get(0)).a >= 3000;
                    this.F = -(this.x + dp);
                } else {
                    f = 1.1f;
                    String[] split = b43Var.b.split("\n");
                    int dp2 = (int) (AndroidUtilities.dp(12.0f) * f4);
                    this.h = new StaticLayout[split.length];
                    this.l = new int[split.length];
                    this.n = new int[split.length];
                    for (int i10 = 0; i10 < split.length; i10++) {
                        String trim = split[i10].trim();
                        this.l[i10] = this.t;
                        if (trim.isEmpty()) {
                            this.t += dp2;
                        } else {
                            StaticLayout staticLayout2 = new StaticLayout(trim, this.c, i6, Layout.Alignment.ALIGN_NORMAL, 1.25f, 0.0f, false);
                            this.h[i10] = staticLayout2;
                            this.n[i10] = staticLayout2.getHeight();
                            this.t = staticLayout2.getHeight() + dp2 + this.t;
                        }
                    }
                }
                b43 b43Var2 = this.G;
                if (b43Var2 != null && b43Var2.c != null) {
                    if ("lrclib".equals(this.G.c)) {
                        string = LocaleController.getString(R.string.OpexgramLyricsSourceLrclib);
                    } else if ("id3".equals(this.G.c)) {
                        string = LocaleController.getString(R.string.OpexgramLyricsSourceTags);
                    }
                    str = string;
                    if (str != null) {
                        this.r = new StaticLayout(str, this.f, i6, Layout.Alignment.ALIGN_NORMAL, f, 0.0f, false);
                        int dp3 = AndroidUtilities.dp(12.0f) + this.t;
                        this.s = dp3;
                        this.t = this.r.getHeight() + dp3;
                    }
                }
                str = null;
                if (str != null) {
                }
            }
            if (this.l0) {
                this.l0 = false;
                b43 b43Var3 = this.G;
                if (b43Var3 != null && b43Var3.a()) {
                    int b = this.G.b(-1, m());
                    this.J = b;
                    this.K = b;
                    this.L.force(1.0f);
                }
                int i11 = this.J;
                this.p0 = i11 >= 0 ? q(i11) : Math.max(l(), Math.min(k(), l()));
            } else if (!this.t0 && (i5 = this.J) >= 0 && (iArr2 = this.l) != null && i5 < iArr2.length) {
                this.p0 = q(i5);
            } else if (i7 >= 0 && (iArr = this.l) != null && i7 < iArr.length) {
                this.p0 = iArr[i7] - f3;
            }
            this.O = -1;
            this.p0 = Math.max(l(), Math.min(k(), this.p0));
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        fi4 fi4Var = this.m1;
        if (fi4Var != null) {
            fi4Var.a = true;
            this.m1 = null;
        }
        VelocityTracker velocityTracker = this.y0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.y0 = null;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        long now = SystemClock.elapsedRealtime();
        float frameDelta = this.q0 == 0L ? 16.0f : Math.min(64L, now - this.q0);
        this.q0 = now;

        if (this.I == 1 && this.h != null) {
            b43 lyrics = this.G;
            boolean available = lyrics != null && lyrics.a();
            float lineTransition = this.L.set(1.0f, true);
            if (available) {
                long playback = m();
                if (this.m0 >= 0) {
                    if (this.m0 >= lyrics.a.size() || playback < ((a43) lyrics.a.get(this.m0)).a - 600L) {
                        this.m0 = -1;
                    }
                }
                int nextLine = lyrics.b(this.J, playback);
                if (nextLine != this.J) {
                    this.K = this.J;
                    this.J = nextLine;
                    this.O = -1;
                    this.L.force(0.0f);
                    lineTransition = this.L.set(1.0f, true);
                }
            }

            if (this.x0.computeScrollOffset()) {
                this.p0 = Math.max(l(), Math.min(k(), this.x0.getCurrY()));
                t();
                invalidate();
            } else if (!this.s0 && !this.A0 && available && this.J >= 0 && this.l != null &&
                    this.J < this.l.length && !this.t0 && now - this.r0 >= 4000L) {
                float target = q(this.J);
                float difference = target - this.p0;
                if (Math.abs(difference) < 0.5f) {
                    this.p0 = target;
                } else {
                    float easing = (float) Math.exp(-frameDelta / 130.0f);
                    this.p0 = nv1.y(1.0f, easing, difference, this.p0);
                    this.p0 = Math.max(l(), Math.min(k(), this.p0));
                    invalidate();
                }
            }

            int viewportTop = w();
            int viewportBottom = u();
            int width = getMeasuredWidth();
            int titleColor = Theme.getColor(Theme.key_player_actionBarTitle, this.a);
            int dimColor = Theme.multAlpha(titleColor, 0.42f);
            TextPaint textPaint = available ? this.b : this.c;
            float transition = this.L.set(1.0f, true);
            float scale = this.E0.set(this.B0);
            canvas.save();
            canvas.clipRect(0, viewportTop, width, viewportBottom);
            float visibleCenter = viewportTop + v() * 0.38f;
            if (scale != 1.0f) {
                canvas.scale(scale, scale, width / 2.0f, visibleCenter);
            }
            float visibleTop = ((viewportTop - visibleCenter) / scale) + visibleCenter + this.p0;
            float visibleBottom = ((viewportBottom - visibleCenter) / scale) + visibleCenter + this.p0;
            long playback = available ? m() : 0L;
            float karaokePad = available ? AndroidUtilities.dp(6.0f) : 0.0f;

            if (this.E && this.F + this.x >= visibleTop - karaokePad && this.F <= visibleBottom + karaokePad) {
                float y = this.F + viewportTop - this.p0;
                float old = n(-1, this.K) * karaokePad;
                float current = n(-1, this.J) * karaokePad;
                float shift = AndroidUtilities.lerp(old, current, transition);
                float alpha = a(0, now);
                if (alpha > 0.01f) {
                    float progress = this.J < 0 ? Utilities.clamp01((float) playback / Math.max(1L, ((a43) this.G.a.get(0)).a)) : -1.0f;
                    f(canvas, y + shift, alpha, dimColor, 1.0f, progress);
                }
            }

            int row = i(visibleTop - karaokePad);
            int drawnRows = 0;
            for (; row < this.h.length; row++) {
                int rowTop = this.l[row];
                int rowHeight = this.n[row];
                if (rowTop > visibleBottom + karaokePad) break;
                if (rowHeight <= 0 || rowTop + rowHeight < visibleTop - karaokePad) continue;
                StaticLayout layout = this.h[row];
                float transitionWeight = available ? AndroidUtilities.lerp(x(row, this.K), x(row, this.J), transition) : 1.0f;
                float movement = available ? AndroidUtilities.lerp(n(row, this.K), n(row, this.J), transition) * karaokePad : 0.0f;
                float top = rowTop + viewportTop - this.p0 + movement;
                float bottom = top + rowHeight;
                float appearance = a(drawnRows++, now);
                if (appearance <= 0.01f) {
                    if (available && row == this.J) f(canvas, top, transitionWeight, dimColor, 1.0f, -1.0f);
                    continue;
                }
                boolean edgeFade = top < viewportTop + this.L0 || bottom > viewportBottom - this.L0;
                float opacity = edgeFade ? Utilities.clamp01(Math.min((top - viewportTop) / this.L0,
                        (viewportBottom - bottom) / this.L0)) : 1.0f;
                int rowColor = cw0.f(transitionWeight, dimColor, titleColor);
                rowColor = Theme.multAlpha(rowColor, appearance * opacity);
                boolean nearEdge = top < viewportTop + this.L0 || bottom > viewportBottom - this.L0;
                float rowBlur = 0.0f;
                if (nearEdge) {
                    float center = top + rowHeight / 2.0f;
                    float edgeVisibility = Utilities.clamp01(Math.min((center - viewportTop) / this.L0,
                            (viewportBottom - center) / this.L0));
                    rowBlur = AndroidUtilities.dpf2(2.5f) * (1.0f - edgeVisibility);
                }
                if (available) {
                    float fromPrevious = this.K < 0 ? 1.0f : Math.abs(row - this.K) <= 1 ? 0.0f : Math.abs(row - this.K) == 2 ? 0.5f : 1.0f;
                    float fromCurrent = this.J < 0 || Math.abs(row - this.J) <= 1 ? 0.0f : Math.abs(row - this.J) == 2 ? 0.5f : 1.0f;
                    rowBlur = Math.max(rowBlur, AndroidUtilities.dpf2(0.8f) * AndroidUtilities.lerp(fromPrevious, fromCurrent, transition));
                }
                if (rowBlur > 0.2f) {
                    rowBlur = Math.max(0.25f, Math.round(rowBlur * 4.0f) / 4.0f);
                    BlurMaskFilter rowMask = null;
                    for (int cacheIndex = 0; cacheIndex < this.X0.length; cacheIndex++) {
                        if (this.X0[cacheIndex] != null && this.Y0[cacheIndex] == rowBlur) {
                            rowMask = this.X0[cacheIndex];
                            break;
                        }
                    }
                    if (rowMask == null) {
                        this.Z0 = (this.Z0 + 1) % this.X0.length;
                        this.Y0[this.Z0] = rowBlur;
                        rowMask = new BlurMaskFilter(rowBlur, BlurMaskFilter.Blur.NORMAL);
                        this.X0[this.Z0] = rowMask;
                    }
                    textPaint.setMaskFilter(rowMask);
                }
                if (nearEdge) c(top, bottom);
                if (layout == null) {
                    f(canvas, top, transitionWeight, rowColor, appearance * opacity, -1.0f);
                    continue;
                }

                canvas.save();
                canvas.translate(0.0f, top);
                if (available) {
                    boolean rtlScale = layout.getLineCount() > 0 && layout.getParagraphDirection(0) == -1;
                    float rowScale = 0.965f + 0.08f * transitionWeight;
                    canvas.scale(rowScale, rowScale, rtlScale ? layout.getWidth() : 0.0f, rowHeight / 2.0f);
                }
                boolean active = available && row == this.J && this.p != null && row < this.p.length;
                float karaokeProgress = 0.0f;
                boolean hasWords = false;
                if (available && this.p != null && row < this.p.length && row < this.G.a.size()) {
                    long lineStart = ((a43) this.G.a.get(row)).a;
                    long lineEnd = this.p[row];
                    karaokeProgress = Utilities.clamp01((float) (playback - lineStart) /
                            (float) Math.max(1L, lineEnd - lineStart));
                }
                if (active) {
                    if (this.O != row || this.M == null) {
                        this.O = row;
                        int lines = layout.getLineCount();
                        this.M = new float[lines + 1];
                        for (int line = 0; line < lines; line++) this.M[line + 1] = this.M[line] + layout.getLineWidth(line);
                        this.N = this.M[lines];
                        this.U = 0;
                        this.V = -1;
                        this.e0 = 0;
                        if (this.N > 0.0f && row < this.G.a.size()) {
                            a43 lyricLine = (a43) this.G.a.get(row);
                            int[] ranges = b43.c(lyricLine.c);
                            int count = ranges.length / 2;
                            if (count > 0) {
                                if (this.P == null || this.P.length < count + 1) {
                                    this.P = new float[count + 1];
                                    this.Q = new long[count + 1];
                                    this.R1 = new float[count + 1];
                                    this.S = new float[count + 1];
                                    this.T = new int[count + 1];
                                }
                                boolean rtlParagraph = lines > 0 && layout.getParagraphDirection(0) == -1;
                                String text = lyricLine.c;
                                if (!rtlParagraph && text.length() > 0) {
                                    if (this.a0 == null || this.a0.length < text.length()) {
                                        this.W = new int[text.length() << 1];
                                        this.a0 = new float[text.length()];
                                        this.b0 = new float[text.length()];
                                        this.c0 = new int[text.length()];
                                        this.d0 = new float[text.length()];
                                    }
                                }
                                for (int range = 0; range < count; range++) {
                                    int start = ranges[range << 1];
                                    int lineIndex = layout.getLineForOffset(start);
                                    float horizontal = layout.getPrimaryHorizontal(start);
                                    float cumulative = this.M[lineIndex] + (rtlParagraph
                                            ? layout.getLineRight(lineIndex) - horizontal
                                            : horizontal - layout.getLineLeft(lineIndex));
                                    this.P[range] = cumulative;
                                    int end = ranges[(range << 1) + 1];
                                    float endHorizontal = end > start && layout.getLineForOffset(end - 1) == lineIndex
                                            ? layout.getPrimaryHorizontal(end) : horizontal;
                                    this.R1[range] = Math.max(layout.getLineLeft(lineIndex), Math.min(layout.getLineRight(lineIndex), Math.min(horizontal, endHorizontal)));
                                    this.S[range] = Math.max(layout.getLineLeft(lineIndex), Math.min(layout.getLineRight(lineIndex), Math.max(horizontal, endHorizontal)));
                                    this.T[range] = this.e0;
                                    if (!rtlParagraph && endHorizontal > horizontal) {
                                        float previousX = 0.0f;
                                        for (int offset = start; offset < end; offset++) {
                                            float x = layout.getPrimaryHorizontal(offset);
                                            int index = this.e0;
                                            if (index != this.T[range] && x <= previousX + 0.05f) {
                                                this.W[(index << 1) - 1] = offset + 1;
                                                continue;
                                            }
                                            if (index > this.T[range]) this.b0[index - 1] = x;
                                            this.W[index << 1] = offset;
                                            this.a0[index] = x;
                                            this.c0[index] = lineIndex;
                                            this.d0[index] = this.M[lineIndex] + x - layout.getLineLeft(lineIndex);
                                            this.e0 = index + 1;
                                            previousX = x;
                                        }
                                        if (this.e0 > this.T[range]) this.b0[this.e0 - 1] = endHorizontal;
                                    }
                                }
                                this.T[count] = this.e0;
                                this.P[count] = this.N;
                                su8.b(lyricLine, this.p[row], ranges, count, this.Q);
                                this.U = count;
                            }
                        }
                    }
                    if (this.U > 0 && this.N > 0.0f) {
                        if (playback <= this.Q[0]) {
                            this.V = 0;
                            karaokeProgress = 0.0f;
                        } else if (playback >= this.Q[this.U]) {
                            this.V = this.U - 1;
                            karaokeProgress = Utilities.clamp01(this.P[this.U] / this.N);
                        }
                        else {
                            int index = Math.max(0, Math.min(this.V, this.U - 1));
                            while (index > 0 && playback < this.Q[index]) index--;
                            while (index + 1 < this.U && playback >= this.Q[index + 1]) index++;
                            this.V = index;
                            long wordEnd = Math.max(this.Q[index] + 1L, this.Q[index + 1]);
                            karaokeProgress = Utilities.clamp01((float) (playback - this.Q[index]) / (float) (wordEnd - this.Q[index]));
                            karaokeProgress = rq5.D(karaokeProgress, 2.0f, 3.0f, karaokeProgress * karaokeProgress);
                            karaokeProgress = Utilities.clamp01(AndroidUtilities.lerp(this.P[index], this.P[index + 1], karaokeProgress) / this.N);
                        }
                        hasWords = true;
                    }
                }

                if (!active || !hasWords || this.N <= 0.0f) {
                    if (available && karaokeProgress > 0.0f && karaokeProgress < 1.0f) {
                        c(layout.getLineTop(0), layout.getHeight());
                    }
                    b(textPaint, rowColor);
                    layout.draw(canvas);
                } else {
                    float progressX = this.N * karaokeProgress;
                    boolean overlapsActiveWord = this.e0 > 0 && this.V >= 0 && this.V < this.U && r(progressX, this.V);
                    int firstWord = this.V;
                    int lastWord = this.V;
                    if (overlapsActiveWord) {
                        while (firstWord > 0 && r(progressX, firstWord - 1)) firstWord--;
                        while (lastWord + 1 < this.U && r(progressX, lastWord + 1)) lastWord++;
                        this.f0 = firstWord;
                        this.g0 = lastWord;
                    }

                    int highlightedColor = Theme.multAlpha(titleColor, appearance * opacity);
                    int lineCount = layout.getLineCount();
                    int progressLine = 0;
                    while (progressLine + 1 < lineCount && this.M[progressLine + 1] <= progressX) progressLine++;

                    int firstChar = 0;
                    int lastChar = 0;
                    int activeStart = 0;
                    int activeEnd = 0;
                    int activeFirstLine = -1;
                    int activeLastLine = -1;
                    float halo = 0.0f;
                    boolean drawCharacterSpans = overlapsActiveWord && lineCount > 0 &&
                            layout.getParagraphDirection(0) != -1;
                    String lyricText = null;
                    if (drawCharacterSpans) {
                        lyricText = ((a43) this.G.a.get(row)).c;
                        firstChar = this.T[this.f0];
                        lastChar = Math.min(this.e0, this.T[this.g0 + 1]);
                        activeStart = this.T[this.V];
                        activeEnd = this.T[this.V + 1];
                        activeFirstLine = this.c0[firstChar];
                        activeLastLine = this.c0[lastChar - 1];
                        float activeStartX = this.P[this.V];
                        float activeEndX = this.P[this.V + 1];
                        float activeFraction = activeEndX <= activeStartX ? 1.0f
                                : Utilities.clamp01((progressX - activeStartX) / (activeEndX - activeStartX));
                        halo = AndroidUtilities.dp(0.07f) * Utilities.clamp01(activeFraction);
                    }

                    for (int line = 0; line < lineCount; line++) {
                        float lineStart = this.M[line];
                        float lineWidth = layout.getLineWidth(line);
                        float filled = Math.max(0.0f, Math.min(lineWidth, progressX - lineStart));
                        float left = layout.getLineLeft(line);
                        float right = layout.getLineRight(line);
                        int lineTop = layout.getLineTop(line);
                        int lineBottom = layout.getLineBottom(line);
                        boolean rtlLine = layout.getParagraphDirection(line) == -1;
                        float boundary = rtlLine ? right - filled : left + filled;

                        if (filled <= 0.0f || filled >= lineWidth) {
                            g(canvas, layout, textPaint, filled >= lineWidth ? highlightedColor : rowColor,
                                    left, lineTop, right, lineBottom);
                        } else if (rtlLine) {
                            g(canvas, layout, textPaint, rowColor, left, lineTop, boundary, lineBottom);
                            g(canvas, layout, textPaint, highlightedColor, boundary, lineTop, right, lineBottom);
                        } else {
                            g(canvas, layout, textPaint, highlightedColor, left, lineTop, boundary, lineBottom);
                            g(canvas, layout, textPaint, rowColor, boundary, lineTop, right, lineBottom);
                        }

                        if (!drawCharacterSpans || line < activeFirstLine || line > activeLastLine) continue;
                        int spanStart = line == activeFirstLine ? firstChar : this.T[this.f0];
                        int spanEnd = line == activeLastLine ? lastChar : this.T[this.g0 + 1];
                        for (int character = spanStart; character < spanEnd; character++) {
                            if (this.c0[character] != line) continue;
                            if (character >= activeStart && character < activeEnd && this.d0[character] > progressX) continue;
                            boolean currentCharacter = character >= activeStart && character < activeEnd;
                            if (currentCharacter && line == progressLine) {
                                if (this.R0 == null || this.S0 != highlightedColor || this.T0 != rowColor) {
                                    this.S0 = highlightedColor;
                                    this.T0 = rowColor;
                                    this.R0 = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f,
                                            highlightedColor, rowColor, Shader.TileMode.CLAMP);
                                }
                                float gradientWidth = AndroidUtilities.dp(1.0f);
                                this.W0.setScale(gradientWidth, 1.0f);
                                this.W0.postTranslate(boundary - gradientWidth / 2.0f, 0.0f);
                                this.R0.setLocalMatrix(this.W0);
                                textPaint.setShader(this.R0);
                                textPaint.setColor(-1);
                            } else {
                                textPaint.setShader(null);
                                textPaint.setColor(this.c0[character] < progressLine ? highlightedColor : rowColor);
                            }
                            e(canvas, layout, lyricText, character, progressX, halo, textPaint);
                        }
                        textPaint.setShader(null);
                    }

                    if (drawCharacterSpans && karaokeProgress > 0.0f && karaokeProgress < 1.0f) {
                        float glowWidth = AndroidUtilities.dp(0.8f);
                        int glowColor = Theme.multAlpha(highlightedColor, 0.35f);
                        if (this.U0 == null || this.V0 != glowColor) {
                            this.V0 = glowColor;
                            int dimGlow = glowColor & 0x00ffffff;
                            this.U0 = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f,
                                    new int[]{dimGlow, glowColor, dimGlow}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP);
                        }
                        this.W0.setScale(glowWidth * 2.0f, 1.0f);
                        this.W0.postTranslate(progressX - glowWidth, 0.0f);
                        this.U0.setLocalMatrix(this.W0);
                        textPaint.setShader(this.U0);
                        textPaint.setColor(-1);
                        if (this.a1 == null) this.a1 = new BlurMaskFilter(AndroidUtilities.dpf2(3.0f), BlurMaskFilter.Blur.NORMAL);
                        textPaint.setMaskFilter(this.a1);
                        for (int character = firstChar; character < lastChar; character++) {
                            if (this.c0[character] != progressLine || this.b0[character] <= progressX - glowWidth ||
                                    this.a0[character] >= progressX + glowWidth) continue;
                            e(canvas, layout, lyricText, character, progressX, halo, textPaint);
                        }
                        textPaint.setMaskFilter(null);
                        textPaint.setShader(null);
                    }
                }
                this.Q0 = false;
                textPaint.setShader(null);
                textPaint.setMaskFilter(null);
                canvas.restore();
            }

            if (this.r != null && this.s <= visibleBottom + karaokePad && this.s + this.r.getHeight() >= visibleTop - karaokePad) {
                float subtitleTop = this.s + viewportTop - this.p0 + (available ? AndroidUtilities.lerp(n(this.h.length, this.K), n(this.h.length, this.J), transition) * karaokePad : 0.0f);
                float subtitleBottom = subtitleTop + this.r.getHeight();
                float alpha = a(drawnRows, now);
                if (alpha > 0.01f) {
                    int subtitleColor = Theme.multAlpha(Theme.multAlpha(Theme.getColor(Theme.key_player_actionBarSubtitle, this.a), 0.7f), alpha);
                    canvas.save();
                    canvas.translate(0.0f, subtitleTop);
                    if (subtitleTop < viewportTop + this.L0 || subtitleBottom > viewportBottom - this.L0) c(subtitleTop, subtitleBottom);
                    b(this.f, subtitleColor);
                    this.r.draw(canvas);
                    this.Q0 = false;
                    this.f.setShader(null);
                    this.f.setMaskFilter(null);
                    canvas.restore();
                }
            }
            canvas.restore();
            if (this.l1) {
                if (this.i1.isDisappeared()) this.l1 = false;
                else h(canvas);
            }
            if (this.o0 || this.l1 || (this.I == 1 && this.j0 && available && (this.J >= 0 || this.E) && this.p != null)) invalidate();
            return;
        }

        if (this.I == 0) {
            h(canvas);
            invalidate();
            return;
        }
        int availableWidth = getMeasuredWidth() - (AndroidUtilities.dp(32.0f) << 1);
        if (availableWidth <= 0) return;
        if (this.c1 == null || this.f1 != this.I || this.g1 != availableWidth) {
            this.f1 = this.I;
            this.g1 = availableWidth;
            boolean unavailable = this.I == 3;
            String message = LocaleController.getString(unavailable ? R.string.OpexgramLyricsUnavailable : R.string.OpexgramLyricsNotFound);
            String hint = LocaleController.getString(unavailable ? R.string.OpexgramLyricsUnavailableHint : R.string.OpexgramLyricsNotFoundHint);
            this.c1 = TextUtils.isEmpty(message) ? null : new StaticLayout(message, this.d, availableWidth, Layout.Alignment.ALIGN_CENTER, 1.1f, 0.0f, false);
            this.d1 = TextUtils.isEmpty(hint) ? null : new StaticLayout(hint, this.e, availableWidth, Layout.Alignment.ALIGN_CENTER, 1.15f, 0.0f, false);
            if (this.e1 == null) {
                try {
                    this.e1 = getContext().getResources().getDrawable(R.drawable.msg_text_outlined).mutate();
                    this.h1 = 0;
                } catch (Exception ignored) {
                }
            }
        }
        if (this.c1 == null) return;
        int subtitleColor = Theme.getColor(Theme.key_player_actionBarSubtitle, this.a);
        float iconSize = this.e1 == null ? 0.0f : AndroidUtilities.dp(40.0f);
        float iconGap = this.e1 == null ? 0.0f : AndroidUtilities.dp(18.0f);
        float hintHeight = this.d1 == null ? 0.0f : AndroidUtilities.dp(8.0f) + this.d1.getHeight();
        float totalHeight = iconSize + iconGap + this.c1.getHeight() + hintHeight;
        float top = xu0.l(v(), totalHeight, 2.0f, w()) - AndroidUtilities.dp(20.0f);
        if (this.e1 != null) {
            if (this.h1 != subtitleColor) {
                this.h1 = subtitleColor;
                this.e1.setColorFilter(new android.graphics.PorterDuffColorFilter(Theme.multAlpha(subtitleColor, 0.35f), android.graphics.PorterDuff.Mode.SRC_IN));
            }
            int left = (getMeasuredWidth() - (int) iconSize) / 2;
            this.e1.setBounds(left, (int) top, left + (int) iconSize, (int) (top + iconSize));
            this.e1.draw(canvas);
            top += iconSize + iconGap;
        }
        this.d.setColor(subtitleColor);
        canvas.save();
        canvas.translate(AndroidUtilities.dp(32.0f), top);
        this.c1.draw(canvas);
        canvas.restore();
        if (this.d1 != null) {
            canvas.save();
            canvas.translate(AndroidUtilities.dp(32.0f), top + this.c1.getHeight() + AndroidUtilities.dp(8.0f));
            this.d1.draw(canvas);
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        o(getMeasuredWidth());
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.I != 1 || this.h == null || (motionEvent.getActionMasked() == 0 && (motionEvent.getY() < w() || motionEvent.getY() > u()))) {
            return false;
        }
        this.z0.onTouchEvent(motionEvent);
        VelocityTracker velocityTracker = this.y0;
        if (velocityTracker == null) {
            velocityTracker = VelocityTracker.obtain();
            this.y0 = velocityTracker;
        }
        velocityTracker.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        OverScroller overScroller = this.x0;
        if (actionMasked == 0) {
            overScroller.abortAnimation();
            this.s0 = false;
            this.w0 = true;
            float y = motionEvent.getY();
            this.u0 = y;
            this.v0 = y;
            this.r0 = SystemClock.elapsedRealtime();
            getParent().requestDisallowInterceptTouchEvent(true);
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                if (this.A0) {
                    this.u0 = motionEvent.getY();
                    return true;
                }
                float y2 = motionEvent.getY() - this.u0;
                if (!this.s0 && Math.abs(motionEvent.getY() - this.v0) > this.F0) {
                    this.s0 = true;
                    this.w0 = false;
                }
                if (this.s0) {
                    float f = this.p0 - y2;
                    this.p0 = f;
                    this.p0 = Math.max(l(), Math.min(k(), f));
                    t();
                    invalidate();
                }
                this.u0 = motionEvent.getY();
                return true;
            }
            if (actionMasked != 3) {
                return true;
            }
        }
        this.r0 = SystemClock.elapsedRealtime();
        if (this.w0 && !this.A0 && motionEvent.getActionMasked() == 1) {
            float y3 = motionEvent.getY();
            b43 b43Var = this.G;
            if (b43Var != null && b43Var.a() && this.n1 != null && this.h != null) {
                float w = (y3 - w()) + this.p0;
                int i = i(w - AndroidUtilities.dp(15.0f));
                while (true) {
                    if (i >= this.h.length) {
                        break;
                    }
                    if (this.n[i] > 0) {
                        if (this.l[i] > w) {
                            break;
                        }
                        if (w <= AndroidUtilities.dp(15.0f) + this.l[i] + this.n[i]) {
                            long j = ((a43) this.G.a.get(i)).a;
                            this.n1.run(Long.valueOf(j));
                            this.h0 = j;
                            this.i0 = SystemClock.elapsedRealtime();
                            this.m0 = i;
                            this.K = this.J;
                            this.J = i;
                            this.O = -1;
                            this.L.force(0.0f);
                            p();
                            break;
                        }
                    }
                    i++;
                }
            }
        } else if (this.s0) {
            this.y0.computeCurrentVelocity(1000, this.H0);
            float yVelocity = this.y0.getYVelocity();
            if (Math.abs(yVelocity) > this.G0) {
                overScroller.fling(0, (int) this.p0, 0, (int) (-yVelocity), 0, 0, (int) Math.floor(l()), (int) Math.ceil(k()));
            }
            t();
            invalidate();
        }
        this.s0 = false;
        this.w0 = false;
        VelocityTracker velocityTracker2 = this.y0;
        if (velocityTracker2 != null) {
            velocityTracker2.recycle();
            this.y0 = null;
        }
        getParent().requestDisallowInterceptTouchEvent(false);
        return true;
    }

    public final void p() {
        setDetached(false);
        this.r0 = 0L;
        invalidate();
    }

    public final float q(int i) {
        return Math.max(l(), Math.min(k(), this.l[i] - (v() * 0.38f)));
    }

    public final boolean r(float f, int i) {
        int[] iArr = this.T;
        int i2 = iArr[i];
        int i3 = iArr[i + 1];
        if (i3 <= i2) {
            return false;
        }
        float textSize = this.b.getTextSize();
        float[] fArr = this.d0;
        return fArr[i3 - 1] >= f - (3.1f * textSize) && fArr[i2] <= (textSize * 1.3f) + f;
    }

    public final void s() {
        int i = Theme.key_player_actionBarSubtitle;
        Theme.ResourcesProvider resourcesProvider = this.a;
        this.d.setColor(Theme.getColor(i, resourcesProvider));
        this.e.setColor(Theme.multAlpha(Theme.getColor(i, resourcesProvider), 0.6f));
        this.h1 = 0;
        this.f.setColor(Theme.multAlpha(Theme.getColor(i, resourcesProvider), 0.7f));
        this.k1 = 0;
        invalidate();
    }

    public void setFontScale(int i) {
        if (hi4.a() != i) {
            try {
                hi4.d().edit().putInt("font_scale", Math.max(80, Math.min(160, i))).apply();
            } catch (Throwable unused) {
            }
            this.B0 = 1.0f;
            this.E0.set(1.0f, true);
            o(getMeasuredWidth());
            invalidate();
            Runnable runnable = this.r1;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public void setOnDetachedChanged(Utilities.Callback<Boolean> callback) {
        this.o1 = callback;
    }

    public void setOnFontScaleChanged(Runnable runnable) {
        this.r1 = runnable;
    }

    public void setOnLyricsLoaded(Utilities.Callback<b43> callback) {
        this.p1 = callback;
    }

    public void setOnSeek(Utilities.Callback<Long> callback) {
        this.n1 = callback;
    }

    public void setOnStateChanged(Utilities.Callback<Integer> callback) {
        this.q1 = callback;
    }

    public void setTrack(MessageObject messageObject) {
        fi4 fi4Var = this.m1;
        if (fi4Var != null) {
            fi4Var.a = true;
            this.m1 = null;
        }
        this.H = messageObject;
        this.G = null;
        this.h = null;
        this.l = null;
        this.n = null;
        this.p = null;
        this.r = null;
        this.E = false;
        this.M = null;
        this.O = -1;
        this.U = 0;
        this.V = -1;
        this.e0 = 0;
        this.t = 0;
        this.K = -1;
        this.J = -1;
        this.m0 = -1;
        this.L.force(0.0f);
        this.p0 = 0.0f;
        this.v = 0;
        setDetached(false);
        this.r0 = 0L;
        this.l1 = false;
        LoadingDrawable loadingDrawable = this.i1;
        if (loadingDrawable != null) {
            loadingDrawable.resetDisappear();
        }
        setState(0);
        Utilities.Callback callback = this.p1;
        if (callback != null) {
            callback.run((Object) null);
        }
        if (messageObject == null) {
            return;
        }
        this.m1 = gi4.c(messageObject, new hr2(this, (byte) 8));
    }

    public final void t() {
        int i;
        int[] iArr;
        b43 b43Var = this.G;
        if (b43Var == null || !b43Var.a() || (i = this.J) < 0 || (iArr = this.l) == null || i >= iArr.length) {
            setDetached(false);
        } else {
            setDetached(Math.abs(this.p0 - q(i)) > ((float) AndroidUtilities.dp(80.0f)));
        }
    }

    public final int u() {
        return getMeasuredHeight() - this.J0;
    }

    public final int v() {
        return Math.max(1, u() - w());
    }

    public final int w() {
        return Math.min(this.I0, getMeasuredHeight());
    }
}
