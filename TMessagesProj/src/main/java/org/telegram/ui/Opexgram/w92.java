package org.telegram.ui.Opexgram;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Wallet.GramWallet;
import org.telegram.ui.Wallet.GramWalletTonConnect;

public final /* synthetic */ class w92 implements Utilities.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ GramWallet.SecretPhrase b;
    public final /* synthetic */ Utilities.Callback c;

    public /* synthetic */ w92(GramWallet.SecretPhrase secretPhrase, Utilities.Callback callback, byte b) {
        this.a = b;
        this.b = secretPhrase;
        this.c = callback;
    }

    public final void run(Object obj) {
        switch (this.a) {
            case 0:
                GramWallet.opex_lambda$makeSureSecretPhraseBackedUpLocally$66(this.b, this.c, (String) obj);
                break;
            case 1:
                GramWallet.opex_lambda$enableBackup$23(this.b, this.c, (String) obj);
                break;
            case 2:
                GramWalletTonConnect.opex_lambda$approveSessionOnUIThread$19(this.b, this.c, (String) obj);
                break;
            case 3:
                GramWalletTonConnect.opex_lambda$disconnectSessionOnUIThread$10(this.b, this.c, (String) obj);
                break;
            default:
                GramWalletTonConnect.opex_lambda$decide$51(this.b, this.c, (String) obj);
                break;
        }
    }
}
