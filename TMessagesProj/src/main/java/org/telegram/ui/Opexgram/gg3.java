package org.telegram.ui.Opexgram;
import android.view.View;

public final class gg3 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qg3 b;

    public /* synthetic */ gg3(qg3 qg3Var, byte b) {
        this.a = b;
        this.b = qg3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        qg3 qg3Var = this.b;
        switch (b) {
            case 0:
                qg3Var.dismiss();
                break;
            default:
                if (qg3Var.l.g()) {
                    qg3Var.e.getClass();
                    eh3.j(2);
                }
                qg3Var.dismiss();
                break;
        }
    }
}
