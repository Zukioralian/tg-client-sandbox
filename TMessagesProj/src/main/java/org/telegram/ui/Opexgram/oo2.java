package org.telegram.ui.Opexgram;

public final class oo2 extends mo2 {
    public final wo2 e;
    public final po2 f;
    public final vs0 h;
    public final Object l;

    public oo2(wo2 wo2Var, po2 po2Var, vs0 vs0Var, Object obj) {
        this.e = wo2Var;
        this.f = po2Var;
        this.h = vs0Var;
        this.l = obj;
    }

    @Override // mo2
    public final boolean k() {
        return false;
    }

    @Override // mo2
    public final void l(Throwable th) {
        vs0 vs0Var = this.h;
        vs0 E = wo2.E(vs0Var);
        wo2 wo2Var = this.e;
        po2 po2Var = this.f;
        Object obj = this.l;
        if (E == null || !wo2Var.O(po2Var, E, obj)) {
            po2Var.a.c(new pw2(2), 2);
            vs0 E2 = wo2.E(vs0Var);
            if (E2 == null || !wo2Var.O(po2Var, E2, obj)) {
                wo2Var.f(wo2Var.p(po2Var, obj));
            }
        }
    }
}
