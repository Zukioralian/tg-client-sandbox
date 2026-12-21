package org.telegram.ui.Opexgram;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

public final /* synthetic */ class rp4 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ Runnable b;
    public final /* synthetic */ int c;

    public /* synthetic */ rp4(int i, Runnable runnable) {
        this.c = i;
        this.b = runnable;
    }

    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                AndroidUtilities.runOnUIThread(new sp4(tLObject, this.c, this.b));
                break;
            default:
                AndroidUtilities.runOnUIThread(new sp4(tLObject, this.b, this.c));
                break;
        }
    }

    public /* synthetic */ rp4(Runnable runnable, int i) {
        this.b = runnable;
        this.c = i;
    }
}
