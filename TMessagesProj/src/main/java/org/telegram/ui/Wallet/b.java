package org.telegram.ui.Wallet;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_toncenter;
import org.telegram.tgnet.tl.TL_wallet;

/* loaded from: classes4.dex */
public final /* synthetic */ class b implements Utilities.Callback2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ b(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // org.telegram.messenger.Utilities.Callback2
    public final void run(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                ((GramWallet.C1EmulationRequest) obj4).lambda$run$0((Utilities.Callback2) obj3, (TL_wallet.walletTransaction) obj, (String) obj2);
                break;
            default:
                GramWalletDns.lambda$resolve$0((String) obj4, (Utilities.Callback) obj3, (TL_toncenter.apiResponse) obj, (TLRPC.TL_error) obj2);
                break;
        }
    }
}
