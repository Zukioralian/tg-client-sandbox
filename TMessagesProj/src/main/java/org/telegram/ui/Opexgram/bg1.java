package org.telegram.ui.Opexgram;
import android.app.Dialog;
import android.content.DialogInterface;

public final class bg1 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ eg1 a;

    public bg1(eg1 eg1Var) {
        this.a = eg1Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Dialog dialog;
        Dialog dialog2;
        eg1 eg1Var = this.a;
        dialog = eg1Var.mDialog;
        if (dialog != null) {
            dialog2 = eg1Var.mDialog;
            eg1Var.onCancel(dialog2);
        }
    }
}
