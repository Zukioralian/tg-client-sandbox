package org.telegram.ui.Opexgram;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

public final /* synthetic */ class ob4 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pb4 b;

    public /* synthetic */ ob4(pb4 pb4Var, byte b) {
        this.a = b;
        this.b = pb4Var;
    }

    @Override
    public final void run(TLObject response, TLRPC.TL_error error) {
        byte b = this.a;
        pb4 pb4Var = this.b;
        switch (b) {
            case 0:
                AndroidUtilities.runOnUIThread(new b04(pb4Var, response, error, (byte) 17));
                return;
            default:
                AndroidUtilities.runOnUIThread(new ra4(pb4Var, error, (byte) 10));
                return;
        }
    }
}
