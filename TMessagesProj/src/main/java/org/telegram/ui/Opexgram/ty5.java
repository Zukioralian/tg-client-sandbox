package org.telegram.ui.Opexgram;

public final class ty5 implements j21, d31 {
    public final j21 a;
    public final t21 b;

    public ty5(j21 j21Var, t21 t21Var) {
        this.a = j21Var;
        this.b = t21Var;
    }

    @Override // d31
    public final d31 getCallerFrame() {
        j21 j21Var = this.a;
        if (j21Var instanceof d31) {
            return (d31) j21Var;
        }
        return null;
    }

    @Override // j21
    public final t21 getContext() {
        return this.b;
    }

    @Override // j21
    public final void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}
