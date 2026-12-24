package org.telegram.ui.Opexgram;

import androidx.car.app.navigation.model.Maneuver;
import org.telegram.messenger.AnimationNotificationsLocker;
import org.telegram.messenger.BotFullscreenButtons;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.voip.broadcast.BroadcastListenerSession;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.ActionBar;
import org.telegram.ui.ActionBar.BottomSheetTabsOverlay;
import org.telegram.ui.Business.BusinessLinksActivity;
import org.telegram.ui.CacheChatsExceptionsFragment;
import org.telegram.ui.ChangeNameActivity;
import org.telegram.ui.ChangeUsernameActivity;
import org.telegram.ui.ChannelAdminLogActivity;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.BlurBehindDrawable;
import org.telegram.ui.Components.BlurringShader;
import org.telegram.ui.Components.BotProfileWidgetPage;
import org.telegram.ui.Components.CapsuleBlobDrawable;
import org.telegram.ui.Components.CaptionPhotoViewer;
import org.telegram.ui.Components.ChannelMembershipMenu;
import org.telegram.ui.Components.Premium.boosts.BoostDialogs;
import org.telegram.ui.Stars.BalanceCloud;
import org.telegram.ui.Stories.bots.BotPreviewsEditContainer;
import org.telegram.ui.Stories.recorder.CaptionContainerView;
import org.telegram.ui.Stories.recorder.CaptionsController;
import org.telegram.ui.Stories.recorder.CaptionsDownloadToast;
import org.telegram.ui.bots.BotDownloads;
import org.telegram.ui.bots.BotWebViewSheet;

/* loaded from: classes2.dex */
public final /* synthetic */ class nt implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ nt(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((BalanceCloud) obj).lambda$updateBalance$1();
                break;
            case 1:
                ((BlurBehindDrawable) obj).lambda$draw$0();
                break;
            case 2:
                ((BlurBehindDrawable.BlurBackgroundTask) obj).lambda$run$0();
                break;
            case 3:
                ((BlurringShader) obj).lambda$new$0();
                break;
            case 4:
                ((BlurringShader.BlurManager) obj).invalidateFallbackBlur();
                break;
            case 5:
                BoostDialogs.lambda$showBulletin$0((TLRPC.Chat) obj);
                break;
            case 6:
                ((BotDownloads.FileDownload) obj).updateProgress();
                break;
            case 7:
                ((BotFullscreenButtons) obj).lambda$new$0();
                break;
            case 8:
                ((BotFullscreenButtons.OptionsIcon) obj).invalidateSelf();
                break;
            case 9:
                ((BotPreviewsEditContainer.BotPreviewsEditLangContainer) obj).lambda$updateFooter$0();
                break;
            case 10:
                ((BotProfileWidgetPage) obj).startIfReady();
                break;
            case 11:
                ((BotWebViewSheet.WindowView) obj).invalidate();
                break;
            case 12:
                ((AnimationNotificationsLocker) obj).unlock();
                break;
            case 13:
                BottomSheetTabsOverlay.lambda$dismissSheet$3((BottomSheetTabsOverlay.Sheet) obj);
                break;
            case 14:
                ((BottomSheetTabsOverlay) obj).openTabsView();
                break;
            case 15:
                ((BroadcastListenerSession) obj).lambda$stop$1();
                break;
            case 16:
                BusinessLinksActivity.lambda$onLongClick$8((TL_account.TL_businessChatLink) obj);
                break;
            case 17:
                ((CacheChatsExceptionsFragment) obj).lambda$createView$2();
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                ((CameraController) obj).lambda$initCamera$1();
                break;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                ((CapsuleBlobDrawable) obj).lambda$new$1();
                break;
            case 20:
                ((CaptionContainerView.PeriodDrawable) obj).invalidateSelf();
                break;
            case 21:
                ((CaptionPhotoViewer) obj).lambda$new$5();
                break;
            case 22:
                ((CaptionsController) obj).lambda$new$0();
                break;
            case 23:
                ((CaptionsDownloadToast) obj).lambda$update$0();
                break;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                ((ChangeNameActivity) obj).lambda$onTransitionAnimationEnd$4();
                break;
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                ((ChangeUsernameActivity) obj).lambda$createView$1();
                break;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                ((ChannelAdminLogActivity.ChatScrollCallback) obj).lambda$onEndAnimation$0();
                break;
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                ((ChannelMembershipMenu) obj).lambda$show$1();
                break;
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                ((ActionBar) obj).invalidate();
                break;
            default:
                ChatActivity.lambda$didPressPhoneNumber$497((gj) obj);
                break;
        }
    }
}
