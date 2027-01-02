package org.telegram.ui.Opexgram;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.MediaDataController;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.SendMessagesHelper;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.browser.Browser;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.BottomSheet;
import org.telegram.ui.Business.QuickRepliesController;
import org.telegram.ui.Components.MessagePrivateSeenView;
import org.telegram.ui.Components.ShareAlert;
import org.telegram.ui.Gifts.SendGiftSheet;
import org.telegram.ui.MessageStatisticActivity;
import org.telegram.ui.NewContactBottomSheet;
import org.telegram.ui.NewsLinks;
import org.telegram.ui.PassportActivity;
import org.telegram.ui.PaymentFormActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SelectChatUserSheet;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.Stories.recorder.ButtonWithCounterView;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.bots.SetupEmojiStatusSheet;

public final /* synthetic */ class sa3 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ sa3(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                MediaDataController.z0((MediaDataController) obj3, obj2, (TLRPC.TL_messages_saveRecentSticker) obj, tLObject, tL_error);
                break;
            case 1:
                AndroidUtilities.runOnUIThread(() -> MessagePrivateSeenView.g(tL_error, (ButtonWithCounterView) obj3, (BottomSheet) obj2, (Runnable) obj));
                break;
            case 2:
                ((MessageStatisticActivity) obj3).opex_lambda$loadStat$10((String) obj2, (TL_stats.TL_loadAsyncGraph) obj, tLObject, tL_error);
                break;
            case 3:
                MessagesController groupController = (MessagesController) obj3;
                if (tL_error != null) {
                    AndroidUtilities.runOnUIThread(() -> groupController.opex_lambda$createChat$270(tL_error, (BaseFragment) obj2, (TLRPC.TL_messages_createChat) obj));
                } else if (tLObject instanceof TLRPC.TL_messages_invitedUsers) {
                    TLRPC.TL_messages_invitedUsers invited = (TLRPC.TL_messages_invitedUsers) tLObject;
                    groupController.processUpdates(invited.updates, false);
                    AndroidUtilities.runOnUIThread(() -> groupController.opex_lambda$createChat$271(invited));
                }
                break;
            case 4:
                MessagesController channelController = (MessagesController) obj3;
                if (tL_error != null) {
                    AndroidUtilities.runOnUIThread(() -> channelController.opex_lambda$createChat$273(tL_error, (BaseFragment) obj2, (TLRPC.TL_channels_createChannel) obj));
                } else {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    channelController.processUpdates(updates, false);
                    AndroidUtilities.runOnUIThread(() -> channelController.opex_lambda$createChat$274(updates));
                }
                break;
            case 5:
                MessagesController.U7((MessagesController) obj3, obj2, (TLRPC.TL_messages_saveGif) obj, tLObject, tL_error);
                break;
            case 6:
                AndroidUtilities.runOnUIThread(() -> MessagesController.g6((Long) obj2, (MessagesController) obj3, (Utilities.Callback) obj, tLObject, tL_error));
                break;
            case 7:
                if (tLObject instanceof TLRPC.TL_boolTrue && obj2 != null) {
                    AndroidUtilities.runOnUIThread(() -> ((MessagesController) obj3).applyChatAboutUpdate((TLRPC.ChatFull) obj2, (String) obj));
                }
                break;
            case 8:
                MessagesController.w2((MessagesController) obj3, (TLRPC.Chat) obj2, (TLRPC.User) obj, tLObject, tL_error);
                break;
            case 9:
                Runnable callback = (Runnable) obj2;
                if (tLObject != null) {
                    MessagesController controller = (MessagesController) obj3;
                    controller.processUpdates((TLRPC.Updates) tLObject, false);
                    AndroidUtilities.runOnUIThread(controller::opex_lambda$toggleChatJoinToSend$293);
                } else if (tL_error != null && !"CHAT_NOT_MODIFIED".equals(tL_error.text)) {
                    callback = (Runnable) obj;
                }
                if (callback != null) {
                    callback.run();
                }
                break;
            case 10:
                ((NewContactBottomSheet) obj3).opex_lambda$done$23((TLRPC.TL_inputPhoneContact) obj2, (TLRPC.TL_contacts_importContacts) obj, tLObject, tL_error);
                break;
            case 11:
                ((NewsLinks) obj3).opex_lambda$showPhoneMenu$53((Browser.Progress) obj2, (jb2) obj, tLObject, tL_error);
                break;
            case 12:
                AndroidUtilities.runOnUIThread(new g33(tLObject, (HashMap) obj3, (String) obj2, (b04) obj));
                break;
            case PushListenerController.PUSH_TYPE_HUAWEI /* 13 */:
                AndroidUtilities.runOnUIThread(new o13((om4) obj3, (String) obj2, tLObject, tL_error, (TLRPC.TL_inputInvoiceStarGift) obj));
                break;
            case 14:
                AndroidUtilities.runOnUIThread(() -> ((PassportActivity.PhoneConfirmationView) obj3).opex_lambda$resendCode$2(tL_error, (Bundle) obj2, tLObject, (TLRPC.TL_auth_resendCode) obj));
                break;
            case 15:
                ((PaymentFormActivity) obj3).opex_lambda$sendSavedForm$51((Runnable) obj2, (TLObject) obj, tLObject, tL_error);
                break;
            case 16:
                ((PaymentFormActivity) obj3).opex_lambda$checkPassword$74((String) obj2, (TL_account.getPassword) obj, tLObject, tL_error);
                break;
            case 17:
                ((PrivacySettingsActivity) obj3).opex_lambda$createView$5((AlertDialog) obj2, (TL_account.setAccountTTL) obj, tLObject, tL_error);
                break;
            case 18:
                ((ProfileActivity) obj3).opex_lambda$processOnClickOrPress$75((TLRPC.TL_username) obj2, (ShareAlert) obj, tLObject, tL_error);
                break;
            case 19:
                ((ProfileActivity) obj3).opex_lambda$processOnClickOrPress$79((String) obj2, (TLRPC.User) obj, tLObject, tL_error);
                break;
            case 20:
                ((ProfileActivity) obj3).opex_lambda$editRow$154((TLRPC.UserFull) obj2, (TL_account.TL_birthday) obj, tLObject, tL_error);
                break;
            case 21:
                ((QuickRepliesController) obj3).opex_lambda$sendQuickReplyTo$25((ArrayList) obj2, (TLRPC.TL_messages_sendQuickReplyMessages) obj, tLObject, tL_error);
                break;
            case 22:
                ((SelectChatUserSheet) obj3).opex_lambda$initTransfer$11((TwoStepVerificationActivity) obj2, (TLRPC.User) obj, tLObject, tL_error);
                break;
            case 23:
                SendGiftSheet.D0(tLObject, tL_error, (TLRPC.TL_inputStorePaymentGiftPremium) obj2, (TLRPC.TL_payments_canPurchaseStore) obj, (SendGiftSheet) obj3);
                break;
            case 24:
                AndroidUtilities.runOnUIThread(new oh4((byte) 26, tLObject, (SendMessagesHelper.DelayedMessage) obj2, (String) obj, (SendMessagesHelper) obj3));
                break;
            case 25:
                SendMessagesHelper.f0((SendMessagesHelper) obj3, (BaseFragment) obj2, (TLRPC.TL_messages_editMessage) obj, tLObject, tL_error);
                break;
            case 26:
                SendMessagesHelper.A((SendMessagesHelper) obj3, (String) obj2, (List) obj, tLObject, tL_error);
                break;
            case 27:
                ((SessionsActivity) obj3).opex_lambda$createView$16((AlertDialog) obj2, (TLRPC.TL_authorization) obj, tLObject, tL_error);
                break;
            case 28:
                ((SessionsActivity) obj3).opex_lambda$createView$18((AlertDialog) obj2, (TLRPC.TL_webAuthorization) obj, tLObject, tL_error);
                break;
            default:
                AndroidUtilities.runOnUIThread(() -> SetupEmojiStatusSheet.opex_lambda$askPermission$10(tLObject, (boolean[]) obj3, (Utilities.Callback2) obj2, (TLRPC.UserFull) obj));
                break;
        }
    }
}
