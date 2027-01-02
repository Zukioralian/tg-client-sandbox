package org.telegram.ui.Opexgram;

import android.animation.ValueAnimator;
import org.telegram.messenger.RichMessageLayout;
import org.telegram.messenger.voip.Instance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.Cells.ReactedUserHolderView;
import org.telegram.ui.Cells.SharedPhotoVideoCell2;
import org.telegram.ui.Cells.SlideIntChooseView;
import org.telegram.ui.Components.Premium.StarParticlesView;
import org.telegram.ui.Components.Premium.boosts.cells.selector.SelectorSearchCell;
import org.telegram.ui.Components.ReactedUsersListView;
import org.telegram.ui.Components.ReactionsContainerLayout;
import org.telegram.ui.Components.ReplaceableIconDrawable;
import org.telegram.ui.Components.ScrimOptions;
import org.telegram.ui.Components.ScrollSlidingTabStrip;
import org.telegram.ui.Components.SearchTagsList;
import org.telegram.ui.Components.SenderSelectView;
import org.telegram.ui.Components.SharedMediaLayout;
import org.telegram.ui.Components.SimpleAvatarView;
import org.telegram.ui.SecretVoicePlayer;
import org.telegram.ui.SelectAnimatedEmojiDialog;
import org.telegram.ui.SettingsActivity;
import org.telegram.ui.Stars.StarGiftSheet;
import org.telegram.ui.Stars.StarReactionsOverlay;
import org.telegram.ui.Stars.StarsIntroActivity;
import org.telegram.ui.Stories.SelfStoryViewsView;
import org.telegram.ui.Stories.recorder.RoundVideoRecorder;
import org.telegram.ui.iv.RichMediaCell;

/* loaded from: /home/loth/projects/opexgram-foss/work/scratch/dex/classes2.dex */
public final /* synthetic */ class n85 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ n85(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ReactedUserHolderView.a((ReactedUserHolderView) obj, valueAnimator);
                break;
            case 1:
                ((ReactedUsersListView) obj).lambda$load$4(valueAnimator);
                break;
            case 2:
                ((ReactionsContainerLayout) obj).lambda$animatePullingBack$2(valueAnimator);
                break;
            case 3:
                ((ReactionsContainerLayout.ReactionHolderView) obj).lambda$play$0(valueAnimator);
                break;
            case 4:
                ((ReplaceableIconDrawable) obj).lambda$setIcon$0(valueAnimator);
                break;
            case 5:
                RichMediaCell.b((RichMediaCell) obj, valueAnimator);
                break;
            case 6:
                RichMessageLayout.RichButton.a((RichMessageLayout.RichButton) obj, valueAnimator);
                break;
            case Instance.NET_TYPE_ETHERNET /* 7 */:
                RichMessageLayout.RichSlideshowBlock.c((RichMessageLayout.RichSlideshowBlock) obj, valueAnimator);
                break;
            case 8:
                RoundVideoRecorder.a((RoundVideoRecorder) obj, valueAnimator);
                break;
            case Instance.NET_TYPE_OTHER_LOW_SPEED /* 9 */:
                ((ScrimOptions) obj).lambda$animateOpenTo$5(valueAnimator);
                break;
            case 10:
                ((ScrollSlidingTabStrip) obj).lambda$checkLongPress$6(valueAnimator);
                break;
            case 11:
                ((SearchTagsList) obj).lambda$show$13(valueAnimator);
                break;
            case VoIPService.STATE_EXCHANGING_KEYS /* 12 */:
                SecretVoicePlayer.b((SecretVoicePlayer) obj, valueAnimator);
                break;
            case VoIPService.STATE_WAITING /* 13 */:
                SelectAnimatedEmojiDialog.SearchBox.f((SelectAnimatedEmojiDialog.SearchBox) obj, valueAnimator);
                break;
            case VoIPService.STATE_REQUESTING /* 14 */:
                ((SelectorSearchCell) obj).lambda$getContainerHeightAnimator$1(valueAnimator);
                break;
            case VoIPService.STATE_WAITING_INCOMING /* 15 */:
                SelfStoryViewsView.a((SelfStoryViewsView) obj, valueAnimator);
                break;
            case 16:
                ((SenderSelectView) obj).lambda$setProgress$4(valueAnimator);
                break;
            case VoIPService.STATE_BUSY /* 17 */:
                SettingsActivity.j((SettingsActivity) obj, valueAnimator);
                break;
            case 18:
                ((SharedMediaLayout) obj).lambda$stopScroll$47(valueAnimator);
                break;
            case 19:
                SharedMediaLayout.lambda$changeMediaFilterType$32((SharedMediaLayout.MediaPage) obj, valueAnimator);
                break;
            case 20:
                SharedPhotoVideoCell2.b((SharedPhotoVideoCell2) obj, valueAnimator);
                break;
            case 21:
                ((SimpleAvatarView) obj).lambda$setSelected$0(valueAnimator);
                break;
            case 22:
                SlideIntChooseView.a((SlideIntChooseView) obj, valueAnimator);
                break;
            case 23:
                StarGiftSheet.e5((StarGiftSheet) obj, valueAnimator);
                break;
            case 24:
                StarGiftSheet.CraftTopView.f((StarGiftSheet.CraftTopView) obj, valueAnimator);
                break;
            case 25:
                ((StarParticlesView) obj).lambda$flingParticles$1(valueAnimator);
                break;
            case 26:
                StarReactionsOverlay.d((StarReactionsOverlay) obj, valueAnimator);
                break;
            case 27:
                h16 h16Var = (h16) obj;
                h16Var.getClass();
                h16Var.R = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h16Var.invalidate();
                break;
            case 28:
                StarsIntroActivity.StarsBalanceView.a((StarsIntroActivity.StarsBalanceView) obj, valueAnimator);
                break;
            default:
                e46 e46Var = (e46) obj;
                e46Var.getClass();
                e46Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                e46Var.invalidate();
                break;
        }
    }
}
