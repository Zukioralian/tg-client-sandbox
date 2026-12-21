package org.telegram.ui.Opexgram;
import org.telegram.messenger.Utilities;
import android.graphics.Typeface;
import android.net.Uri;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.SavedMessagesController;
import org.telegram.messenger.Utilities.Callback;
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
                QuickRepliesController.b((QuickRepliesController) obj2, (MessagesStorage) obj);
                break;
            case 1:
                QuickRepliesController.w((QuickRepliesController) obj2, (TL_update.TL_updateQuickReplies) obj);
                break;
            case 2:
                ((QuickShareSelectorOverlayLayout) obj2).lambda$open$0((String) obj);
                break;
            case 3:
                RLottieDiceDrawable.lambda$recycleNativePtr$5((RLottieNative) obj2, (RLottieNative) obj);
                break;
            case 4:
                ((ReactedHeaderView) obj2).lambda$onAttachedToWindow$0((ArrayList) obj);
                break;
            case 5:
                ((ReactionsLayoutInBubble) obj2).lambda$checkTouchEvent$1((ReactionsLayoutInBubble.ReactionButton) obj);
                break;
            case 6:
                ((RenderView) obj2).lambda$performInContext$3((Runnable) obj);
                break;
            case Instance.NET_TYPE_ETHERNET /* 7 */:
                ReportBottomSheet.o0((View[]) obj2, (TLRPC.TL_reportResultChooseOption) obj);
                break;
            case 8:
                ReportBottomSheet.t0((View[]) obj2, (TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) obj);
                break;
            case Instance.NET_TYPE_OTHER_LOW_SPEED /* 9 */:
                ReportBottomSheet.z0((View[]) obj2, (TLRPC.TL_reportResultAddComment) obj);
                break;
            case 10:
                ResaleGiftsFragment.BalancePill.b((ResaleGiftsFragment.BalancePill) obj2, (Utilities.Callback) obj);
                break;
            case 11:
                ((eh) obj2).f((Typeface) obj);
                break;
            case VoIPService.STATE_EXCHANGING_KEYS /* 12 */:
                ((a51) obj2).onResult((i62) obj);
                break;
            case VoIPService.STATE_WAITING /* 13 */:
                ((RichAIComposeSheet) obj2).lambda$onButtonClick$3((TLObject) obj);
                break;
            case VoIPService.STATE_REQUESTING /* 14 */:
                RichEditorListView.P0((RichEditorListView) obj2, (Uri) obj);
                break;
            case VoIPService.STATE_WAITING_INCOMING /* 15 */:
                RichEditorListView.y1((RichEditorListView) obj2, (String) obj);
                break;
            case 16:
                RichEditorListView.M0((RichEditorListView) obj2, (RichEditorHistory.FocusState) obj);
                break;
            case VoIPService.STATE_BUSY /* 17 */:
                RichMediaUploader.d((RichMediaUploader) obj2, (TLObject) obj);
                break;
            case 18:
                RichMediaUploader.a((RichMediaUploader) obj2, (String) obj);
                break;
            case 19:
                RichTableCell.d((RichTableCell) obj2, (TL_iv.pageTableCell) obj);
                break;
            case 20:
                ((RingtoneDataStore) obj2).lambda$loadUserRingtones$1((TLObject) obj);
                break;
            case 21:
                ((RingtoneDataStore) obj2).lambda$checkRingtoneSoundsLoaded$5((ArrayList) obj);
                break;
            case 22:
                ((RingtoneDataStore) obj2).lambda$checkRingtoneSoundsLoaded$4((TLRPC.Document) obj);
                break;
            case 23:
                ((RingtoneUploader) obj2).lambda$error$2((TLRPC.TL_error) obj);
                break;
            case 24:
                RoundVideoRecorder.f((RoundVideoRecorder) obj2, (RoundView) obj);
                break;
            case 25:
                ((RtcLivePlayer) obj2).lambda$startBroadcastListenerSession$9((NativeInstance) obj);
                break;
            case 26:
                ((RtcLivePlayer) obj2).lambda$setWatchedEndpoint$11((String) obj);
                break;
            case 27:
                RtmpLivePlayer.t((RtmpLivePlayer) obj2, (TLRPC.TL_error) obj);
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
