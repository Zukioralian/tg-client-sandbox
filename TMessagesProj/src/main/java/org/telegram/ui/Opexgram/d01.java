package org.telegram.ui.Opexgram;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TON.GramEarningsWithdraw;

/* loaded from: classes.dex */
public final /* synthetic */ class d01 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Utilities.Callback2 b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ TLRPC.TL_error d;

    public /* synthetic */ d01(Utilities.Callback2 callback2, TLObject tLObject, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = callback2;
        this.c = tLObject;
        this.d = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.run(this.c, this.d);
                break;
            default:
                GramEarningsWithdraw.opex_lambda$loadStatus$3(this.b, this.c, this.d);
                break;
        }
    }
}
