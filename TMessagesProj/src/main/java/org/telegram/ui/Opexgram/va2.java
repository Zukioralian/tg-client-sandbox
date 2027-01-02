package org.telegram.ui.Opexgram;

import android.widget.TextView;
import java.io.Serializable;
import org.json.JSONArray;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Stars.StarGiftSheet;
import org.telegram.ui.Wallet.GramWallet;
import org.telegram.ui.Wallet.GramWalletTonConnect;

/* loaded from: classes4.dex */
public final /* synthetic */ class va2 implements Utilities.Callback2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ va2(GramWalletTonConnect gramWalletTonConnect, w92 w92Var, GramWallet.SecretPhrase secretPhrase, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr) {
        this.a = (byte) 3;
        this.b = gramWalletTonConnect;
        this.d = w92Var;
        this.e = secretPhrase;
        this.f = tonconnectsession;
        this.c = str;
        this.g = bArr;
    }

    @Override // org.telegram.messenger.Utilities.Callback2
    public final void run(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.g;
        Object obj4 = this.f;
        Object obj5 = this.e;
        Object obj6 = this.c;
        Object obj7 = this.d;
        Object obj8 = this.b;
        switch (b) {
            case 0:
                ((GramWalletTonConnect) obj8).opex_lambda$createSession$1((Utilities.Callback2) obj7, (String) obj6, (String) obj5, (String) obj4, (String) obj3, (TL_wallet.tonConnectSession) obj, (TLRPC.TL_error) obj2);
                break;
            case 1:
                ((GramWalletTonConnect) obj8).opex_lambda$approveSessionOnUIThread$28((k72) obj7, (TL_wallet.tonConnectSession) obj5, (String) obj6, (byte[]) obj4, (GramWalletTonConnect.ConnectRequest) obj3, (GramWallet.SecretPhrase) obj, (String) obj2);
                break;
            case 2:
                ((GramWalletTonConnect) obj8).opex_lambda$prepareOauthSession$38((Utilities.Callback2) obj7, (TLRPC.TL_urlAuthResultRequest) obj5, (String) obj6, (byte[]) obj4, (JSONArray) obj3, (TL_wallet.tonConnectSession) obj, (TLRPC.TL_error) obj2);
                break;
            case 3:
                ((GramWalletTonConnect) obj8).opex_lambda$disconnectSessionOnUIThread$14((w92) obj7, (GramWallet.SecretPhrase) obj5, (TL_wallet.tonConnectSession) obj4, (String) obj6, (byte[]) obj3, (TL_wallet.tonConnectNextEventId) obj, (TLRPC.TL_error) obj2);
                break;
            default:
                ((StarGiftSheet) obj8).opex_lambda$openMoveToMyGiftsAlert$182((boolean[]) obj7, (TextView) obj6, (TL_stars.starGiftDepositPayload[]) obj5, (Runnable[]) obj4, (long[]) obj3, (TL_stars.starGiftDepositPayload) obj, (TLRPC.TL_error) obj2);
                break;
        }
    }

    public /* synthetic */ va2(Object obj, Object obj2, Object obj3, Serializable serializable, Serializable serializable2, Serializable serializable3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
        this.e = serializable;
        this.f = serializable2;
        this.g = serializable3;
    }

    public /* synthetic */ va2(GramWalletTonConnect gramWalletTonConnect, Object obj, TLObject tLObject, String str, byte[] bArr, Object obj2, byte b) {
        this.a = b;
        this.b = gramWalletTonConnect;
        this.d = obj;
        this.e = tLObject;
        this.c = str;
        this.f = bArr;
        this.g = obj2;
    }
}
