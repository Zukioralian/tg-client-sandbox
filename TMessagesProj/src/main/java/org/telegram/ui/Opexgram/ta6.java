package org.telegram.ui.Opexgram;
import java.util.List;

public abstract class ta6 extends na1 implements ma6 {
    public ma6 a;
    public long b;

    @Override // na1, i40
    public final void clear() {
        super.clear();
        this.a = null;
    }

    @Override // ma6
    public final int e(long j) {
        ma6 ma6Var = this.a;
        ma6Var.getClass();
        return ma6Var.e(j - this.b);
    }

    @Override // ma6
    public final long m(int i) {
        ma6 ma6Var = this.a;
        ma6Var.getClass();
        return ma6Var.m(i) + this.b;
    }

    @Override // ma6
    public final List s(long j) {
        ma6 ma6Var = this.a;
        ma6Var.getClass();
        return ma6Var.s(j - this.b);
    }

    @Override // ma6
    public final int v() {
        ma6 ma6Var = this.a;
        ma6Var.getClass();
        return ma6Var.v();
    }
}
