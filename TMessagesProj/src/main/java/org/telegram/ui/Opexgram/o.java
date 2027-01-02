package org.telegram.ui.Opexgram;
import android.content.Context;
import android.media.AudioTrack;
import android.os.Handler;
import android.util.Pair;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.AccountInstance;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.BillingController;
import org.telegram.messenger.CacheFetcher;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.BottomSheet;
import org.telegram.ui.ActionBar.BottomSheetTabs;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.ArchivedStickersActivity;
import org.telegram.ui.Business.AwayMessagesActivity;
import org.telegram.ui.Business.BusinessIntroActivity;
import org.telegram.ui.Business.BusinessLinksController;
import org.telegram.ui.CacheControlActivity;
import org.telegram.ui.CachedMediaLayout;
import org.telegram.ui.CallLogActivity;
import org.telegram.ui.ChangeUsernameActivity;
import org.telegram.ui.ChannelAdminLogActivity;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.AIEditorAlert;
import org.telegram.ui.Components.AudioPlayerAlert;
import org.telegram.ui.Components.ButtonSpan;
import org.telegram.ui.Components.Premium.boosts.BoostRepository;
import org.telegram.ui.Stars.BotStarsActivity;
import org.telegram.ui.Storage.CacheModel;
import org.telegram.ui.bots.BotVerifySheet;
import org.telegram.ui.web.BotWebViewContainer;
import org.telegram.utils.proxy.ProxySettings;

public final /* synthetic */ class o implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ o(BotStarsActivity botStarsActivity, TLObject tLObject, Context context) {
        this.a = (byte) 12;
        this.b = botStarsActivity;
        this.d = tLObject;
        this.c = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                AIEditorAlert.q0((AIEditorAlert) this.b, (Context) this.c, (Theme.ResourcesProvider) this.d);
                return;
            case 1:
                ((ActionBarLayout) this.b).opex_lambda$closeLastFragment$3((BaseFragment) this.c, (BaseFragment) this.d);
                return;
            case 2:
                AndroidUtilities.e((boolean[]) this.b, (ButtonSpan.TextViewButtons[]) this.c, (ProxySettings) this.d);
                return;
            case 3:
                ((ArchivedStickersActivity) this.b).opex_lambda$getStickers$1((TLRPC.TL_error) this.c, (TLObject) this.d);
                return;
            case 4:
                AudioPlayerAlert.J0((AudioPlayerAlert) this.b, (AlertDialog) this.c, (TLObject) this.d);
                return;
            case 5:
                po poVar = (po) this.b;
                t02 t02Var = (t02) this.c;
                pa1 pa1Var = (pa1) this.d;
                sr1 sr1Var = (sr1) poVar.b;
                String str = et6.a;
                xa1 xa1Var = sr1Var.a.s;
                wc K = xa1Var.K();
                xa1Var.L(K, 1009, new ta1(K, t02Var, pa1Var, (byte) 21));
                return;
            case 6:
                AudioTrack audioTrack = (AudioTrack) this.b;
                Handler handler = (Handler) this.c;
                ox2 ox2Var = (ox2) this.d;
                try {
                    audioTrack.flush();
                    audioTrack.release();
                    if (handler.getLooper().getThread().isAlive()) {
                        handler.post(new p(ox2Var, (byte) 27));
                    }
                    synchronized (lp.s) {
                        int i = lp.u - 1;
                        lp.u = i;
                        if (i == 0) {
                            ScheduledExecutorService scheduledExecutorService = lp.t;
                            scheduledExecutorService.getClass();
                            scheduledExecutorService.shutdown();
                            lp.t = null;
                        }
                    }
                    return;
                } catch (Throwable th) {
                    if (handler.getLooper().getThread().isAlive()) {
                        handler.post(new p(ox2Var, (byte) 27));
                    }
                    synchronized (lp.s) {
                        int i2 = lp.u - 1;
                        lp.u = i2;
                        if (i2 == 0) {
                            ScheduledExecutorService scheduledExecutorService2 = lp.t;
                            scheduledExecutorService2.getClass();
                            scheduledExecutorService2.shutdown();
                            lp.t = null;
                        }
                        throw th;
                    }
                }
            case 7:
                ((AwayMessagesActivity) this.b).opex_lambda$processDone$1((TLRPC.TL_error) this.c, (TLObject) this.d);
                return;
            case 8:
                BillingController.l((ArrayList) this.b, (AtomicInteger) this.c, (dw) this.d);
                return;
            case 9:
                BillingController.a((AccountInstance) this.b, (TLRPC.TL_payments_assignPlayMarketTransaction) this.c, (TL_update.TL_updateSentPhoneCode) this.d);
                return;
            case 10:
                BoostRepository.y((TLRPC.TL_error) this.b, (Utilities.Callback) this.c, (Utilities.Callback) this.d);
                return;
            case 11:
                BoostRepository.D((TLObject) this.b, (MessagesController) this.c, (Utilities.Callback) this.d);
                return;
            case 12:
                ((BotStarsActivity) this.b).opex_lambda$createView$5((TLObject) this.d, (Context) this.c);
                return;
            case PushListenerController.PUSH_TYPE_HUAWEI /* 13 */:
                BotVerifySheet.opex_lambda$openRemoveVerify$6((boolean[]) this.b, (TLObject) this.c, (Utilities.Callback) this.d);
                return;
            case 14:
                BotWebViewContainer.c((File) this.b, (int[]) this.c, (p20) this.d);
                return;
            case 15:
                BotWebViewContainer.u((n01) this.c, (BotWebViewContainer) this.b, (String[]) this.d);
                return;
            case 16:
                BotWebViewContainer.BotWebViewProxy.a((BotWebViewContainer.BotWebViewProxy) this.b, (String) this.c, (String) this.d);
                return;
            case 17:
                BotWebViewContainer.WebViewProxy.b((BotWebViewContainer.WebViewProxy) this.b, (String) this.c, (String) this.d);
                return;
            case 18:
                ((BottomSheetTabs) this.b).opex_lambda$openTab$1((BaseFragment) this.c, (ChatActivity) this.d);
                return;
            case 19:
                ((BottomSheetTabs) this.b).opex_lambda$removeTab$5((ArrayList) this.c, (BottomSheetTabs.WebTabData) this.d);
                return;
            case 20:
                ((BusinessIntroActivity) this.b).opex_lambda$processDone$3((TLRPC.TL_error) this.c, (TLObject) this.d);
                return;
            case 21:
                ((BusinessLinksController) this.b).opex_lambda$deleteLinkUndoable$7((TLObject) this.c, (TL_account.TL_businessChatLink) this.d);
                return;
            case 22:
                ((BusinessLinksController) this.b).opex_lambda$deleteLinkUndoable$9((String) this.c, (TL_account.TL_businessChatLink) this.d);
                return;
            case 23:
                ((CacheControlActivity) this.b).opex_lambda$cleanupDialogFiles$26((ArrayList) this.c, (AlertDialog) this.d);
                return;
            case 24:
                CacheFetcher.d((CacheFetcher) this.b, (Pair) this.c, (Utilities.Callback) this.d);
                return;
            case 25:
                ((CachedMediaLayout) this.b).opex_lambda$checkMessageObjectForAudio$3((CacheModel.FileInfo) this.c, (TLRPC.TL_documentAttributeAudio) this.d);
                return;
            case 26:
                ((CallLogActivity) this.b).opex_lambda$getCalls$14((TLRPC.TL_error) this.c, (TLObject) this.d);
                return;
            case 27:
                CallLogActivity.opex_lambda$showCallLinkSheet$25((String[]) this.b, (BottomSheet) this.c, (Theme.ResourcesProvider) this.d);
                return;
            case 28:
                ((ChangeUsernameActivity) this.b).opex_lambda$saveName$6((AlertDialog) this.c, (TLRPC.User) this.d);
                return;
            default:
                ((ChannelAdminLogActivity) this.b).opex_lambda$loadAdmins$21((TLRPC.TL_error) this.c, (TLObject) this.d);
                return;
        }
    }

    public /* synthetic */ o(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
