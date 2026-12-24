package org.telegram.ui.Wallet;

import android.animation.ValueAnimator;
import android.view.View;

/* loaded from: classes4.dex */
public final /* synthetic */ class s0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;

    public /* synthetic */ s0(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                ((WalletActivity.AddressRingView) view).lambda$restartScrollAnimator$0(valueAnimator);
                break;
            case 1:
                ((WalletActivity.WalletQrView) view).lambda$setShowingAddress$2(valueAnimator);
                break;
            case 2:
                ((WalletGiftCell) view).lambda$animateDrawnScale$0(valueAnimator);
                break;
            case 3:
                ((WalletRecipientView.AddressView) view).lambda$startReveal$0(valueAnimator);
                break;
            default:
                ((WalletSearchTabs) view).lambda$setOpen$2(valueAnimator);
                break;
        }
    }
}
