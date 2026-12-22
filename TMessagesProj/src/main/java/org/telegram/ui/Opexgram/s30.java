package org.telegram.ui.Opexgram;

public final class s30 {
    public final int a;
    public int b;
    public int c;
    public long d;
    public final boolean e;
    public final sr4 f;
    public final sr4 g;
    public int h;
    public int i;

    public s30(sr4 sr4Var, sr4 sr4Var2, boolean z) {
        this.g = sr4Var;
        this.f = sr4Var2;
        this.e = z;
        sr4Var2.N(12);
        this.a = sr4Var2.E();
        sr4Var.N(12);
        this.i = sr4Var.E();
        gn8.a("first_chunk must be 1", sr4Var.m() == 1);
        this.b = -1;
    }

    public final boolean a() {
        int i = this.b + 1;
        this.b = i;
        if (i == this.a) {
            return false;
        }
        boolean z = this.e;
        sr4 sr4Var = this.f;
        this.d = z ? sr4Var.G() : sr4Var.C();
        if (this.b == this.h) {
            sr4 sr4Var2 = this.g;
            this.c = sr4Var2.E();
            sr4Var2.O(4);
            int i2 = this.i - 1;
            this.i = i2;
            this.h = i2 > 0 ? sr4Var2.E() - 1 : -1;
        }
        return true;
    }
}
