package org.telegram.ui.Opexgram;
import org.telegram.ui.ActionBar.ActionBar;

public final class mc4 extends ActionBar.ActionBarMenuOnItemClick {
    public final /* synthetic */ oc4 a;

    public mc4(oc4 oc4Var) {
        this.a = oc4Var;
    }

    public final void onItemClick(int i) {
        oc4 oc4Var = this.a;
        if (i == -1) {
            oc4Var.finishFragment();
        } else if (i == 1) {
            oc4Var.i(false);
        }
    }
}
