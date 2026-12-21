package org.telegram.ui.Opexgram;

public final class tu implements su {
    public final /* synthetic */ zu5 a;

    public tu(zu5 zu5Var) {
        this.a = zu5Var;
    }

    @Override // su
    public final void a(sz0 sz0Var) {
        boolean c = sz0Var.c();
        zu5 zu5Var = this.a;
        if (c) {
            zu5Var.j(null, zu5Var.E);
            return;
        }
        k95 k95Var = zu5Var.u;
        if (k95Var != null) {
            ((m82) k95Var.b).onConnectionFailed(sz0Var);
        }
    }
}
