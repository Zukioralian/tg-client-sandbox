package org.telegram.ui.Opexgram;

public final class l37 {
    public final int a;
    public final long b;

    public l37(int i, long j) {
        this.a = i;
        this.b = j;
    }

    public static l37 a(ys1 ys1Var, sr4 sr4Var) {
        try {
        ys1Var.a(0, 8, sr4Var.a);
        sr4Var.N(0);
        return new l37(sr4Var.m(), sr4Var.r());

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}
}
