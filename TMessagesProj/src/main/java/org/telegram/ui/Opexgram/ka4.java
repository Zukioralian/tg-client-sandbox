package org.telegram.ui.Opexgram;

import org.telegram.messenger.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;

import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.AnimatedFloat;
import org.telegram.ui.Components.CubicBezierInterpolator;

public final class ka4 extends View {
    public final Theme.ResourcesProvider a;
    public final ca4 b;
    public final Paint c;
    public final Paint d;
    public final TextPaint e;
    public final RectF f;
    public final String h;
    public boolean l;
    public final AnimatedFloat n;
    public int p;
    public int r;
    public int s;
    public int t;
    public int v;
    public int w;

    public ka4(Context context, Theme.ResourcesProvider resourcesProvider, int i) {
        super(context);
        this.c = new Paint(1);
        Paint paint = new Paint(1);
        this.d = paint;
        TextPaint textPaint = new TextPaint(1);
        this.e = textPaint;
        this.f = new RectF();
        this.n = new AnimatedFloat(this, 0L, 200L, CubicBezierInterpolator.EASE_OUT);
        this.a = resourcesProvider;
        int[] iArr = ca4.k;
        String string = LocaleController.getString(i != 1 ? i != 2 ? i != 3 ? i != 4 ? R.string.OpexgramAvatarShapeKindUser : R.string.OpexgramAvatarShapeKindForum : R.string.OpexgramAvatarShapeKindChannel : R.string.OpexgramAvatarShapeKindGroup : R.string.OpexgramAvatarShapeKindBot);
        this.h = string;
        this.b = new ca4(i);
        textPaint.setTextSize(AndroidUtilities.dp(11.0f));
        textPaint.setTextAlign(Paint.Align.CENTER);
        paint.setStyle(Paint.Style.STROKE);
        setContentDescription(string);
        a();
    }

    public final void a() {
        int i = Theme.key_windowBackgroundWhiteBlueIcon;
        Theme.ResourcesProvider resourcesProvider = this.a;
        int color = Theme.getColor(i, resourcesProvider);
        LongSparseArray longSparseArray = uh4.a;
        this.p = cw0.o(color, 255);
        this.v = Theme.getColor(Theme.key_windowBackgroundWhiteGrayText, resourcesProvider);
        int i2 = Theme.key_windowBackgroundWhiteBlackText;
        this.w = Theme.getColor(i2, resourcesProvider);
        this.r = Theme.multAlpha(Theme.getColor(Theme.key_switchTrack, resourcesProvider), 0.12f);
        this.s = Theme.multAlpha(Theme.getColor(i2, resourcesProvider), 0.15f);
        this.t = Theme.getColor(Theme.key_radioBackgroundChecked, resourcesProvider);
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float measuredWidth = getMeasuredWidth();
        float measuredHeight = getMeasuredHeight();
        float f = this.n.set(this.l ? 1.0f : 0.0f);
        float dpf2 = AndroidUtilities.dpf2(AndroidUtilities.lerp(1.0f, 2.0f, f));
        int i = this.r;
        Paint paint = this.c;
        paint.setColor(i);
        RectF rectF = this.f;
        rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
        canvas.drawRoundRect(rectF, AndroidUtilities.dp(14.0f), AndroidUtilities.dp(14.0f), paint);
        float f2 = dpf2 / 2.0f;
        rectF.inset(f2, f2);
        Paint paint2 = this.d;
        paint2.setStrokeWidth(dpf2);
        paint2.setColor(cw0.f(f, this.s, this.t));
        canvas.drawRoundRect(rectF, AndroidUtilities.dp(14.0f) - f2, AndroidUtilities.dp(14.0f) - f2, paint2);
        float min = Math.min(AndroidUtilities.dp(26.0f), measuredWidth - AndroidUtilities.dp(10.0f));
        if (min > 0.0f) {
            float f3 = (measuredWidth - min) / 2.0f;
            float dp = AndroidUtilities.dp(9.0f);
            paint.setColor(this.p);
            canvas.drawPath(this.b.j(f3, dp, f3 + min, dp + min, min / 2.0f, 1.0f), paint);
            if (this.b.j) {
                invalidate();
            }
        }
        int f4 = cw0.f(f, this.v, this.w);
        TextPaint textPaint = this.e;
        textPaint.setColor(f4);
        CharSequence ellipsize = TextUtils.ellipsize(this.h, textPaint, measuredWidth - AndroidUtilities.dp(6.0f), TextUtils.TruncateAt.END);
        canvas.drawText(ellipsize, 0, ellipsize.length(), measuredWidth / 2.0f, measuredHeight - AndroidUtilities.dp(11.0f), textPaint);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.RadioButton");
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setChecked(this.l);
    }
}
