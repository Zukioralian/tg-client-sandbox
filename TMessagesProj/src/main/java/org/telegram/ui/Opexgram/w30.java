package org.telegram.ui.Opexgram;

public final class w30 implements u30 {
    public final sr4 a;
    public final int b;
    public final int c;
    public int d;
    public short e;

    public w30(bx3 bx3Var) {
        sr4 sr4Var = bx3Var.c;
        this.a = sr4Var;
        sr4Var.N(12);
        this.c = sr4Var.E() & 255;
        this.b = sr4Var.E();
    }

    @Override // u30
    public final int a() {
        return -1;
    }

    @Override // u30
    public final int b() {
        return this.b;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [int, short] */
    @Override // u30
    public final int c() {
        sr4 sr4Var = this.a;
        int i = this.c;
        if (i == 8) {
            return sr4Var.A();
        }
        if (i == 16) {
            return sr4Var.H();
        }
        int i2 = this.d;
        this.d = i2 + 1;
        if (i2 % 2 != 0) {
            return this.e & 15;
        }
        int A = sr4Var.A();
        this.e = (short) (A);
        return (A & 240) >> 4;
    }
}
