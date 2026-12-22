package org.telegram.ui.Opexgram;
import java.util.List;

public final class sy0 implements ar5 {
    public final ar5 a;
    public final sj2 b;

    public sy0(ar5 ar5Var, List list) {
        this.a = ar5Var;
        this.b = sj2.q(list);
    }

    @Override // ar5
    public final long g() {
        return this.a.g();
    }

    @Override // ar5
    public final boolean isLoading() {
        return this.a.isLoading();
    }

    @Override // ar5
    public final boolean s(zy2 zy2Var) {
        return this.a.s(zy2Var);
    }

    @Override // ar5
    public final long t() {
        return this.a.t();
    }

    @Override // ar5
    public final void u(long j) {
        this.a.u(j);
    }
}
