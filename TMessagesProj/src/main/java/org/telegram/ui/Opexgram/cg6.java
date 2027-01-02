package org.telegram.ui.Opexgram;

public final class cg6 implements re3, qe3 {
    public final re3 a;
    public final long b;
    public qe3 c;

    public cg6(re3 re3Var, long j) {
        this.a = re3Var;
        this.b = j;
    }

    @Override // qe3
    public final void a(re3 re3Var) {
        qe3 qe3Var = this.c;
        qe3Var.getClass();
        qe3Var.a(this);
    }

    @Override // zq5
    public final void b(ar5 ar5Var) {
        qe3 qe3Var = this.c;
        qe3Var.getClass();
        qe3Var.b(this);
    }

    @Override // re3
    public final long d(is1[] is1VarArr, boolean[] zArr, ij5[] ij5VarArr, boolean[] zArr2, long j) {
        ij5[] ij5VarArr2 = new ij5[ij5VarArr.length];
        int i = 0;
        while (true) {
            ij5 ij5Var = null;
            if (i >= ij5VarArr.length) {
                break;
            }
            bg6 bg6Var = (bg6) ij5VarArr[i];
            if (bg6Var != null) {
                ij5Var = bg6Var.a;
            }
            ij5VarArr2[i] = ij5Var;
            i++;
        }
        re3 re3Var = this.a;
        long j2 = this.b;
        long d = re3Var.d(is1VarArr, zArr, ij5VarArr2, zArr2, j - j2);
        for (int i2 = 0; i2 < ij5VarArr.length; i2++) {
            ij5 ij5Var2 = ij5VarArr2[i2];
            if (ij5Var2 == null) {
                ij5VarArr[i2] = null;
            } else {
                ij5 ij5Var3 = ij5VarArr[i2];
                if (ij5Var3 == null || ((bg6) ij5Var3).a != ij5Var2) {
                    ij5VarArr[i2] = new bg6(ij5Var2, j2);
                }
            }
        }
        return d + j2;
    }

    @Override // re3
    public final void e() {
        String str = et6.a;
        this.a.e();
    }

    @Override // ar5
    public final long g() {
        long g = this.a.g();
        if (g == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return g + this.b;
    }

    @Override // re3
    public final long h(long j, mm5 mm5Var) {
        long j2 = this.b;
        return this.a.h(j - j2, mm5Var) + j2;
    }

    @Override // re3
    public final void i() {
        try {
        this.a.i();

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // ar5
    public final boolean isLoading() {
        return this.a.isLoading();
    }

    @Override // re3
    public final long k(long j) {
        long j2 = this.b;
        return this.a.k(j - j2) + j2;
    }

    @Override // re3
    public final void l(long j) {
        this.a.l(j - this.b);
    }

    @Override // re3
    public final long o() {
        long o = this.a.o();
        if (o == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return o + this.b;
    }

    @Override // re3
    public final void q(qe3 qe3Var, long j) {
        this.c = qe3Var;
        this.a.q(this, j - this.b);
    }

    @Override // re3
    public final cm6 r() {
        return this.a.r();
    }

    @Override // ar5
    public final boolean s(zy2 zy2Var) {
        yy2 yy2Var = new yy2();
        long j = zy2Var.a;
        yy2Var.b = zy2Var.b;
        yy2Var.c = zy2Var.c;
        yy2Var.a = j - this.b;
        return this.a.s(new zy2(yy2Var));
    }

    @Override // ar5
    public final long t() {
        long t = this.a.t();
        if (t == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return t + this.b;
    }

    @Override // ar5
    public final void u(long j) {
        this.a.u(j - this.b);
    }
}
