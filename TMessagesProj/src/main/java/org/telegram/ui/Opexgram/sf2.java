package org.telegram.ui.Opexgram;
import java.util.List;
import java.util.Map;

public final class sf2 extends xf2 {
    public final byte d;
    public final long e;
    public final boolean f;
    public final boolean g;
    public final long h;
    public final boolean i;
    public final int j;
    public final long k;
    public final int l;
    public final long m;
    public final long n;
    public final boolean o;
    public final boolean p;
    public final bl1 q;
    public final sj2 r;
    public final sj2 s;
    public final wj2 t;
    public final long u;
    public final rf2 v;
    public final sj2 w;
    public final pf2 x;

    /* JADX WARN: Multi-variable type inference failed */
    public sf2(int i, String str, List list, long j, boolean z, long j2, boolean z2, int i2, long j3, int i3, long j4, long j5, boolean z3, boolean z4, boolean z5, bl1 bl1Var, List list2, List list3, rf2 rf2Var, Map map, List list4, pf2 pf2Var) {
        super(str, list, z3);
        long j6;
        this.d = (byte) i;
        this.h = j2;
        this.g = z;
        this.i = z2;
        this.j = i2;
        this.k = j3;
        this.l = i3;
        this.m = j4;
        this.n = j5;
        this.o = z4;
        this.p = z5;
        this.q = bl1Var;
        this.r = sj2.q(list2);
        this.s = sj2.q(list3);
        this.t = wj2.a(map);
        this.w = sj2.q(list4);
        this.x = pf2Var;
        if (!list3.isEmpty()) {
            nf2 nf2Var = (nf2) is8.b(list3);
            j6 = nf2Var.e + nf2Var.c;
            this.u = j6;
        } else if (list2.isEmpty()) {
            this.u = 0L;
            j6 = 0;
        } else {
            pf2 pf2Var2 = (pf2) is8.b(list2);
            j6 = pf2Var2.e + pf2Var2.c;
            this.u = j6;
        }
        this.e = j != -9223372036854775807L ? j >= 0 ? Math.min(j6, j) : Math.max(0L, j6 + j) : -9223372036854775807L;
        this.f = j >= 0;
        this.v = rf2Var;
    }

    @Override // rw1
    public final Object a(List list) {
        return this;
    }
}
