package org.telegram.ui.Opexgram;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.GramWallet;

/* loaded from: classes4.dex */
public final /* synthetic */ class s92 implements Utilities.Callback2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ GramWallet b;
    public final /* synthetic */ Utilities.Callback c;

    public /* synthetic */ s92(GramWallet gramWallet, Utilities.Callback callback, byte b) {
        this.a = b;
        this.b = gramWallet;
        this.c = callback;
    }

    @Override // org.telegram.messenger.Utilities.Callback2
    public final void run(Object obj, Object obj2) {
        byte b = this.a;
        Utilities.Callback callback = this.c;
        GramWallet gramWallet = this.b;
        switch (b) {
            case 0:
                gramWallet.opex_lambda$enableBackup$27(callback, (GramWallet.SecretPhrase) obj, (String) obj2);
                break;
            default:
                gramWallet.opex_lambda$enableBackup$24(callback, (TL_wallet.WalletState) obj, (TLRPC.TL_error) obj2);
                break;
        }
    }
}
