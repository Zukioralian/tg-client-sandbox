package org.telegram.ui.Opexgram;
import android.animation.ValueAnimator;
import android.view.View;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.camera.CameraView;
import org.telegram.ui.ActionBar.ActionBarMenuSlider;
import org.telegram.ui.ActionBar.ActionBarPopupWindow;
import org.telegram.ui.ActionBar.AdjustPanLayoutHelper;
import org.telegram.ui.ActionBar.BottomSheetTabs;
import org.telegram.ui.ArticleViewer;
import org.telegram.ui.AvatarPreviewPagerIndicator;
import org.telegram.ui.BotProfileWidgetActivity;
import org.telegram.ui.CalendarActivity;
import org.telegram.ui.Cells.ChatMessageCell;
import org.telegram.ui.ChannelCreateActivity;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.ChatRightsEditActivity;
import org.telegram.ui.Components.AnimatedTextView;
import org.telegram.ui.Components.AttachBotIntroTopView;
import org.telegram.ui.Components.AttachSheetDialog;
import org.telegram.ui.Components.AvatarConstructorFragment;
import org.telegram.ui.Components.AvatarsDrawable;
import org.telegram.ui.Components.BatteryDrawable;
import org.telegram.ui.Components.BlurringShader;
import org.telegram.ui.Components.ButtonBounce;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertGramLayout;
import org.telegram.ui.Components.CrossfadeDrawable;
import org.telegram.ui.Components.Premium.boosts.BoostCounterView;
import org.telegram.ui.Stories.bots.BotPreviewsEditContainer;
import org.telegram.ui.Stories.recorder.CaptionContainerView;
import org.telegram.ui.bots.ChatAttachAlertBotWebViewLayout;
import org.telegram.ui.iv.ChatAttachAlertRichLayout;
import org.telegram.ui.recyclerview.ChatListItemAnimator;

public final /* synthetic */ class y4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ y4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ActionBarMenuSlider) obj).opex_lambda$setValue$0(valueAnimator);
                break;
            case 1:
                ActionBarPopupWindow.c((ActionBarPopupWindow.ActionBarPopupWindowLayout) obj, valueAnimator);
                break;
            case 2:
                AdjustPanLayoutHelper.a((AdjustPanLayoutHelper) obj, valueAnimator);
                break;
            case 3:
                AndroidUtilities.h((View) obj, valueAnimator);
                break;
            case 4:
                AnimatedTextView.AnimatedTextDrawable.d((AnimatedTextView.AnimatedTextDrawable) obj, valueAnimator);
                break;
            case 5:
                ArticleViewer.ErrorContainer.a((ArticleViewer.ErrorContainer) obj, valueAnimator);
                break;
            case 6:
                AttachBotIntroTopView.b((AttachBotIntroTopView) obj, valueAnimator);
                break;
            case 7:
                AttachSheetDialog.RootView.a((AttachSheetDialog.RootView) obj, valueAnimator);
                break;
            case 8:
                AvatarConstructorFragment.m((AvatarConstructorFragment) obj, valueAnimator);
                break;
            case 9:
                ((AvatarPreviewPagerIndicator) obj).opex_lambda$new$0(valueAnimator);
                break;
            case 10:
                AvatarsDrawable.a((AvatarsDrawable) obj, valueAnimator);
                break;
            case 11:
                BatteryDrawable.a((BatteryDrawable) obj, valueAnimator);
                break;
            case 12:
                BlurringShader.StoryBlurDrawer.a((BlurringShader.StoryBlurDrawer) obj, valueAnimator);
                break;
            case PushListenerController.PUSH_TYPE_HUAWEI /* 13 */:
                BoostCounterView.a((BoostCounterView) obj, valueAnimator);
                break;
            case 14:
                BotPreviewsEditContainer.a((BotPreviewsEditContainer) obj, valueAnimator);
                break;
            case 15:
                ((BotProfileWidgetActivity) obj).opex_lambda$onCustomTransitionAnimation$6(valueAnimator);
                break;
            case 16:
                ((BottomSheetTabs) obj).opex_lambda$updateVisibility$7(valueAnimator);
                break;
            case 17:
                ButtonBounce.a((ButtonBounce) obj, valueAnimator);
                break;
            case 18:
                ((CalendarActivity) obj).opex_lambda$animateSelection$4(valueAnimator);
                break;
            case 19:
                CameraView.c((CameraView) obj, valueAnimator);
                break;
            case 20:
                CaptionContainerView.b((CaptionContainerView) obj, valueAnimator);
                break;
            case 21:
                ((ChannelCreateActivity) obj).opex_lambda$updateDoneProgress$4(valueAnimator);
                break;
            case 22:
                ChatActivity.opex_lambda$createMenu$309((CrossfadeDrawable) obj, valueAnimator);
                break;
            case 23:
                ChatActivityEnterView.SendButton.a((ChatActivityEnterView.SendButton) obj, valueAnimator);
                break;
            case 24:
                ChatAttachAlertBotWebViewLayout.n((ChatAttachAlertBotWebViewLayout) obj, valueAnimator);
                break;
            case 25:
                ChatAttachAlertGramLayout.s((ChatAttachAlertGramLayout) obj, valueAnimator);
                break;
            case 26:
                ChatAttachAlertRichLayout.F((ChatAttachAlertRichLayout) obj, valueAnimator);
                break;
            case 27:
                ChatListItemAnimator.i((ChatListItemAnimator) obj, valueAnimator);
                break;
            case 28:
                ((ChatMessageCell) obj).opex_lambda$startRevealMedia$13(valueAnimator);
                break;
            default:
                ((ChatRightsEditActivity) obj).opex_lambda$updateAsAdmin$31(valueAnimator);
                break;
        }
    }
}
