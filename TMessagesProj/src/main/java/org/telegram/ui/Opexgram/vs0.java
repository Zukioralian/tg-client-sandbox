package org.telegram.ui.Opexgram;

public final class vs0 extends mo2 implements us0 {
    public final ys0 e;

    public vs0(ys0 ys0Var) {
        this.e = ys0Var;
    }

    @Override // us0
    public final boolean a(Throwable th) {
        return j().m(th);
    }

    @Override // us0
    public final io2 getParent() {
        return j();
    }

    @Override // mo2
    public final boolean k() {
        return true;
    }

    @Override // mo2
    public final void l(Throwable th) {
        ((wo2) this.e).i(j());
    }
}
