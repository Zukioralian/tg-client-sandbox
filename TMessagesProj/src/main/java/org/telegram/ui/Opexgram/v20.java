package org.telegram.ui.Opexgram;
import android.content.Context;
import android.hardware.Camera;
import android.os.Handler;
import android.util.LongSparseArray;
import java.util.ArrayList;
import java.util.Map;
import org.telegram.messenger.MrzRecognizer;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.broadcast.BroadcastController;
import org.telegram.messenger.broadcast.BroadcastNetwork;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraSession;
import org.telegram.messenger.camera.CameraView;
import org.telegram.messenger.voip.broadcast.BroadcastListenerSession;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.Business.BusinessChatbotController;
import org.telegram.ui.CacheControlActivity;
import org.telegram.ui.CallLogActivity;
import org.telegram.ui.CameraScanActivity;
import org.telegram.ui.ChangeUsernameActivity;
import org.telegram.ui.ChannelAdminLogActivity;
import org.telegram.ui.ChannelBoostLayout;
import org.telegram.ui.ChannelColorActivity;
import org.telegram.ui.ChannelCreateActivity;
import org.telegram.ui.Components.Bulletin;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.Components.CaptionPhotoViewer;
import org.telegram.ui.Components.Paint.Views.CaptionsView;
import org.telegram.ui.Stories.recorder.CaptionsController;
import org.telegram.ui.Stories.recorder.HintView2;
import org.telegram.ui.bots.BotWebViewSheet;
import org.telegram.ui.bots.ChannelAffiliateProgramsFragment;
import org.telegram.ui.web.BrowserHistory;

public final /* synthetic */ class v20 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ v20(Object obj, Object obj2, byte b) {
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
                BotWebViewSheet.H((BotWebViewSheet) obj2, (Runnable) obj);
                break;
            case 1:
                BotWebViewSheet.z((BotWebViewSheet) obj2, (TLRPC.UserFull) obj);
                break;
            case 2:
                BotWebViewSheet.F((BotWebViewSheet) obj2, (TLRPC.TL_error) obj);
                break;
            case 3:
                BotWebViewSheet.e0((BotWebViewSheet) obj2, (String) obj);
                break;
            case 4:
                BroadcastListenerSession.d((BroadcastListenerSession) obj2, (ArrayList) obj);
                break;
            case 5:
                BroadcastListenerSession.a((BroadcastListenerSession) obj2, (Runnable) obj);
                break;
            case 6:
                BroadcastNetwork.c((BroadcastController.PartCallback) obj2, (BroadcastController.PartAnswer) obj);
                break;
            case 7:
                BrowserHistory.d((ArrayList) obj2, (LongSparseArray) obj);
                break;
            case 8:
                BulletinFactory.c((Bulletin) obj2, (CharSequence) obj);
                break;
            case 9:
                ((BusinessChatbotController) obj2).opex_lambda$load$0((TLObject) obj);
                break;
            case 10:
                ((CacheControlActivity) obj2).opex_lambda$cleanupDialogFiles$25((AlertDialog) obj);
                break;
            case 11:
                CallLogActivity.opex_lambda$showCallLinkSheet$26((Context) obj2, (String[]) obj);
                break;
            case 12:
                CameraController.a((CameraController) obj2, (Runnable) obj);
                break;
            case PushListenerController.PUSH_TYPE_HUAWEI /* 13 */:
                CameraController.k((Camera) obj2, (CameraSession) obj);
                break;
            case 14:
                ((CameraScanActivity) obj2).opex_lambda$processShot$11((MrzRecognizer.Result) obj);
                break;
            case 15:
                ((CameraScanActivity) obj2).opex_lambda$processShot$15((String) obj);
                break;
            case 16:
                CameraView.h((CameraView) obj2, (CameraView.CameraGLThread) obj);
                break;
            case 17:
                CameraView.e((CameraView) obj2, (Handler) obj);
                break;
            case 18:
                CaptionPhotoViewer.B((CaptionPhotoViewer) obj2, (HintView2) obj);
                break;
            case 19:
                CaptionsController.f((CaptionsController) obj2, (CaptionsView) obj);
                break;
            case 20:
                // The optimized CarResultStub.lambda$notifyResults$1 null-checks the key before failing the cast.
                ((Map.Entry<?, ?>) obj2).getKey().getClass();
                throw new ClassCastException();
            case 21:
                ((ChangeUsernameActivity) obj2).opex_lambda$checkUserName$5((String) obj);
                break;
            case 22:
                ((ChannelAdminLogActivity) obj2).opex_lambda$processSelectedOption$19((TLRPC.User) obj);
                break;
            case 23:
                ((ChannelAdminLogActivity) obj2).opex_lambda$processSelectedOption$17((TLObject) obj);
                break;
            case 24:
                ChannelAffiliateProgramsFragment.R((ChannelAffiliateProgramsFragment) obj2, (TL_payments.connectedBotStarRef) obj);
                break;
            case 25:
                ChannelAffiliateProgramsFragment.V((ChannelAffiliateProgramsFragment) obj2, (TLRPC.User) obj);
                break;
            case 26:
                ((ChannelBoostLayout) obj2).opex_lambda$loadStatistic$1((TL_stories.TL_premium_boostsStatus) obj);
                break;
            case 27:
                ((ChannelColorActivity) obj2).opex_lambda$showLimit$12((TLRPC.Chat) obj);
                break;
            case 28:
                ((ChannelCreateActivity) obj2).opex_lambda$new$0((TLRPC.TL_error) obj);
                break;
            default:
                ((ChannelCreateActivity) obj2).opex_lambda$loadAdminedChannels$20((TLObject) obj);
                break;
        }
    }
}
