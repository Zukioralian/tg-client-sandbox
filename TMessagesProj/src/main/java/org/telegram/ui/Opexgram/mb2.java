package org.telegram.ui.Opexgram;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.GramWallet;
import org.telegram.ui.Wallet.GramWalletTonConnect;

public final /* synthetic */ class mb2 implements Utilities.Callback2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ GramWallet.SecretPhrase b;
    public final /* synthetic */ Utilities.Callback2 c;

    public /* synthetic */ mb2(GramWallet.SecretPhrase secretPhrase, Utilities.Callback2 callback2, byte b) {
        this.a = b;
        this.b = secretPhrase;
        this.c = callback2;
    }

    public final void run(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                GramWalletTonConnect.opex_lambda$prepareOauthSession$31(this.b, this.c, (TL_wallet.inputTonConnectOauthSession) obj, (String) obj2);
                break;
            default:
                GramWalletTonConnect.opex_lambda$load$40(this.b, this.c, (GramWalletTonConnect.Pending) obj, (String) obj2);
                break;
        }
    }
}
