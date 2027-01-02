package org.telegram.ui.Opexgram;
import android.app.Activity;
import android.content.Context;
import android.graphics.RectF;
import android.os.Bundle;
import android.view.View;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.MediaDataController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.SecretChatHelper;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.browser.Browser;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;



import org.telegram.tgnet.tl.TL_account;

import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.Cells.ChatMessageCell;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.Components.ItemOptions;
import org.telegram.ui.Components.Reactions.ReactionsLayoutInBubble;
import org.telegram.ui.Components.ScrimOptions;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.LoginActivity;
import org.telegram.ui.Stars.StarsController;
import org.telegram.ui.Stars.StarsReactionsSheet;
import org.telegram.ui.Stories.LiveCommentsView;
import org.telegram.ui.Wallet.GramWallet;
import org.telegram.ui.Wallet.GramWalletTonConnect;
import org.telegram.ui.web.BotWebViewContainer;

import org.telegram.tgnet.tl.TL_stars;
public final /* synthetic */ class p20 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object l;

    public /* synthetic */ p20(SecretChatHelper secretChatHelper, TLRPC.EncryptedChat encryptedChat, TLRPC.DecryptedMessage decryptedMessage, TLRPC.Message message, TLRPC.InputEncryptedFile inputEncryptedFile, MessageObject messageObject, String str) {
        this.a = (byte) 10;
        this.c = secretChatHelper;
        this.d = encryptedChat;
        this.e = decryptedMessage;
        this.f = message;
        this.h = inputEncryptedFile;
        this.l = messageObject;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.l;
        Object obj2 = this.h;
        Object obj3 = this.b;
        Object obj4 = this.f;
        Object obj5 = this.d;
        Object obj6 = this.e;
        Object obj7 = this.c;
        switch (b) {
            case 0:
                ((BotWebViewContainer) obj7).opex_lambda$onEventReceived$35((int[]) obj5, (File) obj6, (AlertDialog) obj4, (String) obj3, (String) obj2, (String) obj);
                break;
            case 1:
                ChatActivity.X2((ChatActivity) obj7, (ItemOptions) obj5, (MessageObject) obj6, (ChatMessageCell) obj4, (String) obj3, (TLRPC.TL_messageEntityFormattedDate) obj2, (ScrimOptions) obj);
                break;
            case 2:
                ChatActivity.q9((ChatActivity) obj7, (TLRPC.TL_error) obj5, (TLObject) obj6, (TLObject) obj4, (Utilities.Callback2) obj2, (String) obj3, (Browser.Progress) obj);
                break;
            case 3:
                ((GramWalletTonConnect) obj7).opex_lambda$approveSessionOnUIThread$27((GramWallet.SecretPhrase) obj5, (TL_wallet.tonConnectSession) obj6, (String) obj3, (byte[]) obj4, (GramWalletTonConnect.ConnectRequest) obj2, (w92) obj);
                break;
            case 4:
                ((GramWalletTonConnect) obj7).opex_lambda$disconnectSessionOnUIThread$13((GramWallet.SecretPhrase) obj5, (TL_wallet.tonConnectSession) obj6, (String) obj3, (byte[]) obj4, (TL_wallet.tonConnectNextEventId) obj2, (Utilities.Callback) obj);
                break;
            case 5:
                TLRPC.TL_error tLRPC$TL_error = (TLRPC.TL_error) obj5;
                String str = (String) obj3;
                Bundle bundle = (Bundle) obj6;
                TLObject tLObject = (TLObject) obj2;
                TL_account.sendConfirmPhoneCode sendconfirmphonecode = (TL_account.sendConfirmPhoneCode) obj;
                LaunchActivity.B(bundle, str, tLObject, tLRPC$TL_error, sendconfirmphonecode, (AlertDialog) obj4, (LaunchActivity) obj7);
                break;
            case 6:
                LoginActivity.LoginPayView.l((LoginActivity.LoginPayView) obj7, (kw) obj5, (List) obj6, (String) obj3, (TLRPC.TL_inputStorePaymentAuthCode) obj4, (TLRPC.TL_payments_canPurchaseStore) obj2, (Runnable) obj);
                break;
            case 7:
                MediaDataController.d3((MediaDataController) obj7, (ArrayList) obj5, (ArrayList) obj6, (ArrayList) obj4, (ArrayList) obj3, (ArrayList) obj2, (ArrayList) obj);
                break;
            case 8:
                MessagesController.J8((MessagesController) obj7, (MessagesStorage.LongCallback) obj5, (Context) obj6, (AlertDialog) obj4, (TLRPC.TL_error) obj3, (BaseFragment) obj2, (TLRPC.TL_messages_migrateChat) obj);
                break;
            case 9:
                MessagesController.q2((MessagesController) obj7, (MessagesStorage.BooleanCallback) obj5, (Context) obj6, (AlertDialog) obj4, (TLRPC.TL_error) obj3, (BaseFragment) obj2, (TLRPC.TL_channels_convertToGigagroup) obj);
                break;
            case 10:
                SecretChatHelper.C((SecretChatHelper) obj7, (TLRPC.EncryptedChat) obj5, (TLRPC.DecryptedMessage) obj6, (TLRPC.Message) obj4, (TLRPC.InputEncryptedFile) obj2, (MessageObject) obj, (String) obj3);
                break;
            case 11:
                StarsController.N0((StarsController) obj7, (boolean[]) obj5, (String) obj3, (TLRPC.ChatInvite) obj6, (boolean[]) obj4, (Utilities.Callback2) obj2, (Utilities.Callback) obj);
                break;
            case 12:
                ((StarsController) obj7).opex_lambda$buyGift$48((List) obj5, (Utilities.Callback2) obj6, (TLRPC.TL_inputStorePaymentStarsGift) obj4, (TL_stars.TL_starsGiftOption) obj3, (kw) obj2, (Activity) obj);
                break;
            case 13:
                StarsController.o1((StarsController) obj7, (TLObject) obj5, (MessageObject) obj6, (TLRPC.InputInvoice) obj4, (Utilities.Callback) obj3, (BulletinFactory) obj2, (TLRPC.TL_error) obj);
                break;
            default:
                ((StarsReactionsSheet) obj7).opex_lambda$animate3dIcon$14((LiveCommentsView.LiveCommentView[]) obj6, (int[]) obj5, (RectF) obj4, (View) obj3, (ReactionsLayoutInBubble) obj2, (ReactionsLayoutInBubble.ReactionButton) obj);
                break;
        }
    }

    public /* synthetic */ p20(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = obj5;
        this.h = obj6;
        this.l = obj7;
    }

    public /* synthetic */ p20(Object obj, Object obj2, Object obj3, String str, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = str;
        this.f = obj4;
        this.h = obj5;
        this.l = obj6;
    }

    public /* synthetic */ p20(Bundle bundle, String str, TLObject tLObject, TLRPC.TL_error tLRPC$TL_error, TL_account.sendConfirmPhoneCode sendconfirmphonecode, AlertDialog alertDialog, LaunchActivity launchActivity) {
        this.a = (byte) 5;
        this.c = launchActivity;
        this.f = alertDialog;
        this.d = tLRPC$TL_error;
        this.b = str;
        this.e = bundle;
        this.h = tLObject;
        this.l = sendconfirmphonecode;
    }

    public /* synthetic */ p20(ChatActivity chatActivity, TLRPC.TL_error tLRPC$TL_error, TLObject tLObject, TLObject tLObject2, Utilities.Callback2 callback2, String str, Browser.Progress progress) {
        this.a = (byte) 2;
        this.c = chatActivity;
        this.d = tLRPC$TL_error;
        this.e = tLObject;
        this.f = tLObject2;
        this.h = callback2;
        this.b = str;
        this.l = progress;
    }

    public /* synthetic */ p20(StarsController starsController, boolean[] zArr, String str, TLRPC.ChatInvite chatInvite, boolean[] zArr2, Utilities.Callback2 callback2, Utilities.Callback callback) {
        this.a = (byte) 11;
        this.c = starsController;
        this.d = zArr;
        this.b = str;
        this.e = chatInvite;
        this.f = zArr2;
        this.h = callback2;
        this.l = callback;
    }

    public /* synthetic */ p20(StarsReactionsSheet starsReactionsSheet, LiveCommentsView.LiveCommentView[] liveCommentViewArr, int[] iArr, RectF rectF, View view, ReactionsLayoutInBubble reactionsLayoutInBubble, ReactionsLayoutInBubble.ReactionButton reactionButton) {
        this.a = (byte) 14;
        this.c = starsReactionsSheet;
        this.e = liveCommentViewArr;
        this.d = iArr;
        this.f = rectF;
        this.b = view;
        this.h = reactionsLayoutInBubble;
        this.l = reactionButton;
    }
}
