package org.telegram.ui.Opexgram;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.ButtonBounce;

public final class e43 extends View {
    public final Theme.ResourcesProvider a;
    public final TextPaint b;
    public final Paint c;
    public final Paint d;
    public final RectF e;
    public final ButtonBounce f;
    public Drawable h;
    public String l;
    public float n;

    public e43(Context context, Theme.ResourcesProvider resourcesProvider) {
        super(context);
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        this.c = new Paint(1);
        Paint paint = new Paint(1);
        this.d = paint;
        this.e = new RectF();
        this.f = new ButtonBounce(this);
        this.l = "";
        this.a = resourcesProvider;
        textPaint.setTextSize(AndroidUtilities.dp(14.0f));
        textPaint.setTypeface(AndroidUtilities.bold());
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(Math.max(1, AndroidUtilities.dp(0.66f)));
        b();
    }

    public final void a(int i, String str) {
        this.h = i == 0 ? null : getContext().getResources().getDrawable(i).mutate();
        if (str == null) {
            str = "";
        }
        this.l = str;
        setContentDescription(str);
        this.n = this.b.measureText(this.l);
        b();
        requestLayout();
        invalidate();
    }

    public final void b() {
        int i = Theme.key_player_actionBarTitle;
        Theme.ResourcesProvider resourcesProvider = this.a;
        int color = Theme.getColor(i, resourcesProvider);
        this.b.setColor(color);
        this.c.setColor(Theme.getColor(Theme.key_player_background, resourcesProvider));
        this.d.setColor(Theme.multAlpha(color, 0.16f));
        Drawable drawable = this.h;
        if (drawable != null) {
            drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float scale = this.f.getScale(0.04f);
        canvas.save();
        canvas.scale(scale, scale, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        float measuredWidth = getMeasuredWidth();
        float measuredHeight = getMeasuredHeight();
        RectF rectF = this.e;
        rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
        canvas.drawRoundRect(rectF, AndroidUtilities.dp(18.0f), AndroidUtilities.dp(18.0f), this.c);
        Paint paint = this.d;
        rectF.inset(paint.getStrokeWidth() / 2.0f, paint.getStrokeWidth() / 2.0f);
        canvas.drawRoundRect(rectF, AndroidUtilities.dp(18.0f), AndroidUtilities.dp(18.0f), paint);
        float dp = AndroidUtilities.dp(16.0f);
        if (this.h != null) {
            int v = nv1.v(18.0f, getMeasuredHeight(), 2);
            int i = (int) dp;
            this.h.setBounds(i, v, AndroidUtilities.dp(18.0f) + i, AndroidUtilities.dp(18.0f) + v);
            this.h.draw(canvas);
            dp += AndroidUtilities.dp(6.0f) + AndroidUtilities.dp(18.0f);
        }
        if (!TextUtils.isEmpty(this.l)) {
            TextPaint textPaint = this.b;
            canvas.drawText(this.l, dp, (getMeasuredHeight() / 2.0f) - ((textPaint.ascent() + textPaint.descent()) / 2.0f), textPaint);
        }
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int dp = (AndroidUtilities.dp(16.0f) << 1) + ((int) Math.ceil(this.n));
        if (this.h != null) {
            dp = nv1.c(6.0f, AndroidUtilities.dp(18.0f), dp);
        }
        setMeasuredDimension(dp, AndroidUtilities.dp(36.0f));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        ButtonBounce buttonBounce = this.f;
        if (actionMasked == 0) {
            buttonBounce.setPressed(true);
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked != 3) {
                return super.onTouchEvent(motionEvent);
            }
            buttonBounce.setPressed(false);
            return true;
        }
        if (buttonBounce.isPressed()) {
            performClick();
        }
        buttonBounce.setPressed(false);
        return true;
    }
}
