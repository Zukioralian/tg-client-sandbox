package org.telegram.ui.Opexgram;
import android.os.Looper;
import android.os.SystemClock;
import android.view.SurfaceHolder;
import java.util.IdentityHashMap;
import java.util.List;

public final class ky4 implements zx4 {
    public final zx4 a;
    public final IdentityHashMap b = new IdentityHashMap();

    public ky4(zx4 zx4Var) {
        this.a = zx4Var;
    }

    @Override // zx4
    public final void A() {
        N0();
        this.a.A();
    }

    @Override // zx4
    public final void A0(int i) {
        N0();
        this.a.A0(i);
    }

    @Override // zx4
    public final void B(int i, int i2) {
        N0();
        this.a.B(i, i2);
    }

    @Override // zx4
    public final void B0() {
        N0();
        this.a.B0();
    }

    @Override // zx4
    public final void C(int i) {
        N0();
        this.a.C(i);
    }

    @Override // zx4
    public final void C0() {
        N0();
        this.a.C0();
    }

    @Override // zx4
    public final int D() {
        N0();
        return this.a.D();
    }

    @Override // zx4
    public final void D0() {
        N0();
        this.a.D0();
    }

    @Override // zx4
    public final void E(int i, int i2, List list) {
        N0();
        this.a.E(i, i2, list);
    }

    @Override // zx4
    public final he3 E0() {
        N0();
        return this.a.E0();
    }

    @Override // zx4
    public final void F(km6 km6Var) {
        N0();
        this.a.F(km6Var);
    }

    @Override // zx4
    public final void F0(List list) {
        N0();
        this.a.F0(list);
    }

    @Override // zx4
    public final boolean G() {
        return this.a.G();
    }

    @Override // zx4
    public final long G0() {
        N0();
        return this.a.G0();
    }

    @Override // zx4
    public final void H(int i) {
        N0();
        this.a.H(i);
    }

    @Override // zx4
    public final boolean H0() {
        N0();
        return this.a.H0();
    }

    @Override // zx4
    public final void I(int i, int i2) {
        N0();
        this.a.I(i, i2);
    }

    public final yx4 I0() {
        long j;
        long j2;
        int i;
        int i2;
        boolean f0 = f0(16);
        boolean f02 = f0(17);
        int e0 = f02 ? e0() : 0;
        wy8.p(e0 >= 0);
        int s = f02 ? s() : 0;
        wy8.p(s >= 0);
        if (f02) {
            kg6 q0 = q0();
            if (!q0.p()) {
                wy8.p(e0 < q0.o());
                jg6 m = q0.m(e0, new jg6(), 0L);
                wy8.p(s == et6.i(s, m.m, m.n));
            }
        }
        zd3 m2 = f0 ? m() : null;
        if (f0) {
            long currentPosition = getCurrentPosition();
            long R = R();
            int d0 = d0();
            i2 = D();
            j = currentPosition;
            j2 = R;
            i = d0;
        } else {
            j = 0;
            j2 = 0;
            i = -1;
            i2 = -1;
        }
        return new yx4(null, e0, m2, null, s, j, j2, i, i2);
    }

    @Override // zx4
    public final void J(long j, int i, List list) {
        N0();
        this.a.J(j, i, list);
    }

    public final qr5 J0() {
        long j;
        long j2;
        long j3;
        long j4;
        int i;
        boolean z;
        long j5;
        long j6;
        long j7;
        boolean f0 = f0(16);
        yx4 I0 = I0();
        boolean z2 = f0 && d();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (f0) {
            long duration = getDuration();
            long U = U();
            int o = o();
            j3 = f();
            j = e();
            j2 = r();
            j4 = z0();
            i = o;
            z = z2;
            j5 = elapsedRealtime;
            j6 = duration;
            j7 = U;
        } else {
            j = -9223372036854775807L;
            j2 = -9223372036854775807L;
            j3 = 0;
            j4 = 0;
            i = 0;
            z = z2;
            j5 = elapsedRealtime;
            j6 = -9223372036854775807L;
            j7 = 0;
        }
        return new qr5(I0, z, j5, j6, j7, i, j3, j, j2, j4);
    }

    @Override // zx4
    public final void K(SurfaceHolder surfaceHolder) {
        N0();
        this.a.K(surfaceHolder);
    }

    public final zd3 K0() {
        if (f0(16)) {
            return m();
        }
        return null;
    }

    @Override // zx4
    public final void L(float f) {
        N0();
        this.a.L(f);
    }

    public final kg6 L0() {
        return f0(17) ? q0() : K0() != null ? new jy4(this) : kg6.a;
    }

    @Override // zx4
    public final void M() {
        N0();
        this.a.M();
    }

    public final he3 M0() {
        return f0(18) ? E0() : he3.M;
    }

    @Override // zx4
    public final hx4 N() {
        N0();
        return this.a.N();
    }

    public final void N0() {
        wy8.p(Looper.myLooper() == this.a.t0());
    }

    @Override // zx4
    public final void O(boolean z) {
        N0();
        this.a.O(z);
    }

    @Override // zx4
    public final void P(int i) {
        N0();
        this.a.P(i);
    }

    @Override // zx4
    public final long Q() {
        N0();
        return this.a.Q();
    }

    @Override // zx4
    public final long R() {
        N0();
        return this.a.R();
    }

    @Override // zx4
    public final void S(int i, List list) {
        N0();
        this.a.S(i, list);
    }

    @Override // zx4
    public final void T() {
        N0();
        this.a.T();
    }

    @Override // zx4
    public final long U() {
        N0();
        return this.a.U();
    }

    @Override // zx4
    public final boolean V() {
        N0();
        return this.a.V();
    }

    @Override // zx4
    public final void W() {
        N0();
        this.a.W();
    }

    @Override // zx4
    public final void X(int i) {
        N0();
        this.a.X(i);
    }

    @Override // zx4
    public final nm6 Y() {
        N0();
        return this.a.Y();
    }

    @Override // zx4
    public final he3 Z() {
        N0();
        return this.a.Z();
    }

    @Override // zx4
    public final void a() {
        N0();
        this.a.a();
    }

    @Override // zx4
    public final n61 a0() {
        N0();
        return this.a.a0();
    }

    @Override // zx4
    public final void b(float f) {
        N0();
        this.a.b(f);
    }

    @Override // zx4
    public final void b0(fm fmVar, boolean z) {
        this.a.b0(fmVar, z);
    }

    @Override // zx4
    public final int c() {
        N0();
        return this.a.c();
    }

    @Override // zx4
    public final void c0(he3 he3Var) {
        N0();
        this.a.c0(he3Var);
    }

    @Override // zx4
    public final boolean d() {
        N0();
        return this.a.d();
    }

    @Override // zx4
    public final int d0() {
        N0();
        return this.a.d0();
    }

    @Override // zx4
    public final long e() {
        N0();
        return this.a.e();
    }

    @Override // zx4
    public final int e0() {
        N0();
        return this.a.e0();
    }

    @Override // zx4
    public final long f() {
        N0();
        return this.a.f();
    }

    @Override // zx4
    public final boolean f0(int i) {
        N0();
        return this.a.f0(i);
    }

    @Override // zx4
    public final int g() {
        N0();
        return this.a.g();
    }

    @Override // zx4
    public final void g0(int i) {
        N0();
        this.a.g0(i);
    }

    @Override // zx4
    public final long getCurrentPosition() {
        N0();
        return this.a.getCurrentPosition();
    }

    @Override // zx4
    public final long getDuration() {
        N0();
        return this.a.getDuration();
    }

    @Override // zx4
    public final jx4 getPlaybackParameters() {
        N0();
        return this.a.getPlaybackParameters();
    }

    @Override // zx4
    public final void h(int i, long j) {
        N0();
        this.a.h(i, j);
    }

    @Override // zx4
    public final void h0(boolean z) {
        N0();
        this.a.h0(z);
    }

    @Override // zx4
    public final vx4 i() {
        N0();
        return this.a.i();
    }

    @Override // zx4
    public final void i0(xx4 xx4Var) {
        N0();
        synchronized (this.b) {
            xx4 xx4Var2 = (xx4) this.b.remove(xx4Var);
            zx4 zx4Var = this.a;
            if (xx4Var2 != null) {
                xx4Var = xx4Var2;
            }
            zx4Var.i0(xx4Var);
        }
    }

    @Override // zx4
    public final boolean isLoading() {
        N0();
        return this.a.isLoading();
    }

    @Override // zx4
    public final boolean isPlaying() {
        N0();
        return this.a.isPlaying();
    }

    @Override // zx4
    public final void j(zd3 zd3Var, long j) {
        N0();
        this.a.j(zd3Var, j);
    }

    @Override // zx4
    public final void j0(zd3 zd3Var) {
        N0();
        this.a.j0(zd3Var);
    }

    @Override // zx4
    public final boolean k() {
        N0();
        return this.a.k();
    }

    @Override // zx4
    public final void k0(int i, int i2) {
        N0();
        this.a.k0(i, i2);
    }

    @Override // zx4
    public final void l() {
        N0();
        this.a.l();
    }

    @Override // zx4
    public final void l0(int i, int i2, int i3) {
        N0();
        this.a.l0(i, i2, i3);
    }

    @Override // zx4
    public final zd3 m() {
        N0();
        return this.a.m();
    }

    @Override // zx4
    public final boolean m0() {
        N0();
        return this.a.m0();
    }

    @Override // zx4
    public final void n(boolean z) {
        N0();
        this.a.n(z);
    }

    @Override // zx4
    public final int n0() {
        N0();
        return this.a.n0();
    }

    @Override // zx4
    public final int o() {
        N0();
        return this.a.o();
    }

    @Override // zx4
    public final void o0(List list) {
        N0();
        this.a.o0(list);
    }

    @Override // zx4
    public final long p() {
        N0();
        return this.a.p();
    }

    @Override // zx4
    public final int p0() {
        N0();
        return this.a.p0();
    }

    @Override // zx4
    public final void pause() {
        N0();
        this.a.pause();
    }

    @Override // zx4
    public final void play() {
        N0();
        this.a.play();
    }

    @Override // zx4
    public final void q(xx4 xx4Var) {
        N0();
        synchronized (this.b) {
            d12 d12Var = (d12) this.b.get(xx4Var);
            if (d12Var == null) {
                d12Var = new d12(this, xx4Var);
            }
            this.a.q(d12Var);
            this.b.put(xx4Var, d12Var);
        }
    }

    @Override // zx4
    public final kg6 q0() {
        N0();
        return this.a.q0();
    }

    @Override // zx4
    public final long r() {
        N0();
        return this.a.r();
    }

    @Override // zx4
    public final boolean r0() {
        N0();
        return this.a.r0();
    }

    @Override // zx4
    public final int s() {
        N0();
        return this.a.s();
    }

    @Override // zx4
    public final void s0(int i, zd3 zd3Var) {
        N0();
        this.a.s0(i, zd3Var);
    }

    @Override // zx4
    public final void seekTo(long j) {
        N0();
        this.a.seekTo(j);
    }

    @Override // zx4
    public final void setPlaybackParameters(jx4 jx4Var) {
        N0();
        this.a.setPlaybackParameters(jx4Var);
    }

    @Override // zx4
    public final void stop() {
        N0();
        this.a.stop();
    }

    @Override // zx4
    public final uv6 t() {
        N0();
        return this.a.t();
    }

    @Override // zx4
    public final Looper t0() {
        return this.a.t0();
    }

    @Override // zx4
    public final void u() {
        N0();
        this.a.u();
    }

    @Override // zx4
    public final void u0() {
        N0();
        this.a.u0();
    }

    @Override // zx4
    public final float v() {
        N0();
        return this.a.v();
    }

    @Override // zx4
    public final void v0(zd3 zd3Var) {
        N0();
        this.a.v0(zd3Var);
    }

    @Override // zx4
    public final void w() {
        N0();
        this.a.w();
    }

    @Override // zx4
    public final void w0() {
        N0();
        this.a.w0();
    }

    @Override // zx4
    public final fm x() {
        N0();
        return this.a.x();
    }

    @Override // zx4
    public final boolean x0() {
        N0();
        return this.a.x0();
    }

    @Override // zx4
    public final void y(int i, boolean z) {
        N0();
        this.a.y(i, z);
    }

    @Override // zx4
    public final km6 y0() {
        N0();
        return this.a.y0();
    }

    @Override // zx4
    public final tf1 z() {
        N0();
        return this.a.z();
    }

    @Override // zx4
    public final long z0() {
        N0();
        return this.a.z0();
    }
}
