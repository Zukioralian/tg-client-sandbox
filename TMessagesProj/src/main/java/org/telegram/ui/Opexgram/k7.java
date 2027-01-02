package org.telegram.ui.Opexgram;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.bots.AffiliateProgramFragment;

/* loaded from: classes3.dex */
public final /* synthetic */ class k7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ AffiliateProgramFragment b;
    public final /* synthetic */ AlertDialog c;

    public /* synthetic */ k7(AffiliateProgramFragment affiliateProgramFragment, AlertDialog alertDialog, byte b) {
        this.a = b;
        this.b = affiliateProgramFragment;
        this.c = alertDialog;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        AlertDialog alertDialog = this.c;
        AffiliateProgramFragment affiliateProgramFragment = this.b;
        switch (b) {
            case 0:
                affiliateProgramFragment.opex_lambda$end$9(alertDialog, tLObject, tL_error);
                break;
            default:
                affiliateProgramFragment.opex_lambda$createView$1(alertDialog, tLObject, tL_error);
                break;
        }
    }
}
