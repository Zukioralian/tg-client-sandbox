package org.telegram.ui.Opexgram;
import android.os.Bundle;
import android.text.TextWatcher;
import android.util.LongSparseArray;
import android.widget.EditText;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.ChatObject;
import org.telegram.messenger.FilePathDatabase;
import org.telegram.messenger.FileRefController;
import org.telegram.messenger.ImageLoader;
import org.telegram.messenger.ImageLocation;
import org.telegram.messenger.LocationController;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.browser.Browser;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.*;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionIntroActivity;
import org.telegram.ui.Components.FolderBottomSheet;
import org.telegram.ui.Components.GroupVoipInviteAlert;
import org.telegram.ui.Components.LinkActionView;
import org.telegram.ui.Components.OutlineTextContainerView;
import org.telegram.ui.DialogsActivity;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.GroupCallActivity;
import org.telegram.ui.GroupCreateFinalActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.LinkManager;
import org.telegram.ui.LoginActivity;
import org.telegram.ui.Stars.GiftOfferSheet;
import org.telegram.ui.Stories.StoriesController;
import org.telegram.ui.Wallet.GramWallet;
import org.telegram.ui.Wallet.GramWalletTonConnect;
import org.telegram.ui.Wallet.WalletEngine2;

public final /* synthetic */ class ui1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ui1(GroupCallActivity groupCallActivity, HashSet hashSet, ChatObject.Call call, String str) {
        this.a = (byte) 15;
        this.c = groupCallActivity;
        this.d = hashSet;
        this.e = call;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                DictationAsr.h((String) obj4, (boolean[]) obj3, (DictationAsr.FileListener) obj2, (DictationAsr.Route) obj);
                break;
            case 1:
                FilePathDatabase.i((FilePathDatabase) obj4, (ArrayList) obj3, (long[]) obj2, (CountDownLatch) obj);
                break;
            case 2:
                FilePathDatabase.b((FilePathDatabase) obj4, (ArrayList) obj3, (LongSparseArray) obj2, (CountDownLatch) obj);
                break;
            case 3:
                FileRefController.s((FileRefController) obj3, (String) obj4, (String) obj2, (StoriesController.BotPreview) obj);
                break;
            case 4:
                TLObject tLObject = (TLObject) obj2;
                Utilities.Callback callback = (Utilities.Callback) obj;
                FolderBottomSheet.q0(callback, tLObject, (TLRPC.TL_error) obj3, (FolderBottomSheet) obj4);
                break;
            case 5:
                FolderBottomSheet.l0((DialogsActivity) obj4, (Integer) obj3, (Utilities.Callback) obj2, (BaseFragment) obj);
                break;
            case 6:
                GiftOfferSheet.n0((BaseFragment) obj4, (TLRPC.TL_error) obj3, (Browser.Progress) obj2, (AlertDialog) obj);
                break;
            case 7:
                GramWallet.n((GramWallet) obj4, (GramWallet.SecretPhrase) obj3, (TL_wallet.walletTransaction) obj2, (GramWallet.TransactionsList) obj);
                break;
            case 8:
                GramWallet.o0((GramWallet) obj4, (WalletEngine2.ImportedWalletProof) obj3, (Exception) obj2, (Utilities.Callback2) obj);
                break;
            case 9:
                GramWallet.O((GramWallet) obj4, (TL_wallet.walletTransaction) obj3, (TL_wallet.nftItem) obj2, (GramWallet.TransactionsList) obj);
                break;
            case 10:
                GramWalletTonConnect.l0((byte[]) obj3, (Utilities.Callback) obj2, (String) obj4, (Utilities.Callback) obj);
                break;
            case 11:
                GramWalletTonConnect.D((GramWalletTonConnect) obj4, (GramWallet.SecretPhrase) obj3, (GramWalletTonConnect.Pending) obj2, (Utilities.Callback) obj);
                break;
            case 12:
                String str = (String) obj4;
                Utilities.Callback callback2 = (Utilities.Callback) obj;
                GramWalletTonConnect.c0(str, callback2, (TLGen_TonConnectSession) obj2, (GramWalletTonConnect) obj3);
                break;
            case PushListenerController.PUSH_TYPE_HUAWEI /* 13 */:
                GramWalletTonConnect.d((GramWalletTonConnect) obj4, (GramWalletTonConnect.ConnectRequest) obj3, (Utilities.Callback) obj2, (TLGen_TonConnectSession) obj);
                break;
            case 14:
                ((GroupCallActivity) obj4).opex_lambda$new$43((TLGen_Chat) obj3, (TLGen_InputPeer) obj2, (TLGen_Update_updateGroupCall) obj);
                break;
            case 15:
                ((GroupCallActivity) obj3).opex_lambda$new$21((HashSet) obj2, (ChatObject.Call) obj, (String) obj4);
                break;
            case 16:
                ((GroupCreateFinalActivity) obj4).opex_lambda$onFragmentCreate$0((ArrayList) obj3, (ArrayList) obj2, (CountDownLatch) obj);
                break;
            case 17:
                TLObject tLObject2 = (TLObject) obj2;
                TLMethod_channels_getParticipants tL_channels_getParticipants = (TLMethod_channels_getParticipants) obj;
                GroupVoipInviteAlert.s0(tLObject2, tL_channels_getParticipants, (TLRPC.TL_error) obj3, (GroupVoipInviteAlert) obj4);
                break;
            case 18:
                ImageLoader.k((ImageLoader) obj3, (String) obj4, (String) obj2, (ImageLocation) obj);
                break;
            case 19:
                ((LaunchActivity) obj4).opex_lambda$runLinkRequest$103((Runnable) obj3, (TLObject) obj2, (TLRPC.TL_error) obj);
                break;
            case 20:
                LaunchActivity.opex_lambda$handleIntent$24((AlertDialog) obj4, (TLObject) obj3, (ActionIntroActivity) obj2, (TLRPC.TL_error) obj);
                break;
            case 21:
                TLObject tLObject3 = (TLObject) obj;
                LinkActionView.c(tLObject3, (TLGen_ExportedChatInvite_chatInviteExported) obj3, (TLRPC.TL_error) obj2, (LinkActionView) obj4);
                break;
            case 22:
                ((LinkManager) obj4).opex_lambda$handleNewBot$20((BaseFragment) obj3, (TLGen_User[]) obj2, (TLRPC.TL_requestPeerTypeCreateBot) obj);
                break;
            case 23:
                LocationController.q((LocationController) obj4, (ArrayList) obj3, (ArrayList) obj2, (ArrayList) obj);
                break;
            case 24:
                LoginActivity.opex_lambda$onFieldError$11((OutlineTextContainerView) obj4, (OutlineTextContainerView) obj3, (EditText) obj2, (TextWatcher) obj);
                break;
            case 25:
                ((LoginActivity.LoginActivityNewPasswordView) obj3).opex_lambda$recoverPassword$9((String) obj4, (String) obj2, (TLMethod_auth_recoverPassword) obj);
                break;
            case 26:
                ((LoginActivity.LoginActivityRecoverView) obj3).opex_lambda$onNextPressed$7((TLObject) obj2, (String) obj4, (TLRPC.TL_error) obj);
                break;
            case 27:
                ((LoginActivity.LoginActivitySmsView) obj4).opex_lambda$resendCode$10((TLRPC.TL_error) obj3, (Bundle) obj2, (TLObject) obj);
                break;
            case 28:
                ((LoginActivity.LoginPayView) obj3).opex_lambda$setParams$1((String) obj4, (String) obj2, (String) obj);
                break;
            default:
                ((LoginActivity.LoginPayView) obj4).opex_lambda$setParams$18((n15) obj3, (o52) obj2, (TLGen_InputStorePaymentPurpose_inputStorePaymentAuthCode) obj);
                break;
        }
    }

    public /* synthetic */ ui1(Object obj, Object obj2, String str, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = str;
        this.e = obj3;
    }

    public /* synthetic */ ui1(Object obj, String str, String str2, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = str;
        this.d = str2;
        this.e = obj2;
    }

    public /* synthetic */ ui1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
