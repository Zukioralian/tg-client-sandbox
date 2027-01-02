package org.telegram.ui.Opexgram;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.telegram.messenger.ChannelBoostsController;
import org.telegram.messenger.FileRefController;
import org.telegram.messenger.MediaDataController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessageObject.GroupedMessages;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.browser.Browser;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BottomSheet;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.ArticleViewer;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.AudioPlayerAlert;
import org.telegram.ui.Components.BackupImageView;
import org.telegram.ui.Components.ChatAttachAlertPollLayout;
import org.telegram.ui.Components.Loadable;
import org.telegram.ui.Components.Premium.LimitReachedBottomSheet;
import org.telegram.ui.DialogsActivity;
import org.telegram.ui.Gifts.AuctionBidSheet;
import org.telegram.ui.Gifts.AuctionJoinSheet;
import org.telegram.ui.Gifts.OnchainGiftSale;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.LinkManager;
import org.telegram.ui.NewsLinks;
import org.telegram.ui.ProfileBirthdayEffect;
import org.telegram.ui.Stories.StoriesController;
import org.telegram.ui.Stories.recorder.ButtonWithCounterView;
import org.telegram.ui.Wallet.GramWallet;
import org.telegram.ui.Wallet.GramWalletStaking;
import org.telegram.ui.Wallet.GramWalletTonConnect;

public final /* synthetic */ class gj implements Utilities.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ gj(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public final void run(Object obj) {
        switch (this.a) {
            case 0:
                ((ArticleViewer) this.b).opex_lambda$setParentActivity$20((ArticleViewer.PageLayout) this.c, (Activity) this.d, (String) obj);
                break;
            case 1:
                ((ArticleViewer) this.b).opex_lambda$setParentActivity$36((String) this.c, (String) this.d, (Boolean) obj);
                break;
            case 2:
                AuctionBidSheet.p0((AuctionBidSheet) this.b, (boolean[]) this.c, (Theme.ResourcesProvider) this.d, (List) obj);
                break;
            case 3:
                AuctionJoinSheet.p0((AuctionJoinSheet) this.b, (boolean[]) this.c, (Theme.ResourcesProvider) this.d, (List) obj);
                break;
            case 4:
                AudioPlayerAlert.E0((AudioPlayerAlert) this.b, (AlertDialog) this.c, (TLRPC.Document) this.d, (TLRPC.InputFile) obj);
                break;
            case 5:
                ChannelBoostsController.c((ChannelBoostsController.CanApplyBoost) this.b, (TL_stories.TL_premium_boostsStatus) this.c, (Utilities.Callback) this.d, (TL_stories.TL_premium_myBoosts) obj);
                break;
            case 6:
                ((ChatActivity) this.b).opex_lambda$processSelectedOption$360((MessageObject.GroupedMessages) this.c, (MessageObject) this.d, (Long) obj);
                break;
            case 7:
                ((ChatActivity) this.b).opex_lambda$didPressPhoneNumber$495((TLRPC.User) this.c, (String) this.d, (Boolean) obj);
                break;
            case 8:
                ((ChatActivity) this.b).opex_lambda$openAttachBotLayout$245((TLRPC.User) this.c, (TLRPC.TL_attachMenuBot) this.d, (Boolean) obj);
                break;
            case 9:
                ChatAttachAlertPollLayout.u((ChatAttachAlertPollLayout) this.b, (ChatActivity) this.c, (TLRPC.TL_messageMediaToDo) this.d, (Long) obj);
                break;
            case 10:
                ((DialogsActivity) this.b).opex_lambda$showItemOptions$183((TLRPC.TL_attachMenuBot) this.c, (LaunchActivity) this.d, (Boolean) obj);
                break;
            case 11:
                ((DialogsActivity) this.b).opex_lambda$createGroupForThis$74((AlertDialog) this.c, (Long) this.d, (Runnable) obj);
                break;
            case 12:
                FileRefController.e((FileRefController) this.b, (String) this.c, (String) this.d, (StoriesController.BotPreview) obj);
                break;
            case PushListenerController.PUSH_TYPE_HUAWEI /* 13 */:
                GramWallet.H0((GramWallet) this.b, (Utilities.Callback2) this.c, (String) this.d, (byte[]) obj);
                break;
            case 14:
                GramWallet.L((GramWallet) this.b, (Utilities.Callback) this.c, (Runnable) this.d, (TL_wallet.walletTransaction) obj);
                break;
            case 15:
                GramWallet.Q((GramWallet) this.b, (GramWallet.PreparedDisableBackup) this.c, (Utilities.Callback2) this.d, (String) obj);
                break;
            case 16:
                GramWalletStaking.f((GramWalletStaking) this.b, (TL_wallet.walletStakingInfo) this.c, (GramWallet) this.d, (Boolean) obj);
                break;
            case 17:
                GramWalletTonConnect gramWalletTonConnect = (GramWalletTonConnect) this.b;
                String str = (String) obj;
                GramWalletTonConnect.n(str, (Utilities.Callback) this.d, (TL_wallet.tonConnectSession) this.c, gramWalletTonConnect);
                break;
            case 18:
                GramWalletTonConnect.z((GramWalletTonConnect) this.b, (GramWalletTonConnect.Pending) this.c, (Utilities.Callback) this.d, (String) obj);
                break;
            case 19:
                ((LaunchActivity) this.b).opex_lambda$handleIntent$10((Browser.Progress) this.c, (int[]) this.d, (Long) obj);
                break;
            case 20:
                LimitReachedBottomSheet.C0((LimitReachedBottomSheet) this.b, (Loadable) this.c, (TL_stories.TL_premium_myBoosts) this.d, (TL_stories.TL_premium_boostsStatus) obj);
                break;
            case 21:
                ((LinkManager) this.b).opex_lambda$handleNewBot$21((TLRPC.User[]) this.c, (ui1) this.d, (Long) obj);
                break;
            case 22:
                MediaDataController.k1((boolean[]) this.b, (ArrayList[]) this.c, (Runnable) this.d, (ArrayList) obj);
                break;
            case 23:
                MediaDataController.e0((String) this.b, (BackupImageView) this.c, (String) this.d, (TLRPC.TL_messages_stickerSet) obj);
                break;
            case 24:
                MessagesController.X5((boolean[]) this.b, (TL_bots.BotInfo[]) this.c, (Runnable) this.d, (TLRPC.UserFull) obj);
                break;
            case 25:
                ((NewsLinks) this.b).opex_lambda$showPhoneMenu$36((TLRPC.User) this.c, (String) this.d, (Boolean) obj);
                break;
            case 26:
                OnchainGiftSale.k((TL_stars.TL_starGiftUnique) this.b, (Boolean) this.c, (String) this.d, (Boolean) obj);
                break;
            case 27:
                ButtonWithCounterView buttonWithCounterView = (ButtonWithCounterView) this.b;
                Context context = (Context) this.c;
                BottomSheet[] bottomSheetArr = (BottomSheet[]) this.d;
                String str2 = (String) obj;
                buttonWithCounterView.setLoading(false);
                if (TextUtils.isEmpty(str2)) {
                    str2 = lb4.b.c;
                }
                Browser.openUrl(context, str2);
                bottomSheetArr[0].dismiss();
                break;
            case 28:
                po4 po4Var = (po4) this.b;
                TLRPC.Document document = (TLRPC.Document) this.c;
                String str3 = (String) this.d;
                File file = (File) obj;
                po4Var.i = null;
                if (!po4Var.g) {
                    if (file != null) {
                        String str4 = po4Var.d;
                        kc4 kc4Var = new kc4(po4Var, (byte) 5);
                        int i = ro4.a;
                        Utilities.globalQueue.postRunnable(new o13((Object) file, (Object) document, (Object) str4, (Object) str3, (Object) kc4Var, (byte) 19));
                        break;
                    } else {
                        po4Var.b();
                        break;
                    }
                } else {
                    po4Var.a();
                    break;
                }
            default:
                ProfileBirthdayEffect.BirthdayEffectFetcher.c((ProfileBirthdayEffect.BirthdayEffectFetcher) this.b, (HashSet) this.c, (ArrayList) this.d, (TLRPC.TL_messages_stickerSet) obj);
                break;
        }
    }
}
