package org.telegram.ui.Opexgram;

import android.app.Activity;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.browser.Browser;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.*;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.Premium.boosts.BoostRepository;
import org.telegram.ui.LinkManager;
import org.telegram.ui.NewsLinks;
import org.telegram.ui.Stars.StarsController;
import org.telegram.ui.Stories.recorder.ButtonWithCounterView;
import org.telegram.ui.UserInfoActivity;
import org.telegram.ui.Wallet.GramWallet;
import org.telegram.ui.Wallet.GramWalletTonConnect;
import org.telegram.ui.iv.ChatAttachAlertRichLayout;

/* loaded from: classes4.dex */
public final /* synthetic */ class tz implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object n;

    public /* synthetic */ tz(GramWalletTonConnect gramWalletTonConnect, GramWallet.SecretPhrase secretPhrase, TLGen_TonConnectSession tonconnectsession, String str, byte[] bArr, GramWalletTonConnect.ConnectRequest connectRequest, TLGen_wallet_TonConnectChallenge tonconnectchallenge, Utilities.Callback callback) {
        this.a = (byte) 3;
        this.b = gramWalletTonConnect;
        this.h = secretPhrase;
        this.d = tonconnectsession;
        this.e = str;
        this.f = bArr;
        this.l = connectRequest;
        this.n = tonconnectchallenge;
        this.c = callback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.n;
        Object obj2 = this.l;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.h;
        Object obj6 = this.d;
        Object obj7 = this.b;
        Object obj8 = this.c;
        switch (b) {
            case 0:
                BoostRepository.opex_lambda$payGiveAwayByGoogle$22((TLRPC.TL_error) obj7, (Utilities.Callback) obj8, (TLObject) obj6, (List) obj4, (kw) obj3, (Utilities.Callback) obj5, (BaseFragment) obj2, (TLGen_InputStorePaymentPurpose_inputStorePaymentPremiumGiveaway) obj);
                break;
            case 1:
                BoostRepository.opex_lambda$payGiftCodeByGoogle$9((TLRPC.TL_error) obj7, (Utilities.Callback) obj8, (TLObject) obj6, (List) obj4, (kw) obj3, (Utilities.Callback) obj5, (BaseFragment) obj2, (TLGen_InputStorePaymentPurpose_inputStorePaymentPremiumGiftCode) obj);
                break;
            case 2:
                ChatAttachAlertRichLayout.opex_lambda$showEditLatexSheet$34((String[]) obj7, (HorizontalScrollView) obj8, (ButtonWithCounterView) obj5, (boolean[]) obj6, (g) obj4, (ImageView) obj3, (Theme.ResourcesProvider) obj2, (int[]) obj);
                break;
            case 3:
                ((GramWalletTonConnect) obj7).opex_lambda$approveSessionOnUIThread$24((GramWallet.SecretPhrase) obj5, (TLGen_TonConnectSession) obj6, (String) obj4, (byte[]) obj3, (GramWalletTonConnect.ConnectRequest) obj2, (TLGen_wallet_TonConnectChallenge) obj, (Utilities.Callback) obj8);
                break;
            case 4:
                ((GramWalletTonConnect) obj7).opex_lambda$prepareOauthSession$36((GramWallet.SecretPhrase) obj8, (TLGen_TonConnectSession) obj5, (String) obj6, (byte[]) obj4, (JSONArray) obj3, (TLGen_UrlAuthResult_urlAuthResultRequest) obj2, (mb2) obj);
                break;
            case 5:
                ((LinkManager) obj7).opex_lambda$handleTc$31((GramWallet) obj8, (String) obj5, (String) obj6, (String) obj4, (String) obj3, (String) obj2, (String) obj);
                break;
            case 6:
                ((MessagesStorage) obj7).opex_lambda$loadUnreadMessages$93((m33) obj8, (ArrayList) obj5, (ArrayList) obj6, (ArrayList) obj4, (ArrayList) obj3, (ArrayList) obj2, (HashMap) obj);
                break;
            case 7:
                ((NewsLinks) obj8).opex_lambda$showUsernameMenu$16((TLRPC.TL_error) obj7, (TLObject) obj6, (TLObject) obj5, (Utilities.Callback2) obj4, (String) obj3, (ConnectionsManager) obj2, (Browser.Progress) obj);
                break;
            case 8:
                StarsController.opex_lambda$buyGift$46((TLObject) obj6, (n15) obj8, (kw) obj3, (Utilities.Callback2) obj5, (Activity) obj2, (TLGen_InputStorePaymentPurpose_inputStorePaymentStarsGift) obj, (List) obj4, (TLRPC.TL_error) obj7);
                break;
            case 9:
                StarsController.opex_lambda$buyGiveaway$59((TLObject) obj6, (n15) obj8, (kw) obj3, (Utilities.Callback2) obj5, (Activity) obj2, (TLGen_InputStorePaymentPurpose_inputStorePaymentStarsGiveaway) obj, (List) obj4, (TLRPC.TL_error) obj7);
                break;
            default:
                ((UserInfoActivity) obj8).opex_lambda$processDone$6((TLRPC.TL_error) obj7, (TLObject) obj6, (TLGen_Birthday) obj5, (TLGen_UserFull) obj4, (TLObject) obj3, (int[]) obj2, (ArrayList) obj);
                break;
        }
    }

    public /* synthetic */ tz(Object obj, TLRPC.TL_error tL_error, TLObject tLObject, TLObject tLObject2, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.b = tL_error;
        this.d = tLObject;
        this.h = tLObject2;
        this.e = obj2;
        this.f = obj3;
        this.l = obj4;
        this.n = obj5;
    }

    public /* synthetic */ tz(TLObject tLObject, n15 n15Var, kw kwVar, Utilities.Callback2 callback2, Activity activity, TLGen_InputStorePaymentPurpose inputStorePaymentPurpose, List list, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.d = tLObject;
        this.c = n15Var;
        this.f = kwVar;
        this.h = callback2;
        this.l = activity;
        this.n = inputStorePaymentPurpose;
        this.e = list;
        this.b = tL_error;
    }

    public /* synthetic */ tz(TLRPC.TL_error tL_error, Utilities.Callback callback, TLObject tLObject, List list, kw kwVar, Utilities.Callback callback2, BaseFragment baseFragment, TLGen_InputStorePaymentPurpose inputStorePaymentPurpose, byte b) {
        this.a = b;
        this.b = tL_error;
        this.c = callback;
        this.d = tLObject;
        this.e = list;
        this.f = kwVar;
        this.h = callback2;
        this.l = baseFragment;
        this.n = inputStorePaymentPurpose;
    }

    public /* synthetic */ tz(Object obj, Object obj2, Object obj3, Serializable serializable, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.h = obj3;
        this.d = serializable;
        this.e = obj4;
        this.f = obj5;
        this.l = obj6;
        this.n = obj7;
    }
}
