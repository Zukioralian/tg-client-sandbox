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

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.CubicBezierInterpolator;

import java.util.ArrayList;

/** Port of rb6.java: swipe action overlay controller. */
public final class OpexgramSwipeOverlay {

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
    public final ArrayList<OpexgramSwipeActions.Action> k;
    public final ArrayList<Drawable> l;
    public final SparseArray<Drawable> m;
    public float[] n;
    public float[] o;
    public float[] p;
    public final Runnable q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public int x;
    public float y;
    public float z;
    public final OpexgramSpring c = new OpexgramSpring(676.0f, 0.85f, 0.001f);
    public final OpexgramSpring d = new OpexgramSpring(784.0f, 1.0f, 0.5f);
    public final OpexgramSpring e = new OpexgramSpring(324.0f, 1.0f, 0.004f);
    public final RectF f = new RectF();
    private final Path g = new Path();

    public OpexgramSwipeOverlay(View view, Theme.ResourcesProvider resourcesProvider) {
        TextPaint textPaint = new TextPaint(Paint.ANTI_ALIAS_FLAG);
        this.h = textPaint;
        Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
        this.i = paint;
        Paint paint2 = new Paint(Paint.ANTI_ALIAS_FLAG);
        this.j = paint2;
        this.k = new ArrayList<>();
        this.l = new ArrayList<>();
        this.m = new SparseArray<>();
        this.n = new float[0];
        this.o = new float[0];
        this.p = new float[0];
        this.q = this::n;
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
        paint.setStyle(Paint.Style.STROKE);
        paint2.setStyle(Paint.Style.STROKE);
    }

    private static float fv8a(float f, float f2, float f3) {
        return f < f2 ? f2 : Math.min(f, f3);
    }

    private static int fv8b(int i, int i2, int i3) {
        return i < i2 ? i2 : Math.min(i, i3);
    }

    private static float rq5C(float f, float f2, float f3, float f4) {
        return ((f * f2) + f3) * f4;
    }

    private static float nv1y(float f, float f2, float f3, float f4) {
        return ((f - f2) * f3) + f4;
    }

    private static float yz4A(float f, float f2, float f3, float f4) {
        return ((f * f2) * f3) + f4;
    }

    private static void of4s(Canvas canvas, float f, float f2, float f3, float f4) {
        canvas.translate(f4, f3 - (f / f2));
    }

    public void a() {
        int i = this.f0;
        if (i <= 0) {
            i = AndroidUtilities.displaySize.y;
        }
        View view = this.a;
        if (this.b != null) {
            this.b.applyServiceShaderMatrix(view.getMeasuredWidth(), i, 0.0f, this.g0);
        } else {
            Theme.applyServiceShaderMatrix(view.getMeasuredWidth(), i, 0.0f, this.g0);
        }
    }

    public void b() {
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

    public void c(boolean z) {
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
            int i;
            if (this.w) {
                i = this.x;
                this.z = this.o[i];
                this.A = this.p[i];
            } else {
                float o = o();
                int dp = AndroidUtilities.dp(40.0f) * this.L;
                i = this.x;
                this.z = o + (dp * i);
                this.A = 1.12f;
            }
            this.I = i;
            this.J = this.C + 90;
        }
        this.a.invalidate();
    }

    public void d() {
        if (this.r) {
            this.r = false;
            b();
        }
    }

    public void e(Canvas canvas, int height, float translationY) {
        if (!j()) {
            return;
        }
        this.f0 = height;
        this.g0 = translationY;
        long now = System.currentTimeMillis();
        float dt = this.D == 0 ? 0.0f : fv8a((now - this.D) / 1000.0f, 0.0f, 0.05f);
        this.D = now;
        float fadeTarget = this.t ? 0.0f : 1.0f;
        float fade = dt > 0.0f ? this.e.update(fadeTarget, dt, true) : this.e.current;
        if (this.t && h(now)) {
            b();
            return;
        }
        ArrayList<OpexgramSwipeActions.Action> actionList = this.k;
        int size = actionList.size();
        long j3 = now - this.B;
        float kVal = k(now);
        float dp2 = this.L * AndroidUtilities.dp(40.0f);
        float lerp3 = AndroidUtilities.lerp(this.Q, o(), kVal);
        float f20 = (!this.t || this.u) ? this.G : 0.0f;
        if (this.s) {
            f20 += fv8a(this.H - this.G, -0.5f, 0.5f) * 0.3f;
        }
        float g2 = dt > 0.0f ? this.c.update(f20, dt, true) : this.c.current;
        boolean gradient = this.b != null && this.b.hasGradientService();
        this.K = g2;
        int iconColor = Theme.getColor(Theme.key_chat_serviceIcon, this.b);
        if (this.W == null || this.X != iconColor) {
            this.X = iconColor;
            this.W = new PorterDuffColorFilter(iconColor, PorterDuff.Mode.SRC_IN);
        }
        for (int idx = size - 1; idx >= 0; idx--) {
            boolean z6 = idx == 0;
            boolean z4 = this.u && idx == this.x;
            float a;
            float interpolation2;
            float f11;
            if (z6) {
                a = 1.0f;
                interpolation2 = 1.0f;
                f11 = 1.0f;
            } else {
                a = fv8a((j3 - ((idx - 1) * 25.0f)) / 280.0f, 0.0f, 1.0f);
                f11 = 1.0f;
                interpolation2 = CubicBezierInterpolator.EASE_OUT_BACK.getInterpolation(a) * fade;
            }
            float f22 = idx;
            float A = yz4A(dp2, f22, interpolation2, lerp3);
            float max = (Math.max(0.0f, f11 - Math.abs(f22 - g2)) * 0.12f * kVal) + f11;
            float a2;
            if (z6) {
                a2 = 1.0f;
            } else {
                a2 = fv8a(a * 2.0f, 0.0f, 1.0f);
            }
            float alpha;
            if (z6) {
                if (this.u) {
                    float a4 = fv8a(fade / 0.4f, 0.0f, 1.0f);
                    alpha = a2 * a4;
                    max = rq5C(a4, 0.5f, 0.5f, max);
                } else {
                    alpha = a2;
                }
            } else {
                float v5 = fv8a(this.t ? f22 * interpolation2 : interpolation2, 0.0f, f11);
                max = rq5C(v5, 0.65f, 0.35f, max);
                if (this.t) {
                    float a6 = fv8a((v5 - 0.1f) / 0.6f, 0.0f, 1.0f);
                    float f24 = (3.0f - (a6 * 2.0f)) * a6 * a6 * a2;
                    if (!this.u || idx <= this.x) {
                        alpha = f24;
                    } else {
                        float a7 = fv8a(((((interpolation2 * f22) - this.x) / (idx - this.x)) - 0.1f) / 0.6f, 0.0f, 1.0f);
                        alpha = (3.0f - (a7 * 2.0f)) * a7 * a7 * f24;
                    }
                } else {
                    alpha = a2;
                }
            }
            float f17;
            if (z4) {
                float f25 = this.z;
                float f26 = A;
                long j4 = now - this.C;
                float interpolation3;
                if (j4 < 90) {
                    interpolation3 = 1.0f - (CubicBezierInterpolator.EASE_OUT.getInterpolation(j4 / 90.0f) * 0.12f);
                } else {
                    interpolation3 = 1.0f - ((1.0f - CubicBezierInterpolator.EASE_OUT.getInterpolation(fv8a((j4 - 90) / 180.0f, 0.0f, 1.0f))) * 0.12f);
                }
                max = interpolation3 * f26;
                f17 = f25;
                alpha = 1.0f - CubicBezierInterpolator.EASE_IN.getInterpolation(fv8a(((now - this.C) - 150) / 230.0f, 0.0f, 1.0f));
            } else if (z6) {
                max = AndroidUtilities.lerp(this.U, max, kVal);
                alpha *= AndroidUtilities.lerp(this.T, 1.0f, kVal);
                alpha = AndroidUtilities.lerp(this.V * alpha, alpha, kVal);
                f17 = A;
            } else {
                f17 = A;
            }
            this.o[idx] = f17;
            this.p[idx] = max;
            if (alpha > 0.0f && max > 0.0f) {
                float cx = (this.u && idx == this.x) ? this.y : this.P;
                this.g.rewind();
                this.g.addCircle(cx, f17, AndroidUtilities.dp(16.0f) * max, Path.Direction.CW);
                g(canvas, this.g, alpha, gradient);
                Drawable drawable = this.l.get(idx);
                if (drawable != null) {
                    float scale = this.n[idx] * max;
                    float intrinsicWidth = (drawable.getIntrinsicWidth() / 2.0f) * scale;
                    float intrinsicHeight = (drawable.getIntrinsicHeight() / 2.0f) * scale;
                    drawable.setColorFilter(this.W);
                    drawable.setAlpha((int) (alpha * 255.0f));
                    drawable.setBounds((int) (cx - intrinsicWidth), (int) (f17 - intrinsicHeight), (int) (cx + intrinsicWidth), (int) (f17 + intrinsicHeight));
                    drawable.draw(canvas);
                }
            }
        }
        this.w = true;
        float ringProgress;
        if (this.I >= 0 && now >= this.J) {
            float t = ((now - this.J) * 14.142f) / 1000.0f;
            ringProgress = 1.0f - ((t + 1.0f) * (float) Math.exp(-t));
        } else {
            ringProgress = 1.0f;
        }
        if (this.I >= 0 && this.I < size && ringProgress < 0.995f && kVal > 0.0f) {
            float cx = (this.u && this.I == this.x) ? this.y : this.P;
            float cy = this.o[this.I];
            float radiusScale = this.p[this.I];
            float stroke = (1.0f - ringProgress) * AndroidUtilities.dp(2.0f);
            if (stroke > 0.0f) {
                Paint paint = this.b != null ? this.b.getPaint("paintChatActionBackground") : null;
                if (paint == null) {
                    paint = Theme.getThemePaint("paintChatActionBackground");
                }
                float circleRadius = ((ringProgress + 1.0f) * (AndroidUtilities.dp(16.0f) * radiusScale)) - (stroke / 2.0f);
                a();
                Paint ringPaint = this.i;
                ringPaint.setColor(paint.getColor());
                ringPaint.setShader(paint.getShader());
                ringPaint.setStrokeWidth(stroke);
                ringPaint.setAlpha((int) (paint.getAlpha() * kVal));
                canvas.drawCircle(cx, cy, circleRadius, ringPaint);
                if (gradient) {
                    Paint darken = Theme.chat_actionBackgroundGradientDarkenPaint;
                    Paint outlinePaint = this.j;
                    outlinePaint.setColor(darken.getColor());
                    outlinePaint.setShader(darken.getShader());
                    outlinePaint.setStrokeWidth(stroke);
                    outlinePaint.setAlpha((int) (darken.getAlpha() * kVal));
                    canvas.drawCircle(cx, cy, circleRadius, outlinePaint);
                }
            }
            if (!this.E && this.G >= 0 && this.G < size) {
                float textAlpha;
                if (this.u) {
                    textAlpha = (1.0f - CubicBezierInterpolator.EASE_IN.getInterpolation(fv8a(((now - this.C) - 150) / 230.0f, 0.0f, 1.0f))) * kVal;
                } else if (this.t) {
                    textAlpha = (1.0f - fv8a((now - this.C) / 120.0f, 0.0f, 1.0f)) * kVal;
                } else {
                    textAlpha = kVal;
                }
                if (textAlpha > 0.0f) {
                    int textColor = Theme.getColor(Theme.key_chat_serviceText, this.b);
                    if (this.b0 != textColor) {
                        this.b0 = textColor;
                        this.h.setColor(textColor);
                    }
                    if (this.a0 != this.G || this.Y == null) {
                        if (this.Y != null) {
                            this.Z = this.Y;
                            int dir = this.L;
                            if (this.G <= this.a0) {
                                dir = -dir;
                            }
                            this.c0 = dir;
                            this.d0 = now;
                        }
                        this.a0 = this.G;
                        String string = LocaleController.getString(actionList.get(this.G).titleRes);
                        int maxWidth = (int) Math.min(AndroidUtilities.dp(160.0f), Math.ceil(this.h.measureText(string, 0, string.length())));
                        this.Y = new StaticLayout(string, 0, string.length(), this.h, Math.max(1, maxWidth), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false, TextUtils.TruncateAt.END, Math.max(1, maxWidth));
                    }
                    float textAnimProgress;
                    if (this.Z == null) {
                        textAnimProgress = 1.0f;
                    } else {
                        textAnimProgress = CubicBezierInterpolator.EASE_OUT_QUINT.getInterpolation(fv8a((now - this.d0) / 260.0f, 0.0f, 1.0f));
                    }
                    if (textAnimProgress >= 1.0f) {
                        this.Z = null;
                    }
                    float anchorX;
                    float centerY;
                    float radius;
                    if (this.u) {
                        anchorX = this.y;
                        centerY = this.z;
                        radius = this.p[this.x];
                    } else {
                        int maxIdx = size - 1;
                        float value = fv8a(this.K, 0.0f, maxIdx);
                        int floor = (int) Math.floor(value);
                        int min = Math.min(maxIdx, floor + 1);
                        float frac = value - floor;
                        anchorX = this.P;
                        centerY = AndroidUtilities.lerp(this.o[floor], this.o[min], frac);
                        radius = AndroidUtilities.lerp(this.p[floor], this.p[min], frac);
                    }
                    float labelW = AndroidUtilities.dp(20.0f) + this.Y.getWidth();
                    if (this.e0) {
                        labelW = dt > 0.0f ? this.d.update(labelW, dt, true) : this.d.current;
                    } else {
                        this.d.reset(labelW);
                        this.e0 = true;
                    }
                    float labelH = AndroidUtilities.dp(26.0f);
                    float labelLeft = nv1y(1.0f, textAlpha, AndroidUtilities.dp(8.0f), (anchorX - (AndroidUtilities.dp(16.0f) * radius)) - AndroidUtilities.dp(8.0f));
                    float halfH = labelH / 2.0f;
                    this.f.set(labelLeft - labelW, centerY - halfH, labelLeft, centerY + halfH);
                    this.g.rewind();
                    this.g.addRoundRect(this.f, halfH, halfH, Path.Direction.CW);
                    canvas.save();
                    g(canvas, this.g, textAlpha, gradient);
                    canvas.clipPath(this.g);
                    if (this.Z != null) {
                        f(canvas, this.Z, this.f.centerX(), centerY - ((AndroidUtilities.dp(15.0f) * this.c0) * textAnimProgress), (1.0f - textAnimProgress) * textAlpha);
                    }
                    f(canvas, this.Y, this.f.centerX(), nv1y(1.0f, textAnimProgress, AndroidUtilities.dp(15.0f) * this.c0, centerY), textAlpha * textAnimProgress);
                    canvas.restore();
                }
            }
        }
        if (!this.t && (now - this.B) >= (size * 25) + 280 && kVal >= 1.0f && ringProgress >= 0.995f && (now - this.d0) >= 260 && this.c.isAtRest() && this.d.isAtRest()) {
            return;
        }
        this.a.invalidate();
    }

    public void f(Canvas canvas, StaticLayout staticLayout, float f, float f2, float f3) {
        if (f3 <= 0.0f) {
            return;
        }
        canvas.save();
        of4s(canvas, staticLayout.getHeight(), 2.0f, f2, f - (staticLayout.getWidth() / 2.0f));
        this.h.setAlpha((int) (fv8a(f3, 0.0f, 1.0f) * 255.0f));
        staticLayout.draw(canvas);
        canvas.restore();
    }

    public void g(Canvas canvas, Path path, float f, boolean z) {
        a();
        Paint paint = this.b != null ? this.b.getPaint("paintChatActionBackground") : null;
        if (paint == null) {
            paint = Theme.getThemePaint("paintChatActionBackground");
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

    public boolean h(long j) {
        if (this.e.target == 0.0f && this.e.isAtRest()) {
            return !this.u || j - this.C >= 440;
        }
        return false;
    }

    public float i() {
        if (j()) {
            return (this.t && !this.u && h(System.currentTimeMillis())) ? 0.0f : 1.0f;
        }
        return 0.0f;
    }

    public boolean j() {
        if (this.k.isEmpty()) {
            return false;
        }
        return this.s || this.t;
    }

    public float k(long j) {
        if (!this.t) {
            return CubicBezierInterpolator.EASE_OUT_QUINT.getInterpolation(fv8a((j - this.B) / 220.0f, 0.0f, 1.0f));
        }
        if (this.u) {
            return 1.0f;
        }
        return fv8a(this.e.current, 0.0f, 1.0f);
    }

    public void l(float f) {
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
            int b = fv8b(Math.round(f2), 0, this.k.size() - 1);
            int i = this.G;
            if (b != i && Math.abs(f2 - i) >= 0.62f) {
                this.G = b;
                this.I = b;
                this.J = System.currentTimeMillis();
                this.a.performHapticFeedback(9, 2);
                this.a.invalidate();
            }
            this.a.invalidate();
        }
    }

    public boolean m(ArrayList<OpexgramSwipeActions.Action> list, float f, float f2, float f3, float f4) {
        if (list.size() < 2) {
            return false;
        }
        View view = this.a;
        view.removeCallbacks(this.q);
        ArrayList<OpexgramSwipeActions.Action> actionList = this.k;
        actionList.clear();
        actionList.addAll(list);
        ArrayList<Drawable> drawableList = this.l;
        drawableList.clear();
        int size = actionList.size();
        if (this.o.length < size) {
            this.o = new float[size];
            this.p = new float[size];
            this.n = new float[size];
        }
        for (int i = 0; i < size; i++) {
            OpexgramSwipeActions.Action action = actionList.get(i);
            int iconRes = action.filledIconRes;
            Drawable drawable = this.m.get(iconRes);
            if (drawable == null) {
                try {
                    drawable = view.getContext().getResources().getDrawable(iconRes).mutate();
                    this.m.put(iconRes, drawable);
                } catch (Throwable ignore) {
                }
            }
            drawableList.add(drawable);
            this.n[i] = action.iconScale;
        }
        this.E = OpexgramSwipeActions.isCompact();
        this.F = (OpexgramSwipeActions.getThreshold() * AndroidUtilities.dp(40.0f)) / 100.0f;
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
        float a = fv8a(f2, f3 + dp, f4 - dp);
        this.L = (a + dp2 <= f4 || a - dp2 < f3) ? 1 : -1;
        this.r = false;
        this.s = false;
        this.t = false;
        this.u = false;
        this.v = false;
        this.w = false;
        this.x = 0;
        this.D = 0L;
        this.c.reset(0.0f);
        this.d.initialized = false;
        this.d.velocity = 0.0f;
        this.e.reset(1.0f);
        return true;
    }

    public void n() {
        if (this.r) {
            this.r = false;
            this.a.removeCallbacks(this.q);
            this.s = true;
            this.v = true;
            this.O = this.N;
            this.B = System.currentTimeMillis();
            this.a.invalidate();
        }
    }

    public float o() {
        float dp = AndroidUtilities.dp(16.0f) * 1.12f;
        float dp2 = AndroidUtilities.dp(40.0f) * (this.k.size() - 1);
        float f = this.R;
        float f2 = f + dp;
        float f3 = this.S;
        float f4 = f3 - dp;
        if (this.L > 0) {
            f4 -= dp2;
        } else {
            f2 += dp2;
        }
        return f2 > f4 ? (this.L > 0 ? f + dp : f3 - dp) : fv8a(this.Q, f2, f4);
    }
}
