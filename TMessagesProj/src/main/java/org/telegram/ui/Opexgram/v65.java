package org.telegram.ui.Opexgram;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.car.app.navigation.model.Maneuver;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.SendMessagesHelper;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Business.QuickRepliesController;
import org.telegram.ui.Components.AnimatedEmojiSpan;
import org.telegram.ui.Components.BlurringShader;
import org.telegram.ui.Components.ItemOptions;
import org.telegram.ui.Components.Premium.boosts.UserSelectorBottomSheet;
import org.telegram.ui.Components.StickersAlert;
import org.telegram.ui.Components.SuggestBirthdayActionLayout;
import org.telegram.ui.Components.TopicsTabsView;
import org.telegram.ui.Gifts.SendGiftSheet;
import org.telegram.ui.SelectAnimatedEmojiDialog;
import org.telegram.ui.SelectChatUserSheet;
import org.telegram.ui.Stars.StarsController;
import org.telegram.ui.Stories.recorder.TimelineView;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.WalletEngine2;

/* loaded from: classes3.dex */
public final /* synthetic */ class v65 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ v65(SendMessagesHelper sendMessagesHelper, File file, MessageObject messageObject, SendMessagesHelper.DelayedMessage delayedMessage, String str) {
        this.a = (byte) 8;
        this.b = sendMessagesHelper;
        this.c = file;
        this.f = messageObject;
        this.d = delayedMessage;
        this.e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        Object obj5 = this.b;
        switch (b) {
            case 0:
                ((QuickRepliesController) obj5).opex_lambda$updateTopMessage$15((ArrayList) obj4, (ArrayList) obj3, (QuickRepliesController.QuickReply) obj2, (MessageObject) obj);
                break;
            case 1:
                ((QuickRepliesController) obj5).opex_lambda$sendQuickReplyTo$24((TLObject) obj3, (ArrayList) obj4, (TLRPC.TL_messages_sendQuickReplyMessages) obj2, (TLRPC.TL_error) obj);
                break;
            case 2:
                ((QuickRepliesController) obj5).opex_lambda$load$0((ArrayList) obj4, (ArrayList) obj3, (ArrayList) obj2, (Runnable) obj);
                break;
            case 3:
                ((SelectAnimatedEmojiDialog) obj5).opex_lambda$onEmojiClick$32((SelectAnimatedEmojiDialog.ImageViewEmoji) obj4, (AnimatedEmojiSpan) obj3, (TLRPC.Document) obj2, (SelectAnimatedEmojiDialog.ImageViewEmoji) obj);
                break;
            case 4:
                ((SelectChatUserSheet) obj5).opex_lambda$initTransfer$10((TLRPC.TL_error) obj4, (TLObject) obj3, (TwoStepVerificationActivity) obj2, (TLRPC.User) obj);
                break;
            case 5:
                ((SendGiftSheet) obj5).opex_lambda$buyPremiumTier$20((TLObject) obj4, (TLRPC.TL_inputStorePaymentGiftPremium) obj3, (TLRPC.TL_error) obj2, (TLRPC.TL_payments_canPurchaseStore) obj);
                break;
            case 6:
                ((SendMessagesHelper) obj5).opex_lambda$prepareImportStickers$117((SendMessagesHelper.ImportingStickers) obj4, (HashMap) obj3, (String) obj2, (MessagesStorage.StringCallback) obj);
                break;
            case 7:
                ((SendMessagesHelper) obj5).opex_lambda$didReceivedNotification$3((SendMessagesHelper.DelayedMessage) obj4, (File) obj3, (TLRPC.Document) obj2, (MessageObject) obj);
                break;
            case 8:
                ((SendMessagesHelper) obj5).opex_lambda$didReceivedNotification$2((File) obj4, (MessageObject) obj, (SendMessagesHelper.DelayedMessage) obj3, (String) obj2);
                break;
            case 9:
                StarsController.P0((StarsController) obj5, (boolean[]) obj4, (String) obj3, (TLRPC.ChatInvite) obj2, (Utilities.Callback2) obj);
                break;
            case 10:
                StarsController.I0((MessagesStorage) obj5, (ArrayList) obj4, (ArrayList) obj3, (ArrayList) obj2, (Utilities.Callback5) obj);
                break;
            case 11:
                StarsController.G((List) obj5, (Utilities.Callback2) obj4, (TLRPC.TL_inputStorePaymentStarsTopup) obj3, (TL_stars.TL_starsTopupOption) obj2, (Activity) obj);
                break;
            case 12:
                StarsController.w((StarsController) obj5, (AlertDialog) obj4, (TLObject) obj3, (TL_stars.InputSavedStarGift) obj2, (Utilities.Callback) obj);
                break;
            case 13:
                ((StickersAlert) obj5).opex_lambda$checkUrlAvailable$45((String) obj4, (TLRPC.TL_error) obj3, (TLObject) obj2, (TextView) obj);
                break;
            case 14:
                ((SuggestBirthdayActionLayout) obj5).opex_lambda$open$0((TLObject) obj4, (TLRPC.UserFull) obj3, (TL_account.TL_birthday) obj2, (TLRPC.TL_error) obj);
                break;
            case 15:
                ((TimelineView) obj5).opex_lambda$new$6((ViewGroup) obj4, (Theme.ResourcesProvider) obj3, (BlurringShader.BlurManager) obj2, (View) obj);
                break;
            case 16:
                ((TopicsTabsView) obj5).opex_lambda$showTopicOptions$14((MessagesController) obj4, (TLRPC.TL_forumTopic) obj3, (ItemOptions) obj2, (ItemOptions) obj);
                break;
            case 17:
                ((UserSelectorBottomSheet) obj5).opex_lambda$openBirthdaySetup$27((TLObject) obj4, (TLRPC.UserFull) obj3, (TL_account.TL_birthday) obj2, (TLRPC.TL_error) obj);
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                ((WalletEngine2) obj5).opex_lambda$emulateSendNFT$22((AtomicBoolean) obj4, (Utilities.Callback2) obj3, (TL_wallet.walletTransaction) obj2, (String) obj);
                break;
            default:
                ((WalletEngine2) obj5).opex_lambda$prepareSend$52((Utilities.Callback3) obj4, (TL_wallet.sendTransfer) obj3, (String) obj2, (String) obj);
                break;
        }
    }

    public /* synthetic */ v65(ArrayList arrayList, TLObject tLObject, TLRPC.TL_error tL_error, TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages, QuickRepliesController quickRepliesController) {
        this.a = (byte) 1;
        this.b = quickRepliesController;
        this.d = tLObject;
        this.c = arrayList;
        this.e = tL_messages_sendQuickReplyMessages;
        this.f = tL_error;
    }

    public /* synthetic */ v65(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }
}
