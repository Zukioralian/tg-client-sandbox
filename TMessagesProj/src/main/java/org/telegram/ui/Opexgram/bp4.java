package org.telegram.ui.Opexgram;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.ActionBar;
import org.telegram.ui.ActionBar.AlertDialog;

public final class bp4 extends ActionBar.ActionBarMenuOnItemClick {
    public final /* synthetic */ cp4 a;

    public bp4(cp4 cp4Var) {
        this.a = cp4Var;
    }

    public final void onItemClick(int i) {
        cp4 cp4Var = this.a;
        if (i == -1) {
            cp4Var.finishFragment();
        } else if (i == 1) {
            new AlertDialog.Builder(cp4Var.getContext(), cp4Var.getResourceProvider()).setTitle(LocaleController.getString(R.string.OpexgramSwipeActionsResetTitle)).setMessage(LocaleController.getString(R.string.OpexgramSwipeActionsResetMessage)).setNegativeButton(LocaleController.getString(R.string.Cancel), (AlertDialog.OnButtonClickListener) null).setPositiveButton(LocaleController.getString(R.string.Reset), new xx3(cp4Var, (byte) 28)).makeRed(-1).show();
        }
    }
}
