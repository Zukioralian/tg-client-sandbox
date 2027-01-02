package org.telegram.ui.Opexgram;

public final class ku0 implements ij5 {
    public final ij5 a;
    public final boolean b;
    public boolean c;
    public final /* synthetic */ lu0 d;

    public ku0(lu0 lu0Var, ij5 ij5Var, boolean z) {
        this.d = lu0Var;
        this.a = ij5Var;
        this.b = z;
    }

    @Override // ij5
    public final int a() {
        int a = this.a.a();
        if (this.d.n != Long.MIN_VALUE) {
            a |= 1;
        }
        return this.b ? (a & (-3)) | 4 : a;
    }

    @Override // ij5
    public final void b() {
        try {
        this.a.b();

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // ij5
    public final boolean isReady() {
        return !this.d.c() && this.a.isReady();
    }

    @Override // ij5
    public final int m(long j) {
        if (this.d.c()) {
            return -3;
        }
        return this.a.m(j);
    }

    @Override // ij5
    public final int n(v02 v02Var, la1 la1Var, int i) {
        lu0 lu0Var = this.d;
        if (lu0Var.c()) {
            return -3;
        }
        if (this.c) {
            la1Var.setFlags(4);
            return -4;
        }
        long t = lu0Var.t();
        int n = this.a.n(v02Var, la1Var, i);
        if (lu0Var.h != -9223372036854775807L && n != -3) {
            lu0Var.h = -9223372036854775807L;
        }
        if (n != -5) {
            long j = lu0Var.n;
            if (j == Long.MIN_VALUE || ((n != -4 || la1Var.e < j) && !(n == -3 && t == Long.MIN_VALUE && !la1Var.d))) {
                return n;
            }
            la1Var.clear();
            la1Var.setFlags(4);
            this.c = true;
            return -4;
        }
        long j2 = lu0Var.l;
        long j3 = lu0Var.n;
        t02 t02Var = v02Var.b;
        t02Var.getClass();
        int i2 = t02Var.S;
        int i3 = t02Var.R;
        if (i3 != 0 || i2 != 0) {
            if (j2 != 0) {
                i3 = 0;
            }
            if (j3 != Long.MIN_VALUE) {
                i2 = 0;
            }
            s02 a = t02Var.a();
            a.Q = i3;
            a.R = i2;
            v02Var.b = new t02(a);
        }
        return -5;
    }
}
