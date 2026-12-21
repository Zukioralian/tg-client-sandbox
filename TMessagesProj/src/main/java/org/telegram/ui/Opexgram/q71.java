package org.telegram.ui.Opexgram;
import java.util.List;

public final class q71 extends kg6 {
    public final long e;
    public final long f;
    public final long g;
    public final int h;
    public final long i;
    public final long j;
    public final long k;
    public final j71 l;
    public final zd3 m;
    public final td3 n;

    public q71(long j, long j2, long j3, int i, long j4, long j5, long j6, j71 j71Var, zd3 zd3Var, td3 td3Var) {
        wy8.p(j71Var.d == (td3Var != null));
        this.e = j;
        this.f = j2;
        this.g = j3;
        this.h = i;
        this.i = j4;
        this.j = j5;
        this.k = j6;
        this.l = j71Var;
        this.m = zd3Var;
        this.n = td3Var;
    }

    @Override // kg6
    public final int b(Object obj) {
        int intValue;
        if ((obj instanceof Integer) && (intValue = ((Integer) obj).intValue() - this.h) >= 0 && intValue < h()) {
            return intValue;
        }
        return -1;
    }

    @Override // kg6
    public final hg6 f(int i, hg6 hg6Var, boolean z) {
        String str;
        Integer num;
        wy8.j(i, h());
        j71 j71Var = this.l;
        if (z) {
            str = j71Var.b(i).a;
            num = Integer.valueOf(this.h + i);
        } else {
            str = null;
            num = null;
        }
        long d = j71Var.d(i);
        long T = et6.T(j71Var.b(i).b - j71Var.b(0).b) - this.i;
        t6 t6Var = t6.c;
        hg6Var.h(str, num, 0, d, T, false);
        return hg6Var;
    }

    @Override // kg6
    public final int h() {
        return this.l.l.size();
    }

    @Override // kg6
    public final Object l(int i) {
        wy8.j(i, h());
        return Integer.valueOf(this.h + i);
    }

    @Override // kg6
    public final jg6 m(int i, jg6 jg6Var, long j) {
        boolean z;
        long j2;
        boolean z2;
        long j3;
        t71 c;
        wy8.j(i, 1);
        j71 j71Var = this.l;
        boolean z3 = j71Var.d;
        long j4 = this.k;
        if (z3 && j71Var.e != -9223372036854775807L && j71Var.b == -9223372036854775807L) {
            long j5 = 0;
            if (j > 0) {
                j4 += j;
                if (j4 > this.j) {
                    z = true;
                    z2 = false;
                    j4 = -9223372036854775807L;
                    j2 = -9223372036854775807L;
                    jg6Var.b(jg6.p, this.m, j71Var, this.e, this.f, this.g, true, (j71Var.d || j71Var.e == j2 || j71Var.b != j2) ? z2 : z, this.n, j4, this.j, 0, h() - 1, this.i);
                    return jg6Var;
                }
            }
            long j6 = this.i + j4;
            long d = j71Var.d(0);
            int i2 = 0;
            while (i2 < j71Var.l.size() - 1 && j6 >= d) {
                j6 -= d;
                i2++;
                d = j71Var.d(i2);
            }
            tu4 b = j71Var.b(i2);
            List list = b.c;
            z = true;
            int size = list.size();
            j2 = -9223372036854775807L;
            int i3 = 0;
            while (true) {
                if (i3 >= size) {
                    j3 = j5;
                    i3 = -1;
                    break;
                }
                j3 = j5;
                if (((u6) list.get(i3)).b == 2) {
                    break;
                }
                i3++;
                j5 = j3;
            }
            if (i3 != -1 && (c = ((xc5) ((u6) b.c.get(i3)).c.get(0)).c()) != null && c.H(d) != j3) {
                j4 = (c.b(c.x(j6, d)) + j4) - j6;
            }
        } else {
            z = true;
            j2 = -9223372036854775807L;
        }
        z2 = false;
        jg6Var.b(jg6.p, this.m, j71Var, this.e, this.f, this.g, true, (j71Var.d || j71Var.e == j2 || j71Var.b != j2) ? z2 : z, this.n, j4, this.j, 0, h() - 1, this.i);
        return jg6Var;
    }
}
