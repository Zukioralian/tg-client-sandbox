package org.telegram.ui.Opexgram;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.ActionBar;
import org.telegram.ui.ActionBar.AlertDialog;

public final class xj4 extends ActionBar.ActionBarMenuOnItemClick {
    public final /* synthetic */ zj4 a;

    public xj4(zj4 zj4Var) {
        this.a = zj4Var;
    }

    public final void onItemClick(int i) {
        zj4 zj4Var = this.a;
        if (i == -1) {
            zj4Var.finishFragment();
        } else if (i == 1) {
            new AlertDialog.Builder(zj4Var.getContext(), zj4Var.getResourceProvider()).setTitle(LocaleController.getString(R.string.OpexgramMessageMenuResetTitle)).setMessage(LocaleController.getString(R.string.OpexgramMessageMenuResetMessage)).setNegativeButton(LocaleController.getString(R.string.Cancel), (AlertDialog.OnButtonClickListener) null).setPositiveButton(LocaleController.getString(R.string.Reset), new xx3(zj4Var, (byte) 18)).makeRed(-1).show();
        }
    }
}
