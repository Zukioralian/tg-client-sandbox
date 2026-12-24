package org.telegram.ui.Opexgram;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.LongSparseArray;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.messenger.SharedConfig;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.AnimatedFloat;
import org.telegram.ui.Components.CubicBezierInterpolator;
import org.telegram.ui.Components.LayoutHelper;

public final class gh5 extends FrameLayout {
    public static final int[] U = {5, 3, 1};
    public static final int[] V = {org.telegram.messenger.R.drawable.menu_reply, org.telegram.messenger.R.drawable.msg_copy, org.telegram.messenger.R.drawable.msg_delete};
    public final int E;
    public final int F;
    public final int G;
    public final int H;
    public final int I;
    public final int J;
    public final int K;
    public final int L;
    public final int M;
    public final int N;
    public int O;
    public int P;
    public boolean Q;
    public float R;
    public float S;
    public final a85 T;
    public final Theme.ResourcesProvider a;
    public final fh5 b;
    public final Drawable c;
    public final Drawable d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable[] l;
    public final Paint n;
    public final Paint p;
    private final Path r;
    public final float[] s;
    public final RectF t;
    public final RectF v;
    public final int[] w;
    public final AnimatedFloat x;
    public final AnimatedFloat y;
    public final int z;

    public gh5(Context context, Theme.ResourcesProvider resourcesProvider) {
        super(context);
        this.n = new Paint(1);
        Paint paint = new Paint(1);
        this.p = paint;
        this.r = new Path();
        this.s = new float[8];
        this.t = new RectF();
        this.v = new RectF();
        this.w = new int[3];
        this.x = new AnimatedFloat(this, 0L, 320L, CubicBezierInterpolator.EASE_OUT_QUINT);
        this.y = new AnimatedFloat(this, 0L, 220L, CubicBezierInterpolator.EASE_OUT);
        this.O = 0;
        this.P = -1;
        this.T = new a85(this, (byte) 20);
        this.a = resourcesProvider;
        setWillNotDraw(false);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        setContentDescription(LocaleController.getString(org.telegram.messenger.R.string.OpexgramRounding));
        this.c = context.getResources().getDrawable(org.telegram.messenger.R.drawable.ic_ab_back).mutate();
        this.d = context.getResources().getDrawable(org.telegram.messenger.R.drawable.ic_ab_other).mutate();
        this.e = context.getResources().getDrawable(org.telegram.messenger.R.drawable.input_smile).mutate();
        this.f = context.getResources().getDrawable(org.telegram.messenger.R.drawable.input_mic).mutate();
        this.h = context.getResources().getDrawable(org.telegram.messenger.R.drawable.msg_search).mutate();
        this.l = new Drawable[3];
        for (int i = 0; i < 3; i++) {
            this.l[i] = context.getResources().getDrawable(V[i]).mutate();
        }
        fh5 fh5Var = new fh5(context, new int[]{org.telegram.messenger.R.drawable.msg_discussion, org.telegram.messenger.R.drawable.msg_topics, org.telegram.messenger.R.drawable.msg_list}, new String[]{LocaleController.getString(org.telegram.messenger.R.string.OpexgramRoundingTabChat), LocaleController.getString(org.telegram.messenger.R.string.OpexgramRoundingTabList), LocaleController.getString(org.telegram.messenger.R.string.OpexgramRoundingTabMenu)}, resourcesProvider, new kc4((Object) this, (byte) 28));
        this.b = fh5Var;
        addView(fh5Var, LayoutHelper.createFrame(48, -1.0f, (LocaleController.isRTL ? 3 : 5) | 48, 12.0f, 4.0f, 12.0f, 8.0f));
        int i2 = Theme.key_windowBackgroundWhite;
        Theme.ResourcesProvider resourcesProvider2 = this.a;
        this.z = Theme.getColor(i2, resourcesProvider2);
        int color = Theme.getColor(Theme.key_windowBackgroundWhiteBlackText, resourcesProvider2);
        setBackgroundColor(Theme.getColor(Theme.key_windowBackgroundGray, resourcesProvider2));
        this.E = cw0.f(0.07f, this.z, color);
        this.F = Theme.multAlpha(color, 0.18f);
        this.G = Theme.multAlpha(color, 0.1f);
        this.H = Theme.multAlpha(color, 0.45f);
        int color2 = Theme.getColor(Theme.key_windowBackgroundWhiteBlueIcon, resourcesProvider2);
        LongSparseArray longSparseArray = uh4.a;
        int o = cw0.o(color2, 255);
        this.I = o;
        this.J = uh4.i(o);
        this.K = cw0.f(0.24f, this.z, this.I);
        this.L = Theme.getColor(Theme.key_actionBarDefaultSubmenuBackground, resourcesProvider2);
        this.M = Theme.multAlpha(color, 0.1f);
        this.N = Theme.getColor(Theme.key_text_RedRegular, resourcesProvider2);
        Drawable drawable = this.c;
        int i3 = this.H;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        drawable.setColorFilter(new PorterDuffColorFilter(i3, mode));
        this.d.setColorFilter(new PorterDuffColorFilter(this.H, mode));
        this.e.setColorFilter(new PorterDuffColorFilter(this.H, mode));
        this.f.setColorFilter(new PorterDuffColorFilter(this.J, mode));
        this.h.setColorFilter(new PorterDuffColorFilter(this.H, mode));
        int i4 = 0;
        while (true) {
            Drawable[] drawableArr = this.l;
            if (i4 >= drawableArr.length) {
                break;
            }
            drawableArr[i4].setColorFilter(new PorterDuffColorFilter(i4 == drawableArr.length - 1 ? this.N : this.H, PorterDuff.Mode.SRC_IN));
            i4++;
        }
        for (int i5 = 0; i5 < 3; i5++) {
            this.w[i5] = Theme.getColor(Theme.keys_avatar_background[U[i5]], resourcesProvider2);
        }
        this.b.a();
        invalidate();
    }

    public static void c(Canvas canvas, Drawable drawable, float f, float f2, float f3) {
        int dp = AndroidUtilities.dp(20.0f) / 2;
        int i = (int) f;
        int i2 = (int) f2;
        drawable.setBounds(i - dp, i2 - dp, i + dp, i2 + dp);
        drawable.setAlpha((int) (f3 * 255.0f));
        drawable.draw(canvas);
    }

    public static float e(float f, float f2, float f3) {
        return of4.z(f2, 2.0f, (f * f2) / f3, 0.0f);
    }

    public final float a(float f, float f2, int i) {
        return (i != this.P ? 1.0f - (f * 0.7f) : 1.0f) * f2;
    }

    public final void b(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        if (f3 <= f || f4 <= f2) {
            return;
        }
        RectF rectF = this.t;
        rectF.set(f, f2, f3, f4);
        float max = Math.max(0.0f, Math.min(f5, Math.min(f3 - f, f4 - f2) / 2.0f));
        canvas.drawRoundRect(rectF, max, max, this.n);
    }

    public final void d(Canvas canvas, float f, float f2, float f3, float f4) {
        b(canvas, f, f2, f3, f4, (f4 - f2) / 2.0f);
    }

    public final void f(int i) {
        if (i < 0 || i >= 3 || i == this.O) {
            return;
        }
        this.O = i;
        fh5 fh5Var = this.b;
        if (fh5Var.l != i && i >= 0 && i < fh5Var.b.length) {
            fh5Var.l = i;
            fh5Var.b();
            fh5Var.invalidate();
        }
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.T);
        this.Q = false;
        this.y.set(0.0f, true);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        RectF rectF;
        float f4;
        float f5;
        int i;
        float f6;
        float f7;
        int i2;
        int i3;
        int i4;
        RectF rectF2;
        gh5 gh5Var = this;
        Canvas canvas2 = canvas;
        int width = gh5Var.getWidth();
        int height = gh5Var.getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        float f8 = 12.0f;
        float dp = AndroidUtilities.dp(12.0f);
        float dp2 = AndroidUtilities.dp(56.0f) + dp;
        boolean z = LocaleController.isRTL;
        float f9 = 4.0f;
        RectF rectF3 = gh5Var.v;
        if (z) {
            rectF3.set(dp2, AndroidUtilities.dp(4.0f), width - dp, height - AndroidUtilities.dp(8.0f));
        } else {
            rectF3.set(dp, AndroidUtilities.dp(4.0f), width - dp2, height - AndroidUtilities.dp(8.0f));
        }
        int i5 = gh5Var.z;
        Paint paint = gh5Var.n;
        paint.setColor(i5);
        float f10 = 16.0f;
        canvas2.drawRoundRect(rectF3, AndroidUtilities.dp(16.0f), AndroidUtilities.dp(16.0f), paint);
        float f11 = 0.0f;
        float f12 = 1.0f;
        float f13 = gh5Var.y.set(gh5Var.Q ? 1.0f : 0.0f);
        float f14 = gh5Var.x.set(gh5Var.O);
        float dp3 = AndroidUtilities.dp(14.0f);
        float f15 = rectF3.left + dp3;
        float f16 = rectF3.top + dp3;
        float f17 = rectF3.right - dp3;
        float f18 = rectF3.bottom - dp3;
        canvas2.save();
        canvas2.clipRect(rectF3);
        int i6 = 0;
        while (i6 < 3) {
            float f19 = i6 - f14;
            float f20 = f8;
            float abs = f12 - Math.abs(f19);
            if (abs <= f11) {
                f3 = f16;
                i = i6;
                f = f9;
                rectF = rectF3;
                f2 = f10;
                f4 = f14;
                f6 = f17;
                f5 = f18;
                f7 = f15;
            } else {
                canvas2.save();
                f = f9;
                f2 = f10;
                canvas2.translate((LocaleController.isRTL ? -1 : 1) * rectF3.width() * f19 * 0.2f, f11);
                int i7 = gh5Var.G;
                int i8 = gh5Var.F;
                int i9 = gh5Var.E;
                RectF rectF4 = gh5Var.t;
                float f21 = 0.5f;
                if (i6 == 0) {
                    float dp4 = AndroidUtilities.dp(32.0f);
                    float dpf2 = AndroidUtilities.dpf2(46.0f) / 2.0f;
                    aa4 aa4Var = eh5.a;
                    float e = e(xl4.b(dpf2, 3), dp4, AndroidUtilities.dpf2(46.0f));
                    float a = gh5Var.a(f13, abs, 3);
                    float f22 = dp4 / 2.0f;
                    float f23 = f16 + f22;
                    paint.setColor(Theme.multAlpha(i9, a));
                    float f24 = f15;
                    float f25 = f16;
                    float f26 = f24 + dp4;
                    int i10 = i6;
                    float f27 = f25 + dp4;
                    rectF = rectF3;
                    RectF rectF5 = rectF4;
                    int i11 = i7;
                    f4 = f14;
                    gh5Var.b(canvas, f24, f25, f26, f27, e);
                    float f28 = f17 - dp4;
                    float f29 = f17;
                    float f30 = f24;
                    b(canvas, f28, f25, f29, f27, e);
                    float dp5 = f26 + AndroidUtilities.dp(6.0f);
                    float dp6 = f28 - AndroidUtilities.dp(6.0f);
                    float f31 = f29;
                    b(canvas, dp5, f25, dp6, f27, e);
                    f3 = f25;
                    c(canvas, this.c, f30 + f22, f23, a);
                    c(canvas, this.d, f31 - f22, f23, a);
                    float dp7 = dp5 + AndroidUtilities.dp(f20);
                    float dp8 = (dp6 - AndroidUtilities.dp(f20)) - dp7;
                    paint.setColor(Theme.multAlpha(i8, a));
                    d(canvas, dp7, f23 - AndroidUtilities.dp(7.0f), (dp8 * 0.5f) + dp7, f23 - AndroidUtilities.dp(2.0f));
                    paint.setColor(Theme.multAlpha(i11, a));
                    d(canvas, dp7, f23 + AndroidUtilities.dp(2.0f), (dp8 * 0.3f) + dp7, f23 + AndroidUtilities.dp(6.0f));
                    float a2 = a(f13, abs, -1);
                    float dp9 = f27 + AndroidUtilities.dp(14.0f);
                    float y = nv1.y(f31, f30, 0.66f, f30);
                    float dp10 = dp9 + AndroidUtilities.dp(30.0f);
                    int i12 = i9;
                    paint.setColor(Theme.multAlpha(i12, a2));
                    b(canvas, f30, dp9, y, dp10, AndroidUtilities.dp(f20));
                    paint.setColor(Theme.multAlpha(i8, a2));
                    float f32 = (dp9 + dp10) / 2.0f;
                    float f33 = y - f30;
                    Canvas canvas3 = canvas;
                    d(canvas3, f30 + AndroidUtilities.dp(f20), f32 - AndroidUtilities.dpf2(2.5f), nv1.y(f33, AndroidUtilities.dp(24.0f), 0.75f, AndroidUtilities.dp(f20) + f30), AndroidUtilities.dpf2(2.5f) + f32);
                    float dp11 = AndroidUtilities.dp(26.0f);
                    float dp12 = dp10 + AndroidUtilities.dp(3.0f);
                    float a3 = a(f13, abs, 5);
                    float e2 = e(xl4.b(AndroidUtilities.dpf2(Math.min(6.75f, SharedConfig.bubbleRadius)), 5), dp11, AndroidUtilities.dpf2(36.0f));
                    float e3 = e(xl4.b(AndroidUtilities.dpf2(SharedConfig.bubbleRadius), 5), dp11, AndroidUtilities.dpf2(36.0f));
                    float dp13 = (f33 - AndroidUtilities.dp(3.0f)) / 2.0f;
                    int i13 = 0;
                    while (true) {
                        i2 = this.I;
                        float f34 = dp11;
                        if (i13 >= 2) {
                            break;
                        }
                        float f35 = f31;
                        float z2 = rq5.z(dp13, AndroidUtilities.dp(3.0f), i13, f30);
                        float f36 = z2 + dp13;
                        float f37 = dp13;
                        paint.setColor(Theme.multAlpha(this.K, a3));
                        float f38 = dp12 + f34;
                        float f39 = f30;
                        float f40 = i13 == 1 ? e3 : e2;
                        int i14 = i13;
                        float f41 = i13 == 0 ? e3 : e2;
                        if (f36 <= z2 || f38 <= dp12) {
                            i3 = i11;
                            i4 = i12;
                            rectF2 = rectF5;
                        } else {
                            i3 = i11;
                            i4 = i12;
                            float min = Math.min(f36 - z2, f38 - dp12) / 2.0f;
                            float min2 = Math.min(e2, min);
                            float[] fArr = this.s;
                            fArr[1] = min2;
                            fArr[0] = min2;
                            float min3 = Math.min(e2, min);
                            fArr[3] = min3;
                            fArr[2] = min3;
                            float min4 = Math.min(f40, min);
                            fArr[5] = min4;
                            fArr[4] = min4;
                            float min5 = Math.min(f41, min);
                            fArr[7] = min5;
                            fArr[6] = min5;
                            rectF2 = rectF5;
                            rectF2.set(z2, dp12, f36, f38);
                            this.r.rewind();
                            this.r.addRoundRect(rectF2, fArr, Path.Direction.CW);
                            canvas3.drawPath(this.r, paint);
                        }
                        paint.setColor(Theme.multAlpha(i2, a3));
                        float f42 = f37 * 0.22f;
                        float f43 = (z2 + f36) / 2.0f;
                        float f44 = (f34 / 2.0f) + dp12;
                        d(canvas3, f43 - f42, f44 - AndroidUtilities.dpf2(2.5f), f43 + f42, f44 + AndroidUtilities.dpf2(2.5f));
                        i13 = i14 + 1;
                        canvas3 = canvas;
                        a3 = a3;
                        rectF5 = rectF2;
                        e2 = e2;
                        dp11 = f34;
                        dp13 = f37;
                        f31 = f35;
                        f30 = f39;
                        i11 = i3;
                        i12 = i4;
                    }
                    float f45 = f30;
                    float f46 = f31;
                    float dp14 = AndroidUtilities.dp(32.0f);
                    float f47 = f18 - dp14;
                    float e4 = e(xl4.b(AndroidUtilities.dpf2(44.0f) / 2.0f, 2), dp14, AndroidUtilities.dpf2(44.0f));
                    float a4 = a(f13, abs, 2);
                    float f48 = f46 - dp14;
                    float dp15 = f48 - AndroidUtilities.dp(6.0f);
                    paint.setColor(Theme.multAlpha(i12, a4));
                    float f49 = f18;
                    b(canvas, f45, f47, dp15, f49, e4);
                    f7 = f45;
                    float f50 = dp14 / 2.0f;
                    float f51 = f47 + f50;
                    float dp16 = f7 + AndroidUtilities.dp(f2);
                    c(canvas, this.e, dp16, f51, a4);
                    paint.setColor(Theme.multAlpha(i11, a4));
                    d(canvas, AndroidUtilities.dp(f2) + dp16, f51 - AndroidUtilities.dpf2(2.5f), nv1.y(dp15, f7, 0.35f, dp16 + AndroidUtilities.dp(f2)), AndroidUtilities.dpf2(2.5f) + f51);
                    paint.setColor(Theme.multAlpha(i2, a4));
                    b(canvas, f48, f47, f46, f49, e4);
                    f5 = f49;
                    c(canvas, this.f, f46 - f50, f51, a4);
                    f6 = f46;
                    i = i10;
                } else {
                    f3 = f16;
                    rectF = rectF3;
                    f4 = f14;
                    float f52 = f17;
                    f5 = f18;
                    float f53 = f15;
                    i = i6;
                    if (i == 1) {
                        float dp17 = AndroidUtilities.dp(30.0f);
                        float a5 = gh5Var.a(f13, abs, 1);
                        paint.setColor(Theme.multAlpha(i9, a5));
                        float f54 = f3 + dp17;
                        float dpf22 = AndroidUtilities.dpf2(40.0f) / 2.0f;
                        aa4 aa4Var2 = eh5.a;
                        gh5Var.b(canvas2, f53, f3, f52, f54, e(xl4.b(dpf22, 1), dp17, AndroidUtilities.dpf2(40.0f)));
                        float f55 = f52;
                        float dp18 = f53 + AndroidUtilities.dp(17.0f);
                        float f56 = (dp17 / 2.0f) + f3;
                        c(canvas2, gh5Var.h, dp18, f56, a5);
                        paint.setColor(Theme.multAlpha(i7, a5));
                        gh5Var.d(canvas2, AndroidUtilities.dp(f2) + dp18, f56 - AndroidUtilities.dpf2(2.5f), nv1.y(f55, f53, 0.28f, dp18 + AndroidUtilities.dp(f2)), AndroidUtilities.dpf2(2.5f) + f56);
                        float dp19 = AndroidUtilities.dp(13.0f);
                        float dpf23 = AndroidUtilities.dpf2(27.0f);
                        float min6 = Math.min((eh5.b(dpf23) * dp19) / dpf23, dp19);
                        float dp20 = f54 + AndroidUtilities.dp(f);
                        float f57 = (f5 - dp20) / 3.0f;
                        float a6 = gh5Var.a(f13, abs, 0);
                        float a7 = gh5Var.a(f13, abs, -1);
                        int i15 = 0;
                        int i16 = 3;
                        while (i15 < i16) {
                            float z3 = rq5.z(i15, f21, f57, dp20);
                            float f58 = f53 + dp19;
                            paint.setColor(Theme.multAlpha(gh5Var.w[i15], a6));
                            float f59 = f57;
                            float f60 = f58 + dp19;
                            int i17 = i15;
                            float f61 = a6;
                            float f62 = f55;
                            float f63 = min6;
                            gh5Var.b(canvas, f58 - dp19, z3 - dp19, f60, z3 + dp19, f63);
                            float dp21 = f60 + AndroidUtilities.dp(f20);
                            float f64 = f62 - dp21;
                            paint.setColor(Theme.multAlpha(i8, a7));
                            d(canvas, dp21, z3 - AndroidUtilities.dp(7.0f), ((i17 == 1 ? 0.34f : 0.46f) * f64) + dp21, z3 - AndroidUtilities.dp(2.0f));
                            paint.setColor(Theme.multAlpha(i7, a7));
                            gh5Var = this;
                            gh5Var.d(canvas, dp21, z3 + AndroidUtilities.dp(3.0f), (f64 * (i17 == 2 ? 0.5f : 0.72f)) + dp21, z3 + AndroidUtilities.dp(7.0f));
                            i15 = i17 + 1;
                            min6 = f63;
                            f57 = f59;
                            a6 = f61;
                            f55 = f62;
                            i16 = 3;
                            f21 = 0.5f;
                        }
                        f6 = f55;
                        f7 = f53;
                    } else {
                        f6 = f52;
                        float a8 = gh5Var.a(f13, abs, -1);
                        float f65 = f6 - f53;
                        float f66 = (f65 * 0.66f) + f53;
                        float dp22 = f3 + AndroidUtilities.dp(30.0f);
                        paint.setColor(Theme.multAlpha(i9, a8));
                        gh5Var.b(canvas, f53, f3, f66, dp22, AndroidUtilities.dp(f20));
                        paint.setColor(Theme.multAlpha(i8, a8));
                        float f67 = (f3 + dp22) / 2.0f;
                        float dpf24 = f67 - AndroidUtilities.dpf2(2.5f);
                        float y2 = nv1.y(f66 - f53, AndroidUtilities.dp(24.0f), 0.75f, AndroidUtilities.dp(f20) + f53);
                        float dpf25 = AndroidUtilities.dpf2(2.5f) + f67;
                        gh5 gh5Var2 = this;
                        gh5Var2.d(canvas, f53 + AndroidUtilities.dp(f20), dpf24, y2, dpf25);
                        float a9 = gh5Var2.a(f13, abs, 4);
                        float dp23 = dp22 + AndroidUtilities.dp(6.0f);
                        float f68 = (f65 * 0.6f) + f53;
                        Drawable[] drawableArr = gh5Var2.l;
                        float dp24 = dp23 + AndroidUtilities.dp((drawableArr.length * 26) + 10);
                        float min7 = Math.min(eh5.g() * 0.6f, (dp24 - dp23) / 2.0f);
                        paint.setColor(Theme.multAlpha(gh5Var2.L, a9));
                        Canvas canvas4 = canvas;
                        gh5Var2.b(canvas4, f53, dp23, f68, dp24, min7);
                        f7 = f53;
                        int multAlpha = Theme.multAlpha(gh5Var2.M, a9);
                        Paint paint2 = gh5Var2.p;
                        paint2.setColor(multAlpha);
                        paint2.setStrokeWidth(Math.max(1.0f, AndroidUtilities.dpf2(0.66f)));
                        rectF4.set(f7, dp23, f68, dp24);
                        canvas4.drawRoundRect(rectF4, min7, min7, paint2);
                        int i18 = 0;
                        while (i18 < drawableArr.length) {
                            float z4 = rq5.z(i18, 0.5f, AndroidUtilities.dp(26.0f), dp23 + AndroidUtilities.dp(5.0f));
                            float dp25 = AndroidUtilities.dp(17.0f) + f7;
                            c(canvas4, drawableArr[i18], dp25, z4, a9);
                            float dp26 = dp25 + AndroidUtilities.dp(17.0f);
                            paint.setColor(Theme.multAlpha(i18 == 2 ? Theme.multAlpha(gh5Var2.N, 0.5f) : i8, a9));
                            gh5Var2.d(canvas4, dp26, z4 - AndroidUtilities.dpf2(2.5f), (((f68 - AndroidUtilities.dp(15.0f)) - dp26) * (i18 == 1 ? 0.5f : 0.7f)) + dp26, AndroidUtilities.dpf2(2.5f) + z4);
                            i18++;
                            gh5Var2 = this;
                            canvas4 = canvas;
                        }
                    }
                }
                canvas.restore();
            }
            i6 = i + 1;
            gh5Var = this;
            canvas2 = canvas;
            f15 = f7;
            f18 = f5;
            f8 = f20;
            f9 = f;
            f10 = f2;
            f17 = f6;
            f14 = f4;
            rectF3 = rectF;
            f16 = f3;
            f11 = 0.0f;
            f12 = 1.0f;
        }
        canvas.restore();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.R = motionEvent.getX();
            this.S = motionEvent.getY();
            return true;
        }
        if (actionMasked != 1) {
            return super.onTouchEvent(motionEvent);
        }
        float x = motionEvent.getX() - this.R;
        float y = motionEvent.getY() - this.S;
        if (Math.abs(x) > AndroidUtilities.dp(40.0f) && Math.abs(x) > Math.abs(y)) {
            boolean z = false;
            if (!LocaleController.isRTL ? x < 0.0f : x > 0.0f) {
                z = true;
            }
            f(this.O + (z ? 1 : -1));
        }
        return true;
    }
}
