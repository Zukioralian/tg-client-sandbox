package org.telegram.ui.Opexgram;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.AnimationUtils;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.AnimatedFloat;
import org.telegram.ui.Components.RecyclerListView;

import java.util.Arrays;
import java.util.HashSet;

public final class ki4 extends View implements Theme.Colorable {
    public static final int[] f0 = {14, 13, 12, 11};
    public boolean[] E = new boolean[0];
    public float[] F = new float[0];
    public float[] G = new float[0];
    public float[] H = new float[0];
    public AnimatedFloat[] I = new AnimatedFloat[0];
    public g53[] J = new g53[0];
    public long[] K = new long[0];
    public boolean L;
    public boolean M;
    public int N;
    public int O = -1;
    public long P;
    public int Q;
    public int R = 12;
    public final byte S = 56;
    public final byte T = 48;
    public float U;
    public Utilities.Callback<Integer> V;
    public int W;
    public final Theme.ResourcesProvider a;
    public int a0;
    public final Paint b = new Paint(1);
    public int b0;
    public final TextPaint c;
    public int c0;
    public final TextPaint d;
    public PorterDuffColorFilter d0;
    public final RectF e;
    public PorterDuffColorFilter e0;
    private final Path f;
    public final float[] h;
    public final Drawable l;
    public Drawable[] n;
    public CharSequence p;
    public CharSequence r;
    public StaticLayout s;
    public float t;
    public int v;
    public String[] w;
    public int[] x;
    public CharSequence[] y;
    public float[] z;

    public ki4(Context context, Theme.ResourcesProvider resourcesProvider) {
        super(context);
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.d = textPaint2;
        this.e = new RectF();
        this.f = new Path();
        this.h = new float[8];
        this.n = new Drawable[0];
        this.w = new String[0];
        this.y = new CharSequence[0];
        this.z = new float[0];
        this.a = resourcesProvider;
        float dp = AndroidUtilities.dp(f0[0]);
        this.U = dp;
        textPaint.setTextSize(dp);
        textPaint.setTypeface(AndroidUtilities.bold());
        textPaint.setTextAlign(Paint.Align.LEFT);
        textPaint2.setTextSize(AndroidUtilities.dp(16.0f));
        this.l = context.getDrawable(org.telegram.messenger.R.drawable.msg_check_s).mutate();
        updateColors();
    }

    private void setPressedIndex(int i) {
        int i2 = this.O;
        if (i2 == i) {
            return;
        }
        if (i2 >= 0) {
            long[] jArr = this.K;
            if (i2 < jArr.length) {
                jArr[i2] = AnimationUtils.currentAnimationTimeMillis();
            }
        }
        this.O = i;
        if (i >= 0) {
            long[] jArr2 = this.K;
            if (i < jArr2.length) {
                jArr2[i] = 0;
            }
        }
        invalidate();
    }

    public final void a() {
        int measuredWidth = getMeasuredWidth();
        if (measuredWidth == 0 || measuredWidth == this.Q || this.w.length == 0) {
            return;
        }
        this.Q = measuredWidth;
        int length = this.w.length;
        float max = Math.max(0.0f, (getMeasuredWidth() - (AndroidUtilities.dp(this.R) * 2.0f)) - ((length - 1) * AndroidUtilities.dp(2.0f)));
        float dp = AndroidUtilities.dp(10.0f) << 1;
        float dp2 = AndroidUtilities.dp(24.0f);
        float f = 0.0f;
        int i = 0;
        boolean z = false;
        while (true) {
            TextPaint textPaint = this.c;
            if (i >= 4 || z) {
                break;
            }
            textPaint.setTextSize(AndroidUtilities.dp(f0[i]));
            f = 0.0f;
            float f2 = 0.0f;
            for (int i2 = 0; i2 < length; i2++) {
                float measureText = textPaint.measureText(this.w[i2]) + dp;
                Drawable[] drawableArr = this.n;
                this.F[i2] = measureText + ((i2 >= drawableArr.length || drawableArr[i2] == null) ? 0.0f : dp2);
                f2 = Math.max(f2, this.F[i2]);
                f += this.F[i2];
            }
            float f3 = length;
            if (f2 * f3 <= max) {
                Arrays.fill(this.F, max / f3);
            } else if (f <= max) {
                float f4 = (max - f) / f3;
                for (int i3 = 0; i3 < length; i3++) {
                    float[] fArr = this.F;
                    fArr[i3] = fArr[i3] + f4;
                }
            } else {
                i++;
            }
            z = true;
            i++;
        }
        if (!z && f > 0.0f) {
            float f5 = max / f;
            for (int i4 = 0; i4 < length; i4++) {
                float[] fArr2 = this.F;
                fArr2[i4] = fArr2[i4] * f5;
            }
        }
        this.U = this.c.getTextSize();
        boolean z2 = true;
        for (int i5 = 0; i5 < length; i5++) {
            Drawable[] drawableArr2 = this.n;
            boolean z3 = i5 < drawableArr2.length && drawableArr2[i5] != null;
            float f6 = this.F[i5] - dp;
            String str = this.w[i5];
            float dp3 = AndroidUtilities.dp(16.0f);
            if (z3) {
                f6 -= dp2;
            }
            CharSequence ellipsize = TextUtils.ellipsize(str, this.c, Math.max(dp3, f6), TextUtils.TruncateAt.END);
            this.y[i5] = ellipsize;
            this.z[i5] = this.c.measureText(ellipsize, 0, ellipsize.length());
            if (!z3 && this.z[i5] + dp2 > this.F[i5] - (AndroidUtilities.dp(6.0f) << 1)) {
                z2 = false;
            }
        }
        for (int i6 = 0; i6 < length; i6++) {
            boolean[] zArr = this.E;
            if (z2) {
                Drawable[] drawableArr3 = this.n;
                if (i6 >= drawableArr3.length || drawableArr3[i6] == null) {
                    zArr[i6] = true;
                }
            }
            zArr[i6] = false;
        }
    }

    @Override
    public final void addColorKeys(HashSet<Integer> hashSet) {
    }

    public final void b() {
        int measuredWidth = getMeasuredWidth();
        CharSequence charSequence = this.p;
        if (charSequence == null) {
            this.r = null;
            this.s = null;
        } else if (measuredWidth != 0 && measuredWidth != this.v) {
            this.v = measuredWidth;
            int max = Math.max(0, measuredWidth - (AndroidUtilities.dp(21.0f) << 1));
            CharSequence ellipsize = TextUtils.ellipsize(this.p, this.d, max, TextUtils.TruncateAt.END);
            this.r = ellipsize;
            if (ellipsize instanceof Spanned) {
                StaticLayout staticLayout = new StaticLayout(this.r, this.d, max, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                this.s = staticLayout;
                this.t = staticLayout.getLineWidth(0);
                return;
            }
            this.s = null;
            this.t = this.d.measureText(ellipsize, 0, ellipsize.length());
        }
    }

    public final float c(float f, int i) {
        float min = Math.min(f, this.H[i]);
        float[] fArr = this.H;
        fArr[i] = fArr[i] - min;
        float[] fArr2 = this.G;
        fArr2[i] = fArr2[i] - min;
        return min;
    }

    public final int d(float f) {
        int length = this.w.length;
        if (length == 0 || this.G.length != length) {
            return -1;
        }
        boolean z = LocaleController.isRTL;
        float dp = AndroidUtilities.dp(this.R);
        for (int i = 0; i < length; i++) {
            int i2 = z ? (length - 1) - i : i;
            if (f < (this.G[i2] + dp) + (AndroidUtilities.dp(2.0f) / 2.0f)) {
                return i2;
            }
            dp += this.G[i2] + AndroidUtilities.dp(2.0f);
        }
        if (z) {
            return 0;
        }
        return length - 1;
    }

    public final boolean e(int i) {
        return this.L ? (this.N & (1 << i)) != 0 : this.N == i;
    }

    public final void f(RecyclerListView recyclerListView) {
        boolean z = recyclerListView != null && recyclerListView.splitSections();
        int i = pp4.d;
        int i2 = z ? 12 : 21;
        if (this.R != i2) {
            this.R = i2;
            this.Q = 0;
            a();
            invalidate();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        f(parent instanceof RecyclerListView ? (RecyclerListView) parent : null);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.O = -1;
        this.P = 0L;
        int i = 0;
        while (true) {
            g53[] g53VarArr = this.J;
            if (i >= g53VarArr.length) {
                return;
            }
            g53VarArr[i].e(0.0f);
            this.K[i] = 0;
            i++;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int length = this.w.length;
        if (length == 0 || this.G.length != length) {
            return;
        }
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        long j = this.P;
        float f = ((float) (j == 0 ? 16L : currentAnimationTimeMillis - j)) / 1000.0f;
        int i = 0;
        boolean z = false;
        while (true) {
            g53[] g53VarArr = this.J;
            if (i >= g53VarArr.length) {
                break;
            }
            g53 g53Var = g53VarArr[i];
            float f2 = this.O == i ? 1.0f : 0.0f;
            long[] jArr = this.K;
            long j2 = jArr[i];
            if (j2 != 0) {
                if (g53Var.d <= 0.75f && currentAnimationTimeMillis - j2 < 1000) {
                    f2 = 1.0f;
                } else {
                    jArr[i] = 0;
                }
            }
            if (f > 0.0f && (g53Var.e != f2 || !g53Var.b())) {
                g53Var.g(f2, f, true);
            }
            if (this.K[i] != 0 || !g53Var.b() || g53Var.d != f2) {
                z = true;
            }
            i++;
        }
        if (!z) {
            currentAnimationTimeMillis = 0;
        }
        this.P = currentAnimationTimeMillis;
        int length2 = this.G.length;
        for (int i2 = 0; i2 < length2; i2++) {
            float[] fArr = this.G;
            float[] fArr2 = this.F;
            fArr[i2] = fArr2[i2];
            this.H[i2] = fArr2[i2] * 0.15f;
        }
        if (length2 >= 2) {
            for (int i3 = 0; i3 < length2; i3++) {
                float f3 = this.J[i3].d;
                if (f3 != 0.0f) {
                    float f4 = this.F[i3] * 0.15f * f3;
                    float[] fArr3 = this.G;
                    if (i3 == 0) {
                        fArr3[i3] = fArr3[i3] + c(f4, i3 + 1);
                    } else if (i3 == length2 - 1) {
                        fArr3[i3] = fArr3[i3] + c(f4, i3 - 1);
                    } else {
                        float f5 = f4 / 2.0f;
                        fArr3[i3] = fArr3[i3] + c(f5, i3 - 1) + c(f5, i3 + 1);
                    }
                }
            }
        }
        boolean z2 = LocaleController.isRTL;
        if (this.r != null) {
            float measuredWidth = z2 ? (getMeasuredWidth() - AndroidUtilities.dp(21.0f)) - this.t : AndroidUtilities.dp(21.0f);
            float dp = AndroidUtilities.dp(21.0f) + (AndroidUtilities.dp(16.0f) * 0.36f);
            if (this.s != null) {
                canvas.save();
                canvas.translate(measuredWidth - this.s.getLineLeft(0), dp - this.s.getLineBaseline(0));
                this.s.draw(canvas);
                canvas.restore();
            } else {
                CharSequence charSequence = this.r;
                canvas.drawText(charSequence, 0, charSequence.length(), measuredWidth, dp, this.d);
            }
        }
        float dp2 = (this.p == null ? 0 : AndroidUtilities.dp(32.0f)) + ((AndroidUtilities.dp(this.S) - AndroidUtilities.dp(this.T)) / 2.0f);
        float dp3 = AndroidUtilities.dp(this.T) + dp2;
        float dp4 = AndroidUtilities.dp(this.T) / 2.0f;
        int dp5 = AndroidUtilities.dp(18.0f);
        float dp6 = AndroidUtilities.dp(this.R);
        for (int i4 = 0; i4 < length; i4++) {
            int i5 = z2 ? (length - 1) - i4 : i4;
            float f6 = this.I[i5].set(e(i5) ? 1.0f : 0.0f);
            float clamp = Utilities.clamp(this.J[i5].d, 1.0f, 0.0f);
            int f7 = cw0.f(f6, this.b0, this.c0);
            RectF rectF = this.e;
            rectF.set(dp6, dp2, this.G[i5] + dp6, dp3);
            float lerp = AndroidUtilities.lerp(AndroidUtilities.lerp(AndroidUtilities.dpf2(8.0f), dp4, f6), AndroidUtilities.dpf2(4.0f), clamp);
            float f8 = i4 == 0 ? dp4 : lerp;
            if (i4 == length - 1) {
                lerp = dp4;
            }
            float[] fArr4 = this.h;
            fArr4[7] = f8;
            fArr4[6] = f8;
            fArr4[1] = f8;
            fArr4[0] = f8;
            fArr4[5] = lerp;
            fArr4[4] = lerp;
            fArr4[3] = lerp;
            fArr4[2] = lerp;
            int f9 = cw0.f(f6, this.W, this.a0);
            Paint paint = this.b;
            paint.setColor(f9);
            this.f.rewind();
            this.f.addRoundRect(rectF, fArr4, Path.Direction.CW);
            canvas.drawPath(this.f, paint);
            if (clamp > 0.0f) {
                nv1.q(clamp, 0.1f, f7, paint);
                canvas.drawPath(this.f, paint);
            }
            Drawable[] drawableArr = this.n;
            Drawable drawable = i5 < drawableArr.length ? drawableArr[i5] : null;
            CharSequence charSequence2 = this.y[i5];
            float f10 = charSequence2 == null ? 0.0f : this.z[i5];
            float dp7 = AndroidUtilities.dp(24.0f) * (drawable != null ? 1.0f : this.E[i5] ? f6 : 0.0f);
            float A = rq5.A(f10, dp7, 2.0f, rectF.centerX());
            float f11 = z2 ? (f10 + A + dp7) - dp5 : A;
            float f12 = z2 ? A : dp7 + A;
            int centerY = (int) (rectF.centerY() - (dp5 / 2.0f));
            canvas.save();
            canvas.clipRect(rectF);
            if (drawable != null) {
                int i6 = (int) f11;
                drawable.setBounds(i6, centerY, i6 + dp5, centerY + dp5);
                drawable.setColorFilter(f6 > 0.5f ? this.d0 : this.e0);
                drawable.setAlpha((int) (((f6 * 0.45f) + 0.55f) * 255.0f));
                drawable.draw(canvas);
            } else if (this.E[i5] && f6 > 0.01f) {
                int i7 = (int) f11;
                Drawable drawable2 = this.l;
                drawable2.setBounds(i7, centerY, i7 + dp5, centerY + dp5);
                drawable2.setColorFilter(this.d0);
                drawable2.setAlpha((int) (f6 * 255.0f));
                canvas.save();
                canvas.scale(f6, f6, f11 + (dp5 / 2.0f), rectF.centerY());
                drawable2.draw(canvas);
                canvas.restore();
            }
            if (charSequence2 != null) {
                TextPaint textPaint = this.c;
                textPaint.setColor(f7);
                canvas.drawText(charSequence2, 0, charSequence2.length(), f12, rectF.centerY() + (this.U * 0.36f), textPaint);
            }
            canvas.restore();
            dp6 += this.G[i5] + AndroidUtilities.dp(2.0f);
        }
        if (z) {
            invalidate();
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(this.L ? "android.widget.CheckBox" : "android.widget.RadioGroup");
        accessibilityNodeInfo.setCheckable(true);
        StringBuilder sb = new StringBuilder();
        CharSequence charSequence = this.p;
        if (charSequence != null) {
            sb.append(charSequence);
        }
        boolean z = false;
        for (int i = 0; i < this.w.length; i++) {
            if (e(i)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(this.w[i]);
                z = true;
            }
        }
        accessibilityNodeInfo.setChecked(z);
        accessibilityNodeInfo.setContentDescription(sb);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        a();
        b();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), AndroidUtilities.dp(this.S) + (this.p == null ? 0 : AndroidUtilities.dp(38.0f)));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            if (motionEvent.getY() < (this.p == null ? 0 : AndroidUtilities.dp(32.0f))) {
                return false;
            }
            int d = d(motionEvent.getX());
            setPressedIndex(d);
            if (d < 0) {
                return false;
            }
            return true;
        } else if (actionMasked == 2) {
            if (this.O >= 0 && d(motionEvent.getX()) != this.O) {
                setPressedIndex(-1);
                return true;
            }
            return true;
        } else if (actionMasked == 1) {
            int i = this.O;
            if (i >= 0) {
                setPressedIndex(-1);
                if (this.L) {
                    this.N ^= 1 << i;
                } else if (this.N != i) {
                    this.N = i;
                } else {
                    return true;
                }
                AndroidUtilities.vibrateCursor(this);
                invalidate();
                Utilities.Callback<Integer> callback = this.V;
                if (callback != null) {
                    callback.run(Integer.valueOf(i));
                    return true;
                }
                return true;
            }
            return true;
        } else {
            if (actionMasked == 3) {
                setPressedIndex(-1);
            }
            return super.onTouchEvent(motionEvent);
        }
    }

    @Override
    public void setBackgroundColor(int i) {
    }

    public void setTitle(CharSequence charSequence) {
        if (TextUtils.equals(this.p, charSequence)) {
            return;
        }
        boolean z = (this.p == null) != (charSequence == null);
        this.p = charSequence;
        this.v = 0;
        b();
        if (z) {
            requestLayout();
        }
        invalidate();
    }

    @Override
    public final void updateColors() {
        Theme.ResourcesProvider resourcesProvider = this.a;
        int color = Theme.getColor(Theme.key_windowBackgroundWhiteBlueIcon, resourcesProvider);
        android.util.LongSparseArray longSparseArray = uh4.a;
        int o = cw0.o(color, 255);
        int color2 = Theme.getColor(Theme.key_windowBackgroundWhiteBlackText, resourcesProvider);
        this.W = Theme.multAlpha(Theme.getColor(Theme.key_switchTrack, resourcesProvider), 0.18f);
        this.a0 = cw0.f(0.28f, Theme.getColor(Theme.key_windowBackgroundWhite, resourcesProvider), o);
        this.b0 = color2;
        this.d.setColor(color2);
        int f = cw0.f(0.65f, color2, o);
        this.c0 = f;
        this.d0 = new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN);
        this.e0 = new PorterDuffColorFilter(this.b0, PorterDuff.Mode.SRC_IN);
        invalidate();
    }
}
