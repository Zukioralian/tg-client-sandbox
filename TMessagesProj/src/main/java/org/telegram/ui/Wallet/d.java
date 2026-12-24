package org.telegram.ui.Wallet;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_toncenter;
import org.telegram.tgnet.tl.TL_wallet;

/* loaded from: classes4.dex */
public final /* synthetic */ class d implements Utilities.Callback2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // org.telegram.messenger.Utilities.Callback2
    public final void run(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((GramWallet.PendingDisableBackup) obj3).lambda$disableBackup$2((WalletEngine2.ImportedWalletProof) obj, (String) obj2);
                break;
            case 1:
                ((GramWallet.PendingDisableBackup) obj3).lambda$disableBackup$1((TL_wallet.WalletState) obj, (TLRPC.TL_error) obj2);
                break;
            default:
                WalletEngine2.HttpTransport.lambda$execute$0((WalletEngine2.HttpTransport.Pending) obj3, (TL_toncenter.apiResponse) obj, (TLRPC.TL_error) obj2);
                break;
        }
    }
}
