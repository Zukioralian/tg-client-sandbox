package org.telegram.ui.Opexgram;

public final class ey3 implements a90, e07 {
    public final c90 a;
    public final /* synthetic */ fy3 b;

    public ey3(fy3 fy3Var, c90 c90Var) {
        this.b = fy3Var;
        this.a = c90Var;
    }

    @Override // e07
    public final void a(sm5 sm5Var, int i) {
        this.a.a(sm5Var, i);
    }

    @Override // a90
    public final j01 b(Object obj, l42 l42Var) {
        fy3 fy3Var = this.b;
        b90 b90Var = new b90(fy3Var, this);
        j01 E = this.a.E((kr6) obj, b90Var);
        if (E != null) {
            fy3.h.set(fy3Var, null);
        }
        return E;
    }

    @Override // a90
    public final void e(Object obj) {
        this.a.e(obj);
    }

    @Override // j21
    public final t21 getContext() {
        return this.a.e;
    }

    @Override // j21
    public final void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}
