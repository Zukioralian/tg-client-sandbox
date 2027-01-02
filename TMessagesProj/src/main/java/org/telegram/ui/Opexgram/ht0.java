package org.telegram.ui.Opexgram;
import android.os.SystemClock;
import java.util.Collections;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

public final class ht0 implements ij5, ar5, ny2, ry2 {
    public long E;
    public long F;
    public int G;
    public zu H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean L;
    public long M;
    public boolean N;
    public final int a;
    public final int[] b;
    public final t02[] c;
    public final boolean[] d;
    public final kb1 e;
    public final n71 f;
    public final gg h;
    public final kf9 l;
    public final di n;
    public final k50 p;
    public final ArrayList r;
    public final List s;
    public final gj5 t;
    public final gj5[] v;
    public final ni3 w;
    public bt0 x;
    public t02 y;
    public n71 z;

    public ht0(int i, int[] iArr, t02[] t02VarArr, kb1 kb1Var, n71 n71Var, di diVar, long j, jl1 jl1Var, gl1 gl1Var, kf9 kf9Var, gg ggVar, boolean z, long j2, ob5 ob5Var) {
        this.a = i;
        this.b = iArr;
        this.c = t02VarArr;
        this.e = kb1Var;
        this.f = n71Var;
        this.h = ggVar;
        this.l = kf9Var;
        this.n = ob5Var != null ? new di((Object) ob5Var, (byte) 2) : new di("ChunkSampleStream");
        this.p = new k50((byte) 1);
        ArrayList arrayList = new ArrayList();
        this.r = arrayList;
        this.s = Collections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.v = new gj5[length];
        this.d = new boolean[length];
        int i2 = length + 1;
        int[] iArr2 = new int[i2];
        gj5[] gj5VarArr = new gj5[i2];
        jl1Var.getClass();
        gj5 gj5Var = new gj5(diVar, jl1Var, gl1Var);
        this.t = gj5Var;
        iArr2[0] = i;
        gj5VarArr[0] = gj5Var;
        int i3 = 0;
        while (i3 < length) {
            gj5 gj5Var2 = new gj5(diVar, null, null);
            this.v[i3] = gj5Var2;
            int i4 = i3 + 1;
            gj5VarArr[i4] = gj5Var2;
            iArr2[i4] = this.b[i3];
            i3 = i4;
        }
        this.w = new ni3((Object) iArr2, (Object) gj5VarArr, (byte) 8);
        this.E = j;
        this.F = j;
        this.M = Long.MIN_VALUE;
        this.I = z;
        if (!z || j2 == -9223372036854775807L) {
            return;
        }
        this.I = false;
        this.J = j2 < j;
    }

    public final boolean A() {
        return ((!this.I && !this.J) || this.N || this.n.H()) ? false : true;
    }

    public final void B() {
        int C = C(this.t.o(), this.G - 1);
        while (true) {
            int i = this.G;
            if (i > C) {
                return;
            }
            this.G = i + 1;
            zu zuVar = (zu) this.r.get(i);
            t02 t02Var = zuVar.d;
            if (!t02Var.equals(this.y)) {
                this.h.g(this.a, t02Var, zuVar.e, zuVar.f, zuVar.h);
            }
            this.y = t02Var;
        }
    }

    public final int C(int i, int i2) {
        ArrayList arrayList;
        do {
            i2++;
            arrayList = this.r;
            if (i2 >= arrayList.size()) {
                return arrayList.size() - 1;
            }
        } while (((zu) arrayList.get(i2)).c(0) <= i);
        return i2 - 1;
    }

    public final void D(n71 n71Var) {
        this.z = n71Var;
        gj5 gj5Var = this.t;
        gj5Var.e();
        dl1 dl1Var = gj5Var.h;
        if (dl1Var != null) {
            dl1Var.c(gj5Var.e);
            gj5Var.h = null;
            gj5Var.g = null;
        }
        for (gj5 gj5Var2 : this.v) {
            gj5Var2.e();
            dl1 dl1Var2 = gj5Var2.h;
            if (dl1Var2 != null) {
                dl1Var2.c(gj5Var2.e);
                gj5Var2.h = null;
                gj5Var2.g = null;
            }
        }
        this.n.Q(this);
    }

    @Override // ij5
    public final int a() {
        if (this.I) {
            return 2;
        }
        return this.J ? 4 : 0;
    }

    @Override // ij5
    public final void b() {
        try {
        di diVar = this.n;
        diVar.b();
        this.t.v();
        if (diVar.L()) {
            return;
        }
        kb1 kb1Var = this.e;
        rv rvVar = kb1Var.l;
        if (rvVar != null) {
            throw rvVar;
        }
        kb1Var.a.b();

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // ry2
    public final void c() {
        gj5 gj5Var = this.t;
        gj5Var.z(true);
        dl1 dl1Var = gj5Var.h;
        if (dl1Var != null) {
            dl1Var.c(gj5Var.e);
            gj5Var.h = null;
            gj5Var.g = null;
        }
        for (gj5 gj5Var2 : this.v) {
            gj5Var2.z(true);
            dl1 dl1Var2 = gj5Var2.h;
            if (dl1Var2 != null) {
                dl1Var2.c(gj5Var2.e);
                gj5Var2.h = null;
                gj5Var2.g = null;
            }
        }
        for (ib1 ib1Var : this.e.h) {
            l50 l50Var = ib1Var.a;
            if (l50Var != null) {
                l50Var.a.release();
            }
        }
        n71 n71Var = this.z;
        if (n71Var != null) {
            synchronized (n71Var) {
                by4 by4Var = (by4) n71Var.v.remove(this);
                if (by4Var != null) {
                    gj5 gj5Var3 = by4Var.a;
                    gj5Var3.z(true);
                    dl1 dl1Var3 = gj5Var3.h;
                    if (dl1Var3 != null) {
                        dl1Var3.c(null);
                        gj5Var3.h = null;
                        gj5Var3.g = null;
                    }
                }
            }
        }
    }

    @Override // ny2
    public final void f(qy2 qy2Var, long j, long j2, boolean z) {
        bt0 bt0Var = (bt0) qy2Var;
        this.x = null;
        this.H = null;
        ly2 ly2Var = new ly2(bt0Var.a, bt0Var.b, j);
        y56 y56Var = bt0Var.n;
        ly2Var.d = y56Var.c;
        ly2Var.e = y56Var.d;
        ly2Var.f = j2;
        ly2Var.g = y56Var.b;
        my2 my2Var = new my2(ly2Var);
        this.l.getClass();
        this.h.l(my2Var, bt0Var.c, this.a, bt0Var.d, bt0Var.e, bt0Var.f, bt0Var.h, bt0Var.l);
        if (z) {
            return;
        }
        if (z()) {
            this.t.z(false);
            for (gj5 gj5Var : this.v) {
                gj5Var.z(false);
            }
        } else if (bt0Var instanceof zu) {
            ArrayList arrayList = this.r;
            v(arrayList.size() - 1);
            if (arrayList.isEmpty()) {
                this.E = this.F;
            }
        }
        this.f.b(this);
    }

    @Override // ar5
    public final long g() {
        if (z()) {
            return this.E;
        }
        if (this.N) {
            return Long.MIN_VALUE;
        }
        return x().l;
    }

    @Override // ar5
    public final boolean isLoading() {
        return this.n.L();
    }

    @Override // ij5
    public final boolean isReady() {
        return !z() && this.t.t(this.N);
    }

    @Override // ny2
    public final void j(qy2 qy2Var, long j, long j2) {
        bt0 bt0Var = (bt0) qy2Var;
        this.x = null;
        kb1 kb1Var = this.e;
        ib1[] ib1VarArr = kb1Var.h;
        if (bt0Var instanceof qk2) {
            int e = kb1Var.i.e(((qk2) bt0Var).d);
            ib1 ib1Var = ib1VarArr[e];
            if (ib1Var.d == null) {
                l50 l50Var = ib1Var.a;
                l50Var.getClass();
                ct0 a = l50Var.a();
                if (a != null) {
                    xc5 xc5Var = ib1Var.b;
                    ib1VarArr[e] = new ib1(ib1Var.e, xc5Var, ib1Var.c, ib1Var.a, ib1Var.f, new ws0(a, xc5Var.c, (byte) 1));
                }
            }
        }
        by4 by4Var = kb1Var.g;
        if (by4Var != null) {
            long j3 = by4Var.d;
            if (j3 == -9223372036854775807L || bt0Var.l > j3) {
                by4Var.d = bt0Var.l;
            }
            by4Var.e.h = true;
        }
        ly2 ly2Var = new ly2(bt0Var.a, bt0Var.b, j);
        y56 y56Var = bt0Var.n;
        ly2Var.d = y56Var.c;
        ly2Var.e = y56Var.d;
        ly2Var.f = j2;
        ly2Var.g = y56Var.b;
        my2 my2Var = new my2(ly2Var);
        this.l.getClass();
        this.h.o(my2Var, bt0Var.c, this.a, bt0Var.d, bt0Var.e, bt0Var.f, bt0Var.h, bt0Var.l);
        this.f.b(this);
    }

    @Override // ij5
    public final int m(long j) {
        boolean z = !this.K && A();
        if (z() || z || this.L) {
            return 0;
        }
        boolean z2 = this.N;
        gj5 gj5Var = this.t;
        int q = gj5Var.q(j, z2);
        zu zuVar = this.H;
        if (zuVar != null) {
            q = Math.min(q, zuVar.c(0) - gj5Var.o());
        }
        gj5Var.E(q);
        B();
        return q;
    }

    @Override // ij5
    public final int n(v02 v02Var, la1 la1Var, int i) {
        boolean z = !this.K && A();
        if (z() || z || this.L) {
            return -3;
        }
        zu zuVar = this.H;
        gj5 gj5Var = this.t;
        if (zuVar != null && zuVar.c(0) <= gj5Var.o()) {
            return -3;
        }
        B();
        return gj5Var.y(v02Var, la1Var, i, this.N);
    }

    @Override // ny2
    public final void p(qy2 qy2Var, long j, long j2, int i) {
        bt0 bt0Var = (bt0) qy2Var;
        ly2 ly2Var = new ly2(bt0Var.a, bt0Var.b, j);
        if (i != 0) {
            y56 y56Var = bt0Var.n;
            ly2Var.d = y56Var.c;
            ly2Var.e = y56Var.d;
            ly2Var.f = j2;
            ly2Var.g = y56Var.b;
        }
        this.h.s(new my2(ly2Var), bt0Var.c, this.a, bt0Var.d, bt0Var.e, bt0Var.f, bt0Var.h, bt0Var.l, i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x00ca, code lost:

        if (r2 != false) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0468  */
    @Override // ar5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean s(zy2 zy2Var) {
        long j;
        List list;
        k50 k50Var;
        long j2;
        boolean z;
        ib1[] ib1VarArr;
        long j3;
        di diVar;
        k50 k50Var2;
        List list2;
        boolean z2;
        long j4;
        long j5;
        long j6;
        Object s11Var;
        c85 c85Var;
        long j7;
        boolean z3;
        boolean z4;
        bt0 bt0Var;
        boolean z5;
        long j8 = 0L;
        if (this.N) {
            return false;
        }
        di diVar2 = this.n;
        if (diVar2.L() || diVar2.H()) {
            return false;
        }
        boolean z6 = z();
        if (z6) {
            list = Collections.EMPTY_LIST;
            j = this.E;
        } else {
            j = x().l;
            list = this.s;
        }
        List list3 = list;
        kb1 kb1Var = this.e;
        rv rvVar = kb1Var.l;
        k50 k50Var3 = this.p;
        if (rvVar == null) {
            k50Var = k50Var3;
            long j9 = zy2Var.a;
            long j10 = j - j9;
            j2 = -9223372036854775807L;
            z = z6;
            long T = et6.T(kb1Var.j.b(kb1Var.k).b) + et6.T(kb1Var.j.a) + j;
            by4 by4Var = kb1Var.g;
            if (by4Var != null) {
                cy4 cy4Var = by4Var.e;
                j71 j71Var = cy4Var.f;
                j53 j53Var = cy4Var.b;
                if (!j71Var.d) {
                    z3 = false;
                } else if (cy4Var.l) {
                    z3 = true;
                } else {
                    Map.Entry ceilingEntry = cy4Var.e.ceilingEntry(Long.valueOf(j71Var.h));
                    if (ceilingEntry == null || ((Long) ceilingEntry.getValue()).longValue() >= T) {
                        z3 = false;
                    } else {
                        long longValue = ((Long) ceilingEntry.getKey()).longValue();
                        s71 s71Var = (s71) j53Var.b;
                        long j11 = s71Var.P;
                        if (j11 == -9223372036854775807L || j11 < longValue) {
                            s71Var.P = longValue;
                        }
                        z3 = true;
                    }
                    if (z3 && cy4Var.h) {
                        cy4Var.l = true;
                        cy4Var.h = false;
                        s71 s71Var2 = (s71) j53Var.b;
                        s71Var2.I.removeCallbacks(s71Var2.x);
                        s71Var2.D();
                    }
                }
            }
            long T2 = et6.T(et6.E(kb1Var.f));
            j71 j71Var2 = kb1Var.j;
            long j12 = j71Var2.a;
            long T3 = j12 == -9223372036854775807L ? -9223372036854775807L : T2 - et6.T(j12 + j71Var2.b(kb1Var.k).b);
            j83 j83Var = list3.isEmpty() ? null : (j83) w80.j(1, list3);
            int length = kb1Var.i.length();
            k83[] k83VarArr = new k83[length];
            int i = 0;
            while (true) {
                ib1VarArr = kb1Var.h;
                if (i >= length) {
                    break;
                }
                ib1 ib1Var = ib1VarArr[i];
                t71 t71Var = ib1Var.d;
                long j13 = T3;
                long j14 = ib1Var.f;
                long j15 = ib1Var.e;
                dc9 dc9Var = k83.q;
                if (t71Var == null) {
                    k83VarArr[i] = dc9Var;
                } else {
                    t71Var.getClass();
                    long n = t71Var.n(j15, T2) + j14;
                    long b = ib1Var.b(T2);
                    if (j83Var != null) {
                        j7 = j83Var.a();
                    } else {
                        t71 t71Var2 = ib1Var.d;
                        t71Var2.getClass();
                        j7 = et6.j(t71Var2.x(j, j15) + j14, n, b);
                    }
                    long j16 = j7;
                    if (j16 < n) {
                        k83VarArr[i] = dc9Var;
                    } else {
                        k83VarArr[i] = new jb1(kb1Var.b(i), j16, b);
                    }
                }
                i++;
                T3 = j13;
            }
            long j17 = T3;
            long j18 = 0;
            if (!kb1Var.j.d || ib1VarArr[0].c() == 0) {
                j3 = -9223372036854775807L;
            } else {
                long d = ib1VarArr[0].d(ib1VarArr[0].b(T2));
                j71 j71Var3 = kb1Var.j;
                long j19 = j71Var3.a;
                long min = Math.min(j19 == -9223372036854775807L ? -9223372036854775807L : T2 - et6.T(j19 + j71Var3.b(kb1Var.k).b), d) - j9;
                j18 = 0;
                j3 = Math.max(0L, min);
            }
            diVar = diVar2;
            k50Var2 = k50Var;
            long j20 = j18;
            kb1Var.i.b(j9, j10, j3, list3, k83VarArr);
            int d2 = kb1Var.i.d();
            SystemClock.elapsedRealtime();
            ib1 b2 = kb1Var.b(d2);
            long j21 = b2.e;
            long j22 = b2.f;
            t71 t71Var3 = b2.d;
            fv fvVar = b2.c;
            l50 l50Var = b2.a;
            xc5 xc5Var = b2.b;
            if (l50Var != null) {
                c85 c85Var2 = l50Var.n == null ? xc5Var.e : null;
                if (t71Var3 == null) {
                    list2 = list3;
                    c85Var = xc5Var.d();
                } else {
                    list2 = list3;
                    c85Var = null;
                }
                if (c85Var2 != null || c85Var != null) {
                    s81 s81Var = kb1Var.e;
                    t02 m = kb1Var.i.m();
                    int n2 = kb1Var.i.n();
                    Object q = kb1Var.i.q();
                    if (c85Var2 != null) {
                        c85 a = c85Var2.a(c85Var, fvVar.a);
                        if (a != null) {
                            c85Var2 = a;
                        }
                    } else {
                        c85Var.getClass();
                        c85Var2 = c85Var;
                    }
                    k50Var2.c = new qk2(s81Var, k38.a(xc5Var, fvVar.a, c85Var2, 0), m, n2, q, b2.a);
                    z4 = k50Var2.b;
                    bt0Var = (bt0) k50Var2.c;
                    k50Var2.c = null;
                    k50Var2.b = false;
                    if (bt0Var != null) {
                        long j23 = this.M;
                        if (j23 != Long.MIN_VALUE && bt0Var.h >= j23) {
                            z5 = true;
                            if (!z4) {
                                j8 = -9223372036854775807L;
                            } else {
                                if (!z5) {
                                    if (bt0Var == null) {
                                        return false;
                                    }
                                    this.x = bt0Var;
                                    boolean z7 = bt0Var instanceof zu;
                                    ni3 ni3Var = this.w;
                                    if (z7) {
                                        zu zuVar = (zu) bt0Var;
                                        if (z) {
                                            long j24 = zuVar.h;
                                            long j25 = this.E;
                                            if (j24 < j25) {
                                                this.t.t = j25;
                                                for (gj5 gj5Var : this.v) {
                                                    gj5Var.t = this.E;
                                                }
                                                this.J = this.I;
                                            }
                                            this.I = false;
                                            this.E = j2;
                                        }
                                        zuVar.t = ni3Var;
                                        gj5[] gj5VarArr = (gj5[]) ni3Var.c;
                                        int[] iArr = new int[gj5VarArr.length];
                                        for (int i2 = 0; i2 < gj5VarArr.length; i2++) {
                                            iArr[i2] = gj5VarArr[i2].s();
                                        }
                                        zuVar.v = iArr;
                                        this.r.add(zuVar);
                                    } else if (bt0Var instanceof qk2) {
                                        ((qk2) bt0Var).r = ni3Var;
                                    }
                                    diVar.W(bt0Var, this, this.l.m(bt0Var.c));
                                    return true;
                                }
                                j8 = j2;
                            }
                            this.E = j8;
                            this.N = true;
                            return true;
                        }
                    }
                    z5 = false;
                    if (!z4) {
                    }
                    this.E = j8;
                    this.N = true;
                    return true;
                }
            } else {
                list2 = list3;
            }
            j71 j71Var4 = kb1Var.j;
            boolean z8 = j71Var4.d && kb1Var.k == j71Var4.l.size() + (-1);
            boolean z9 = (z8 && j21 == -9223372036854775807L) ? false : true;
            if (b2.c() == j20) {
                k50Var2.b = z9;
            } else {
                t71Var3.getClass();
                boolean z10 = z9;
                long n3 = t71Var3.n(j21, T2) + j22;
                long b3 = b2.b(T2);
                if (z8) {
                    long d3 = b2.d(b3);
                    z2 = z10 & ((d3 - b2.e(b3)) + d3 >= j21);
                } else {
                    z2 = z10;
                }
                if (j83Var != null) {
                    j5 = j83Var.a();
                    j4 = b3;
                } else {
                    t71Var3.getClass();
                    j4 = b3;
                    j5 = et6.j(t71Var3.x(j, j21) + j22, n3, j4);
                }
                long j26 = j5;
                if (j26 < n3) {
                    kb1Var.l = new rv();
                } else {
                    if (j26 <= j4) {
                        long j27 = j;
                        if (!kb1Var.m || j26 < j4) {
                            if (!z2 || b2.e(j26) < j21) {
                                long j28 = 1;
                                int min2 = (int) Math.min(1L, (j4 - j26) + 1);
                                if (j21 != -9223372036854775807L) {
                                    while (min2 > 1) {
                                        j6 = j28;
                                        if (b2.e((min2 + j26) - j6) < j21) {
                                            break;
                                        }
                                        min2--;
                                        j28 = j6;
                                    }
                                }
                                j6 = j28;
                                long j29 = list2.isEmpty() ? j27 : -9223372036854775807L;
                                s81 s81Var2 = kb1Var.e;
                                int i3 = kb1Var.d;
                                t02 m2 = kb1Var.i.m();
                                int n4 = kb1Var.i.n();
                                Object q2 = kb1Var.i.q();
                                long e = b2.e(j26);
                                t71Var3.getClass();
                                c85 p = t71Var3.p(j26 - j22);
                                if (l50Var == null) {
                                    s11Var = new aw5(s81Var2, k38.a(xc5Var, fvVar.a, p, b2.f(j26, j17) ? 0 : 8), m2, n4, q2, e, b2.d(j26), j26, i3, m2);
                                } else {
                                    int i4 = 1;
                                    int i5 = 1;
                                    while (true) {
                                        m2 = m2;
                                        if (i4 >= min2) {
                                            break;
                                        }
                                        t71Var3.getClass();
                                        c85 a2 = p.a(t71Var3.p((j26 + i4) - j22), fvVar.a);
                                        if (a2 == null) {
                                            break;
                                        }
                                        i5++;
                                        i4++;
                                        p = a2;
                                    }
                                    long j30 = (j26 + i5) - j6;
                                    long d4 = b2.d(j30);
                                    s11Var = new s11(s81Var2, k38.a(xc5Var, fvVar.a, p, b2.f(j30, j17) ? 0 : 8), m2, n4, q2, e, d4, j29, (j21 == -9223372036854775807L || j21 > d4) ? -9223372036854775807L : j21, j26, i5, ev3.k(m2.t) ? e : -xc5Var.c, b2.a);
                                }
                                k50Var2.c = s11Var;
                            } else {
                                k50Var2.b = true;
                            }
                        }
                    }
                    k50Var2.b = z2;
                }
            }
            z4 = k50Var2.b;
            bt0Var = (bt0) k50Var2.c;
            k50Var2.c = null;
            k50Var2.b = false;
            if (bt0Var != null) {
            }
            z5 = false;
            if (!z4) {
            }
            this.E = j8;
            this.N = true;
            return true;
        }
        z = z6;
        k50Var = k50Var3;
        j2 = -9223372036854775807L;
        diVar = diVar2;
        k50Var2 = k50Var;
        z4 = k50Var2.b;
        bt0Var = (bt0) k50Var2.c;
        k50Var2.c = null;
        k50Var2.b = false;
        if (bt0Var != null) {
        }
        z5 = false;
        if (!z4) {
        }
        this.E = j8;
        this.N = true;
        return true;
    }

    @Override // ar5
    public final long t() {
        if (this.N) {
            return Long.MIN_VALUE;
        }
        if (z()) {
            return this.E;
        }
        long j = this.F;
        zu x = x();
        if (!x.b()) {
            ArrayList arrayList = this.r;
            x = arrayList.size() > 1 ? (zu) w80.i(2, arrayList) : null;
        }
        if (x != null) {
            j = Math.max(j, x.l);
        }
        return Math.max(j, this.t.l());
    }

    @Override // ar5
    public final void u(long j) {
        boolean z;
        di diVar = this.n;
        if (diVar.H() || z()) {
            return;
        }
        boolean L = diVar.L();
        List list = this.s;
        kb1 kb1Var = this.e;
        ArrayList arrayList = this.r;
        if (L) {
            bt0 bt0Var = this.x;
            bt0Var.getClass();
            boolean z2 = bt0Var instanceof zu;
            if (z2 && y(arrayList.size() - 1)) {
                return;
            }
            long j2 = this.M;
            if (j2 == Long.MIN_VALUE || bt0Var.h < j2) {
                if (!(kb1Var.l == null ? kb1Var.i.g(j, bt0Var, list) : false)) {
                    return;
                }
            }
            diVar.q();
            if (z2) {
                this.H = (zu) bt0Var;
                return;
            }
            return;
        }
        int min = Math.min(arrayList.size(), (kb1Var.l != null || kb1Var.i.length() < 2) ? list.size() : kb1Var.i.k(j, list));
        if (this.M != Long.MIN_VALUE) {
            z = false;
            while (min > 0 && ((zu) arrayList.get(min - 1)).h >= this.M) {
                min--;
                z = true;
            }
        } else {
            z = false;
        }
        if (min < arrayList.size()) {
            wy8.p(!diVar.L());
            int size = arrayList.size();
            while (true) {
                if (min >= size) {
                    min = -1;
                    break;
                } else if (!y(min)) {
                    break;
                } else {
                    min++;
                }
            }
            if (min != -1) {
                long j3 = x().l;
                zu v = v(min);
                if (arrayList.isEmpty()) {
                    this.E = this.F;
                }
                this.N = false;
                this.h.w(this.a, v.h, j3);
            }
        }
        if (z) {
            this.E = -9223372036854775807L;
            this.N = true;
        }
    }

    public final zu v(int i) {
        ArrayList arrayList = this.r;
        zu zuVar = (zu) arrayList.get(i);
        et6.Y(i, arrayList.size(), arrayList);
        this.G = Math.max(this.G, arrayList.size());
        int i2 = 0;
        this.t.h(zuVar.c(0));
        while (true) {
            gj5[] gj5VarArr = this.v;
            if (i2 >= gj5VarArr.length) {
                return zuVar;
            }
            gj5 gj5Var = gj5VarArr[i2];
            i2++;
            gj5Var.h(zuVar.c(i2));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0298  */
    @Override // ny2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final oy2 w(qy2 qy2Var, long j, long j2, IOException iOException, int i) {
        kf9 kf9Var;
        boolean z;
        boolean z2;
        ArrayList arrayList;
        boolean z3;
        long j3;
        boolean z4;
        oy2 oy2Var;
        boolean a;
        bt0 bt0Var = (bt0) qy2Var;
        y56 y56Var = bt0Var.n;
        t02 t02Var = bt0Var.d;
        long j4 = bt0Var.h;
        long j5 = y56Var.b;
        boolean z5 = bt0Var instanceof zu;
        ArrayList arrayList2 = this.r;
        int size = arrayList2.size() - 1;
        boolean z6 = (j5 != 0 && z5 && y(size)) ? false : true;
        ly2 ly2Var = new ly2(bt0Var.a, bt0Var.b, j);
        y56 y56Var2 = bt0Var.n;
        ly2Var.d = y56Var2.c;
        ly2Var.e = y56Var2.d;
        ly2Var.f = j2;
        ly2Var.g = j5;
        my2 my2Var = new my2(ly2Var);
        et6.i0(j4);
        et6.i0(bt0Var.l);
        i8 i8Var = new i8(iOException, i, (byte) 7);
        kb1 kb1Var = this.e;
        ib1[] ib1VarArr = kb1Var.h;
        ir5 ir5Var = kb1Var.b;
        kf9 kf9Var2 = this.l;
        if (z6) {
            by4 by4Var = kb1Var.g;
            if (by4Var != null) {
                long j6 = by4Var.d;
                boolean z7 = j6 != -9223372036854775807L && j6 < j4;
                cy4 cy4Var = by4Var.e;
                if (cy4Var.f.d) {
                    if (!cy4Var.l) {
                        if (z7) {
                            if (cy4Var.h) {
                                cy4Var.l = true;
                                cy4Var.h = false;
                                s71 s71Var = (s71) cy4Var.b.b;
                                s71Var.I.removeCallbacks(s71Var.x);
                                s71Var.D();
                            }
                        }
                    }
                    z2 = z5;
                    arrayList = arrayList2;
                    kf9Var = kf9Var2;
                    z = z6;
                    z3 = true;
                    z4 = true;
                    if (z4) {
                        if (z) {
                            oy2Var = di.n;
                            if (z2) {
                                wy8.p(v(size) == bt0Var ? z3 : false);
                                if (arrayList.isEmpty()) {
                                    this.E = this.F;
                                }
                            }
                            if (oy2Var == null) {
                                kf9Var.getClass();
                                long n = kf9.n(i8Var);
                                oy2Var = n != -9223372036854775807L ? new oy2(0, n) : di.p;
                            }
                            oy2 oy2Var2 = oy2Var;
                            a = oy2Var2.a();
                            this.h.p(my2Var, bt0Var.c, this.a, bt0Var.d, bt0Var.e, bt0Var.f, bt0Var.h, bt0Var.l, iOException, !a);
                            if (!a) {
                                this.x = null;
                                kf9Var.getClass();
                                this.f.b(this);
                            }
                            return oy2Var2;
                        }
                        ak7.f("ChunkSampleStream", "Ignoring attempt to cancel non-cancelable load.");
                    }
                    oy2Var = null;
                    if (oy2Var == null) {
                    }
                    oy2 oy2Var22 = oy2Var;
                    a = oy2Var22.a();
                    this.h.p(my2Var, bt0Var.c, this.a, bt0Var.d, bt0Var.e, bt0Var.f, bt0Var.h, bt0Var.l, iOException, !a);
                    if (!a) {
                    }
                    return oy2Var22;
                }
            }
            if (!kb1Var.j.d && (bt0Var instanceof j83) && (iOException instanceof dh2) && ((dh2) iOException).c == 404) {
                ib1 ib1Var = ib1VarArr[kb1Var.i.e(bt0Var.d)];
                long c = ib1Var.c();
                if (c != -1 && c != 0) {
                    t71 t71Var = ib1Var.d;
                    t71Var.getClass();
                    if (((j83) bt0Var).a() > ((t71Var.E() + ib1Var.f) + c) - 1) {
                        kb1Var.m = true;
                        z2 = z5;
                        arrayList = arrayList2;
                        kf9Var = kf9Var2;
                        z = z6;
                        z3 = true;
                        z4 = true;
                        if (z4) {
                        }
                        oy2Var = null;
                        if (oy2Var == null) {
                        }
                        oy2 oy2Var222 = oy2Var;
                        a = oy2Var222.a();
                        this.h.p(my2Var, bt0Var.c, this.a, bt0Var.d, bt0Var.e, bt0Var.f, bt0Var.h, bt0Var.l, iOException, !a);
                        if (!a) {
                        }
                        return oy2Var222;
                    }
                }
            }
            ib1 ib1Var2 = ib1VarArr[kb1Var.i.e(t02Var)];
            xc5 xc5Var = ib1Var2.b;
            fv fvVar = ib1Var2.c;
            fv E = ir5Var.E(xc5Var.b);
            if (E == null || fvVar.equals(E)) {
                is1 is1Var = kb1Var.i;
                sj2 sj2Var = ib1Var2.b.b;
                kf9Var = kf9Var2;
                z = z6;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                z2 = z5;
                int length = is1Var.length();
                arrayList = arrayList2;
                int i2 = 0;
                for (int i3 = 0; i3 < length; i3++) {
                    if (is1Var.a(i3, elapsedRealtime)) {
                        i2++;
                    }
                }
                HashSet hashSet = new HashSet();
                for (int i4 = 0; i4 < sj2Var.size(); i4++) {
                    hashSet.add(Integer.valueOf(((fv) sj2Var.get(i4)).c));
                }
                int size2 = hashSet.size();
                HashSet hashSet2 = new HashSet();
                ArrayList h = ir5Var.h(sj2Var);
                for (int i5 = 0; i5 < h.size(); i5++) {
                    hashSet2.add(Integer.valueOf(((fv) h.get(i5)).c));
                }
                jy2 jy2Var = new jy2(size2, size2 - hashSet2.size(), length, i2, false);
                if (jy2Var.a(2) || jy2Var.a(1)) {
                    kf9Var.getClass();
                    ky2 l = kf9.l(jy2Var, i8Var);
                    if (l != null) {
                        long j7 = l.b;
                        byte b = l.a;
                        if (jy2Var.a(b)) {
                            if (b == 2) {
                                is1 is1Var2 = kb1Var.i;
                                z4 = is1Var2.o(is1Var2.e(t02Var), j7);
                                z3 = true;
                            } else {
                                z3 = true;
                                if (b == 1) {
                                    long elapsedRealtime2 = SystemClock.elapsedRealtime() + j7;
                                    String str = fvVar.b;
                                    HashMap hashMap = (HashMap) ir5Var.b;
                                    if (hashMap.containsKey(str)) {
                                        Long l2 = (Long) hashMap.get(str);
                                        String str2 = et6.a;
                                        j3 = Math.max(elapsedRealtime2, l2.longValue());
                                    } else {
                                        j3 = elapsedRealtime2;
                                    }
                                    hashMap.put(str, Long.valueOf(j3));
                                    int i6 = fvVar.c;
                                    if (i6 != Integer.MIN_VALUE) {
                                        Integer valueOf = Integer.valueOf(i6);
                                        HashMap hashMap2 = (HashMap) ir5Var.c;
                                        if (hashMap2.containsKey(valueOf)) {
                                            Long l3 = (Long) hashMap2.get(valueOf);
                                            String str3 = et6.a;
                                            elapsedRealtime2 = Math.max(elapsedRealtime2, l3.longValue());
                                        }
                                        hashMap2.put(valueOf, Long.valueOf(elapsedRealtime2));
                                    }
                                    z4 = true;
                                }
                                z4 = false;
                            }
                            if (z4) {
                            }
                            oy2Var = null;
                            if (oy2Var == null) {
                            }
                            oy2 oy2Var2222 = oy2Var;
                            a = oy2Var2222.a();
                            this.h.p(my2Var, bt0Var.c, this.a, bt0Var.d, bt0Var.e, bt0Var.f, bt0Var.h, bt0Var.l, iOException, !a);
                            if (!a) {
                            }
                            return oy2Var2222;
                        }
                    }
                }
            }
            z2 = z5;
            arrayList = arrayList2;
            kf9Var = kf9Var2;
            z = z6;
            z3 = true;
            z4 = true;
            if (z4) {
            }
            oy2Var = null;
            if (oy2Var == null) {
            }
            oy2 oy2Var22222 = oy2Var;
            a = oy2Var22222.a();
            this.h.p(my2Var, bt0Var.c, this.a, bt0Var.d, bt0Var.e, bt0Var.f, bt0Var.h, bt0Var.l, iOException, !a);
            if (!a) {
            }
            return oy2Var22222;
        }
        z2 = z5;
        arrayList = arrayList2;
        kf9Var = kf9Var2;
        z = z6;
        z3 = true;
        z4 = false;
        if (z4) {
        }
        oy2Var = null;
        if (oy2Var == null) {
        }
        oy2 oy2Var222222 = oy2Var;
        a = oy2Var222222.a();
        this.h.p(my2Var, bt0Var.c, this.a, bt0Var.d, bt0Var.e, bt0Var.f, bt0Var.h, bt0Var.l, iOException, !a);
        if (!a) {
        }
        return oy2Var222222;
    }

    public final zu x() {
        return (zu) w80.i(1, this.r);
    }

    public final boolean y(int i) {
        int o;
        zu zuVar = (zu) this.r.get(i);
        if (this.t.o() > zuVar.c(0)) {
            return true;
        }
        int i2 = 0;
        do {
            gj5[] gj5VarArr = this.v;
            if (i2 >= gj5VarArr.length) {
                return false;
            }
            o = gj5VarArr[i2].o();
            i2++;
        } while (o <= zuVar.c(i2));
        return true;
    }

    public final boolean z() {
        return this.E != -9223372036854775807L;
    }
}
