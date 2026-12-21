package org.telegram.ui.Opexgram;

public final class ge1 implements Comparable {
    public final boolean a;
    public final boolean b;

    public ge1(t02 t02Var, int i) {
        this.a = (t02Var.e & 1) != 0;
        this.b = of4.b(i, false);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        ge1 ge1Var = (ge1) obj;
        return nx0.a.c(this.b, ge1Var.b).c(this.a, ge1Var.a).e();
    }
}
