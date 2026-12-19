package org.telegram.ui.Opexgram;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.AnimatedFloat;
import org.telegram.ui.Components.CubicBezierInterpolator;
import org.telegram.ui.Components.RadioButton;

public final class bf4 extends View {
    public final Theme.ResourcesProvider a;
    public final int b;
    public final String c;
    public final Paint d;
    public final TextPaint e;
    public final RectF f;
    public final Drawable h;
    public final Drawable l;
    public final Drawable n;
    public final AnimatedFloat p;
    public boolean r;

    public bf4(Context context, Theme.ResourcesProvider resourcesProvider, int i) {
        super(context);
        this.d = new Paint(1);
        TextPaint textPaint = new TextPaint(1);
        this.e = textPaint;
        this.f = new RectF();
        this.p = new AnimatedFloat(this, 0L, 320L, CubicBezierInterpolator.EASE_OUT_QUINT);
        this.a = resourcesProvider;
        this.b = i;
        String string = LocaleController.getString(cf4.l[i]);
        this.c = string;
        setContentDescription(string);
        textPaint.setTextSize(AndroidUtilities.dp(13.0f));
        Drawable drawable = context.getDrawable(R.drawable.input_smile);
        this.h = drawable == null ? null : drawable.mutate();
        Drawable drawable2 = context.getDrawable(R.drawable.msg_input_attach2);
        this.l = drawable2 == null ? null : drawable2.mutate();
        Drawable drawable3 = context.getDrawable(R.drawable.input_mic);
        this.n = drawable3 != null ? drawable3.mutate() : null;
        b();
    }

    public static void a(Canvas canvas, Drawable drawable, float f, float f2, float f3) {
        if (drawable == null) {
            return;
        }
        int round = Math.round(f3 / 2.0f);
        drawable.setBounds(Math.round(f) - round, Math.round(f2) - round, Math.round(f) + round, Math.round(f2) + round);
        drawable.draw(canvas);
    }

    public final void b() {
        int i = Theme.key_windowBackgroundWhiteBlackText;
        Theme.ResourcesProvider resourcesProvider = this.a;
        this.e.setColor(Theme.getColor(i, resourcesProvider));
        int color = Theme.getColor(Theme.key_chat_messagePanelIcons, resourcesProvider);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(color, mode);
        Drawable drawable = this.h;
        if (drawable != null) {
            drawable.setColorFilter(porterDuffColorFilter);
        }
        Drawable drawable2 = this.l;
        if (drawable2 != null) {
            drawable2.setColorFilter(porterDuffColorFilter);
        }
        Drawable drawable3 = this.n;
        if (drawable3 != null) {
            drawable3.setColorFilter(new PorterDuffColorFilter(Theme.getColor(Theme.key_chat_messagePanelVoicePressed, resourcesProvider), mode));
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Theme.ResourcesProvider resourcesProvider;
        float f;
        float f2;
        float f3 = this.p.set(this.r ? 1.0f : 0.0f);
        float dpf2 = AndroidUtilities.dpf2(12.0f);
        float measuredWidth = getMeasuredWidth();
        float dp = AndroidUtilities.dp(40.0f);
        RectF rectF = this.f;
        rectF.set(0.0f, 0.0f, measuredWidth, dp);
        Paint.Style style = Paint.Style.FILL;
        Paint paint = this.d;
        paint.setStyle(style);
        int i = Theme.key_chat_wallpaper;
        Theme.ResourcesProvider resourcesProvider2 = this.a;
        int color = Theme.getColor(i, resourcesProvider2);
        if (Color.alpha(color) != 255) {
            color = cw0.k(color, Theme.getColor(Theme.key_windowBackgroundWhite, resourcesProvider2));
        }
        paint.setColor(color);
        canvas.drawRoundRect(rectF, dpf2, dpf2, paint);
        float dpf22 = AndroidUtilities.dpf2(f3 + 1.0f);
        float f4 = dpf22 / 2.0f;
        rectF.inset(f4, f4);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(dpf22);
        paint.setColor(cw0.f(f3, Theme.multAlpha(Theme.getColor(Theme.key_windowBackgroundWhiteBlackText, resourcesProvider2), 0.12f), Theme.getColor(Theme.key_radioBackgroundChecked, resourcesProvider2)));
        canvas.drawRoundRect(rectF, dpf2, dpf2, paint);
        paint.setStyle(style);
        canvas.save();
        if (LocaleController.isRTL) {
            canvas.scale(-1.0f, 1.0f, getMeasuredWidth() / 2.0f, 0.0f);
        }
        float dpf23 = AndroidUtilities.dpf2(24.0f);
        float dp2 = (AndroidUtilities.dp(40.0f) - dpf23) / 2.0f;
        float f5 = dp2 + dpf23;
        float f6 = dpf23 / 2.0f;
        float f7 = dp2 + f6;
        float dpf24 = AndroidUtilities.dpf2(7.0f);
        float measuredWidth2 = getMeasuredWidth() - AndroidUtilities.dpf2(7.0f);
        float dp3 = dpf23 / AndroidUtilities.dp(40.0f);
        float dp4 = AndroidUtilities.dp(3.0f) * dp3;
        float dp5 = AndroidUtilities.dp(24.0f) * dp3;
        int g = q43.g(resourcesProvider2);
        int color2 = Theme.getColor(Theme.key_chat_messagePanelSend, resourcesProvider2);
        Drawable drawable = this.l;
        Drawable drawable2 = this.h;
        Drawable drawable3 = this.n;
        int i2 = this.b;
        if (i2 == 0) {
            paint.setColor(Theme.getColor(Theme.key_chat_messagePanelBackground, resourcesProvider2));
            rectF.set(dpf24, dp2, measuredWidth2, f5);
            canvas.drawRoundRect(rectF, f6, f6, paint);
            float dp6 = (AndroidUtilities.dp(36.0f) * dp3) / 2.0f;
            float dp7 = (measuredWidth2 - (AndroidUtilities.dp(2.0f) * dp3)) - dp6;
            paint.setColor(color2);
            canvas.drawCircle(dp7, f7, dp6, paint);
            a(canvas, drawable3, dp7, f7, AndroidUtilities.dp(20.0f) * dp3);
            float f8 = (dp7 - dp6) - f6;
            a(canvas, drawable2, dpf24 + f6, f7, dp5);
            a(canvas, drawable, f8, f7, dp5);
            f = dpf24 + dpf23;
            f2 = f8 - f6;
            resourcesProvider = resourcesProvider2;
        } else {
            resourcesProvider = resourcesProvider2;
            if (i2 == 1) {
                float f9 = measuredWidth2 - dpf23;
                float dp8 = f9 - (AndroidUtilities.dp(6.0f) * dp3);
                float min = Math.min(AndroidUtilities.dp(14.0f) * dp3, f6);
                paint.setColor(g);
                rectF.set(dpf24, dp2, dp8, f5);
                canvas.drawRoundRect(rectF, f6, f6, paint);
                paint.setColor(color2);
                rectF.set(f9, dp2, measuredWidth2, f5);
                canvas.drawRoundRect(rectF, min, min, paint);
                a(canvas, drawable3, rectF.centerX(), f7, AndroidUtilities.dp(20.0f) * dp3);
                float f10 = dp8 - f6;
                a(canvas, drawable2, dpf24 + f6, f7, dp5);
                a(canvas, drawable, f10, f7, dp5);
                f = dpf24 + dpf23;
                f2 = f10 - f6;
            } else {
                float f11 = dpf24 + f6;
                float f12 = measuredWidth2 - f6;
                float f13 = (f12 - dpf23) - dp4;
                paint.setColor(g);
                canvas.drawCircle(f11, f7, f6, paint);
                canvas.drawCircle(f13, f7, f6, paint);
                paint.setColor(color2);
                canvas.drawCircle(f12, f7, f6, paint);
                a(canvas, drawable2, f11, f7, dp5);
                a(canvas, drawable, f13, f7, dp5);
                a(canvas, drawable3, f12, f7, AndroidUtilities.dp(20.0f) * dp3);
                f = dpf24 + dpf23 + dp4;
                f2 = (f13 - f6) - dp4;
            }
        }
        float f14 = (f2 - f) * 0.62f;
        if (f14 > AndroidUtilities.dp(3.0f)) {
            float f15 = (f + f2) / 2.0f;
            float f16 = f14 / 2.0f;
            rectF.set(f15 - f16, f7 - AndroidUtilities.dpf2(1.5f), f15 + f16, AndroidUtilities.dpf2(1.5f) + f7);
            paint.setColor(Theme.getColor(Theme.key_chat_messagePanelHint, resourcesProvider));
            canvas.drawRoundRect(rectF, AndroidUtilities.dpf2(1.5f), AndroidUtilities.dpf2(1.5f), paint);
        }
        canvas.restore();
        float measuredWidth3 = getMeasuredWidth();
        TextPaint textPaint = this.e;
        String str = this.c;
        canvas.drawText(str, (measuredWidth3 - textPaint.measureText(str)) / 2.0f, AndroidUtilities.dp(60.0f), textPaint);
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
