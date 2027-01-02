package org.telegram.ui.Opexgram;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.*;
import org.telegram.ui.Components.AnimatedEmojiDrawable;

public final class sl4 extends View {
    public final AnimatedEmojiDrawable.SwapAnimatedEmojiDrawable a;
    public final int b;

    public sl4(Context context, int i) {
        super(context);
        int dp = AndroidUtilities.dp(i);
        this.b = dp;
        this.a = new AnimatedEmojiDrawable.SwapAnimatedEmojiDrawable(this, dp);
    }

    public final void a(int i, String str) {
        TLRPC.Document document;
        boolean c = il4.c(str);
        AnimatedEmojiDrawable.SwapAnimatedEmojiDrawable swapAnimatedEmojiDrawable = this.a;
        if (c) {
            swapAnimatedEmojiDrawable.set(il4.b(str), false);
        } else {
            if (il4.c(str)) {
                document = AnimatedEmojiDrawable.findDocument(i, il4.b(str));
            } else {
                TLGen_AvailableReaction a = il4.a(i, str);
                document = a == null ? null : a.static_icon;
            }
            swapAnimatedEmojiDrawable.set(document, false);
        }
        invalidate();
    }

    public AnimatedEmojiDrawable.SwapAnimatedEmojiDrawable getDrawable() {
        return this.a;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.attach();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.detach();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int width = getWidth();
        int i = this.b;
        int height = (getHeight() - i) / 2;
        int width2 = (getWidth() + i) / 2;
        int height2 = (getHeight() + i) / 2;
        AnimatedEmojiDrawable.SwapAnimatedEmojiDrawable swapAnimatedEmojiDrawable = this.a;
        swapAnimatedEmojiDrawable.setBounds((width - i) / 2, height, width2, height2);
        swapAnimatedEmojiDrawable.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = this.b;
        setMeasuredDimension(i3, i3);
    }
}
