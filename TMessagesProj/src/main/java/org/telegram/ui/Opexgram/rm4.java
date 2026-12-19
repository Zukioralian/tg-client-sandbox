package org.telegram.ui.Opexgram;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.SystemClock;
import android.text.TextPaint;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.AnimatedFloat;
import org.telegram.ui.Components.CubicBezierInterpolator;

public final class rm4 extends FrameLayout {
    public final Theme.ResourcesProvider a;
    public final int b;
    public final String c;
    public final Paint d;
    public final Paint e;
    public final Paint f;
    public final TextPaint h;
    public final RectF l;
    private final Path n;
    public boolean p;
    public final AnimatedFloat r;
    public int s;
    public int t;
    public int v;
    public int w;
    public int x;

    public rm4(Context context, Theme.ResourcesProvider resourcesProvider, int i, int i2) {
        super(context);
        this.d = new Paint(1);
        Paint paint = new Paint(1);
        this.e = paint;
        Paint paint2 = new Paint(1);
        this.f = paint2;
        TextPaint textPaint = new TextPaint(1);
        this.h = textPaint;
        this.l = new RectF();
        this.n = new Path();
        this.r = new AnimatedFloat(this, 0L, 200L, CubicBezierInterpolator.EASE_OUT);
        this.a = resourcesProvider;
        this.b = i;
        String string = LocaleController.getString(i2);
        this.c = string;
        setWillNotDraw(false);
        setContentDescription(string);
        textPaint.setTextSize(AndroidUtilities.dp(13.0f));
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint2.setStyle(style);
        a();
    }

    public final void a() {
        int i = Theme.key_player_progress;
        Theme.ResourcesProvider resourcesProvider = this.a;
        this.s = Theme.getColor(i, resourcesProvider);
        this.t = Theme.getColor(Theme.key_player_progressBackground, resourcesProvider);
        int color = Theme.getColor(Theme.key_windowBackgroundWhiteBlackText, resourcesProvider);
        this.v = Theme.multAlpha(Theme.getColor(Theme.key_switchTrack, resourcesProvider), 0.12f);
        this.w = Theme.multAlpha(color, 0.15f);
        this.x = Theme.getColor(Theme.key_radioBackgroundChecked, resourcesProvider);
        this.h.setColor(color);
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        float[] fArr;
        float f2;
        float f3;
        float f4;
        float f5 = this.r.set(this.p ? 1.0f : 0.0f);
        float dpf2 = AndroidUtilities.dpf2(AndroidUtilities.lerp(1.0f, 2.0f, f5));
        float measuredWidth = getMeasuredWidth();
        float dp = AndroidUtilities.dp(48.0f);
        RectF rectF = this.l;
        rectF.set(0.0f, 0.0f, measuredWidth, dp);
        int i = this.v;
        Paint paint = this.d;
        paint.setColor(i);
        canvas.drawRoundRect(rectF, AndroidUtilities.dp(12.0f), AndroidUtilities.dp(12.0f), paint);
        float f6 = dpf2 / 2.0f;
        rectF.inset(f6, f6);
        Paint paint2 = this.f;
        paint2.setStrokeWidth(dpf2);
        paint2.setColor(cw0.f(f5, this.w, this.x));
        canvas.drawRoundRect(rectF, AndroidUtilities.dp(12.0f) - f6, AndroidUtilities.dp(12.0f) - f6, paint2);
        canvas.save();
        if (LocaleController.isRTL) {
            canvas.scale(-1.0f, 1.0f, getMeasuredWidth() / 2.0f, 0.0f);
        }
        float dp2 = AndroidUtilities.dp(12.0f);
        float measuredWidth2 = getMeasuredWidth() - AndroidUtilities.dp(12.0f);
        float dp3 = AndroidUtilities.dp(48.0f) / 2.0f;
        if (measuredWidth2 <= dp2) {
            f = 2.0f;
        } else {
            float[] fArr2 = g73.i;
            int i2 = this.b;
            float dpf22 = AndroidUtilities.dpf2(fArr2[i2]);
            float[] fArr3 = g73.k;
            float dpf23 = AndroidUtilities.dpf2(fArr3[i2]);
            float f7 = g73.m[i2];
            boolean z = f7 <= 0.0f;
            float dpf24 = z ? dpf23 : AndroidUtilities.dpf2(f7);
            float dpf25 = AndroidUtilities.dpf2(g73.j[i2]);
            float y = nv1.y(measuredWidth2, dp2, 0.55f, dp2);
            float f8 = dpf22 / 2.0f;
            float f9 = dp3 - f8;
            float f10 = dp3 + f8;
            float f11 = dpf23 / 2.0f;
            f = 2.0f;
            float f12 = y + f11;
            float f13 = f12 + dpf25;
            if (z) {
                fArr = fArr3;
                f2 = y;
            } else {
                fArr = fArr3;
                f2 = (y - f11) - dpf25;
            }
            paint.setColor(this.t);
            rectF.set(f13, f9, measuredWidth2, f10);
            canvas.drawRoundRect(rectF, f8, f8, paint);
            paint.setColor(this.s);
            if (g73.u(i2)) {
                float dpf26 = AndroidUtilities.dpf2(g73.o[i2]);
                f3 = y;
                wu8.a(this.n, dp2 + f8, f2 - f8, dp3, Math.min(AndroidUtilities.dpf2(g73.n[i2]), dp3 - dpf22), dpf26, wu8.b(SystemClock.elapsedRealtime(), AndroidUtilities.dpf2(g73.t()), dpf26));
                int i3 = this.s;
                Paint paint3 = this.e;
                paint3.setColor(i3);
                paint3.setStrokeWidth(dpf22);
                canvas.drawPath(this.n, paint3);
                if (g73.t() > 0.0f) {
                    postInvalidateOnAnimation();
                }
                f4 = f11;
            } else {
                f3 = y;
                f4 = f11;
                rectF.set(dp2, f9, f2, f10);
                canvas.drawRoundRect(rectF, f8, f8, paint);
            }
            float dpf27 = AndroidUtilities.dpf2(g73.p[i2]) / 2.0f;
            if (dpf27 > 0.0f) {
                canvas.drawCircle((measuredWidth2 - dpf25) - dpf27, dp3, dpf27, paint);
            }
            if (fArr[i2] > 0.0f) {
                if (z) {
                    canvas.drawCircle(f3, dp3, f4, paint);
                } else {
                    float f14 = dpf24 / 2.0f;
                    rectF.set(f3 - f4, dp3 - f14, f12, dp3 + f14);
                    canvas.drawRoundRect(rectF, f4, f4, paint);
                }
            }
        }
        canvas.restore();
        float measuredWidth3 = getMeasuredWidth();
        TextPaint textPaint = this.h;
        String str = this.c;
        canvas.drawText(str, (measuredWidth3 - textPaint.measureText(str)) / f, AndroidUtilities.dp(68.0f), textPaint);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.RadioButton");
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setChecked(this.p);
        accessibilityNodeInfo.setContentDescription(this.c);
    }
}
