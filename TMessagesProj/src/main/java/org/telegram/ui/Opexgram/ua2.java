package org.telegram.ui.Opexgram;

import org.json.JSONArray;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.*;
import org.telegram.ui.Wallet.GramWallet;
import org.telegram.ui.Wallet.GramWalletTonConnect;

/* loaded from: classes4.dex */
public final /* synthetic */ class ua2 implements Utilities.Callback2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ GramWalletTonConnect b;
    public final /* synthetic */ TLGen_TonConnectSession c;
    public final /* synthetic */ String d;
    public final /* synthetic */ byte[] e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ ua2(GramWalletTonConnect gramWalletTonConnect, Utilities.Callback2 callback2, TLGen_TonConnectSession tonconnectsession, String str, byte[] bArr, JSONArray jSONArray, TLGen_UrlAuthResult_urlAuthResultRequest tL_urlAuthResultRequest) {
        this.a = 1;
        this.b = gramWalletTonConnect;
        this.f = callback2;
        this.c = tonconnectsession;
        this.d = str;
        this.e = bArr;
        this.g = jSONArray;
        this.h = tL_urlAuthResultRequest;
    }

    @Override // org.telegram.messenger.Utilities.Callback2
    public final void run(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.h;
        Object obj4 = this.g;
        Object obj5 = this.f;
        switch (b) {
            case 0:
                GramWalletTonConnect.S(this.b, (Utilities.Callback) obj5, (GramWallet.SecretPhrase) obj4, this.c, this.d, this.e, (GramWalletTonConnect.ConnectRequest) obj3, (TLGen_wallet_TonConnectChallenge) obj, (TLRPC.TL_error) obj2);
                break;
            default:
                GramWalletTonConnect.B0(this.b, (Utilities.Callback2) obj5, this.c, this.d, this.e, (JSONArray) obj4, (TLGen_UrlAuthResult_urlAuthResultRequest) obj3, (GramWallet.SecretPhrase) obj, (String) obj2);
                break;
        }
    }

    public /* synthetic */ ua2(GramWalletTonConnect gramWalletTonConnect, Utilities.Callback callback, GramWallet.SecretPhrase secretPhrase, TLGen_TonConnectSession tonconnectsession, String str, byte[] bArr, GramWalletTonConnect.ConnectRequest connectRequest) {
        this.a = 0;
        this.b = gramWalletTonConnect;
        this.f = callback;
        this.g = secretPhrase;
        this.c = tonconnectsession;
        this.d = str;
        this.e = bArr;
        this.h = connectRequest;
    }
}
