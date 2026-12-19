package org.telegram.ui.Opexgram;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.ActionBar;
import org.telegram.ui.ActionBar.AlertDialog;

public final class lp4 extends ActionBar.ActionBarMenuOnItemClick {
    public final /* synthetic */ mp4 a;

    public lp4(mp4 mp4Var) {
        this.a = mp4Var;
    }

    public final void onItemClick(int i) {
        mp4 mp4Var = this.a;
        if (i == -1) {
            mp4Var.finishFragment();
        } else if (i == 1) {
            new AlertDialog.Builder(mp4Var.getContext(), mp4Var.getResourceProvider()).setTitle(LocaleController.getString(R.string.OpexgramTextAnimationResetTitle)).setMessage(LocaleController.getString(R.string.OpexgramTextAnimationResetMessage)).setNegativeButton(LocaleController.getString(R.string.Cancel), (AlertDialog.OnButtonClickListener) null).setPositiveButton(LocaleController.getString(R.string.Reset), new xx3(mp4Var, (byte) 29)).makeRed(-1).show();
        }
    }
}
