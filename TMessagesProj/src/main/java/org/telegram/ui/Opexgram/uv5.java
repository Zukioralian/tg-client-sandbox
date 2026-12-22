package org.telegram.ui.Opexgram;
import android.net.Uri;

public final class uv5 extends kg6 {
    public static final Object r = new Object();
    public final long e;
    public final long f;
    public final long g = -9223372036854775807L;
    public final long h;
    public final long i;
    public final long j;
    public final long k;
    public final boolean l;
    public final boolean m;
    public final boolean n;
    public final cp9 o;
    public final zd3 p;
    public final td3 q;

    static {
        md3 md3Var = new md3();
        md3Var.a = "SinglePeriodTimeline";
        md3Var.b = Uri.EMPTY;
        md3Var.a();
    }

    public uv5(long j, long j2, long j3, long j4, long j5, long j6, boolean z, boolean z2, boolean z3, cp9 cp9Var, zd3 zd3Var, td3 td3Var) {
        this.e = j;
        this.f = j2;
        this.h = j3;
        this.i = j4;
        this.j = j5;
        this.k = j6;
        this.l = z;
        this.m = z2;
        this.n = z3;
        this.o = cp9Var;
        zd3Var.getClass();
        this.p = zd3Var;
        this.q = td3Var;
    }

    @Override // kg6
    public final int b(Object obj) {
        return r != obj ? -1 : 0;
    }

    @Override // kg6
    public final hg6 f(int i, hg6 hg6Var, boolean z) {
        wy8.j(i, 1);
        Object obj = z ? r : null;
        long j = -this.j;
        t6 t6Var = t6.c;
        hg6Var.h(null, obj, 0, this.h, j, false);
        return hg6Var;
    }

    @Override // kg6
    public final int h() {
        return 1;
    }

    @Override // kg6
    public final Object l(int i) {
        wy8.j(i, 1);
        return r;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0027, code lost:
    
        if (r1 > r3) goto L12;
     */
    @Override // kg6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final jg6 m(int i, jg6 jg6Var, long j) {
        long j2;
        wy8.j(i, 1);
        long j3 = this.k;
        boolean z = this.m;
        if (z && !this.n && j != 0) {
            long j4 = this.i;
            if (j4 != -9223372036854775807L) {
                j3 += j;
            }
            j2 = -9223372036854775807L;
            jg6Var.b(jg6.p, this.p, this.o, this.e, this.f, this.g, this.l, z, this.q, j2, this.i, 0, 0, this.j);
            return jg6Var;
        }
        j2 = j3;
        jg6Var.b(jg6.p, this.p, this.o, this.e, this.f, this.g, this.l, z, this.q, j2, this.i, 0, 0, this.j);
        return jg6Var;
    }

    @Override // kg6
    public final int o() {
        return 1;
    }
}
