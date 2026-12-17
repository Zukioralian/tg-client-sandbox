package org.telegram.ui.Opexgram;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.OpexgramRounding;
import org.telegram.ui.ActionBar.Theme;

/** Small live preview of the unified rounding categories. */
public class RoundingPreviewView extends View {

    private final Theme.ResourcesProvider resourcesProvider;
    private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final RectF rect = new RectF();

    public RoundingPreviewView(Context context, Theme.ResourcesProvider resourcesProvider) {
        super(context);
        this.resourcesProvider = resourcesProvider;
    }

    @Override
    protected void onDraw(Canvas canvas) {
        final int width = getWidth();
        final int height = getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }

        final float pad = AndroidUtilities.dp(24);
        final float gap = AndroidUtilities.dp(10);

        // Sheet card.
        final float sheetLeft = pad;
        final float sheetTop = AndroidUtilities.dp(16);
        final float sheetRight = width - pad;
        final float sheetBottom = height - AndroidUtilities.dp(16);
        final float sheetRadius = OpexgramRounding.apply(AndroidUtilities.dp(22), OpexgramRounding.CATEGORY_SHEETS);
        paint.setColor(Theme.getColor(Theme.key_windowBackgroundWhite, resourcesProvider));
        rect.set(sheetLeft, sheetTop, sheetRight, sheetBottom);
        canvas.drawRoundRect(rect, sheetRadius, sheetRadius, paint);

        // Header bar.
        final float headerLeft = sheetLeft + gap;
        final float headerTop = sheetTop + gap;
        final float headerRight = sheetRight - gap;
        final float headerBottom = headerTop + AndroidUtilities.dp(28);
        final float headerRadius = OpexgramRounding.apply(AndroidUtilities.dp(14), OpexgramRounding.CATEGORY_HEADER);
        paint.setColor(Theme.getColor(Theme.key_windowBackgroundGray, resourcesProvider));
        rect.set(headerLeft, headerTop, headerRight, headerBottom);
        canvas.drawRoundRect(rect, headerRadius, headerRadius, paint);

        // Avatar.
        final float avatarRadius = AndroidUtilities.dp(18);
        final float avatarCx = headerLeft + AndroidUtilities.dp(24);
        final float avatarCy = headerBottom + AndroidUtilities.dp(30);
        final float roundedAvatar = OpexgramRounding.apply(avatarRadius, OpexgramRounding.CATEGORY_AVATARS);
        paint.setColor(Theme.getColor(Theme.key_avatar_backgroundBlue, resourcesProvider));
        rect.set(avatarCx - avatarRadius, avatarCy - avatarRadius, avatarCx + avatarRadius, avatarCy + avatarRadius);
        canvas.drawRoundRect(rect, roundedAvatar, roundedAvatar, paint);

        // Search field.
        final float fieldLeft = avatarCx + avatarRadius + gap;
        final float fieldRight = headerRight - AndroidUtilities.dp(8);
        final float fieldTop = avatarCy - AndroidUtilities.dp(14);
        final float fieldBottom = avatarCy + AndroidUtilities.dp(14);
        final float fieldRadius = OpexgramRounding.apply(AndroidUtilities.dp(14), OpexgramRounding.CATEGORY_FIELDS);
        paint.setColor(Theme.getColor(Theme.key_windowBackgroundGray, resourcesProvider));
        rect.set(fieldLeft, fieldTop, fieldRight, fieldBottom);
        canvas.drawRoundRect(rect, fieldRadius, fieldRadius, paint);

        // Input panel.
        final float inputLeft = headerLeft;
        final float inputRight = headerRight;
        final float inputTop = fieldBottom + gap;
        final float inputBottom = inputTop + AndroidUtilities.dp(34);
        final float inputRadius = OpexgramRounding.apply(AndroidUtilities.dp(22), OpexgramRounding.CATEGORY_INPUT);
        paint.setColor(Theme.getColor(Theme.key_windowBackgroundWhiteInputField, resourcesProvider));
        rect.set(inputLeft, inputTop, inputRight, inputBottom);
        canvas.drawRoundRect(rect, inputRadius, inputRadius, paint);

        // Buttons / tabs.
        final float buttonTop = inputBottom + gap;
        final float buttonBottom = sheetBottom - gap;
        final float buttonWidth = (inputRight - inputLeft - gap) / 2f;
        final float buttonRadius = OpexgramRounding.apply(AndroidUtilities.dp(16), OpexgramRounding.CATEGORY_BUTTONS);
        paint.setColor(Theme.getColor(Theme.key_featuredStickers_addButton, resourcesProvider));
        rect.set(inputLeft, buttonTop, inputLeft + buttonWidth, buttonBottom);
        canvas.drawRoundRect(rect, buttonRadius, buttonRadius, paint);
        paint.setColor(Theme.getColor(Theme.key_windowBackgroundGray, resourcesProvider));
        rect.set(inputLeft + buttonWidth + gap, buttonTop, inputRight, buttonBottom);
        canvas.drawRoundRect(rect, buttonRadius, buttonRadius, paint);
    }
}
