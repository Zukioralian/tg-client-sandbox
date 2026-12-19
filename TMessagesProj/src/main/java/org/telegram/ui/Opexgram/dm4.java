package org.telegram.ui.Opexgram;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.View;
import org.telegram.messenger.AndroidUtilities;

public final class dm4 extends View {
    public final Paint a;
    public final Paint b;
    private final Path c;
    private final Path d;
    public final RectF e;
    public final RectF f;
    public final ca4 h;
    public int l;
    public int n;
    public float p;
    public int r;
    public LinearGradient s;
    public LinearGradient t;
    public final /* synthetic */ gm4 v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dm4(gm4 gm4Var, Context context) {
        super(context);
        this.v = gm4Var;
        this.a = new Paint(1);
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new Path();
        this.d = new Path();
        this.e = new RectF();
        this.f = new RectF();
        this.h = new ca4(0);
        this.p = -1.0f;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        setImportantForAccessibility(2);
    }

    public final void a(Canvas canvas, float f, float f2, float f3, float f4, float f5, int i, int i2) {
        RectF rectF = this.f;
        rectF.set(f, f2, f3, f4);
        Paint paint = this.a;
        paint.setColor(i);
        canvas.drawRoundRect(rectF, f5, f5, paint);
        float f6 = (f3 - f) * 0.42f;
        float dpf2 = AndroidUtilities.dpf2(7.0f);
        float f7 = f + f3;
        float f8 = f2 + f4;
        rectF.set((f7 - f6) / 2.0f, (f8 - dpf2) / 2.0f, (f7 + f6) / 2.0f, (f8 + dpf2) / 2.0f);
        paint.setColor(i2);
        float f9 = dpf2 / 2.0f;
        canvas.drawRoundRect(rectF, f9, f9, paint);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        int width = getWidth();
        int height = getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        float max = Math.max(2.0f, AndroidUtilities.dpf2(1.0f));
        RectF rectF = this.e;
        float f4 = max / 2.0f;
        float f5 = width - f4;
        float f6 = height;
        aa4 aa4Var = eh5.a;
        xl4.h();
        float min = Math.min(!xl4.g ? AndroidUtilities.dp(12.0f) : xl4.a(4, AndroidUtilities.dp(28.0f)), (f5 - f4) / 2.0f);
        if (this.l == width && this.n == height && this.p == min) {
            f = 1.0f;
            f2 = 2.0f;
        } else {
            this.l = width;
            this.n = height;
            this.p = min;
            this.d.rewind();
            this.d.moveTo(f4, f6);
            Path path = this.d;
            if (min >= 0.5f) {
                path.lineTo(f4, f4 + min);
                float f7 = min * 2.0f;
                float f8 = f4 + f7;
                rectF.set(f4, f4, f8, f8);
                f = 1.0f;
                f2 = 2.0f;
                this.d.arcTo(rectF, 180.0f, 90.0f, false);
                this.d.lineTo(f5 - min, f4);
                rectF.set(f5 - f7, f4, f5, f8);
                this.d.arcTo(rectF, 270.0f, 90.0f, false);
            } else {
                f = 1.0f;
                f2 = 2.0f;
                path.lineTo(f4, f4);
                this.d.lineTo(f5, f4);
            }
            this.d.lineTo(f5, f6);
            this.c.set(this.d);
            this.c.close();
        }
        gm4 gm4Var = this.v;
        if (this.r != height || this.s == null) {
            this.r = height;
            int i = gm4Var.H;
            float f9 = f6 * 0.6f;
            int o = cw0.o(i, 0);
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            this.s = new LinearGradient(0.0f, f9, 0.0f, f6, i, o, tileMode);
            int i2 = gm4Var.I;
            this.t = new LinearGradient(0.0f, f9, 0.0f, f6, i2, cw0.o(i2, 0), tileMode);
        }
        this.a.setColor(this.v.H);
        this.a.setShader(this.s);
        canvas.drawPath(this.c, this.a);
        this.a.setShader(null);
        float dp = AndroidUtilities.dp(16.0f);
        float dp2 = width - AndroidUtilities.dp(16.0f);
        float dp3 = AndroidUtilities.dp(16.0f);
        int dp4 = AndroidUtilities.dp(40.0f);
        this.a.setColor(-1);
        this.a.setShader(this.v.r.a(dp, dp3, dp4));
        int[] iArr = ca4.k;
        ga4.a();
        if (ga4.f) {
            this.h.g(true);
            float f10 = dp4;
            canvas.drawPath(this.h.j(dp, dp3, dp + f10, dp3 + f10, f10 / f2, 1.0f), this.a);
            if (this.h.j) {
                invalidate();
            }
        } else {
            float f11 = dp4;
            float b = eh5.b(f11 / f2);
            this.f.set(dp, dp3, dp + f11, f11 + dp3);
            canvas.drawRoundRect(this.f, b, b, this.a);
        }
        this.a.setShader(null);
        float dp5 = (AndroidUtilities.dp(4.0f) / f2) + dp3;
        float dp6 = AndroidUtilities.dp(36.0f);
        float b2 = xl4.b(dp6 / f2, 3);
        RectF rectF2 = this.f;
        rectF2.set(dp2 - dp6, dp5, dp2, dp6 + dp5);
        Paint paint = this.a;
        gm4 gm4Var2 = this.v;
        paint.setColor(gm4Var2.J);
        canvas.drawRoundRect(rectF2, b2, b2, paint);
        paint.setColor(gm4Var2.M);
        float centerX = rectF2.centerX();
        float centerY = rectF2.centerY();
        float dpf2 = AndroidUtilities.dpf2(1.8f);
        float dp7 = AndroidUtilities.dp(5.0f);
        canvas.drawCircle(centerX, centerY - dp7, dpf2, paint);
        canvas.drawCircle(centerX, centerY, dpf2, paint);
        canvas.drawCircle(centerX, centerY + dp7, dpf2, paint);
        float dp8 = AndroidUtilities.dp(52.0f) + dp;
        gm4 gm4Var3 = this.v;
        Paint paint2 = this.a;
        RectF rectF3 = this.f;
        float dp9 = (dp2 - AndroidUtilities.dp(48.0f)) - dp8;
        if (dp9 <= 0.0f) {
            f3 = 52.0f;
        } else {
            f3 = 52.0f;
            float min2 = Math.min(dp9, Math.max(AndroidUtilities.dp(64.0f), dp9 * 0.62f));
            rectF3.set(dp8, AndroidUtilities.dp(9.0f) + dp3, dp8 + min2, AndroidUtilities.dp(19.0f) + dp3);
            paint2.setColor(gm4Var3.K);
            canvas.drawRoundRect(rectF3, rectF3.height() / f2, rectF3.height() / f2, paint2);
            rectF3.set(dp8, AndroidUtilities.dp(25.0f) + dp3, (min2 * 0.6f) + dp8, AndroidUtilities.dp(32.0f) + dp3);
            paint2.setColor(gm4Var3.L);
            canvas.drawRoundRect(rectF3, rectF3.height() / f2, rectF3.height() / f2, paint2);
        }
        float dp10 = dp3 + AndroidUtilities.dp(f3);
        float dp11 = AndroidUtilities.dp(32.0f);
        float f12 = dp11 / f2;
        float b3 = xl4.b(f12, 1);
        RectF rectF4 = this.f;
        rectF4.set(dp, dp10, dp2, dp10 + dp11);
        Paint paint3 = this.a;
        gm4 gm4Var4 = this.v;
        paint3.setColor(gm4Var4.J);
        canvas.drawRoundRect(rectF4, b3, b3, paint3);
        float dp12 = AndroidUtilities.dp(17.0f) + dp;
        float dpf22 = (f12 + dp10) - AndroidUtilities.dpf2(f);
        Paint paint4 = this.b;
        paint4.setColor(gm4Var4.M);
        paint4.setStrokeWidth(AndroidUtilities.dpf2(1.6f));
        canvas.drawCircle(dp12, dpf22, AndroidUtilities.dpf2(4.5f), paint4);
        canvas.drawLine(AndroidUtilities.dpf2(3.4f) + dp12, AndroidUtilities.dpf2(3.4f) + dpf22, AndroidUtilities.dpf2(6.5f) + dp12, AndroidUtilities.dpf2(6.5f) + dpf22, paint4);
        float dpf23 = AndroidUtilities.dpf2(7.0f);
        float f13 = f2;
        float f14 = dp2 - dp;
        rectF4.set(AndroidUtilities.dp(32.0f) + dp, xu0.l(dp11, dpf23, f13, dp10), (0.34f * f14) + AndroidUtilities.dp(32.0f) + dp, of4.c(dp11, dpf23, f13, dp10));
        paint3.setColor(gm4Var4.L);
        float f15 = dpf23 / f13;
        canvas.drawRoundRect(rectF4, f15, f15, paint3);
        float dp13 = dp10 + AndroidUtilities.dp(42.0f);
        float dp14 = AndroidUtilities.dp(30.0f);
        float b4 = xl4.b(dp14 / f13, 5);
        float dp15 = (f14 - AndroidUtilities.dp(8.0f)) / f13;
        float f16 = dp13 + dp14;
        gm4 gm4Var5 = this.v;
        a(canvas, dp, dp13, dp + dp15, f16, b4, gm4Var5.N, gm4Var5.Q);
        a(canvas, dp2 - dp15, dp13, dp2, f16, b4, gm4Var5.O, gm4Var5.P);
        this.b.setColor(this.v.I);
        this.b.setStrokeWidth(max);
        this.b.setShader(this.t);
        canvas.drawPath(this.d, this.b);
        this.b.setShader(null);
    }
}
