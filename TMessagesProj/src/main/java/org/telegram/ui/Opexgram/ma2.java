package org.telegram.ui.Opexgram;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Stars.StarGiftSheet;
import org.telegram.ui.Wallet.GramWallet;
import org.telegram.ui.Wallet.GramWalletStorage;

/* loaded from: classes4.dex */
public final /* synthetic */ class ma2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Utilities.Callback b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ ma2(long j, long j2, Utilities.Callback callback, TLObject tLObject, TLRPC.TL_error tL_error, StarGiftSheet starGiftSheet) {
        this.a = 1;
        this.e = starGiftSheet;
        this.b = callback;
        this.f = tL_error;
        this.h = tLObject;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        switch (b) {
            case 0:
                GramWalletStorage.h((GramWalletStorage) obj3, (String) obj2, (GramWallet.SecretPhrase) obj, this.c, this.d, this.b);
                break;
            default:
                long j = this.c;
                long j2 = this.d;
                StarGiftSheet.r3(j, j2, this.b, (TLObject) obj, (TLRPC.TL_error) obj2, (StarGiftSheet) obj3);
                break;
        }
    }

    public /* synthetic */ ma2(GramWalletStorage gramWalletStorage, String str, GramWallet.SecretPhrase secretPhrase, long j, long j2, Utilities.Callback callback) {
        this.a = 0;
        this.e = gramWalletStorage;
        this.f = str;
        this.h = secretPhrase;
        this.c = j;
        this.d = j2;
        this.b = callback;
    }
}
