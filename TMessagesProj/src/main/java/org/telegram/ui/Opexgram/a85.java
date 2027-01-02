package org.telegram.ui.Opexgram;
import android.view.ViewGroup;
import org.telegram.messenger.RichMessageLayout;
import org.telegram.messenger.RichMessageLayout.PreviewView;
import org.telegram.messenger.SecretChatHelper;
import org.telegram.messenger.voip.Instance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.Components.RLottieNative;
import org.telegram.ui.Components.ReactionsContainerLayout;
import org.telegram.ui.Components.RecordedAudioPlayerView;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.Components.RichWidgetBlock;
import org.telegram.ui.Components.SearchDownloadsContainer;
import org.telegram.ui.Components.SearchStateDrawable;
import org.telegram.ui.Components.SearchTagsList;
import org.telegram.ui.Components.SectionsScrollView;
import org.telegram.ui.Components.SeekBarView;
import org.telegram.ui.Components.poll.RecentVotersCell;
import org.telegram.ui.Gifts.ResaleGiftsFragment;
import org.telegram.ui.RightSlidingDialogContainer;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.SearchAdsInfoBottomSheet;
import org.telegram.ui.iv.RichAIComposeSheet;
import org.telegram.ui.iv.RichCommandSuggestions;
import org.telegram.ui.iv.RichEditor;
import org.telegram.ui.iv.RichEditorHistory;
import org.telegram.utils.recorder.round.RoundVideoSession;
import org.webrtc.ScreenCapturerAndroid;

public final /* synthetic */ class a85 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a85(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((RLottieNative) obj).recycle();
                break;
            case 1:
                ReactionsContainerLayout.b((ReactionsContainerLayout) obj);
                break;
            case 2:
                ((RecentVotersCell) obj).opex_lambda$createListView$0();
                break;
            case 3:
                ((RecordedAudioPlayerView.VacuumCallback) obj).onDone();
                break;
            case 4:
                ((RecordedAudioPlayerView) obj).opex_lambda$new$0();
                break;
            case 5:
                RecyclerListView.o((RecyclerListView) obj);
                break;
            case 6:
                ResaleGiftsFragment.h((ViewGroup) obj);
                break;
            case Instance.NET_TYPE_ETHERNET /* 7 */:
                ResaleGiftsFragment.ResaleGiftsList.a((ResaleGiftsFragment.ResaleGiftsList) obj);
                break;
            case 8:
                ((RichAIComposeSheet) obj).opex_lambda$show$2();
                break;
            case Instance.NET_TYPE_OTHER_LOW_SPEED /* 9 */:
                RichCommandSuggestions.b((RichCommandSuggestions) obj);
                break;
            case 10:
                ((RichEditor.DraggingDrawable) obj).invalidateSelf();
                break;
            case 11:
                RichEditorHistory.a((RichEditorHistory) obj);
                break;
            case VoIPService.STATE_EXCHANGING_KEYS /* 12 */:
                ((RichMessageLayout.PreviewView) obj).opex_lambda$onTouchEvent$0();
                break;
            case VoIPService.STATE_WAITING /* 13 */:
                RichMessageLayout.RichButtonRowBlock.c((RichMessageLayout.RichButtonRowBlock) obj);
                break;
            case VoIPService.STATE_REQUESTING /* 14 */:
                RichMessageLayout.RichButtonSpan.a((RichMessageLayout.RichButtonSpan) obj);
                break;
            case VoIPService.STATE_WAITING_INCOMING /* 15 */:
                RichMessageLayout.RichUnsupportedBlock.c((RichMessageLayout) obj);
                break;
            case 16:
                RichMessageLayout.Text.e((RichMessageLayout.Text) obj);
                break;
            case VoIPService.STATE_BUSY /* 17 */:
                RichWidgetBlock.d((RichWidgetBlock) obj);
                break;
            case 18:
                ((RightSlidingDialogContainer) obj).invalidate();
                break;
            case 19:
                ((RoundVideoSession.Listener) obj).onCameraSwitchFirstFrame();
                break;
            case 20:
                gh5 gh5Var = (gh5) obj;
                gh5Var.Q = false;
                gh5Var.invalidate();
                break;
            case 21:
                SaveToGallerySettingsActivity.i((SaveToGallerySettingsActivity) obj);
                break;
            case 22:
                ScreenCapturerAndroid.a((ScreenCapturerAndroid) obj);
                break;
            case 23:
                SearchAdsInfoBottomSheet.m0((SearchAdsInfoBottomSheet) obj);
                break;
            case 24:
                ((SearchDownloadsContainer) obj).opex_lambda$checkFilesExist$3();
                break;
            case 25:
                ((SearchStateDrawable) obj).invalidateSelf();
                break;
            case 26:
                ((SearchTagsList) obj).opex_lambda$updateTags$12();
                break;
            case 27:
                SecretChatHelper.m((SecretChatHelper) obj);
                break;
            case 28:
                ((SectionsScrollView) obj).opex_lambda$new$0();
                break;
            default:
                ((SeekBarView) obj).opex_lambda$onTouch$0();
                break;
        }
    }
}
