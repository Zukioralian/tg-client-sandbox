package org.telegram.ui.Opexgram;
import android.os.SystemClock;
import java.util.List;

public final class ix4 {
    public static final uk3 u = new uk3(new Object());
    public final kg6 a;
    public final uk3 b;
    public final long c;
    public final long d;
    public final int e;
    public final gr1 f;
    public final boolean g;
    public final cm6 h;
    public final lm6 i;
    public final List j;
    public final uk3 k;
    public final boolean l;
    public final int m;
    public final int n;
    public final jx4 o;
    public final boolean p;
    public volatile long q;
    public volatile long r;
    public volatile long s;
    public volatile long t;

    public ix4(kg6 kg6Var, uk3 uk3Var, long j, long j2, int i, gr1 gr1Var, boolean z, cm6 cm6Var, lm6 lm6Var, List list, uk3 uk3Var2, boolean z2, int i2, int i3, jx4 jx4Var, long j3, long j4, long j5, long j6, boolean z3) {
        this.a = kg6Var;
        this.b = uk3Var;
        this.c = j;
        this.d = j2;
        this.e = i;
        this.f = gr1Var;
        this.g = z;
        this.h = cm6Var;
        this.i = lm6Var;
        this.j = list;
        this.k = uk3Var2;
        this.l = z2;
        this.m = i2;
        this.n = i3;
        this.o = jx4Var;
        this.q = j3;
        this.r = j4;
        this.s = j5;
        this.t = j6;
        this.p = z3;
    }

    public static ix4 k(lm6 lm6Var) {
        gg6 gg6Var = kg6.a;
        cm6 cm6Var = cm6.d;
        qj2 qj2Var = sj2.b;
        gb5 gb5Var = gb5.e;
        jx4 jx4Var = jx4.d;
        uk3 uk3Var = u;
        return new ix4(gg6Var, uk3Var, -9223372036854775807L, 0L, 1, null, false, cm6Var, lm6Var, gb5Var, uk3Var, false, 1, 0, jx4Var, 0L, 0L, 0L, 0L, false);
    }

    public final ix4 a() {
        return new ix4(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, l(), SystemClock.elapsedRealtime(), this.p);
    }

    public final ix4 b(boolean z) {
        return new ix4(this.a, this.b, this.c, this.d, this.e, this.f, z, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final ix4 c(uk3 uk3Var) {
        return new ix4(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, uk3Var, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final ix4 d(uk3 uk3Var, long j, long j2, long j3, long j4, cm6 cm6Var, lm6 lm6Var, List list) {
        return new ix4(this.a, uk3Var, j2, j3, this.e, this.f, this.g, cm6Var, lm6Var, list, this.k, this.l, this.m, this.n, this.o, this.q, j4, j, SystemClock.elapsedRealtime(), this.p);
    }

    public final ix4 e(int i, int i2, boolean z) {
        return new ix4(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, z, i, i2, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final ix4 f(gr1 gr1Var) {
        return new ix4(this.a, this.b, this.c, this.d, this.e, gr1Var, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final ix4 g(jx4 jx4Var) {
        return new ix4(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, jx4Var, this.q, this.r, this.s, this.t, this.p);
    }

    public final ix4 h(int i) {
        return new ix4(this.a, this.b, this.c, this.d, i, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final ix4 i(boolean z) {
        return new ix4(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, z);
    }

    public final ix4 j(kg6 kg6Var) {
        return new ix4(kg6Var, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final long l() {
        long j;
        long j2;
        if (!m()) {
            return this.s;
        }
        do {
            j = this.t;
            j2 = this.s;
        } while (j != this.t);
        return et6.T(et6.i0(j2) + ((long) ((SystemClock.elapsedRealtime() - j) * this.o.a)));
    }

    public final boolean m() {
        return this.e == 3 && this.l && this.n == 0;
    }
}
