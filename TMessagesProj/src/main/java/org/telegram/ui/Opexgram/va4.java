package org.telegram.ui.Opexgram;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ContactsController;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.messenger.UserConfig;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.AnimatedEmojiDrawable;
import org.telegram.ui.Components.AvatarDrawable;

public final class va4 extends View {
    public final Theme.ResourcesProvider a;
    public final int b;
    public final ImageReceiver c;
    public final Paint d;
    public final TextPaint e;
    public final TextPaint f;
    public final RectF h;
    public final Rect l;
    public final String n;
    public AnimatedEmojiDrawable p;
    public long r;
    public boolean s;
    public final ta4 t;

    public va4(Context context, int i, Theme.ResourcesProvider resourcesProvider) {
        super(context);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c = imageReceiver;
        AvatarDrawable avatarDrawable = new AvatarDrawable();
        this.d = new Paint(1);
        TextPaint textPaint = new TextPaint(1);
        this.e = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.f = textPaint2;
        this.h = new RectF();
        this.l = new Rect();
        this.n = "";
        this.t = new ta4();
        this.b = i;
        this.a = resourcesProvider;
        textPaint.setTextSize(AndroidUtilities.dp(17.0f));
        textPaint.setTypeface(AndroidUtilities.bold());
        textPaint2.setTextSize(AndroidUtilities.dp(14.0f));
        TLRPC.User currentUser = UserConfig.getInstance(i).getCurrentUser();
        if (currentUser != null) {
            this.n = ContactsController.formatName(currentUser.first_name, currentUser.last_name);
            avatarDrawable.setInfo(i, currentUser);
            imageReceiver.setCurrentAccount(i);
            imageReceiver.setForUserOrChat(currentUser, avatarDrawable);
        }
        imageReceiver.setRoundRadius((int) eh5.b(AndroidUtilities.dp(64.0f) / 2.0f));
        textPaint.setColor(Theme.getColor(Theme.key_windowBackgroundWhiteBlackText, resourcesProvider));
        textPaint2.setColor(Theme.getColor(Theme.key_windowBackgroundWhiteGrayText, resourcesProvider));
        invalidate();
        setBadgeDocument(lb4.h(UserConfig.getInstance(UserConfig.selectedAccount).getClientUserId()));
    }

    private void setBadgeDocument(long j) {
        AnimatedEmojiDrawable animatedEmojiDrawable = this.p;
        if (animatedEmojiDrawable != null) {
            if (this.r == j) {
                return;
            }
            if (this.s) {
                animatedEmojiDrawable.removeView(this);
            }
        }
        this.r = j;
        AnimatedEmojiDrawable make = j == 0 ? null : AnimatedEmojiDrawable.make(this.b, 7, j);
        this.p = make;
        if (make == null || !this.s) {
            return;
        }
        make.addView(this);
    }

    public final void a() {
        setBadgeDocument(lb4.h(UserConfig.getInstance(UserConfig.selectedAccount).getClientUserId()));
        invalidate();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.s = true;
        this.c.onAttachedToWindow();
        AnimatedEmojiDrawable animatedEmojiDrawable = this.p;
        if (animatedEmojiDrawable != null) {
            animatedEmojiDrawable.addView(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.s = false;
        this.c.onDetachedFromWindow();
        AnimatedEmojiDrawable animatedEmojiDrawable = this.p;
        if (animatedEmojiDrawable != null) {
            animatedEmojiDrawable.removeView(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float measuredWidth = getMeasuredWidth();
        float measuredHeight = getMeasuredHeight();
        Theme.ResourcesProvider resourcesProvider = this.a;
        int color = Theme.getColor(Theme.key_windowBackgroundGray, resourcesProvider);
        Paint paint = this.d;
        paint.setColor(color);
        canvas.drawRect(0.0f, 0.0f, measuredWidth, measuredHeight, paint);

        float dp16 = AndroidUtilities.dp(16.0f);
        float dp8 = AndroidUtilities.dp(8.0f);
        RectF rectF = this.h;
        rectF.set(dp16, dp8, measuredWidth - AndroidUtilities.dp(16.0f), measuredHeight - AndroidUtilities.dp(8.0f));
        paint.setColor(Theme.getColor(Theme.key_windowBackgroundWhite, resourcesProvider));
        canvas.drawRoundRect(rectF, AndroidUtilities.dpf2(16.0f), AndroidUtilities.dpf2(16.0f), paint);

        float dp64 = AndroidUtilities.dp(64.0f);
        float avatarTop = rectF.top + AndroidUtilities.dp(20.0f);
        float avatarLeft = rectF.centerX() - (dp64 / 2.0f);
        ImageReceiver imageReceiver = this.c;
        imageReceiver.setImageCoords(avatarLeft, avatarTop, dp64, dp64);
        imageReceiver.draw(canvas);

        float avatarBottom = avatarTop + dp64;
        float textY = avatarBottom + AndroidUtilities.dp(26.0f);
        float badgeOffset = this.p == null ? 0.0f : AndroidUtilities.dp(26.0f);
        float maxWidth = (rectF.width() - AndroidUtilities.dp(24.0f)) - badgeOffset;
        String name = this.n;
        if (!TextUtils.isEmpty(name)) {
            TextPaint textPaint = this.e;
            CharSequence ellipsize = TextUtils.ellipsize(name, textPaint, maxWidth, TextUtils.TruncateAt.END);
            float textWidth = textPaint.measureText(ellipsize, 0, ellipsize.length());
            float textX = rectF.centerX() - ((textWidth + badgeOffset) / 2.0f);
            canvas.drawText(ellipsize, 0, ellipsize.length(), textX, textY, textPaint);

            if (this.p != null) {
                int badgeSize = AndroidUtilities.dp(22.0f);
                int centerY = (int) (((textPaint.descent() + textPaint.ascent()) / 2.0f) + textY);
                int left = (int) (textX + textWidth + AndroidUtilities.dp(4.0f));
                int half = badgeSize / 2;
                Rect rect = this.l;
                rect.set(left, centerY - half, left + badgeSize, centerY + half);
                this.p.setBounds(rect);

                int badgeColor = Theme.getColor(Theme.key_chats_verifiedBackground, resourcesProvider);
                ta4 ta4Var = this.t;
                PorterDuffColorFilter filter = ta4Var.b;
                if (filter == null || ta4Var.a != badgeColor) {
                    ta4Var.a = badgeColor;
                    filter = new PorterDuffColorFilter(badgeColor, PorterDuff.Mode.SRC_IN);
                    ta4Var.b = filter;
                }
                this.p.setColorFilter(filter);
                this.p.draw(canvas);
                this.p.setColorFilter(null);
            }
        }

        String caption = LocaleController.getString(this.p == null ? R.string.OpexgramBadgePreviewEmpty : R.string.OpexgramBadgePreviewCaption);
        float captionMaxWidth = rectF.width() - AndroidUtilities.dp(24.0f);
        float captionY = avatarBottom + AndroidUtilities.dp(50.0f);
        if (TextUtils.isEmpty(caption)) {
            return;
        }
        TextPaint textPaint2 = this.f;
        CharSequence ellipsize2 = TextUtils.ellipsize(caption, textPaint2, captionMaxWidth, TextUtils.TruncateAt.END);
        float measureText2 = textPaint2.measureText(ellipsize2, 0, ellipsize2.length());
        canvas.drawText(ellipsize2, 0, ellipsize2.length(), rectF.centerX() - (measureText2 / 2.0f), captionY, textPaint2);
    }

    @Override
    public final void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        setMeasuredDimension(View.MeasureSpec.getSize(widthMeasureSpec), AndroidUtilities.dp(160.0f));
    }
}
