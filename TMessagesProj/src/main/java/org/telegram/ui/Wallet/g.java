package org.telegram.ui.Wallet;

import android.widget.TextView;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_wallet;

/* loaded from: classes4.dex */
public final /* synthetic */ class g implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ g(GramWalletTonConnect gramWalletTonConnect, String str, byte[] bArr, Utilities.Callback callback, TL_wallet.tonConnectSession tonconnectsession, GramWalletTonConnect.Prepared prepared) {
        this.a = (byte) 1;
        this.c = gramWalletTonConnect;
        this.d = str;
        this.e = bArr;
        this.b = callback;
        this.f = tonconnectsession;
        this.h = prepared;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.h;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.d;
        Object obj6 = this.c;
        switch (b) {
            case 0:
                ((GramWalletStaking) obj6).opex_lambda$prepare$8((TLMethod) obj5, (GramWalletStaking.Check) obj4, (GramWalletStaking.ActionOf) obj3, (GramWalletStaking.AmountOf) obj2, (Utilities.Callback) obj);
                break;
            case 1:
                ((GramWalletTonConnect) obj6).opex_lambda$disconnectSessionOnUIThread$12((String) obj5, (byte[]) obj4, (Utilities.Callback) obj, (TL_wallet.tonConnectSession) obj3, (GramWalletTonConnect.Prepared) obj2);
                break;
            case 2:
                ((GramWalletTonConnect) obj6).opex_lambda$prepareOauthSession$32((String) obj5, (byte[]) obj4, (GramWalletTonConnect.Prepared) obj3, (Utilities.Callback2) obj2, (TL_wallet.tonConnectSession) obj);
                break;
            default:
                GramWalletWidget.opex_lambda$showTransaction$4((GramWalletWidget.Window) obj6, (int[]) obj5, (TextView) obj4, (Runnable) obj3, (GramWallet) obj2, (GramWalletTonConnect.Transaction) obj);
                break;
        }
    }

    public /* synthetic */ g(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.h = obj5;
        this.b = obj6;
    }
}
