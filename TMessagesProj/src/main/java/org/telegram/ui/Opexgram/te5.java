package org.telegram.ui.Opexgram;

public final class te5 extends mo2 {
    public final no2 e;

    public te5(no2 no2Var) {
        this.e = no2Var;
    }

    @Override // mo2
    public final boolean k() {
        return false;
    }

    @Override // mo2
    public final void l(Throwable th) {
        Object v = j().v();
        boolean z = v instanceof ux0;
        no2 no2Var = this.e;
        if (z) {
            no2Var.resumeWith(a09.a(((ux0) v).a));
        } else {
            no2Var.resumeWith(zj7.a(v));
        }
    }
}
