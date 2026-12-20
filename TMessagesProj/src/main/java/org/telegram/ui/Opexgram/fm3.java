package org.telegram.ui.Opexgram;
import android.view.ActionProvider;

public final class fm3 implements ActionProvider.VisibilityListener {
    public final ActionProvider a;
    public zd7 b;

    public fm3(im3 im3Var, ActionProvider actionProvider) {
        this.a = actionProvider;
    }

    @Override // android.view.ActionProvider.VisibilityListener
    public final void onActionProviderVisibilityChanged(boolean z) {
        zd7 zd7Var = this.b;
        if (zd7Var != null) {
            zl3 zl3Var = ((em3) zd7Var.a).n;
            zl3Var.h = true;
            zl3Var.p(true);
        }
    }
}
