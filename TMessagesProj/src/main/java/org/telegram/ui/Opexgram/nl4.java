package org.telegram.ui.Opexgram;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.ActionBar;
import org.telegram.ui.ActionBar.AlertDialog;

public final class nl4 extends ActionBar.ActionBarMenuOnItemClick {
    public final /* synthetic */ ol4 a;

    public nl4(ol4 ol4Var) {
        this.a = ol4Var;
    }

    public final void onItemClick(int i) {
        ol4 ol4Var = this.a;
        if (i == -1) {
            ol4Var.finishFragment();
        } else if (i == 1) {
            new AlertDialog.Builder(ol4Var.getContext(), ol4Var.getResourceProvider()).setTitle(LocaleController.getString(R.string.OpexgramQuickReactionsResetTitle)).setMessage(LocaleController.getString(R.string.OpexgramQuickReactionsResetMessage)).setNegativeButton(LocaleController.getString(R.string.Cancel), (AlertDialog.OnButtonClickListener) null).setPositiveButton(LocaleController.getString(R.string.Reset), new xx3(ol4Var, (byte) 21)).makeRed(-1).show();
        }
    }
}
