package org.telegram.ui.Opexgram;
import org.telegram.ui.ActionBar.ActionBar;

public final class ph4 extends ActionBar.ActionBarMenuOnItemClick {
    public final /* synthetic */ qh4 a;

    public ph4(qh4 qh4Var) {
        this.a = qh4Var;
    }

    public final void onItemClick(int i) {
        qh4 qh4Var = this.a;
        if (i == -1) {
            qh4Var.finishFragment();
        } else if (i == 1) {
            qh4Var.f();
        }
    }
}
