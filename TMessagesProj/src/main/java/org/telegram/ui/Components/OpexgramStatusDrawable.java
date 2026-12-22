package org.telegram.ui.Components;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Opexgram.lb4;
import org.telegram.ui.Opexgram.ta4;
import org.telegram.ui.Opexgram.ua4;

public class OpexgramStatusDrawable extends AnimatedEmojiDrawable.SwapAnimatedEmojiDrawable {
    private int alpha;
    private AnimatedEmojiDrawable badge;
    private boolean badgeAttached;
    private final Rect badgeBounds;
    private long badgeDocumentId;
    private final int badgeSize;
    private long boundPeerId;
    private int boundRevision;
    private final int gap;
    private boolean measuringStatusOnly;
    private final Rect outerBounds;
    private final Rect statusBounds;
    private final ta4 tint;

    public OpexgramStatusDrawable(View view, boolean z, int i, int i2, int i3) {
        super(view, z, i, i2);
        this.alpha = 255;
        this.tint = new ta4();
        this.boundRevision = -1;
        this.outerBounds = new Rect();
        this.statusBounds = new Rect();
        this.badgeBounds = new Rect();
        this.badgeSize = AndroidUtilities.dp(i3);
        this.gap = AndroidUtilities.dp(2.0f);
    }

    private ColorFilter badgeFilter() {
        int color;
        Integer color2 = getColor();
        ta4 ta4Var = this.tint;
        if (color2 != null) {
            color = color2.intValue();
        } else {
            ColorDrawable colorDrawable = ua4.a;
            color = Theme.getColor(Theme.key_chats_verifiedBackground, (Theme.ResourcesProvider) null);
        }
        PorterDuffColorFilter porterDuffColorFilter = ta4Var.b;
        if (porterDuffColorFilter != null && ta4Var.a == color) {
            return porterDuffColorFilter;
        }
        ta4Var.a = color;
        PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN);
        ta4Var.b = porterDuffColorFilter2;
        return porterDuffColorFilter2;
    }

    private void setBadgeDocument(int i, long j) {
        if (this.badgeDocumentId == j) {
            return;
        }
        AnimatedEmojiDrawable animatedEmojiDrawable = this.badge;
        if (animatedEmojiDrawable != null && this.badgeAttached) {
            animatedEmojiDrawable.removeView(this);
            this.badgeAttached = false;
        }
        this.badgeDocumentId = j;
        AnimatedEmojiDrawable make = j == 0 ? null : AnimatedEmojiDrawable.make(i, 7, j);
        this.badge = make;
        if (make != null && this.attached) {
            make.addView(this);
            this.badgeAttached = true;
        }
        invalidate();
    }

    private boolean statusIsEmpty() {
        return super.isEmpty() || super.getDrawable() == ua4.a;
    }

    @Override
    public void attach() {
        super.attach();
        AnimatedEmojiDrawable animatedEmojiDrawable = this.badge;
        if (animatedEmojiDrawable == null || this.badgeAttached) {
            return;
        }
        animatedEmojiDrawable.addView(this);
        this.badgeAttached = true;
    }

    public void bindPeer(int i, long j) {
        int i2 = lb4.c;
        if (this.boundPeerId == j && this.boundRevision == i2) {
            return;
        }
        this.boundPeerId = j;
        this.boundRevision = i2;
        setBadgeDocument(i, lb4.h(j));
    }

    @Override
    public void detach() {
        super.detach();
        AnimatedEmojiDrawable animatedEmojiDrawable = this.badge;
        if (animatedEmojiDrawable != null && this.badgeAttached) {
            animatedEmojiDrawable.removeView(this);
        }
        this.badgeAttached = false;
    }

    @Override
    public void draw(Canvas canvas) {
        if (this.badge == null) {
            super.draw(canvas);
            return;
        }
        this.outerBounds.set(getBounds());
        boolean z = LocaleController.isRTL;
        this.measuringStatusOnly = true;
        int intrinsicWidth = statusIsEmpty() ? 0 : super.getIntrinsicWidth();
        if (intrinsicWidth > 0) {
            Rect rect = this.statusBounds;
            if (z) {
                Rect rect2 = this.outerBounds;
                int i = rect2.right;
                rect.set(i - intrinsicWidth, rect2.top, i, rect2.bottom);
            } else {
                Rect rect3 = this.outerBounds;
                int i2 = rect3.left;
                rect.set(i2, rect3.top, intrinsicWidth + i2, rect3.bottom);
            }
            super.setBounds(this.statusBounds);
            super.draw(canvas);
            super.setBounds(this.outerBounds);
        }
        this.measuringStatusOnly = false;
        Rect rect4 = this.outerBounds;
        int i3 = z ? rect4.left : rect4.right - this.badgeSize;
        int centerY = rect4.centerY();
        Rect rect5 = this.badgeBounds;
        int i4 = this.badgeSize;
        rect5.set(i3, centerY - (i4 / 2), i3 + i4, (i4 / 2) + centerY);
        this.badge.setBounds(this.badgeBounds);
        this.badge.setAlpha(this.alpha);
        this.badge.setColorFilter(badgeFilter());
        this.badge.draw(canvas);
        this.badge.setColorFilter(null);
    }

    public Rect getBadgeBounds() {
        return this.badgeBounds;
    }

    public int getBadgeGap() {
        return this.gap;
    }

    public int getBadgeSlotWidth() {
        if (this.badge == null) {
            return 0;
        }
        return this.gap + this.badgeSize;
    }

    public int getBadgeWidth() {
        if (this.badge == null) {
            return 0;
        }
        return this.badgeSize;
    }

    public long getBoundPeerId() {
        return this.boundPeerId;
    }

    @Override
    public int getIntrinsicWidth() {
        if (this.measuringStatusOnly) {
            return super.getIntrinsicWidth();
        }
        int intrinsicWidth = statusIsEmpty() ? 0 : super.getIntrinsicWidth();
        return this.badge == null ? intrinsicWidth : intrinsicWidth == 0 ? this.badgeSize : intrinsicWidth + this.gap + this.badgeSize;
    }

    public Rect getStatusBounds() {
        return (this.badge == null || statusIsEmpty()) ? getBounds() : this.statusBounds;
    }

    public int getStatusWidth() {
        if (statusIsEmpty()) {
            return 0;
        }
        this.measuringStatusOnly = true;
        int intrinsicWidth = super.getIntrinsicWidth();
        this.measuringStatusOnly = false;
        return intrinsicWidth;
    }

    public boolean hasBadge() {
        return this.badge != null;
    }

    @Override
    public boolean isEmpty() {
        return this.badge == null && statusIsEmpty();
    }

    @Override
    public void setAlpha(int i) {
        this.alpha = i;
        super.setAlpha(i);
    }
}
