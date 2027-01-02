package org.telegram.ui.Opexgram;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.bots.AffiliateProgramFragment;

/* loaded from: /home/loth/projects/opexgram-foss/work/scratch/dex/classes3.dex */
public final /* synthetic */ class l7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ AffiliateProgramFragment b;
    public final /* synthetic */ AlertDialog c;
    public final /* synthetic */ TLObject d;
    public final /* synthetic */ TLRPC.TL_error e;

    public /* synthetic */ l7(AffiliateProgramFragment affiliateProgramFragment, AlertDialog alertDialog, TLObject tLObject, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = affiliateProgramFragment;
        this.c = alertDialog;
        this.d = tLObject;
        this.e = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.e;
        TLObject tLObject = this.d;
        AlertDialog alertDialog = this.c;
        AffiliateProgramFragment affiliateProgramFragment = this.b;
        switch (b) {
            case 0:
                affiliateProgramFragment.opex_lambda$createView$0(alertDialog, tLObject, tL_error);
                break;
            default:
                affiliateProgramFragment.opex_lambda$end$8(alertDialog, tLObject, tL_error);
                break;
        }
    }
}
