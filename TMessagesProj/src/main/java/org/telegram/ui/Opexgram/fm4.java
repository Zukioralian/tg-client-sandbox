package org.telegram.ui.Opexgram;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.AnimatedFloat;
import org.telegram.ui.Components.CubicBezierInterpolator;

public final class fm4 extends View {
    public final TextPaint a;
    public final TextPaint b;
    public final Paint c;
    public final String[] d;
    public final float[] e;
    public final float[] f;
    public final float[] h;
    public final float[] l;
    public final AnimatedFloat[] n;
    public final em4 p;
    public int r;
    public int s;
    public int t;
    public int v;
    public int w;
    public final /* synthetic */ gm4 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fm4(gm4 gm4Var, Context context) {
        super(context);
        this.x = gm4Var;
        TextPaint textPaint = new TextPaint(1);
        this.a = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.b = textPaint2;
        this.c = new Paint(1);
        int[] iArr = gm4.T;
        this.d = new String[4];
        this.e = new float[4];
        this.f = new float[4];
        this.h = new float[4];
        this.l = new float[4];
        this.n = new AnimatedFloat[4];
        em4 em4Var = new em4(this, this);
        this.p = em4Var;
        this.r = -1;
        this.s = -1;
        this.t = -1;
        this.v = -1;
        this.w = -1;
        mw6.l(this, em4Var);
        textPaint.setTextSize(AndroidUtilities.dp(12.0f));
        textPaint2.setTextSize(AndroidUtilities.dp(12.0f));
        textPaint2.setTypeface(AndroidUtilities.bold());
        int i = 0;
        while (true) {
            String[] strArr = this.d;
            if (i >= strArr.length) {
                return;
            }
            strArr[i] = LocaleController.getString(gm4.T[i]);
            this.e[i] = this.a.measureText(this.d[i]);
            this.f[i] = this.b.measureText(this.d[i]);
            this.n[i] = new AnimatedFloat(this, 0L, 220L, CubicBezierInterpolator.EASE_OUT);
            i++;
        }
    }

    public final int a(float f) {
        float dp = AndroidUtilities.dp(8.0f);
        int i = -1;
        float f2 = Float.MAX_VALUE;
        for (int i2 = 0; i2 < this.d.length; i2++) {
            float f3 = this.l[i2];
            if (f >= f3 - dp) {
                float f4 = this.f[i2];
                if (f <= f3 + f4 + dp) {
                    float abs = Math.abs(f - ((f4 / 2.0f) + f3));
                    if (abs < f2) {
                        i = i2;
                        f2 = abs;
                    }
                }
            }
        }
        return i;
    }

    public final void b(int i) {
        float[] fArr;
        float[] fArr2;
        float f;
        float f2;
        xl4.h();
        boolean z = xl4.h;
        int i2 = this.r;
        gm4 gm4Var = this.x;
        if (i2 == i && this.s == 0 && this.t == gm4Var.w && this.v == (z ? 1 : 0)) {
            return;
        }
        this.r = i;
        int i3 = 0;
        this.s = 0;
        this.t = gm4Var.w;
        this.v = z ? 1 : 0;
        float dp = i - AndroidUtilities.dp(32.0f);
        float dp2 = AndroidUtilities.dp(8.0f);
        int length = this.d.length;
        while (true) {
            fArr = this.l;
            fArr2 = this.f;
            if (i3 >= length) {
                break;
            }
            float h = (gm4Var.h(xl4.n(i3)) * dp) + AndroidUtilities.dp(16.0f);
            this.h[i3] = h;
            fArr[i3] = Utilities.clamp(i3 == 0 ? h - AndroidUtilities.dp(2.0f) : i3 == length + (-1) ? (h - fArr2[i3]) + AndroidUtilities.dp(2.0f) : h - (fArr2[i3] / 2.0f), i - fArr2[i3], 0.0f);
            i3++;
        }
        for (int i4 = 1; i4 < length; i4++) {
            int i5 = i4 - 1;
            fArr[i4] = Math.max(fArr[i4], fArr[i5] + fArr2[i5] + dp2);
        }
        int i6 = length - 1;
        for (int i7 = i6; i7 >= 0; i7--) {
            if (i7 == i6) {
                f = i;
                f2 = fArr2[i7];
            } else {
                f = fArr[i7 + 1] - dp2;
                f2 = fArr2[i7];
            }
            fArr[i7] = Math.min(fArr[i7], f - f2);
        }
    }

    public final float c(float f, int i) {
        float[] fArr = this.l;
        if (i == 0) {
            return fArr[i];
        }
        int length = this.d.length - 1;
        float[] fArr2 = this.f;
        if (i == length) {
            return (fArr[i] + fArr2[i]) - f;
        }
        return xu0.l(fArr2[i], f, 2.0f, fArr[i]);
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return this.p.dispatchHoverEvent(motionEvent) || super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int width = getWidth();
        if (width <= 0) {
            return;
        }
        b(width);
        xl4.h();
        int f = xl4.g ? xl4.f() : -1;
        float dp = AndroidUtilities.dp(4.0f);
        float dp2 = AndroidUtilities.dp(23.0f);
        int i = 0;
        while (true) {
            String[] strArr = this.d;
            if (i >= strArr.length) {
                return;
            }
            float f2 = this.n[i].set(i == f ? 1.0f : 0.0f);
            float f3 = i == this.w ? 0.6f : 1.0f;
            gm4 gm4Var = this.x;
            int f4 = cw0.f(f2, gm4Var.S, gm4Var.N);
            Paint paint = this.c;
            paint.setColor(f4);
            canvas.drawCircle(this.h[i], dp, x93.B(1.0f, f2, AndroidUtilities.dpf2(1.5f)), paint);
            if (f2 < 1.0f) {
                int multAlpha = Theme.multAlpha(gm4Var.R, (1.0f - f2) * f3);
                TextPaint textPaint = this.a;
                textPaint.setColor(multAlpha);
                canvas.drawText(strArr[i], c(this.e[i], i), dp2, textPaint);
            }
            if (f2 > 0.0f) {
                int multAlpha2 = Theme.multAlpha(gm4Var.N, f2 * f3);
                TextPaint textPaint2 = this.b;
                textPaint2.setColor(multAlpha2);
                canvas.drawText(strArr[i], c(this.f[i], i), dp2, textPaint2);
            }
            i++;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            int a = a(motionEvent.getX());
            this.w = a;
            if (a < 0) {
                return false;
            }
            invalidate();
            return true;
        }
        if (actionMasked == 1) {
            int i = this.w;
            if (i >= 0) {
                this.w = -1;
                invalidate();
                if (a(motionEvent.getX()) == i) {
                    xl4.h();
                    if (!xl4.g || xl4.f() != i) {
                        gm4 gm4Var = this.x;
                        AndroidUtilities.vibrateCursor(gm4Var);
                        gm4Var.e(xl4.n(i), i);
                    }
                }
            }
        } else {
            if (actionMasked == 3) {
                this.w = -1;
                invalidate();
                return true;
            }
            if (this.w < 0) {
                return false;
            }
        }
        return true;
    }
}
