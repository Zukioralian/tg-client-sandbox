package org.telegram.ui.Opexgram;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionIntroActivity;

public final /* synthetic */ class i5 implements AlertDialog.OnButtonClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ActionIntroActivity b;

    public /* synthetic */ i5(ActionIntroActivity actionIntroActivity, byte b) {
        this.a = b;
        this.b = actionIntroActivity;
    }

    @Override // org.telegram.ui.ActionBar.AlertDialog.OnButtonClickListener
    public final void onClick(AlertDialog alertDialog, int i) {
        byte b = this.a;
        ActionIntroActivity actionIntroActivity = this.b;
        switch (b) {
            case 0:
                actionIntroActivity.lambda$onRequestPermissionsResultFragment$6(alertDialog, i);
                break;
            default:
                actionIntroActivity.lambda$createView$1(alertDialog, i);
                break;
        }
    }
}
