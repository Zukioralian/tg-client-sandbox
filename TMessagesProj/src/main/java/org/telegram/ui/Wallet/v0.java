package org.telegram.ui.Wallet;

import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.Components.AnimatedTextView;

/* loaded from: classes4.dex */
public final /* synthetic */ class v0 implements WalletCardComponent.ShadowLayer, ImageReceiver.ImageReceiverDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ v0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // org.telegram.messenger.ImageReceiver.ImageReceiverDelegate
    public final void didSetImage(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        ((WalletGiftStickers.Sticker) this.b).opex_lambda$new$0(imageReceiver, z, z2, z3);
    }

    @Override // org.telegram.messenger.ImageReceiver.ImageReceiverDelegate
    public final void didSetImageBitmap(int i, String str, Drawable drawable) {
    }

    @Override // org.telegram.messenger.ImageReceiver.ImageReceiverDelegate
    public final void onAnimationReady(ImageReceiver imageReceiver) {
    }

    @Override // org.telegram.ui.Wallet.WalletCardComponent.ShadowLayer
    public final void set(float f, float f2, float f3, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((WalletCardComponent) obj).opex_lambda$drawCardNumber$0(f, f2, f3, i);
                break;
            case 1:
                ((TextPaint) obj).setShadowLayer(f, f2, f3, i);
                break;
            default:
                ((AnimatedTextView.AnimatedTextDrawable) obj).setShadowLayer(f, f2, f3, i);
                break;
        }
    }
}
