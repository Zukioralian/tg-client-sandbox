package org.telegram.ui.Opexgram;

public final class ib1 {
    public final l50 a;
    public final xc5 b;
    public final fv c;
    public final t71 d;
    public final long e;
    public final long f;

    public ib1(long j, xc5 xc5Var, fv fvVar, l50 l50Var, long j2, t71 t71Var) {
        this.e = j;
        this.b = xc5Var;
        this.c = fvVar;
        this.f = j2;
        this.a = l50Var;
        this.d = t71Var;
    }

    public final ib1 a(long j, xc5 xc5Var) throws rv {
        long x;
        t71 c = this.b.c();
        t71 c2 = xc5Var.c();
        if (c == null || c2 == null || !c.D() || c.H(j) == 0 || c2.H(j) == 0) {
            return new ib1(j, xc5Var, this.c, this.a, this.f, c2);
        }
        long H = c.H(j);
        long E = c.E();
        long b = c.b(E);
        long j2 = H + E;
        long j3 = j2 - 1;
        long i = c.i(j3, j) + c.b(j3);
        long E2 = c2.E();
        long b2 = c2.b(E2);
        long j4 = this.f;
        if (i == b2) {
            x = (j2 - E2) + j4;
        } else {
            if (i < b2) {
                throw new rv();
            }
            x = b2 < b ? j4 - (c2.x(b, j) - E) : (c.x(b2, j) - E2) + j4;
        }
        return new ib1(j, xc5Var, this.c, this.a, x, c2);
    }

    public final long b(long j) {
        t71 t71Var = this.d;
        t71Var.getClass();
        long j2 = this.e;
        long n = t71Var.n(j2, j) + this.f;
        t71Var.getClass();
        return (t71Var.I(j2, j) + n) - 1;
    }

    public final long c() {
        t71 t71Var = this.d;
        t71Var.getClass();
        return t71Var.H(this.e);
    }

    public final long d(long j) {
        long e = e(j);
        t71 t71Var = this.d;
        t71Var.getClass();
        return t71Var.i(j - this.f, this.e) + e;
    }

    public final long e(long j) {
        t71 t71Var = this.d;
        t71Var.getClass();
        return t71Var.b(j - this.f);
    }

    public final boolean f(long j, long j2) {
        t71 t71Var = this.d;
        t71Var.getClass();
        return t71Var.D() || j2 == -9223372036854775807L || d(j) <= j2;
    }
}
