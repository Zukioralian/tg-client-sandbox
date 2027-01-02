package org.telegram.ui.Opexgram;
import java.io.EOFException;

public final class y44 {
    public short a;
    public long b;
    public short c;
    public int d;
    public int e;
    public final int[] f = new int[255];
    public final sr4 g = new sr4(255);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v7, types: [int, short] */
    /* JADX WARN: Type inference failed for: r2v9, types: [int, short] */
    public final boolean a(ys1 ys1Var, boolean z) {
        try {
        boolean z2;
        boolean z3;
        this.a = (short) 0;
        this.b = 0L;
        this.c = (short) 0;
        this.d = 0;
        this.e = 0;
        sr4 sr4Var = this.g;
        sr4Var.K(27);
        try {
            z2 = ys1Var.f(sr4Var.a, 0, 27, z);
        } catch (EOFException e) {
            if (!z) {
                throw e;
            }
            z2 = false;
        }
        if (z2 && sr4Var.C() == 1332176723) {
            if (sr4Var.A() == 0) {
                this.a = (short) (sr4Var.A());
                this.b = sr4Var.p();
                sr4Var.r();
                sr4Var.r();
                sr4Var.r();
                int A = sr4Var.A();
                this.c = (short) (A);
                this.d = A + 27;
                sr4Var.K(A);
                try {
                    z3 = ys1Var.f(sr4Var.a, 0, this.c, z);
                } catch (EOFException e2) {
                    if (!z) {
                        throw e2;
                    }
                    z3 = false;
                }
                if (z3) {
                    for (int i = 0; i < this.c; i++) {
                        int A2 = sr4Var.A();
                        this.f[i] = A2;
                        this.e += A2;
                    }
                    return true;
                }
            } else if (!z) {
                throw wr4.d("unsupported bit stream revision");
            }
        }
        return false;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public final boolean b(ys1 ys1Var, long j) {
        try {
        boolean z;
        wy8.g(ys1Var.getPosition() == ys1Var.g());
        sr4 sr4Var = this.g;
        sr4Var.K(4);
        while (true) {
            if (j != -1 && ys1Var.getPosition() + 4 >= j) {
                break;
            }
            try {
                z = ys1Var.f(sr4Var.a, 0, 4, true);
            } catch (EOFException unused) {
                z = false;
            }
            if (!z) {
                break;
            }
            sr4Var.N(0);
            if (sr4Var.C() == 1332176723) {
                ys1Var.j();
                return true;
            }
            ys1Var.k(1);
        }
        do {
            if (j != -1 && ys1Var.getPosition() >= j) {
                break;
            }
        } while (ys1Var.skip(1) != -1);
        return false;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}
}
