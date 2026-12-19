package org.telegram.ui.Opexgram;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.AnimatedFloat;
import org.telegram.ui.Components.CubicBezierInterpolator;
import org.telegram.ui.Components.RadioButton;

public final class lg4 extends View {
    public int E;
    public final Theme.ResourcesProvider a;
    public final int b;
    public final String c;
    public final AnimatedFloat d;
    public final Paint e;
    public final Paint f;
    public final TextPaint h;
    public final RectF l;
    private final Path n;
    public final float[] p;
    public boolean r;
    public int s;
    public int t;
    public int v;
    public int w;
    public int x;
    public int y;
    public int z;

    public lg4(Context context, Theme.ResourcesProvider resourcesProvider, int i, int i2) {
        super(context);
        this.d = new AnimatedFloat(this, 0L, 320L, CubicBezierInterpolator.EASE_OUT_QUINT);
        this.e = new Paint(1);
        Paint paint = new Paint(1);
        this.f = paint;
        TextPaint textPaint = new TextPaint(1);
        this.h = textPaint;
        this.l = new RectF();
        this.n = new Path();
        this.p = new float[8];
        this.a = resourcesProvider;
        this.b = i;
        String string = LocaleController.getString(i2);
        this.c = string;
        setContentDescription(string);
        textPaint.setTextSize(AndroidUtilities.dp(13.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        d();
    }

    public static float b(float f, float f2, int i) {
        return Math.max(0.0f, Math.min(AndroidUtilities.dp(mg4.p[i]), ((f2 - f) / 3.0f) - AndroidUtilities.dp(7.0f)));
    }

    public static float c(float f, float f2, int i) {
        int[] iArr = mg4.l;
        return rq5.z(i, 0.5f, (f2 - f) / 3.0f, f);
    }

    public final void a(Canvas canvas, float f, float f2, float f3, int i) {
        if (f3 <= 0.0f) {
            return;
        }
        float f4 = f3 / 2.0f;
        float f5 = f - f4;
        float dp = f2 - (AndroidUtilities.dp(3.0f) / 2.0f);
        float f6 = f + f4;
        float dp2 = (AndroidUtilities.dp(3.0f) / 2.0f) + f2;
        RectF rectF = this.l;
        rectF.set(f5, dp, f6, dp2);
        Paint paint = this.e;
        paint.setColor(i);
        canvas.drawRoundRect(rectF, AndroidUtilities.dpf2(1.5f), AndroidUtilities.dpf2(1.5f), paint);
    }

    public final void d() {
        int i = Theme.key_windowBackgroundWhite;
        Theme.ResourcesProvider resourcesProvider = this.a;
        int color = Theme.getColor(i, resourcesProvider);
        this.x = Theme.getColor(Theme.key_windowBackgroundWhiteBlackText, resourcesProvider);
        int color2 = Theme.getColor(Theme.key_switchTrack, resourcesProvider);
        int f = cw0.f(0.12f, color, Color.rgb(Color.red(color2), Color.green(color2), Color.blue(color2)));
        this.s = f;
        int i2 = this.x;
        int[] iArr = g73.a;
        this.t = cw0.f(0.08f, f, i2);
        int color3 = Theme.getColor(Theme.key_actionBarTabLine, resourcesProvider);
        this.v = color3;
        this.w = g73.s(color3);
        this.y = Theme.multAlpha(this.x, 0.4f);
        this.z = Theme.multAlpha(this.x, 0.16f);
        this.E = Theme.multAlpha(this.x, 0.09f);
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        int i;
        float f3;
        int i2;
        int i3;
        int i4;
        float f4 = this.d.set(this.r);
        float measuredWidth = getMeasuredWidth();
        float dp = AndroidUtilities.dp(88.0f);
        RectF rectF = this.l;
        rectF.set(0.0f, 0.0f, measuredWidth, dp);
        int i5 = this.s;
        Paint paint = this.e;
        paint.setColor(i5);
        canvas.drawRoundRect(rectF, AndroidUtilities.dp(12.0f), AndroidUtilities.dp(12.0f), paint);
        int i6 = (f4 > 0.0f ? 1 : (f4 == 0.0f ? 0 : -1));
        Paint paint2 = this.f;
        if (i6 > 0) {
            float dpf2 = AndroidUtilities.dpf2(2.0f);
            paint2.setStrokeWidth(dpf2);
            paint2.setColor(Theme.multAlpha(this.v, f4));
            float f5 = dpf2 / 2.0f;
            rectF.inset(f5, f5);
            canvas.drawRoundRect(rectF, AndroidUtilities.dp(12.0f) - f5, AndroidUtilities.dp(12.0f) - f5, paint2);
        }
        canvas.save();
        float f6 = 1.0f;
        if (LocaleController.isRTL) {
            canvas.scale(-1.0f, 1.0f, measuredWidth / 2.0f, 0.0f);
        }
        float dp2 = AndroidUtilities.dp(7.0f);
        float dp3 = measuredWidth - AndroidUtilities.dp(7.0f);
        float f7 = dp3 - dp2;
        rectF.set(dp2, AndroidUtilities.dp(12.0f), (0.38f * f7) + dp2, AndroidUtilities.dp(17.0f));
        paint.setColor(this.z);
        canvas.drawRoundRect(rectF, AndroidUtilities.dpf2(2.5f), AndroidUtilities.dpf2(2.5f), paint);
        float dp4 = AndroidUtilities.dp(6.0f) + dp2;
        float dp5 = AndroidUtilities.dp(10.0f) + dp4;
        int i7 = 0;
        while (true) {
            int[] iArr = mg4.l;
            f = f6;
            if (i7 >= 2) {
                break;
            }
            float dp6 = AndroidUtilities.dp(iArr[i7]);
            paint.setColor(this.z);
            canvas.drawCircle(dp4, dp6, AndroidUtilities.dp(5.0f), paint);
            float f8 = ((dp3 - dp5) * mg4.n[i7]) + dp5;
            rectF.set(dp5, dp6 - AndroidUtilities.dpf2(3.5f), f8, dp6 - AndroidUtilities.dpf2(0.5f));
            canvas.drawRoundRect(rectF, AndroidUtilities.dpf2(1.5f), AndroidUtilities.dpf2(1.5f), paint);
            paint.setColor(this.E);
            rectF.set(dp5, AndroidUtilities.dpf2(1.5f) + dp6, nv1.y(f8, dp5, 0.7f, dp5), dp6 + AndroidUtilities.dp(4.0f));
            canvas.drawRoundRect(rectF, AndroidUtilities.dpf2(1.25f), AndroidUtilities.dpf2(1.25f), paint);
            i7++;
            f6 = f;
            dp4 = dp4;
            f7 = f7;
        }
        float f9 = f7;
        int i8 = 3;
        float[] fArr = this.p;
        int i9 = this.b;
        if (i9 != 1) {
            if (i9 == 2) {
                float dp7 = AndroidUtilities.dp(26.0f);
                float dp8 = AndroidUtilities.dp(46.0f);
                float dpf22 = AndroidUtilities.dpf2(f);
                float f10 = f9 / 3.0f;
                float dp9 = AndroidUtilities.dp(16.0f);
                float f11 = dp8 + dp7;
                float f12 = (f11 - dp9) / 2.0f;
                float f13 = dp9 / 2.0f;
                float dpf23 = AndroidUtilities.dpf2(8.0f) / 2.0f;
                f2 = measuredWidth;
                int i10 = 0;
                while (true) {
                    int[] iArr2 = mg4.l;
                    float f14 = f11;
                    if (i10 >= 3) {
                        break;
                    }
                    boolean z = i10 == 0;
                    int i11 = i6;
                    int i12 = i10 + 1;
                    float f15 = f10;
                    rectF.set(xu0.B(i10, f10, dp2, dpf22), f12, ((i12 * f15) + dp2) - dpf22, f12 + dp9);
                    float f16 = i10 == 0 ? f13 : dpf23;
                    float f17 = i10 == 2 ? f13 : dpf23;
                    fArr[7] = f16;
                    fArr[6] = f16;
                    fArr[1] = f16;
                    fArr[0] = f16;
                    fArr[5] = f17;
                    fArr[4] = f17;
                    fArr[3] = f17;
                    fArr[2] = f17;
                    this.n.rewind();
                    this.n.addRoundRect(rectF, fArr, Path.Direction.CW);
                    int i13 = z ? this.v : this.t;
                    paint.setColor(i13);
                    canvas.drawPath(this.n, paint);
                    int i14 = i13;
                    float c = c(dp2, dp3, i10);
                    float f18 = f14 / 2.0f;
                    float b = b(dp2, dp3, i10);
                    float f19 = f12;
                    int s = z ? g73.s(i14) : this.y;
                    float[] fArr2 = fArr;
                    float f20 = dp3;
                    a(canvas, c, f18, b, s);
                    dp3 = f20;
                    f12 = f19;
                    fArr = fArr2;
                    f11 = f14;
                    f10 = f15;
                    i6 = i11;
                    i10 = i12;
                }
            } else {
                float dp10 = AndroidUtilities.dp(26.0f);
                float dp11 = AndroidUtilities.dp(46.0f);
                rectF.set(dp2, dp10, dp3, dp11);
                paint.setColor(this.t);
                float f21 = (dp11 - dp10) / 2.0f;
                canvas.drawRoundRect(rectF, f21, f21, paint);
                float dp12 = dp2 + AndroidUtilities.dp(3.0f);
                float dp13 = dp3 - AndroidUtilities.dp(3.0f);
                float f22 = dp10 + dp11;
                float dp14 = (f22 - AndroidUtilities.dp(16.0f)) / 2.0f;
                float b2 = b(dp12, dp13, 0) + AndroidUtilities.dp(10.0f);
                float c2 = c(dp12, dp13, 0);
                float f23 = b2 / 2.0f;
                rectF.set(c2 - f23, dp14, c2 + f23, AndroidUtilities.dp(16.0f) + dp14);
                paint.setColor(Theme.multAlpha(this.v, 0.22f));
                canvas.drawRoundRect(rectF, AndroidUtilities.dp(16.0f) / 2.0f, AndroidUtilities.dp(16.0f) / 2.0f, paint);
                float f24 = f22 / 2.0f;
                int i15 = this.v;
                int i16 = this.y;
                int i17 = 0;
                while (true) {
                    int[] iArr3 = mg4.l;
                    if (i17 >= i8) {
                        break;
                    }
                    int i18 = i8;
                    float c3 = c(dp12, dp13, i17);
                    float b3 = b(dp12, dp13, i17);
                    int i19 = i17;
                    if (i17 == 0) {
                        i3 = i18;
                        i4 = i15;
                    } else {
                        i3 = i18;
                        i4 = i16;
                    }
                    a(canvas, c3, f24, b3, i4);
                    int i20 = i3;
                    i17 = i19 + 1;
                    i8 = i20;
                }
                f2 = measuredWidth;
            }
            i = i6;
        } else {
            f2 = measuredWidth;
            i = i6;
            float dp15 = AndroidUtilities.dp(26.0f);
            float dp16 = AndroidUtilities.dp(46.0f);
            rectF.set(dp2, dp15, dp3, dp16);
            paint.setColor(this.t);
            canvas.drawRoundRect(rectF, AndroidUtilities.dpf2(3.0f), AndroidUtilities.dpf2(3.0f), paint);
            float f25 = (dp15 + dp16) / 2.0f;
            int i21 = this.v;
            int i22 = this.y;
            int i23 = 0;
            while (true) {
                int[] iArr4 = mg4.l;
                if (i23 >= 3) {
                    break;
                }
                float c4 = c(dp2, dp3, i23);
                float b4 = b(dp2, dp3, i23);
                int i24 = i23;
                if (i23 == 0) {
                    f3 = c4;
                    i2 = i21;
                } else {
                    f3 = c4;
                    i2 = i22;
                }
                a(canvas, f3, f25, b4, i2);
                i23 = i24 + 1;
            }
            float dpf24 = AndroidUtilities.dpf2(2.0f);
            float max = Math.max(b(dp2, dp3, 0) + AndroidUtilities.dp(4.0f), AndroidUtilities.dp(16.0f) / 2.0f);
            float c5 = c(dp2, dp3, 0);
            float f26 = max / 2.0f;
            rectF.set(c5 - f26, dp16 - dpf24, c5 + f26, dp16);
            fArr[3] = dpf24;
            fArr[2] = dpf24;
            fArr[1] = dpf24;
            fArr[0] = dpf24;
            fArr[7] = 0.0f;
            fArr[6] = 0.0f;
            fArr[5] = 0.0f;
            fArr[4] = 0.0f;
            this.n.rewind();
            this.n.addRoundRect(rectF, fArr, Path.Direction.CW);
            paint.setColor(this.v);
            canvas.drawPath(this.n, paint);
        }
        canvas.restore();
        if (i > 0) {
            float dp17 = LocaleController.isRTL ? AndroidUtilities.dp(14.0f) : f2 - AndroidUtilities.dp(14.0f);
            float dp18 = AndroidUtilities.dp(14.0f);
            float C = rq5.C(f4, 0.5f, 0.5f, AndroidUtilities.dp(8.0f));
            paint.setColor(Theme.multAlpha(this.v, f4));
            canvas.drawCircle(dp17, dp18, C, paint);
            float dp19 = C / AndroidUtilities.dp(8.0f);
            this.n.rewind();
            this.n.moveTo(dp17 - (AndroidUtilities.dpf2(3.5f) * dp19), (AndroidUtilities.dpf2(0.2f) * dp19) + dp18);
            this.n.lineTo(dp17 - (AndroidUtilities.dpf2(f) * dp19), (AndroidUtilities.dpf2(2.6f) * dp19) + dp18);
            this.n.lineTo(x93.B(3.8f, dp19, dp17), dp18 - (AndroidUtilities.dpf2(2.4f) * dp19));
            paint2.setStrokeWidth(AndroidUtilities.dpf2(1.6f));
            paint2.setColor(Theme.multAlpha(this.w, f4));
            canvas.drawPath(this.n, paint2);
        }
        int f27 = cw0.f(f4, this.x, this.v);
        TextPaint textPaint = this.h;
        textPaint.setColor(f27);
        String str = this.c;
        canvas.drawText(str, (f2 - textPaint.measureText(str)) / 2.0f, AndroidUtilities.dp(108.0f), textPaint);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(RadioButton.class.getName());
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setChecked(this.r);
        accessibilityNodeInfo.setContentDescription(this.c);
    }
}
