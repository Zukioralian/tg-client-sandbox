package org.telegram.ui.Opexgram;
import android.net.Uri;
import android.os.Looper;
import java.util.Objects;

public final class k45 extends bv {
    public final q81 i;
    public final gs4 j;
    public final jl1 k;
    public final kf9 l;
    public final int m;
    public final t02 n;
    public boolean o = true;
    public long p = -9223372036854775807L;
    public boolean q;
    public boolean r;
    public boolean s;
    public um6 t;
    public zd3 u;

    public k45(zd3 zd3Var, q81 q81Var, gs4 gs4Var, jl1 jl1Var, kf9 kf9Var, int i, t02 t02Var) {
        this.u = zd3Var;
        this.i = q81Var;
        this.j = gs4Var;
        this.k = jl1Var;
        this.l = kf9Var;
        this.m = i;
        this.n = t02Var;
    }

    @Override // wk3
    public final boolean a(zd3 zd3Var) {
        ud3 ud3Var = b().b;
        ud3Var.getClass();
        ud3 ud3Var2 = zd3Var.b;
        return ud3Var2 != null && ud3Var2.a.equals(ud3Var.a) && ud3Var2.h == ud3Var.h && Objects.equals(ud3Var2.f, ud3Var.f);
    }

    @Override // wk3
    public final synchronized zd3 b() {
        return this.u;
    }

    @Override // wk3
    public final synchronized void f(zd3 zd3Var) {
        this.u = zd3Var;
    }

    @Override // wk3
    public final re3 g(uk3 uk3Var, di diVar, long j) {
        s81 createDataSource = this.i.createDataSource();
        um6 um6Var = this.t;
        if (um6Var != null) {
            createDataSource.addTransferListener(um6Var);
        }
        ud3 ud3Var = b().b;
        ud3Var.getClass();
        Uri uri = ud3Var.a;
        this.g.getClass();
        return new i45(uri, createDataSource, new di(this.j.b, (byte) 6), this.k, new gl1(this.d.c, 0, uk3Var), this.l, i(uk3Var), this, diVar, ud3Var.f, this.m, this.n, et6.T(ud3Var.h), null);
    }

    @Override // wk3
    public final void h(re3 re3Var) {
        i45 i45Var = (i45) re3Var;
        if (i45Var.K) {
            for (gj5 gj5Var : i45Var.H) {
                gj5Var.e();
                dl1 dl1Var = gj5Var.h;
                if (dl1Var != null) {
                    dl1Var.c(gj5Var.e);
                    gj5Var.h = null;
                    gj5Var.g = null;
                }
            }
        }
        i45Var.t.Q(i45Var);
        i45Var.z.removeCallbacksAndMessages(null);
        i45Var.E = null;
        i45Var.f0 = true;
    }

    @Override // bv
    public final void o(um6 um6Var) {
        this.t = um6Var;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        ey4 ey4Var = this.g;
        ey4Var.getClass();
        jl1 jl1Var = this.k;
        jl1Var.g(myLooper, ey4Var);
        jl1Var.a();
        u();
    }

    @Override // bv
    public final void r() {
        this.k.release();
    }

    public final void u() {
        long j = this.p;
        boolean z = this.q;
        boolean z2 = this.r;
        zd3 b = b();
        kg6 uv5Var = new uv5(-9223372036854775807L, -9223372036854775807L, j, j, 0L, 0L, z, false, false, null, b, z2 ? b.c : null);
        if (this.o) {
            uv5Var = new p33(uv5Var, (byte) 1);
        }
        p(uv5Var);
    }

    public final void v(long j, lm5 lm5Var, boolean z) {
        if (this.s && lm5Var.e()) {
            return;
        }
        this.s = !lm5Var.e();
        if (j == -9223372036854775807L) {
            j = this.p;
        }
        boolean d = lm5Var.d();
        if (!this.o && this.p == j && this.q == d && this.r == z) {
            return;
        }
        this.p = j;
        this.q = d;
        this.r = z;
        this.o = false;
        u();
    }

    @Override // wk3
    public final void c() {
    }
}
