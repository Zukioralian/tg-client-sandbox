package org.telegram.ui.Opexgram;
import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import java.io.IOException;
import org.telegram.tgnet.ConnectionsManager;

public final class xa1 implements xx4, zk3, hl1 {
    public final qu0 a;
    public final hg6 b;
    public final jg6 c;
    public final ag d;
    public final SparseArray e;
    public ox2 f;
    public xr1 h;
    public cc6 l;
    public boolean n;

    public xa1(qu0 qu0Var) {
        qu0Var.getClass();
        this.a = qu0Var;
        this.f = new ox2(et6.z().getThread());
        hg6 hg6Var = new hg6();
        this.b = hg6Var;
        this.c = new jg6();
        ag agVar = new ag();
        agVar.a = hg6Var;
        qj2 qj2Var = sj2.b;
        agVar.b = gb5.e;
        agVar.c = lb5.h;
        this.d = agVar;
        this.e = new SparseArray();
    }

    @Override // xx4
    public final void A(gb5 gb5Var) {
        wc G = G();
        L(G, 27, new bw0(G, gb5Var, (byte) 28));
    }

    @Override // hl1
    public final void B(int i, uk3 uk3Var) {
        wc J = J(i, uk3Var);
        L(J, 1027, new ta1(J, (byte) 24));
    }

    @Override // xx4
    public final void C(vx4 vx4Var) {
        wc G = G();
        L(G, 13, new wa1(G, vx4Var, (byte) 6));
    }

    @Override // xx4
    public final void D(tu3 tu3Var) {
        wc G = G();
        L(G, 28, new bw0(G, tu3Var, (byte) 19));
    }

    @Override // xx4
    public final void E(int i, int i2) {
        wc K = K();
        L(K, 24, new ta1(K, i, i2));
    }

    @Override // zk3
    public final void F(int i, uk3 uk3Var, my2 my2Var, de3 de3Var, int i2) {
        wc J = J(i, uk3Var);
        L(J, 1000, new ta1(J, my2Var, de3Var, i2));
    }

    public final wc G() {
        return H((uk3) this.d.d);
    }

    public final wc H(uk3 uk3Var) {
        this.h.getClass();
        kg6 kg6Var = uk3Var == null ? null : (kg6) ((lb5) this.d.c).get(uk3Var);
        if (uk3Var != null && kg6Var != null) {
            return I(kg6Var, kg6Var.g(uk3Var.a, this.b).c, uk3Var);
        }
        int e0 = this.h.e0();
        kg6 q0 = this.h.q0();
        if (e0 >= q0.o()) {
            q0 = kg6.a;
        }
        return I(q0, e0, null);
    }

    public final wc I(kg6 kg6Var, int i, uk3 uk3Var) {
        uk3 uk3Var2 = kg6Var.p() ? null : uk3Var;
        ((ac6) this.a).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = kg6Var.equals(this.h.q0()) && i == this.h.e0();
        long j = 0;
        if (uk3Var2 == null || !uk3Var2.c()) {
            if (z) {
                j = this.h.R();
            } else if (!kg6Var.p()) {
                j = et6.i0(kg6Var.m(i, this.c, 0L).k);
            }
        } else if (z && this.h.d0() == uk3Var2.b && this.h.D() == uk3Var2.c) {
            j = this.h.getCurrentPosition();
        }
        return new wc(elapsedRealtime, kg6Var, i, uk3Var2, j, this.h.q0(), this.h.e0(), (uk3) this.d.d, this.h.getCurrentPosition(), this.h.f());
    }

    public final wc J(int i, uk3 uk3Var) {
        this.h.getClass();
        if (uk3Var != null) {
            return ((kg6) ((lb5) this.d.c).get(uk3Var)) != null ? H(uk3Var) : I(kg6.a, i, uk3Var);
        }
        kg6 q0 = this.h.q0();
        if (i >= q0.o()) {
            q0 = kg6.a;
        }
        return I(q0, i, null);
    }

    public final wc K() {
        return H((uk3) this.d.f);
    }

    public final void L(wc wcVar, int i, lx2 lx2Var) {
        this.e.put(i, wcVar);
        this.f.e(i, lx2Var);
    }

    public final void M(xr1 xr1Var, Looper looper) {
        wy8.p(this.h == null || ((sj2) this.d.b).isEmpty());
        this.h = xr1Var;
        this.l = ((ac6) this.a).a(looper, null);
        ox2 ox2Var = this.f;
        x01 x01Var = new x01(this, xr1Var, (byte) 7);
        qu0 qu0Var = this.a;
        wy8.p(qu0Var != null);
        this.f = new ox2(ox2Var.d, looper, looper.getThread(), qu0Var, x01Var, ox2Var.i);
    }

    @Override // xx4
    public final void a(int i) {
        wc K = K();
        L(K, 21, new ta1(K, i, (byte) 19));
    }

    @Override // xx4
    public final void b(int i) {
        wc G = G();
        L(G, 6, new bw0(G, i, (byte) 22));
    }

    @Override // xx4
    public final void d(boolean z) {
        wc K = K();
        L(K, 23, new ta1(K, z, (byte) 27));
    }

    @Override // hl1
    public final void g(int i, uk3 uk3Var, Exception exc) {
        wc J = J(i, uk3Var);
        L(J, ConnectionsManager.RequestFlagDoNotWaitFloodWait, new ta1(J, (Object) exc, (byte) 15));
    }

    @Override // zk3
    public final void h(int i, uk3 uk3Var, de3 de3Var) {
        wc J = J(i, uk3Var);
        L(J, 1004, new x01(J, de3Var, (byte) 8));
    }

    @Override // zk3
    public final void i(int i, uk3 uk3Var, de3 de3Var) {
        wc J = J(i, uk3Var);
        L(J, 1005, new ta1(J, (Object) de3Var, (byte) 23));
    }

    @Override // xx4
    public final void j(fm fmVar) {
        wc K = K();
        L(K, 20, new bw0(K, fmVar, (byte) 18));
    }

    @Override // hl1
    public final void k(int i, uk3 uk3Var, int i2) {
        wc J = J(i, uk3Var);
        L(J, 1022, new ta1(J, i2, (byte) 14));
    }

    @Override // xx4
    public final void l(boolean z) {
        wc G = G();
        L(G, 3, new ta1(G, z, (byte) 20));
    }

    @Override // hl1
    public final void m(int i, uk3 uk3Var, ke2 ke2Var) {
        wc J = J(i, uk3Var);
        L(J, 1023, new wa1(J, ke2Var, (byte) 1));
    }

    @Override // xx4
    public final void n(int i, boolean z) {
        wc G = G();
        L(G, 5, new bw0(G, z, i, (byte) 26));
    }

    @Override // xx4
    public final void o(float f) {
        wc K = K();
        L(K, 22, new wa1(K, f));
    }

    @Override // xx4
    public final void onIsPlayingChanged(boolean z) {
        wc G = G();
        L(G, 7, new bw0(G, z));
    }

    @Override // xx4
    public final void onPlaybackParametersChanged(jx4 jx4Var) {
        wc G = G();
        L(G, 12, new bw0(G, jx4Var, (byte) 15));
    }

    @Override // xx4
    public final void onPlaybackStateChanged(int i) {
        wc G = G();
        L(G, 4, new ta1(G, i, (byte) 0));
    }

    @Override // xx4
    public final void onPlayerError(hx4 hx4Var) {
        uk3 uk3Var;
        wc G = (!(hx4Var instanceof gr1) || (uk3Var = ((gr1) hx4Var).w) == null) ? G() : H(uk3Var);
        L(G, 10, new rs0(G, hx4Var, (byte) 12));
    }

    @Override // xx4
    public final void onPlayerStateChanged(boolean z, int i) {
        wc G = G();
        L(G, -1, new bw0(G, z, i, (byte) 17));
    }

    @Override // xx4
    public final void onPositionDiscontinuity(yx4 yx4Var, yx4 yx4Var2, int i) {
        if (i == 1) {
            this.n = false;
        }
        xr1 xr1Var = this.h;
        xr1Var.getClass();
        ag agVar = this.d;
        agVar.d = ag.f(xr1Var, (sj2) agVar.b, (uk3) agVar.e, (hg6) agVar.a);
        wc G = G();
        L(G, 11, new ua1(G, yx4Var, i, yx4Var2));
    }

    @Override // xx4
    public final void onRepeatModeChanged(int i) {
        wc G = G();
        L(G, 8, new ta1(G, i, (byte) 1));
    }

    @Override // xx4
    public final void onTrackSelectionParametersChanged(km6 km6Var) {
        wc G = G();
        L(G, 19, new ta1(G, (Object) km6Var, (byte) 26));
    }

    @Override // xx4
    public final void onTracksChanged(nm6 nm6Var) {
        wc G = G();
        L(G, 2, new bw0(G, nm6Var, (byte) 25));
    }

    @Override // xx4
    public final void onVideoSizeChanged(uv6 uv6Var) {
        wc K = K();
        L(K, 25, new va1(K, uv6Var));
    }

    @Override // xx4
    public final void p(int i, zd3 zd3Var) {
        wc G = G();
        L(G, 1, new wa1(G, zd3Var, i));
    }

    @Override // zk3
    public final void q(int i, uk3 uk3Var, my2 my2Var, de3 de3Var) {
        wc J = J(i, uk3Var);
        L(J, 1002, new ta1(J, (Object) my2Var, (Object) de3Var, (byte) 12));
    }

    @Override // zk3
    public final void r(int i, uk3 uk3Var, my2 my2Var, de3 de3Var) {
        wc J = J(i, uk3Var);
        L(J, 1001, new ta1(J, (Object) my2Var, (Object) de3Var, (byte) 16));
    }

    @Override // xx4
    public final void s(boolean z) {
        wc G = G();
        L(G, 9, new wa1(G, z));
    }

    @Override // zk3
    public final void t(int i, uk3 uk3Var, my2 my2Var, de3 de3Var, IOException iOException, boolean z) {
        wc J = J(i, uk3Var);
        L(J, 1003, new rs0(J, my2Var, de3Var, iOException, z));
    }

    @Override // xx4
    public final void u(n61 n61Var) {
        wc G = G();
        L(G, 27, new ta1(G, (Object) n61Var, (byte) 2));
    }

    @Override // hl1
    public final void v(int i, uk3 uk3Var) {
        wc J = J(i, uk3Var);
        L(J, 1025, new wa1(J));
    }

    @Override // xx4
    public final void w(hx4 hx4Var) {
        uk3 uk3Var;
        wc G = (!(hx4Var instanceof gr1) || (uk3Var = ((gr1) hx4Var).w) == null) ? G() : H(uk3Var);
        L(G, 10, new bw0(G, hx4Var, (byte) 24));
    }

    @Override // xx4
    public final void x(he3 he3Var) {
        wc G = G();
        L(G, 14, new ta1(G, (Object) he3Var, (byte) 9));
    }

    @Override // xx4
    public final void y(he3 he3Var) {
        wc G = G();
        L(G, 15, new wa1(G, he3Var, (byte) 3));
    }

    @Override // xx4
    public final void z(kg6 kg6Var, int i) {
        xr1 xr1Var = this.h;
        xr1Var.getClass();
        ag agVar = this.d;
        agVar.d = ag.f(xr1Var, (sj2) agVar.b, (uk3) agVar.e, (hg6) agVar.a);
        agVar.l(xr1Var.q0());
        wc G = G();
        L(G, 0, new wa1(G, i));
    }

    @Override // xx4
    public final void onRenderedFirstFrame() {
    }

    @Override // xx4
    public final void c(wx4 wx4Var) {
    }

    @Override // xx4
    public final void e(boolean z) {
    }

    @Override // xx4
    public final void f(int i) {
    }
}
