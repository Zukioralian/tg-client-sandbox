package org.telegram.ui.Opexgram;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

public final /* synthetic */ class kd4 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ld4 b;

    public /* synthetic */ kd4(ld4 ld4Var, byte b) {
        this.a = b;
        this.b = ld4Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte id;
        switch (this.a) {
            case 0:
                id = 1;
                break;
            case 1:
                id = 0;
                break;
            case 2:
                id = 2;
                break;
            default:
                id = 3;
                break;
        }
        AndroidUtilities.runOnUIThread(new id4(this.b, tLObject, id));
    }
}
