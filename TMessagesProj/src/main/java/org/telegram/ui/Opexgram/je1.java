package org.telegram.ui.Opexgram;

public final class je1 extends le1 implements Comparable<je1> {
    public final boolean e;
    public final boolean f;
    public final boolean h;
    public final boolean l;
    public final int n;
    public final int p;
    public final int r;
    public final int s;
    public final int t;
    public final boolean v;

    public je1(int i, bm6 bm6Var, int i2, ie1 ie1Var, int i3, String str, String str2) {
        super(i, bm6Var, i2);
        int i4;
        boolean z = false;
        this.f = of4.b(i3, false);
        int i5 = this.d.e;
        int i6 = ie1Var.C;
        gb5 gb5Var = ie1Var.y;
        int i7 = i5 & (~i6);
        this.h = (i7 & 1) != 0;
        this.l = (i7 & 2) != 0;
        gb5 u = str2 != null ? sj2.u(str2) : gb5Var.isEmpty() ? sj2.u("") : gb5Var;
        int i8 = 0;
        while (true) {
            if (i8 >= u.d) {
                i4 = 0;
                i8 = Integer.MAX_VALUE;
                break;
            } else {
                i4 = oe1.i(this.d, (String) u.get(i8), ie1Var.D);
                if (i4 > 0) {
                    break;
                } else {
                    i8++;
                }
            }
        }
        this.n = i8;
        this.p = i4;
        int i9 = str2 != null ? 1088 : ie1Var.A;
        int i10 = this.d.f;
        cq4 cq4Var = oe1.l;
        int bitCount = (i10 == 0 || i10 != i9) ? Integer.bitCount(i10 & i9) : Integer.MAX_VALUE;
        this.r = bitCount;
        t02 t02Var = this.d;
        this.v = (t02Var.f & 1088) != 0;
        int h = oe1.h(t02Var, ie1Var.z);
        this.s = h;
        int i11 = oe1.i(this.d, str, oe1.j(str) == null);
        this.t = i11;
        boolean z2 = i4 > 0 || (gb5Var.isEmpty() && bitCount > 0) || ((gb5Var.isEmpty() && h != Integer.MAX_VALUE) || this.h || ((this.l && i11 > 0) || ie1Var.x));
        if (of4.b(i3, ie1Var.B0) && z2) {
            z = true;
        }
        this.e = z;
    }

    @Override // le1
    public final int a() {
        return this.e ? 1 : 0;
    }

    @Override // le1
    public final boolean b(le1 le1Var) {
        return false;
    }

    @Override // java.lang.Comparable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(je1 je1Var) {
        nx0 c = nx0.a.c(this.f, je1Var.f);
        Integer valueOf = Integer.valueOf(this.n);
        Integer valueOf2 = Integer.valueOf(je1Var.n);
        gz3 gz3Var = gz3.b;
        gz3 gz3Var2 = gz3.c;
        nx0 b = c.b(valueOf, valueOf2, gz3Var2);
        int i = je1Var.p;
        int i2 = this.p;
        nx0 a = b.a(i2, i);
        int i3 = je1Var.r;
        int i4 = this.r;
        nx0 c2 = a.a(i4, i3).b(Integer.valueOf(this.s), Integer.valueOf(je1Var.s), gz3Var2).c(this.h, je1Var.h);
        Boolean valueOf3 = Boolean.valueOf(this.l);
        Boolean valueOf4 = Boolean.valueOf(je1Var.l);
        if (i2 != 0) {
            gz3Var = gz3Var2;
        }
        nx0 a2 = c2.b(valueOf3, valueOf4, gz3Var).a(this.t, je1Var.t);
        if (i4 == 0) {
            a2 = a2.d(this.v, je1Var.v);
        }
        return a2.e();
    }
}
