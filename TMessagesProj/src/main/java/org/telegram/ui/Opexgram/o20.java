package org.telegram.ui.Opexgram;
import android.graphics.SurfaceTexture;
import android.view.View;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONObject;
import org.telegram.messenger.ChatThemeController;
import org.telegram.messenger.FactCheckController;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.browser.Browser;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraSession;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.ActionBarPopupWindow;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.CachedMediaLayout;
import org.telegram.ui.ChangeUsernameActivity;
import org.telegram.ui.ChannelColorActivity;
import org.telegram.ui.ChannelCreateActivity;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.ChatEditTypeActivity;
import org.telegram.ui.ChatRightsEditActivity;
import org.telegram.ui.ContentPreviewViewer;
import org.telegram.ui.DialogsActivity;
import org.telegram.ui.Gifts.GiftRecipientSheet;
import org.telegram.ui.GroupCallActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.LinkManager;
import org.telegram.ui.LoginActivity;
import org.telegram.ui.Stars.GiftOfferSheet;
import org.telegram.ui.Storage.CacheModel;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.GramWallet;
import org.telegram.ui.Wallet.GramWalletTonConnect;
import org.telegram.ui.web.BotWebViewContainer;

public final /* synthetic */ class o20 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ o20(String str, TLObject tLObject, TLRPC.TL_error tL_error, TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug, LinkManager linkManager) {
        this.a = (byte) 28;
        this.b = linkManager;
        this.d = tL_error;
        this.c = tLObject;
        this.f = tL_inputInvoiceSlug;
        this.e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        Object obj5 = this.b;
        switch (b) {
            case 0:
                String str = (String) obj3;
                TLObject tLObject = (TLObject) obj;
                BotWebViewContainer.S(str, tLObject, (TLRPC.TL_error) obj4, (TLRPC.TL_inputInvoiceSlug) obj2, (BotWebViewContainer) obj5);
                break;
            case 1:
                BotWebViewContainer.h0((TLObject) obj, (TLRPC.TL_error) obj4, (AlertDialog) obj2, (BotWebViewContainer) obj5, (String[]) obj3);
                break;
            case 2:
                BotWebViewContainer.WebViewProxy.c((BotWebViewContainer.WebViewProxy) obj5, (String) obj3, (byte[]) obj4, (String) obj2, (String) obj);
                break;
            case 3:
                ((CachedMediaLayout) obj5).opex_lambda$checkMessageObjectForAudio$2((CacheModel.FileInfo) obj4, (TLRPC.TL_documentAttributeAudio) obj2, (String) obj3, (String) obj);
                break;
            case 4:
                CameraController.r((CameraController) obj5, (CameraSession) obj4, (Runnable) obj3, (SurfaceTexture) obj2, (Runnable) obj);
                break;
            case 5:
                ((ChangeUsernameActivity) obj5).opex_lambda$checkUserName$3((String) obj3, (TLRPC.TL_error) obj4, (TLObject) obj, (TL_account.checkUsername) obj2);
                break;
            case 6:
                ((ChannelColorActivity) obj5).opex_lambda$buttonClick$6((boolean[]) obj3, (int[]) obj2, (int[]) obj, (TLRPC.TL_error) obj4);
                break;
            case 7:
                ((ChannelCreateActivity) obj5).opex_lambda$checkUserName$22((String) obj3, (TLRPC.TL_error) obj4, (TLObject) obj, (TLRPC.TL_channels_checkUsername) obj2);
                break;
            case 8:
                ((ChatActivity) obj5).opex_lambda$keepScrimPopupAboveKeyboard$285((View) obj4, (boolean[]) obj3, (ActionBarPopupWindow) obj2, (View) obj);
                break;
            case 9:
                ((ChatActivity) obj5).opex_lambda$createMenu$313((boolean[]) obj4, (boolean[]) obj3, (ImageView) obj2, (ImageView) obj);
                break;
            case 10:
                ((ChatEditTypeActivity) obj5).opex_lambda$checkUserName$22((String) obj3, (TLRPC.TL_error) obj4, (TLObject) obj, (TLRPC.TL_channels_checkUsername) obj2);
                break;
            case 11:
                ((ChatRightsEditActivity) obj5).opex_lambda$initTransfer$19((TLRPC.TL_error) obj4, (TLRPC.InputCheckPasswordSRP) obj3, (TwoStepVerificationActivity) obj2, (TLRPC.TL_channels_editCreator) obj);
                break;
            case 12:
                ((ChatThemeController) obj5).opex_lambda$requestNextChatThemes$15((TL_account.Tl_chatThemes) obj4, (ArrayList) obj3, (ArrayList) obj2, (ResultCallback) obj);
                break;
            case PushListenerController.PUSH_TYPE_HUAWEI /* 13 */:
                ((ContentPreviewViewer) obj5).opex_lambda$getMyStickersRemote$16((TLRPC.TL_error) obj4, (TLObject) obj, (List) obj3, (TLRPC.TL_messages_getMyStickers) obj2);
                break;
            case 14:
                ((DialogsActivity) obj5).opex_lambda$updateDialogsHint$50((TLObject) obj, (TLRPC.UserFull) obj3, (TL_account.TL_birthday) obj2, (TLRPC.TL_error) obj4);
                break;
            case 15:
                FactCheckController.q((FactCheckController) obj5, (TLObject) obj, (TLRPC.TL_getFactCheck) obj4, (ArrayList) obj3, (HashMap) obj2);
                break;
            case 16:
                GiftOfferSheet.l0((GiftOfferSheet) obj5, (Browser.Progress) obj3, (AlertDialog) obj2, (TLRPC.Updates) obj, (TLRPC.TL_error) obj4);
                break;
            case 17:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                GiftRecipientSheet.v0((TLObject) obj, tL_error, (TLRPC.UserFull) obj3, (TL_account.TL_birthday) obj2, (GiftRecipientSheet) obj5);
                break;
            case 18:
                AlertDialog alertDialog = (AlertDialog) obj2;
                Utilities.Callback2 callback2 = (Utilities.Callback2) obj;
                String str2 = (String) obj3;
                GramWallet.D(str2, callback2, alertDialog, (GramWallet.SecretPhrase) obj4, (GramWallet) obj5);
                break;
            case 19:
                GramWalletTonConnect.H0((GramWallet.SecretPhrase) obj5, (GramWalletTonConnect.Pending) obj4, (TL_wallet.tonConnectChallenge) obj3, (Utilities.Callback) obj2, (Utilities.Callback) obj);
                break;
            case 20:
                GramWalletTonConnect.K0((GramWalletTonConnect) obj5, (TL_wallet.sendTransfer) obj4, (GramWalletTonConnect.Pending) obj3, (Utilities.Callback) obj2, (GramWallet.SecretPhrase) obj);
                break;
            case 21:
                GramWalletTonConnect.M0((GramWalletTonConnect) obj5, (JSONObject) obj4, (Utilities.Callback) obj2, (String) obj3, (GramWalletTonConnect.Pending) obj);
                break;
            case 22:
                ((GroupCallActivity) obj5).opex_lambda$openShareConferenceLink$80((AlertDialog) obj3, (TLObject) obj, (TL_phone.exportGroupCallInvite) obj2, (TLRPC.TL_error) obj4);
                break;
            case 23:
                ((GroupCallActivity) obj5).opex_lambda$new$18((ArrayList) obj4, (ArrayList) obj2, (ArrayList) obj, (String) obj3);
                break;
            case 24:
                ((LaunchActivity) obj5).opex_lambda$runLinkRequest$106((Runnable) obj3, (TLObject) obj, (TLRPC.TL_wallPaper) obj2, (TLRPC.TL_error) obj4);
                break;
            case 25:
                ((LaunchActivity) obj5).opex_lambda$processAttachMenuBot$132((DialogsActivity) obj4, (BaseFragment) obj2, (TLRPC.User) obj, (String) obj3);
                break;
            case 26:
                ((LaunchActivity) obj5).opex_lambda$handleIntent$13((TLObject) obj, (TLRPC.TL_messages_requestUrlAuth) obj2, (String) obj3, (TLRPC.TL_error) obj4);
                break;
            case 27:
                ((LaunchActivity) obj5).opex_lambda$runLinkRequest$109((TLObject) obj, (AlertDialog) obj3, (Runnable) obj2, (TLRPC.TL_error) obj4);
                break;
            case 28:
                ((LinkManager) obj5).opex_lambda$handleInvoiceSlug$16((TLRPC.TL_error) obj4, (TLObject) obj, (TLRPC.TL_inputInvoiceSlug) obj2, (String) obj3);
                break;
            default:
                ((LoginActivity) obj5).opex_lambda$tryResetAccount$32((TLRPC.TL_error) obj4, (String) obj3, (String) obj2, (String) obj);
                break;
        }
    }

    public /* synthetic */ o20(Object obj, Object obj2, Object obj3, Object obj4, String str, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.f = obj3;
        this.c = obj4;
        this.e = str;
    }

    public /* synthetic */ o20(Object obj, Object obj2, Object obj3, Object obj4, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.f = obj3;
        this.c = obj4;
        this.d = tL_error;
    }

    public /* synthetic */ o20(Object obj, Object obj2, Object obj3, String str, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.f = obj3;
        this.e = str;
        this.c = obj4;
    }

    public /* synthetic */ o20(Object obj, Object obj2, TLObject tLObject, TLObject tLObject2, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.c = tLObject;
        this.f = tLObject2;
        this.d = tL_error;
    }

    public /* synthetic */ o20(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.c = obj5;
    }

    public /* synthetic */ o20(String str, TLObject tLObject, TLRPC.TL_error tL_error, TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth, LaunchActivity launchActivity) {
        this.a = (byte) 26;
        this.b = launchActivity;
        this.c = tLObject;
        this.f = tL_messages_requestUrlAuth;
        this.e = str;
        this.d = tL_error;
    }

    public /* synthetic */ o20(List list, TLObject tLObject, TLRPC.TL_error tL_error, TLRPC.TL_messages_getMyStickers tL_messages_getMyStickers, ContentPreviewViewer contentPreviewViewer) {
        this.a = (byte) 13;
        this.b = contentPreviewViewer;
        this.d = tL_error;
        this.c = tLObject;
        this.e = list;
        this.f = tL_messages_getMyStickers;
    }

    public /* synthetic */ o20(FactCheckController factCheckController, TLObject tLObject, TLRPC.TL_getFactCheck tL_getFactCheck, ArrayList arrayList, HashMap hashMap) {
        this.a = (byte) 15;
        this.b = factCheckController;
        this.c = tLObject;
        this.d = tL_getFactCheck;
        this.e = arrayList;
        this.f = hashMap;
    }

    public /* synthetic */ o20(NotificationCenter.NotificationCenterDelegate notificationCenterDelegate, TLObject tLObject, Object obj, Object obj2, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = notificationCenterDelegate;
        this.c = tLObject;
        this.e = obj;
        this.f = obj2;
        this.d = tL_error;
    }

    public /* synthetic */ o20(TLObject tLObject, TLRPC.TL_error tL_error, AlertDialog alertDialog, BotWebViewContainer botWebViewContainer, String[] strArr) {
        this.a = (byte) 1;
        this.b = botWebViewContainer;
        this.c = tLObject;
        this.e = strArr;
        this.d = tL_error;
        this.f = alertDialog;
    }

    public /* synthetic */ o20(BaseFragment baseFragment, String str, TLRPC.TL_error tL_error, TLObject tLObject, TLObject tLObject2, byte b) {
        this.a = b;
        this.b = baseFragment;
        this.e = str;
        this.d = tL_error;
        this.c = tLObject;
        this.f = tLObject2;
    }

    public /* synthetic */ o20(BotWebViewContainer.WebViewProxy webViewProxy, String str, byte[] bArr, String str2, String str3) {
        this.a = (byte) 2;
        this.b = webViewProxy;
        this.e = str;
        this.d = bArr;
        this.f = str2;
        this.c = str3;
    }
}
