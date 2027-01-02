package org.telegram.ui.Wallet;

import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_wallet;

/* loaded from: classes4.dex */
public final /* synthetic */ class r implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ String b;
    public final /* synthetic */ byte[] c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object l;

    public /* synthetic */ r(JSONObject jSONObject, String str, GramWalletWidget.Window window, GramWallet gramWallet, String str2, byte[] bArr, byte[] bArr2) {
        this.d = jSONObject;
        this.b = str;
        this.e = window;
        this.f = gramWallet;
        this.h = str2;
        this.c = bArr;
        this.l = bArr2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.l;
        Object obj2 = this.h;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.d;
        switch (b) {
            case 0:
                ((GramWalletTonConnect) obj5).opex_lambda$approveSessionOnUIThread$23((GramWalletTonConnect.ConnectRequest) obj4, (TL_wallet.tonConnectSession) obj3, this.b, this.c, (GramWalletTonConnect.Prepared) obj2, (Utilities.Callback) obj);
                break;
            default:
                GramWalletWidget.opex_lambda$showSignData$20((JSONObject) obj5, this.b, (GramWalletWidget.Window) obj4, (GramWallet) obj3, (String) obj2, this.c, (byte[]) obj);
                break;
        }
    }

    public /* synthetic */ r(GramWalletTonConnect gramWalletTonConnect, GramWalletTonConnect.ConnectRequest connectRequest, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, GramWalletTonConnect.Prepared prepared, Utilities.Callback callback) {
        this.d = gramWalletTonConnect;
        this.e = connectRequest;
        this.f = tonconnectsession;
        this.b = str;
        this.c = bArr;
        this.h = prepared;
        this.l = callback;
    }
}
