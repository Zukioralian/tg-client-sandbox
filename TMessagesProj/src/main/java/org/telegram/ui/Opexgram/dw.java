package org.telegram.ui.Opexgram;
import android.app.Activity;
import android.content.Context;
import android.location.Location;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.CharacterStyle;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;
import org.telegram.messenger.AccountInstance;
import org.telegram.messenger.BillingController;
import org.telegram.messenger.LocationController;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.SavedMessagesController;
import org.telegram.messenger.SecretChatHelper;
import org.telegram.messenger.SendMessagesHelper;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.VideoEditedInfo;
import org.telegram.messenger.browser.Browser;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.*;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.BottomSheet;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.CallLogActivity;
import org.telegram.ui.Cells.ChatMessageCell;
import org.telegram.ui.ChannelAdminLogActivity;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.AlertsCreator;
import org.telegram.ui.Components.ChatAttachAlert;
import org.telegram.ui.Components.ItemOptions;
import org.telegram.ui.Components.LinkSpanDrawable;
import org.telegram.ui.Components.MessagePrivateSeenView;
import org.telegram.ui.Components.ScrimOptions;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Gifts.GiftRecipientSheet;
import org.telegram.ui.Gifts.GiftSheet;
import org.telegram.ui.NewsLinks;
import org.telegram.ui.ReportBottomSheet;
import org.telegram.ui.SelectChatUserSheet;
import org.telegram.ui.Stars.StarGiftSheet;
import org.telegram.ui.Stories.recorder.ButtonWithCounterView;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.GramWallet;
import org.telegram.ui.Wallet.GramWalletTonConnect;
import org.telegram.ui.web.BotWebViewContainer;

public final /* synthetic */ class dw implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ dw(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        Object obj5 = this.c;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                BillingController.i((BillingController) obj6, (Activity) obj5, (AccountInstance) obj4, (TLGen_InputStorePaymentPurpose) obj3, (List) obj2, (iw) obj);
                break;
            case 1:
                String str = (String) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                String str2 = (String) obj;
                BotWebViewContainer.b(str, str2, (TLObject) obj5, tL_error, (TLMethod_messages_requestUrlAuth) obj4, (BotWebViewContainer) obj6);
                break;
            case 2:
                BotWebViewContainer container = (BotWebViewContainer) obj6;
                File file = (File) obj5;
                AlertDialog dialog = (AlertDialog) obj4;
                String str3 = (String) obj3;
                String str4 = (String) obj2;
                String str5 = (String) obj;
                if (file == null) {
                    dialog.dismissUnless(500L);
                    break;
                }
                int[] videoInfo = new int[11];
                p20 onVideoInfo = new p20(container, videoInfo, file, dialog, str3, str4, str5, (byte) 0);
                Utilities.globalQueue.postRunnable(new o(file, videoInfo, onVideoInfo, (byte) 14));
                break;
            case 3:
                CallLogActivity.opex_lambda$showCallLinkSheet$21((TLObject) obj6, (String[]) obj5, (FrameLayout) obj4, (LinkSpanDrawable.LinksTextView) obj3, (BottomSheet) obj2, (Theme.ResourcesProvider) obj);
                break;
            case 4:
                ((ChannelAdminLogActivity) obj6).opex_lambda$createMenu$15((TLRPC.ChannelParticipant) obj5, (ArrayList) obj4, (ArrayList) obj3, (ArrayList) obj2, (Runnable) obj);
                break;
            case 5:
                ((ChatActivity) obj6).opex_lambda$didLongPressCard$477((Browser.Progress) obj5, (ChatMessageCell) obj4, (String) obj3, (TLObject) obj2, (CharacterStyle) obj);
                break;
            case 6:
                DictationAsr.f((Runnable[]) obj6, (boolean[]) obj5, (DictationAsr.Route) obj4, (DictationAsr.FileListener) obj3, (String) obj2, (long[]) obj);
                break;
            case 7:
                GiftSheet.L0((GiftSheet) obj6, (AlertDialog) obj5, (TLObject) obj4, (Runnable) obj3, (Utilities.Callback) obj2, (TLRPC.TL_error) obj);
                break;
            case 8:
                GramWallet.SecretPhrase secretPhrase = (GramWallet.SecretPhrase) obj2;
                TLMethod_wallet_sendTransfer sendtransfer = (TLMethod_wallet_sendTransfer) obj;
                GramWalletTonConnect.t0((String) obj5, (Utilities.Callback) obj4, sendtransfer, secretPhrase, (GramWalletTonConnect.Pending) obj3, (GramWalletTonConnect) obj6);
                break;
            case 9:
                GramWalletTonConnect.X((GramWalletTonConnect) obj6, (GramWalletTonConnect.Pending) obj5, (GramWallet.SecretPhrase) obj4, (Utilities.Callback) obj3, (JSONObject) obj2, (String) obj);
                break;
            case 10:
                LocationController.f((LocationController.LocationFetchCallback) obj6, (String) obj5, (String) obj4, (TLRPC.TL_messageMediaVenue) obj3, (TLRPC.TL_messageMediaVenue) obj2, (Location) obj);
                break;
            case 11:
                MediaController.E((File) obj6, (File) obj5, (boolean[]) obj4, (Utilities.Callback) obj3, (AlertDialog) obj2, (boolean[]) obj);
                break;
            case 12:
                MessagePrivateSeenView.i((TLRPC.TL_error) obj6, (Context) obj5, (Theme.ResourcesProvider) obj4, (ButtonWithCounterView) obj3, (BottomSheet) obj2, (Runnable) obj);
                break;
            case PushListenerController.PUSH_TYPE_HUAWEI /* 13 */:
                MessagesController.Y1((MessagesController) obj6, (AlertDialog) obj5, (Browser.Progress) obj4, (TLObject) obj3, (BaseFragment) obj2, (Bundle) obj);
                break;
            case 14:
                MessagesController.g4((MessagesController) obj6, (TLGen_WallPaper) obj5, (TLGen_WallPaperSettings_wallPaperSettings) obj4, (Theme.OverrideWallpaperInfo) obj3, (File) obj2, (String) obj);
                break;
            case 15:
                ((NewsLinks) obj6).opex_lambda$showDateMenu$20((ItemOptions) obj5, (MessageObject) obj4, (String) obj3, (TLRPC.TL_messageEntityFormattedDate) obj2, (ScrimOptions) obj);
                break;
            case 16:
                ((NewsLinks) obj6).opex_lambda$showCardMenu$33((Browser.Progress) obj5, (LinkSpanDrawable.LinksTextView) obj4, (String) obj3, (TLObject) obj2, (CharacterStyle) obj);
                break;
            case 17:
                ChatActivity chatActivity = (ChatActivity) obj4;
                MediaController.PhotoEntry photoEntry = (MediaController.PhotoEntry) obj3;
                ((lv4) obj6).run();
                String str6 = photoEntry.path;
                int i = photoEntry.ttl;
                int currentAccount = chatActivity.getCurrentAccount();
                photoEntry.reset();
                ((ChatAttachAlert) obj5).dismiss(true);
                AlertsCreator.ensurePaidMessageConfirmation(currentAccount, chatActivity.getDialogId(), 1, new ul4(currentAccount, str6, (VideoEditedInfo) obj2, chatActivity, i, 0L, (SpannableStringBuilder) obj));
                break;
            case 18:
                ((ReportBottomSheet) obj6).opex_lambda$submitOption$3((TLObject) obj5, (CharSequence) obj4, (TLRPC.TL_error) obj3, (byte[]) obj2, (String) obj);
                break;
            case 19:
                ReportBottomSheet.opex_lambda$openSponsoredPeer$23((TLObject) obj6, (Context) obj5, (Theme.ResourcesProvider) obj4, (byte[]) obj3, (BaseFragment) obj2, (Runnable) obj);
                break;
            case 20:
                SavedMessagesController.m((SavedMessagesController) obj6, (ArrayList) obj5, (ArrayList) obj4, (ArrayList) obj3, (ArrayList) obj2, (Runnable) obj);
                break;
            case 21:
                SavedMessagesController.f((SavedMessagesController) obj6, (ArrayList) obj5, (ArrayList) obj4, (ArrayList) obj3, (ArrayList) obj2, (m33) obj);
                break;
            case 22:
                SecretChatHelper.p((SecretChatHelper) obj6, (Context) obj5, (AlertDialog) obj4, (TLObject) obj3, (byte[]) obj2, (TLGen_User) obj);
                break;
            case 23:
                ((SelectChatUserSheet) obj6).opex_lambda$initTransfer$12((TLRPC.TL_error) obj5, (TLGen_InputCheckPasswordSRP) obj4, (TLGen_User) obj3, (TwoStepVerificationActivity) obj2, (TLMethod_channels_editCreator_layer222) obj);
                break;
            case 24:
                SendMessagesHelper.w0((SendMessagesHelper) obj6, (String) obj5, (String) obj4, (String) obj3, (ArrayList) obj2, (MessagesStorage.StringCallback) obj);
                break;
            case 25:
                SendMessagesHelper.L1((SendMessagesHelper) obj6, (TLRPC.TL_photo) obj5, (MessageObject) obj4, (File) obj3, (SendMessagesHelper.DelayedMessage) obj2, (String) obj);
                break;
            case 26:
                SendMessagesHelper.r1((SendMessagesHelper) obj6, (ArrayList) obj5, (ArrayList) obj4, (ArrayList) obj3, (ArrayList) obj2, (ArrayList) obj);
                break;
            case 27:
                SendMessagesHelper.m((SendMessagesHelper) obj6, (TLObject) obj5, (TLRPC.InputMedia) obj4, (SendMessagesHelper.DelayedMessage) obj3, (String) obj2, (MessageObject) obj);
                break;
            case 28:
                CharSequence charSequence = (CharSequence) obj4;
                TLGen_InputInvoice_inputInvoiceStarGiftDropOriginalDetails tL_inputInvoiceStarGiftDropOriginalDetails = (TLGen_InputInvoice_inputInvoiceStarGiftDropOriginalDetails) obj2;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj;
                StarGiftSheet.E0(charSequence, (TLObject) obj5, tL_error2, tL_inputInvoiceStarGiftDropOriginalDetails, (TL_stars.TL_starGiftUnique) obj3, (StarGiftSheet) obj6);
                break;
            default:
                StarGiftSheet.R0((StarGiftSheet) obj6, (TLObject) obj5, (GiftRecipientSheet[]) obj4, (Long) obj3, (Runnable) obj2, (TLRPC.TL_error) obj);
                break;
        }
    }
}
