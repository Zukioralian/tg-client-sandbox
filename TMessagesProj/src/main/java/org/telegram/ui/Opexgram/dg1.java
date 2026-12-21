package org.telegram.ui.Opexgram;
import android.view.View;

public final class dg1 extends t12 {
    public final /* synthetic */ j12 a;
    public final /* synthetic */ eg1 b;

    public dg1(eg1 eg1Var, j12 j12Var) {
        this.b = eg1Var;
        this.a = j12Var;
    }

    @Override // t12
    public final View b(int i) {
        j12 j12Var = this.a;
        return j12Var.c() ? j12Var.b(i) : this.b.onFindViewById(i);
    }

    @Override // t12
    public final boolean c() {
        return this.a.c() || this.b.onHasView();
    }
}
