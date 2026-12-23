package org.telegram.ui.Opexgram;

import org.telegram.messenger.R;
import org.telegram.messenger.LocaleController;

import org.telegram.ui.ActionBar.ActionBar;
import org.telegram.ui.ActionBar.AlertDialog;

public final class km4 extends ActionBar.ActionBarMenuOnItemClick {
    public final /* synthetic */ lm4 a;

    public km4(lm4 lm4Var) {
        this.a = lm4Var;
    }

    @Override // org.telegram.ui.ActionBar.ActionBar.ActionBarMenuOnItemClick
    public final void onItemClick(int i) {
        lm4 lm4Var = this.a;
        if (i == -1) {
            lm4Var.finishFragment();
        } else if (i == 1) {
            new AlertDialog.Builder(lm4Var.getContext(), lm4Var.getResourceProvider()).setTitle(LocaleController.getString(R.string.OpexgramRoundingResetTitle)).setMessage(LocaleController.getString(R.string.OpexgramRoundingResetMessage)).setNegativeButton(LocaleController.getString(R.string.Cancel), null).setPositiveButton(LocaleController.getString(R.string.Reset), new xx3(lm4Var, (byte) 22)).show();
        }
    }
}
