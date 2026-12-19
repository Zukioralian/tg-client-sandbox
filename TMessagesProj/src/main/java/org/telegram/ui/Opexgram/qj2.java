package org.telegram.ui.Opexgram;

public final class qj2 extends r1 {
    public final sj2 d;

    public qj2(sj2 sj2Var, int i) {
        super(sj2Var.size(), i);
        this.d = sj2Var;
    }

    @Override // r1
    public final Object a(int i) {
        return this.d.get(i);
    }
}
