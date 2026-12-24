package org.telegram.ui.Opexgram;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.LinkManager;
import org.telegram.ui.Wallet.GramWalletTonConnect;

/* loaded from: classes3.dex */
public final /* synthetic */ class vv2 implements Utilities.Callback2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LinkManager b;
    public final /* synthetic */ String c;

    public /* synthetic */ vv2(LinkManager linkManager, String str, byte b) {
        this.a = b;
        this.b = linkManager;
        this.c = str;
    }

    @Override // org.telegram.messenger.Utilities.Callback2
    public final void run(Object obj, Object obj2) {
        byte b = this.a;
        String str = this.c;
        LinkManager linkManager = this.b;
        switch (b) {
            case 0:
                linkManager.lambda$handleSettings$12(str, (TL_account.Passkeys) obj, (TLRPC.TL_error) obj2);
                break;
            default:
                linkManager.lambda$handleTc$30(str, (GramWalletTonConnect.ConnectRequest) obj, (String) obj2);
                break;
        }
    }
}
