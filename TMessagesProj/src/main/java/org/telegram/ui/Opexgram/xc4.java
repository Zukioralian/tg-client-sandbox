package org.telegram.ui.Opexgram;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

public final /* synthetic */ class xc4 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bd4 b;

    public /* synthetic */ xc4(bd4 bd4Var, byte b) {
        this.a = b;
        this.b = bd4Var;
    }

    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        bd4 bd4Var = this.b;
        switch (b) {
            case 0:
                AndroidUtilities.runOnUIThread(new b04((Object) bd4Var, (Object) tLObject, (Object) tL_error, (byte) 21));
                break;
            default:
                AndroidUtilities.runOnUIThread(new ra4((Object) bd4Var, (Object) tL_error, (byte) 12));
                break;
        }
    }
}
