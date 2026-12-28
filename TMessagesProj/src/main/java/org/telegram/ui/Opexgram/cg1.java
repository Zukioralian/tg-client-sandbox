package org.telegram.ui.Opexgram;
import android.app.Dialog;
import android.content.DialogInterface;

public final class cg1 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ eg1 a;

    public cg1(eg1 eg1Var) {
        this.a = eg1Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Dialog dialog;
        Dialog dialog2;
        eg1 eg1Var = this.a;
        dialog = eg1.access$000(eg1Var);
        if (dialog != null) {
            dialog2 = eg1.access$000(eg1Var);
            eg1Var.onDismiss(dialog2);
        }
    }
}
