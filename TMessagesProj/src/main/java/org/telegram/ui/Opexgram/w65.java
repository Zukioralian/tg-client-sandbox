package org.telegram.ui.Opexgram;
import org.telegram.messenger.Utilities;
import android.graphics.Typeface;
import android.net.Uri;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.SavedMessagesController;
import org.telegram.messenger.ringtone.RingtoneDataStore;
import org.telegram.messenger.ringtone.RingtoneUploader;
import org.telegram.messenger.voip.Instance;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.Adapters.SearchAdapter;
import org.telegram.ui.Business.QuickRepliesController;
import org.telegram.ui.Components.Paint.RenderView;
import org.telegram.ui.Components.Paint.Views.RoundView;
import org.telegram.ui.Components.RLottieDiceDrawable;
import org.telegram.ui.Components.RLottieNative;
import org.telegram.ui.Components.ReactedHeaderView;
import org.telegram.ui.Components.Reactions.ReactionsLayoutInBubble;
import org.telegram.ui.Components.quickforward.QuickShareSelectorOverlayLayout;
import org.telegram.ui.Gifts.ResaleGiftsFragment;
import org.telegram.ui.ReportBottomSheet;
import org.telegram.ui.Stories.RtcLivePlayer;
import org.telegram.ui.Stories.RtmpLivePlayer;
import org.telegram.ui.Stories.recorder.RoundVideoRecorder;
import org.telegram.ui.iv.RichAIComposeSheet;
import org.telegram.ui.iv.RichEditorHistory;
import org.telegram.ui.iv.RichEditorListView;
import org.telegram.ui.iv.RichMediaUploader;
import org.telegram.ui.iv.RichTableCell;

public final /* synthetic */ class w65 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ w65(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((QuickRepliesController) obj2).writeRepliesToCache((MessagesStorage) obj);
                break;
            case 1:
                ((QuickRepliesController) obj2).applyQuickReplies((TL_update.TL_updateQuickReplies) obj);
                break;
            case 2:
                ((QuickShareSelectorOverlayLayout) obj2).opex_lambda$open$0((String) obj);
                break;
            case 3:
                RLottieDiceDrawable.opex_lambda$recycleNativePtr$5((RLottieNative) obj2, (RLottieNative) obj);
                break;
            case 4:
                ((ReactedHeaderView) obj2).opex_lambda$onAttachedToWindow$0((ArrayList) obj);
                break;
            case 5:
                ((ReactionsLayoutInBubble) obj2).opex_lambda$checkTouchEvent$1((ReactionsLayoutInBubble.ReactionButton) obj);
                break;
            case 6:
                ((RenderView) obj2).opex_lambda$performInContext$3((Runnable) obj);
                break;
            case Instance.NET_TYPE_ETHERNET /* 7 */:
                ReportBottomSheet.applyReportOption((View[]) obj2, (TLRPC.TL_reportResultChooseOption) obj);
                break;
            case 8:
                ReportBottomSheet.applyReportOption((View[]) obj2, (TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) obj);
                break;
            case Instance.NET_TYPE_OTHER_LOW_SPEED /* 9 */:
                ReportBottomSheet.applyReportOption((View[]) obj2, (TLRPC.TL_reportResultAddComment) obj);
                break;
            case 10:
                ((ResaleGiftsFragment.BalancePill) obj2).openGrams((Utilities.Callback) obj);
                break;
            case 11:
                ((eh) obj2).f((Typeface) obj);
                break;
            case VoIPService.STATE_EXCHANGING_KEYS /* 12 */:
                ((a51) obj2).onResult((i62) obj);
                break;
            case VoIPService.STATE_WAITING /* 13 */:
                ((RichAIComposeSheet) obj2).opex_lambda$onButtonClick$3((TLObject) obj);
                break;
            case VoIPService.STATE_REQUESTING /* 14 */:
                ((RichEditorListView) obj2).resolveDocumentUri((Uri) obj);
                break;
            case VoIPService.STATE_WAITING_INCOMING /* 15 */:
                ((RichEditorListView) obj2).attachDocument((String) obj);
                break;
            case 16:
                ((RichEditorListView) obj2).focusFromHistory((RichEditorHistory.FocusState) obj);
                break;
            case VoIPService.STATE_BUSY /* 17 */:
                ((RichMediaUploader) obj2).handleUploadResponse((TLObject) obj);
                break;
            case 18:
                ((RichMediaUploader) obj2).beginUpload((String) obj);
                break;
            case 19:
                ((RichTableCell) obj2).focusAnchor((TL_iv.pageTableCell) obj);
                break;
            case 20:
                ((RingtoneDataStore) obj2).opex_lambda$loadUserRingtones$1((TLObject) obj);
                break;
            case 21:
                ((RingtoneDataStore) obj2).opex_lambda$checkRingtoneSoundsLoaded$5((ArrayList) obj);
                break;
            case 22:
                ((RingtoneDataStore) obj2).opex_lambda$checkRingtoneSoundsLoaded$4((TLRPC.Document) obj);
                break;
            case 23:
                ((RingtoneUploader) obj2).opex_lambda$error$2((TLRPC.TL_error) obj);
                break;
            case 24:
                ((RoundVideoRecorder) obj2).animateHideTo((RoundView) obj);
                break;
            case 25:
                ((RtcLivePlayer) obj2).opex_lambda$startBroadcastListenerSession$9((NativeInstance) obj);
                break;
            case 26:
                ((RtcLivePlayer) obj2).opex_lambda$setWatchedEndpoint$11((String) obj);
                break;
            case 27:
                ((RtmpLivePlayer) obj2).handleJoinFailure((TLRPC.TL_error) obj);
                break;
            case 28:
                SavedMessagesController.h((SavedMessagesController) obj2, (MessagesStorage) obj);
                break;
            default:
                SearchAdapter.b((SearchAdapter) obj2, (String) obj);
                break;
        }
    }
}
