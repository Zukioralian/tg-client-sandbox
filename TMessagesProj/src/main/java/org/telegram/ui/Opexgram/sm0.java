package org.telegram.ui.Opexgram;
import android.animation.ValueAnimator;
import android.view.animation.DecelerateInterpolator;
import org.telegram.ui.Components.ChatAttachAlertPollLayout;
import org.telegram.ui.Components.EmojiTabsStrip;
import org.telegram.ui.Components.Premium.GLIcon.DiamondSurfaceView;
import org.telegram.ui.Components.voip.PrivateVideoPreviewDialogNew;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PollCreateActivity;
import org.telegram.ui.Stories.recorder.StoryRecorder;
import org.telegram.ui.Wallet.WalletActionLayout;
import org.telegram.ui.Wallet.WalletCard2DView;

public final /* synthetic */ class sm0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ Object d;

    public /* synthetic */ sm0(Object obj, float f, float f2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = f;
        this.c = f2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.c;
        float f2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                ChatAttachAlertPollLayout.e((ChatAttachAlertPollLayout) obj, f2, f, valueAnimator);
                break;
            case 1:
                DiamondSurfaceView.a((DiamondSurfaceView) obj, f2, f, valueAnimator);
                break;
            case 2:
                EmojiTabsStrip.e((EmojiTabsStrip) obj, f2, f, valueAnimator);
                break;
            case 3:
                ht1 ht1Var = (ht1) obj;
                if (ht1Var.h) {
                    DecelerateInterpolator decelerateInterpolator = re.a;
                    float animatedFraction = valueAnimator.getAnimatedFraction();
                    ht1Var.d((f * animatedFraction) + f2, animatedFraction);
                    break;
                }
                break;
            case 4:
                PhotoViewer.n1((PhotoViewer) obj, f2, f, valueAnimator);
                break;
            case 5:
                PollCreateActivity.j((PollCreateActivity) obj, f2, f, valueAnimator);
                break;
            case 6:
                ((PrivateVideoPreviewDialogNew) obj).opex_lambda$new$2(f2, f, valueAnimator);
                break;
            case 7:
                ((StoryRecorder) obj).opex_lambda$animateContainerBack$70(f2, f, valueAnimator);
                break;
            case 8:
                ((WalletActionLayout) obj).opex_lambda$releaseDiamond$5(f2, f, valueAnimator);
                break;
            default:
                ((WalletCard2DView) obj).opex_lambda$animateBackFromDrag$3(f2, f, valueAnimator);
                break;
        }
    }
}
