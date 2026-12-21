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
    public float[] R;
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
        String string;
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

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
            at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    @Override // android.view.View
    public final void onDraw(android.graphics.Canvas r66) {
        /*
            Method dump skipped, instructions count: 3520
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o43.onDraw(android.graphics.Canvas):void");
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
                        if (w <= AndroidUtilities.dp(15.0f) + r5 + r4) {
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
