package org.telegram.ui.Stories;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Opexgram.OpexgramChatsHeader;

/** Port of ei.java: app name label with holiday decoration drawn in DialogStoriesCell. */
final class OpexgramAppNameView extends View {

    private final TextPaint paint = new TextPaint(Paint.ANTI_ALIAS_FLAG);
    private final Rect rect = new Rect();
    private String text = "";
    private float textWidth;

    OpexgramAppNameView(Context context) {
        super(context);
        paint.setTypeface(AndroidUtilities.bold());
        paint.setTextSize(AndroidUtilities.dpf2(22.0f));
        paint.getTextBounds("T", 0, 1, rect);
        if (rect.height() > 0) {
            paint.setTextSize(AndroidUtilities.dpf2(22.0f) * AndroidUtilities.dpf2(15.3f) / rect.height());
        }
        setText(OpexgramChatsHeader.getTitle());
        textWidth = paint.measureText(text);
    }

    float getTextWidth() {
        return textWidth;
    }

    @Override
    public boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    protected void onDraw(Canvas canvas) {
        String current = text;
        if (current.isEmpty()) {
            return;
        }
        final float x = 0;
        final float y = AndroidUtilities.dpf2(16.2f);
        canvas.drawText(current, x, y, paint);
        Drawable holiday = Theme.getCurrentHolidayDrawable();
        if (holiday == null) {
            return;
        }
        paint.getTextBounds(current, 0, current.length(), rect);
        int drawableX = rect.width() - (Theme.getCurrentHolidayDrawableXOffset() + holiday.getIntrinsicWidth());
        drawableX = drawableX / 2 + Theme.getCurrentHolidayDrawableXOffset();
        int drawableY = (int) (AndroidUtilities.dpf2(16.2f) - AndroidUtilities.dpf2(15.3f)) + Theme.getCurrentHolidayDrawableYOffset();
        drawableY -= holiday.getIntrinsicHeight();
        holiday.setBounds(drawableX, drawableY, drawableX + holiday.getIntrinsicWidth(), drawableY + holiday.getIntrinsicHeight());
        holiday.setAlpha(0xff);
        holiday.draw(canvas);
    }

    @Override
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        setMeasuredDimension((int) Math.ceil(textWidth), AndroidUtilities.dp(26));
    }

    void setText(String value) {
        if (value == null) {
            value = "";
        }
        if (TextUtils.equals(text, value)) {
            return;
        }
        text = value;
        textWidth = paint.measureText(value);
        setContentDescription(value);
        requestLayout();
        invalidate();
    }

    void setTextColor(int color) {
        if (paint.getColor() == color) {
            return;
        }
        paint.setColor(color);
        invalidate();
    }
}
