package org.telegram.ui.Opexgram;

public final class fk1 extends mo2 {
    public final ek1 e;

    public fk1(ek1 ek1Var) {
        this.e = ek1Var;
    }

    @Override // mo2
    public final boolean k() {
        return false;
    }

    @Override // mo2
    public final void l(Throwable th) {
        this.e.dispose();
    }
}
