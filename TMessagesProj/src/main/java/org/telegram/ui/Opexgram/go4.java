package org.telegram.ui.Opexgram;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.AnimatedFloat;
import org.telegram.ui.Components.CubicBezierInterpolator;

public final class go4 extends View {
    public final Theme.ResourcesProvider a;
    public final int b;
    public final boolean c;
    public final String d;
    public final Paint e;
    public final Paint f;
    public final TextPaint h;
    public final RectF l;
    public boolean n;
    public final AnimatedFloat p;
    public int r;
    public int s;
    public int t;
    public int v;
    public int w;

    public go4(Context context, Theme.ResourcesProvider resourcesProvider, int i, int i2) {
        super(context);
        Paint paint = new Paint(1);
        this.e = paint;
        Paint paint2 = new Paint(1);
        this.f = paint2;
        TextPaint textPaint = new TextPaint(1);
        this.h = textPaint;
        this.l = new RectF();
        this.p = new AnimatedFloat(this, 0L, 200L, CubicBezierInterpolator.EASE_OUT);
        this.a = resourcesProvider;
        this.b = i;
        this.c = i == 1;
        String string = LocaleController.getString(i2);
        this.d = string;
        setContentDescription(string);
        textPaint.setTextSize(AndroidUtilities.dp(13.0f));
        paint2.setStyle(Paint.Style.STROKE);
        a();
    }

    public final void a() {
        Theme.ResourcesProvider resourcesProvider = this.a;
        this.r = Theme.getColor(Theme.key_player_progress, resourcesProvider);
        int color = Theme.getColor(Theme.key_player_progressBackground, resourcesProvider);
        int i = this.r;
        int[] iArr = g73.a;
        if (this.c) {
            color = cw0.f(0.24f, color, i);
        }
        this.s = color;
        int color2 = Theme.getColor(Theme.key_windowBackgroundWhiteBlackText, resourcesProvider);
        this.t = Theme.multAlpha(Theme.getColor(Theme.key_switchTrack, resourcesProvider), 0.12f);
        this.v = Theme.multAlpha(color2, 0.15f);
        this.w = Theme.getColor(Theme.key_radioBackgroundChecked, resourcesProvider);
        this.h.setColor(color2);
        invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f = this.p.set(this.n ? 1.0f : 0.0f);
        float dpf2 = AndroidUtilities.dpf2(AndroidUtilities.lerp(1.0f, 2.0f, f));
        float measuredWidth = getMeasuredWidth();
        float dp = AndroidUtilities.dp(60.0f);
        RectF rectF = this.l;
        rectF.set(0.0f, 0.0f, measuredWidth, dp);
        int i = this.t;
        Paint paint = this.e;
        paint.setColor(i);
        canvas.drawRoundRect(rectF, AndroidUtilities.dp(12.0f), AndroidUtilities.dp(12.0f), paint);
        float f2 = dpf2 / 2.0f;
        rectF.inset(f2, f2);
        Paint paint2 = this.f;
        paint2.setStrokeWidth(dpf2);
        paint2.setColor(cw0.f(f, this.v, this.w));
        canvas.drawRoundRect(rectF, AndroidUtilities.dp(12.0f) - f2, AndroidUtilities.dp(12.0f) - f2, paint2);
        canvas.save();
        if (LocaleController.isRTL) {
            canvas.scale(-1.0f, 1.0f, getMeasuredWidth() / 2.0f, 0.0f);
        }
        float dp2 = AndroidUtilities.dp(14.0f);
        float measuredWidth2 = getMeasuredWidth() - AndroidUtilities.dp(14.0f);
        float dp3 = AndroidUtilities.dp(60.0f) / 2.0f;
        if (measuredWidth2 > dp2) {
            int i2 = this.b;
            float dpf22 = AndroidUtilities.dpf2(uf4.O(i2));
            float min = Math.min(AndroidUtilities.dp(60.0f) - AndroidUtilities.dpf2(8.0f), Math.max(dpf22, AndroidUtilities.dpf2(uf4.H(i2))));
            float dpf23 = AndroidUtilities.dpf2(uf4.J(i2));
            float dpf24 = AndroidUtilities.dpf2(uf4.G(i2));
            float dpf25 = AndroidUtilities.dpf2(uf4.L(i2)) / 2.0f;
            float y = nv1.y(measuredWidth2, dp2, 0.55f, dp2);
            float f3 = dpf22 / 2.0f;
            float f4 = dp3 - f3;
            float f5 = dp3 + f3;
            float f6 = dpf23 / 2.0f;
            float f7 = y + f6;
            float f8 = f7 + dpf24;
            float f9 = y - f6;
            float f10 = f9 - dpf24;
            paint.setColor(this.s);
            rectF.set(f8, f4, measuredWidth2, f5);
            g73.a(canvas, rectF, dp2, measuredWidth2, this.c, paint);
            paint.setColor(this.r);
            rectF.set(dp2, f4, f10, f5);
            g73.a(canvas, rectF, dp2, measuredWidth2, this.c, paint);
            if (dpf25 > 0.0f) {
                float max = this.c ? measuredWidth2 - Math.max(f3, dpf25) : (measuredWidth2 - dpf24) - dpf25;
                canvas.drawCircle(max, dp3, dpf25, paint);
            }
            float f11 = min / 2.0f;
            rectF.set(f9, dp3 - f11, f7, dp3 + f11);
            canvas.drawRoundRect(rectF, f6, f6, paint);
        }
        canvas.restore();
        TextPaint textPaint = this.h;
        String str = this.d;
        canvas.drawText(str, (getMeasuredWidth() - textPaint.measureText(str)) / 2.0f, AndroidUtilities.dp(80.0f), textPaint);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.RadioButton");
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setChecked(this.n);
        accessibilityNodeInfo.setContentDescription(this.d);
    }
}
