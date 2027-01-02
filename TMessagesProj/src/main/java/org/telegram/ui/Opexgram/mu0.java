package org.telegram.ui.Opexgram;

public final class mu0 extends f12 {
    public final long f;
    public final long g;
    public final long h;
    public final boolean i;

    public mu0(kg6 kg6Var, long j, long j2, boolean z) {
        super(kg6Var);
        try {
        if (j2 != Long.MIN_VALUE && j2 < j) {
            throw new nu0(2, j, j2);
        }
        boolean z2 = false;
        if (kg6Var.h() != 1) {
            throw new nu0(0);
        }
        jg6 m = kg6Var.m(0, new jg6(), 0L);
        long max = Math.max(0L, j);
        if (!z && !m.j && max != 0 && !m.g) {
            throw new nu0(1);
        }
        long max2 = j2 == Long.MIN_VALUE ? m.l : Math.max(0L, j2);
        long j3 = m.l;
        if (j3 != -9223372036854775807L) {
            max2 = max2 > j3 ? j3 : max2;
            if (max > max2) {
                max = max2;
            }
        }
        this.f = max;
        this.g = max2;
        this.h = max2 != -9223372036854775807L ? max2 - max : -9223372036854775807L;
        if (m.h && (max2 == -9223372036854775807L || (j3 != -9223372036854775807L && max2 == j3))) {
            z2 = true;
        }
        this.i = z2;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    @Override // f12, kg6
    public final hg6 f(int i, hg6 hg6Var, boolean z) {
        this.e.f(0, hg6Var, z);
        long j = hg6Var.e - this.f;
        long j2 = this.h;
        long j3 = j2 != -9223372036854775807L ? j2 - j : -9223372036854775807L;
        Object obj = hg6Var.a;
        Object obj2 = hg6Var.b;
        t6 t6Var = t6.c;
        hg6Var.h(obj, obj2, 0, j3, j, hg6Var.f);
        return hg6Var;
    }

    @Override // f12, kg6
    public final jg6 m(int i, jg6 jg6Var, long j) {
        this.e.m(0, jg6Var, 0L);
        long j2 = jg6Var.o;
        long j3 = this.f;
        jg6Var.o = j2 + j3;
        jg6Var.l = this.h;
        jg6Var.h = this.i;
        long j4 = jg6Var.k;
        if (j4 != -9223372036854775807L) {
            long max = Math.max(j4, j3);
            jg6Var.k = max;
            long j5 = this.g;
            if (j5 != -9223372036854775807L) {
                max = Math.min(max, j5);
            }
            jg6Var.k = max - j3;
        }
        long i0 = et6.i0(j3);
        long j6 = jg6Var.d;
        if (j6 != -9223372036854775807L) {
            jg6Var.d = j6 + i0;
        }
        long j7 = jg6Var.e;
        if (j7 != -9223372036854775807L) {
            jg6Var.e = j7 + i0;
        }
        return jg6Var;
    }
}
