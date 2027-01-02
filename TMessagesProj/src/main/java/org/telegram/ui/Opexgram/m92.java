package org.telegram.ui.Opexgram;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.GramWallet;
import org.telegram.ui.Wallet.GramWalletTonConnect;

public final /* synthetic */ class m92 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ GramWallet b;
    public final /* synthetic */ String c;
    public final /* synthetic */ Utilities.Callback d;
    public final /* synthetic */ TL_wallet.nftItem e;
    public final /* synthetic */ String f;
    public final /* synthetic */ String h;
    public final /* synthetic */ byte[] l;
    public final /* synthetic */ long n;
    public final /* synthetic */ GramWallet.PreparedMessage p;
    public final /* synthetic */ GramWalletTonConnect.Transaction r;
    public final /* synthetic */ TLRPC.User s;
    public final /* synthetic */ String t;
    public final /* synthetic */ Utilities.Callback v;
    public final /* synthetic */ GramWalletTonConnect.Transaction w;

    public /* synthetic */ m92(GramWallet gramWallet, String str, Utilities.Callback callback, TL_wallet.nftItem nftitem, String str2, String str3, byte[] bArr, long j, GramWallet.PreparedMessage preparedMessage, GramWalletTonConnect.Transaction transaction, TLRPC.User user, String str4, Utilities.Callback callback2, GramWalletTonConnect.Transaction transaction2, byte b) {
        this.a = b;
        this.b = gramWallet;
        this.c = str;
        this.d = callback;
        this.e = nftitem;
        this.f = str2;
        this.h = str3;
        this.l = bArr;
        this.n = j;
        this.p = preparedMessage;
        this.r = transaction;
        this.s = user;
        this.t = str4;
        this.v = callback2;
        this.w = transaction2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                Utilities.Callback callback = this.v;
                GramWalletTonConnect.Transaction transaction = this.w;
                long j = this.n;
                String str = this.c;
                String str2 = this.f;
                String str3 = this.h;
                String str4 = this.t;
                Utilities.Callback callback2 = this.d;
                TLRPC.User user = this.s;
                TL_wallet.nftItem nftitem = this.e;
                GramWallet.PreparedMessage preparedMessage = this.p;
                this.b.opex_lambda$send$50(str, callback2, nftitem, str2, str3, this.l, j, preparedMessage, this.r, user, str4, callback, transaction);
                break;
            default:
                Utilities.Callback callback3 = this.v;
                GramWalletTonConnect.Transaction transaction2 = this.w;
                long j2 = this.n;
                String str5 = this.c;
                String str6 = this.f;
                String str7 = this.h;
                String str8 = this.t;
                Utilities.Callback callback4 = this.d;
                TLRPC.User user2 = this.s;
                TL_wallet.nftItem nftitem2 = this.e;
                GramWallet.PreparedMessage preparedMessage2 = this.p;
                this.b.opex_lambda$send$48(str5, callback4, nftitem2, str6, str7, this.l, j2, preparedMessage2, this.r, user2, str8, callback3, transaction2);
                break;
        }
    }
}
