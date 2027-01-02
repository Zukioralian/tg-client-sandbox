package org.telegram.ui.Opexgram;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.TLRPC.TL_error;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Wallet.GramWallet;
import org.telegram.ui.Wallet.WalletSendSelectSender;

public final /* synthetic */ class pj0 implements Utilities.Callback3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ pj0(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public final void run(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        Object obj4 = this.e;
        Object obj5 = this.d;
        Object obj6 = this.c;
        Object obj7 = this.b;
        switch (b) {
            case 0:
                ChatActivityEnterView.C0((ChatActivityEnterView) obj7, (boolean[]) obj6, (Runnable) obj5, (String) obj4, (Boolean) obj, (Integer) obj2, (Integer) obj3);
                break;
            case 1:
                ((GramWallet) obj7).opex_lambda$importWallet$73((Utilities.Callback) obj6, (byte[]) obj5, (GramWallet.SecretPhrase) obj4, (TL_wallet.WalletState) obj, (TLRPC.TL_error) obj2, (TLRPC.InputCheckPasswordSRP) obj3);
                break;
            default:
                ((WalletSendSelectSender) obj7).opex_lambda$selectRecipient$1((GramWallet) obj6, (TLRPC.User) obj5, (String) obj4, (String) obj, (Boolean) obj2, (Utilities.Callback) obj3);
                break;
        }
    }
}
