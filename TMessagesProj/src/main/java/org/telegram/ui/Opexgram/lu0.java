package org.telegram.ui.Opexgram;

public final class lu0 implements re3, qe3 {
    public final re3 a;
    public qe3 b;
    public ku0[] c = new ku0[0];
    public long d;
    public boolean e;
    public boolean f;
    public long h;
    public long l;
    public long n;
    public nu0 p;

    public lu0(re3 re3Var, boolean z, long j, long j2, int i) {
        this.a = re3Var;
        this.d = z ? j : -9223372036854775807L;
        this.h = -9223372036854775807L;
        this.l = j;
        this.n = j2;
    }

    @Override // qe3
    public final void a(re3 re3Var) {
        if (this.p != null) {
            return;
        }
        qe3 qe3Var = this.b;
        qe3Var.getClass();
        qe3Var.a(this);
    }

    @Override // zq5
    public final void b(ar5 ar5Var) {
        qe3 qe3Var = this.b;
        qe3Var.getClass();
        qe3Var.b(this);
    }

    public final boolean c() {
        return (this.d == -9223372036854775807L || this.e) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x007c, code lost:

        if (r4 == false) goto L34;
     */
    @Override // re3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long d(is1[] is1VarArr, boolean[] zArr, ij5[] ij5VarArr, boolean[] zArr2, long j) {
        boolean z;
        is1 is1Var;
        this.c = new ku0[ij5VarArr.length];
        ij5[] ij5VarArr2 = new ij5[ij5VarArr.length];
        int i = 0;
        while (true) {
            ij5 ij5Var = null;
            if (i >= ij5VarArr.length) {
                break;
            }
            ku0[] ku0VarArr = this.c;
            ku0 ku0Var = (ku0) ij5VarArr[i];
            ku0VarArr[i] = ku0Var;
            if (ku0Var != null) {
                ij5Var = ku0Var.a;
            }
            ij5VarArr2[i] = ij5Var;
            i++;
        }
        long d = this.a.d(is1VarArr, zArr, ij5VarArr2, zArr2, j);
        long j2 = this.n;
        long max = Math.max(d, j);
        if (j2 != Long.MIN_VALUE) {
            max = Math.min(max, j2);
        }
        int i2 = 0;
        boolean z2 = false;
        while (true) {
            boolean z3 = true;
            if (i2 >= ij5VarArr.length) {
                break;
            }
            ij5 ij5Var2 = ij5VarArr2[i2];
            ku0[] ku0VarArr2 = this.c;
            if (ij5Var2 == null) {
                ku0VarArr2[i2] = null;
            } else {
                ku0 ku0Var2 = ku0VarArr2[i2];
                if (ku0Var2 == null || ku0Var2.a != ij5Var2) {
                    if (c()) {
                        if (d < j) {
                            z = true;
                        } else if (d == 0 || (is1Var = is1VarArr[i2]) == null) {
                            z = false;
                        } else {
                            t02 m = is1Var.m();
                            z = !ev3.a(m.t, m.l);
                        }
                    }
                    z3 = false;
                    ku0[] ku0VarArr3 = this.c;
                    ij5 ij5Var3 = ij5VarArr2[i2];
                    ij5Var3.getClass();
                    ku0VarArr3[i2] = new ku0(this, ij5Var3, z3);
                    z2 |= z3;
                }
            }
            ij5VarArr[i2] = this.c[i2];
            i2++;
        }
        this.d = z2 ? max : -9223372036854775807L;
        if (this.f) {
            this.e = true;
        }
        return max;
    }

    @Override // re3
    public final void e() {
        this.f = true;
        this.a.e();
    }

    @Override // ar5
    public final long g() {
        long g = this.a.g();
        if (g != Long.MIN_VALUE) {
            long j = this.n;
            if (j == Long.MIN_VALUE || g < j) {
                return g;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // re3
    public final long h(long j, mm5 mm5Var) {
        long j2 = this.l;
        if (j == j2) {
            return j2;
        }
        long j3 = et6.j(mm5Var.a, 0L, j - j2);
        long j4 = mm5Var.b;
        long j5 = this.n;
        long j6 = et6.j(j4, 0L, j5 == Long.MIN_VALUE ? Long.MAX_VALUE : j5 - j);
        if (j3 != mm5Var.a || j6 != mm5Var.b) {
            mm5Var = new mm5(j3, j6);
        }
        return this.a.h(j, mm5Var);
    }

    @Override // re3
    public final void i() {
        try {
        nu0 nu0Var = this.p;
        if (nu0Var != null) {
            throw nu0Var;
        }
        this.a.i();

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // ar5
    public final boolean isLoading() {
        return this.a.isLoading();
    }

    @Override // re3
    public final long k(long j) {
        this.d = -9223372036854775807L;
        for (ku0 ku0Var : this.c) {
            if (ku0Var != null) {
                ku0Var.c = false;
            }
        }
        long k = this.a.k(j);
        long j2 = this.l;
        long j3 = this.n;
        long max = Math.max(k, j2);
        return j3 != Long.MIN_VALUE ? Math.min(max, j3) : max;
    }

    @Override // re3
    public final void l(long j) {
        this.a.l(j);
    }

    @Override // re3
    public final long o() {
        if (c()) {
            this.e = true;
            long j = this.d;
            this.d = -9223372036854775807L;
            this.h = j;
            long o = o();
            return o != -9223372036854775807L ? o : j;
        }
        long o2 = this.a.o();
        if (o2 != -9223372036854775807L) {
            long j2 = this.l;
            long j3 = this.n;
            long max = Math.max(o2, j2);
            if (j3 != Long.MIN_VALUE) {
                max = Math.min(max, j3);
            }
            if (max != this.h) {
                this.h = max;
                return max;
            }
        }
        return -9223372036854775807L;
    }

    @Override // re3
    public final void q(qe3 qe3Var, long j) {
        this.b = qe3Var;
        this.a.q(this, j);
    }

    @Override // re3
    public final cm6 r() {
        return this.a.r();
    }

    @Override // ar5
    public final boolean s(zy2 zy2Var) {
        return this.a.s(zy2Var);
    }

    @Override // ar5
    public final long t() {
        long t = this.a.t();
        if (t != Long.MIN_VALUE) {
            long j = this.n;
            if (j == Long.MIN_VALUE || t < j) {
                return t;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // ar5
    public final void u(long j) {
        this.a.u(j);
    }
}
