package org.telegram.ui.Opexgram;

public class mk5 extends z0 implements d31 {
    public final j21 e;

    public mk5(j21 j21Var, t21 t21Var) {
        super(t21Var, true);
        this.e = j21Var;
    }

    @Override // wo2
    public final boolean A() {
        return true;
    }

    @Override // wo2
    public void f(Object obj) {
        wi7.a(tr8.a(this.e), l08.a(obj));
    }

    @Override // wo2
    public void g(Object obj) {
        this.e.resumeWith(l08.a(obj));
    }

    @Override // d31
    public final d31 getCallerFrame() {
        j21 j21Var = this.e;
        if (j21Var instanceof d31) {
            return (d31) j21Var;
        }
        return null;
    }
}
