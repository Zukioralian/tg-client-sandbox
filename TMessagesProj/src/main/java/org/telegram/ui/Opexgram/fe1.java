package org.telegram.ui.Opexgram;

public final class fe1 extends le1 implements Comparable {
    public final int e;
    public final int f;

    public fe1(int i, bm6 bm6Var, int i2, ie1 ie1Var, int i3) {
        super(i, bm6Var, i2);
        int i4;
        this.e = of4.b(i3, ie1Var.B0) ? 1 : 0;
        t02 t02Var = this.d;
        int i5 = t02Var.A;
        int i6 = -1;
        if (i5 != -1 && (i4 = t02Var.B) != -1) {
            i6 = i5 * i4;
        }
        this.f = i6;
    }

    @Override // le1
    public final int a() {
        return this.e;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.f, ((fe1) obj).f);
    }
}
