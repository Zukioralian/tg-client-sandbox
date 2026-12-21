package org.telegram.ui.Opexgram;
import android.view.View;

public final class j12 extends t12 {
    public final /* synthetic */ m12 a;

    public j12(m12 m12Var) {
        this.a = m12Var;
    }

    @Override // t12
    public final View b(int i) {
        m12 m12Var = this.a;
        View view = m12Var.mView;
        if (view != null) {
            return view.findViewById(i);
        }
        h12.f(m12Var, " does not have a view", "Fragment ");
        return null;
    }

    @Override // t12
    public final boolean c() {
        return this.a.mView != null;
    }
}
