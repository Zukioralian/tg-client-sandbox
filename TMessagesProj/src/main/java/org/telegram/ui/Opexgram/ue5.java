package org.telegram.ui.Opexgram;

public final class ue5 extends mo2 {
    public final c90 e;

    public ue5(c90 c90Var) {
        this.e = c90Var;
    }

    @Override // mo2
    public final boolean k() {
        return false;
    }

    @Override // mo2
    public final void l(Throwable th) {
        this.e.resumeWith(kr6.a);
    }
}
