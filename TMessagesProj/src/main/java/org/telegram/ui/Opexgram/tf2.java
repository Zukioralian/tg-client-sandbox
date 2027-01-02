package org.telegram.ui.Opexgram;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import java.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public final class tf2 extends bv {
    public final hc1 i;
    public final vg5 j;
    public final wf8 k;
    public final jl1 l;
    public final kf9 m;
    public final boolean n;
    public final int o;
    public final lc1 p;
    public final long q;
    public td3 r;
    public um6 s;
    public zd3 t;

    static {
        ae3.a("media3.exoplayer.hls");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public tf2(zd3 zd3Var, vg5 vg5Var, hc1 hc1Var, wf8 wf8Var, jl1 jl1Var, kf9 kf9Var, lc1 lc1Var, long j, boolean z, int i) {
        this.t = zd3Var;
        this.r = zd3Var.c;
        this.j = vg5Var;
        this.i = hc1Var;
        this.k = wf8Var;
        this.l = jl1Var;
        this.m = kf9Var;
        this.p = lc1Var;
        this.q = j;
        this.n = z;
        this.o = i;
    }

    public static nf2 u(sj2 sj2Var, long j) {
        nf2 nf2Var = null;
        for (int i = 0; i < sj2Var.size(); i++) {
            nf2 nf2Var2 = (nf2) sj2Var.get(i);
            if (nf2Var2.e > j) {
                break;
            }
            if (nf2Var2.s) {
                nf2Var = nf2Var2;
            }
        }
        return nf2Var;
    }

    @Override // wk3
    public final boolean a(zd3 zd3Var) {
        zd3 b = b();
        ud3 ud3Var = b.b;
        ud3Var.getClass();
        ud3 ud3Var2 = zd3Var.b;
        return ud3Var2 != null && ud3Var2.a.equals(ud3Var.a) && ud3Var2.e.equals(ud3Var.e) && Objects.equals(ud3Var2.c, ud3Var.c) && b.c.equals(zd3Var.c);
    }

    @Override // wk3
    public final synchronized zd3 b() {
        return this.t;
    }

    @Override // wk3
    public final void c() {
        try {
        lc1 lc1Var = this.p;
        di diVar = lc1Var.h;
        if (diVar != null) {
            diVar.b();
        }
        wr4 wr4Var = lc1Var.s;
        if (wr4Var != null) {
            throw wr4Var;
        }
        Uri uri = lc1Var.z;
        if (uri != null) {
            lc1Var.k(uri);
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // wk3
    public final synchronized void f(zd3 zd3Var) {
        this.t = zd3Var;
    }

    @Override // wk3
    public final re3 g(uk3 uk3Var, di diVar, long j) {
        gg i = i(uk3Var);
        gl1 gl1Var = new gl1(this.d.c, 0, uk3Var);
        um6 um6Var = this.s;
        ey4 ey4Var = this.g;
        ey4Var.getClass();
        return new jf2(this.i, this.p, this.j, um6Var, this.l, gl1Var, this.m, i, diVar, this.k, this.n, this.o, ey4Var);
    }

    @Override // wk3
    public final void h(re3 re3Var) {
        jf2 jf2Var = (jf2) re3Var;
        jf2Var.b.e.remove(jf2Var);
        for (jg2 jg2Var : jf2Var.F) {
            if (jg2Var.P) {
                for (ig2 ig2Var : jg2Var.H) {
                    ig2Var.e();
                    dl1 dl1Var = ig2Var.h;
                    if (dl1Var != null) {
                        dl1Var.c(ig2Var.e);
                        ig2Var.h = null;
                        ig2Var.g = null;
                    }
                }
            }
            gf2 gf2Var = jg2Var.d;
            int l = gf2Var.s.l();
            lc1 lc1Var = gf2Var.g;
            Uri b = gf2Var.e[l].b();
            kc1 kc1Var = (kc1) lc1Var.d.get(b);
            if (kc1Var != null) {
                HashMap hashMap = kc1Var.b;
                wy8.p(hashMap.containsKey(b));
                jc1 jc1Var = (jc1) hashMap.get(b);
                jc1Var.getClass();
                jc1Var.s = false;
            }
            gf2Var.o = null;
            jg2Var.p.Q(jg2Var);
            jg2Var.z.removeCallbacksAndMessages(null);
            jg2Var.T = true;
            jg2Var.E.clear();
        }
        jf2Var.y = null;
    }

    @Override // bv
    public final void o(um6 um6Var) {
        this.s = um6Var;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        ey4 ey4Var = this.g;
        ey4Var.getClass();
        jl1 jl1Var = this.l;
        jl1Var.g(myLooper, ey4Var);
        jl1Var.a();
        gg i = i(null);
        ud3 ud3Var = b().b;
        ud3Var.getClass();
        Uri uri = ud3Var.a;
        gb1 gb1Var = this.h;
        gb1Var.getClass();
        Handler q = et6.q(null);
        lc1 lc1Var = this.p;
        lc1Var.l = q;
        lc1Var.f = i;
        lc1Var.n = this;
        lc1Var.p = gb1Var;
        Map map = Collections.EMPTY_MAP;
        wy8.l(uri, "The uri must be set.");
        yr4 yr4Var = new yr4(((q81) lc1Var.a.b).createDataSource(), new y81(uri, 1, null, map, 0L, -1L, null, 1), 4, lc1Var.b.m());
        wy8.p(lc1Var.h == null);
        di diVar = new di("DefaultHlsPlaylistTracker:MultivariantPlaylist");
        lc1Var.h = diVar;
        diVar.W(yr4Var, lc1Var, lc1Var.c.m(yr4Var.c));
    }

    @Override // bv
    public final void r() {
        lc1 lc1Var = this.p;
        HashMap hashMap = lc1Var.d;
        lc1Var.z = null;
        lc1Var.E = null;
        lc1Var.r = null;
        hf2 hf2Var = lc1Var.t;
        if (hf2Var != null) {
            hf2Var.f();
        }
        lc1Var.v = null;
        lc1Var.w = null;
        lc1Var.x = null;
        lc1Var.y = null;
        lc1Var.s = null;
        lc1Var.H = -9223372036854775807L;
        lc1Var.h.Q(null);
        lc1Var.h = null;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((kc1) it.next()).b.values().iterator();
            while (it2.hasNext()) {
                ((jc1) it2.next()).c.Q(null);
            }
        }
        lc1Var.l.removeCallbacksAndMessages(null);
        lc1Var.l = null;
        lc1Var.p = null;
        hashMap.clear();
        this.l.release();
    }

    public final void v(sf2 sf2Var) {
        long j;
        uv5 uv5Var;
        long j2;
        long j3 = 0L;
        long j4;
        boolean z = sf2Var.p;
        boolean z2 = sf2Var.g;
        sj2 sj2Var = sf2Var.r;
        long j5 = sf2Var.u;
        long j6 = sf2Var.e;
        byte b = sf2Var.d;
        long j7 = sf2Var.h;
        long i0 = z ? et6.i0(j7) : -9223372036854775807L;
        long j8 = (b == 2 || b == 1) ? i0 : -9223372036854775807L;
        lc1 lc1Var = this.p;
        lc1Var.r.getClass();
        cp9 cp9Var = new cp9((byte) 18);
        if (lc1Var.G) {
            rf2 rf2Var = sf2Var.v;
            long j9 = rf2Var.c;
            long j10 = rf2Var.d;
            long j11 = j7 - lc1Var.H;
            boolean z3 = sf2Var.o;
            long j12 = z3 ? j11 + j5 : -9223372036854775807L;
            long T = sf2Var.p ? et6.T(et6.E(this.q)) - (j7 + j5) : 0L;
            long j13 = this.r.a;
            if (j13 != -9223372036854775807L) {
                j2 = et6.T(j13);
            } else {
                j2 = (j6 != -9223372036854775807L ? j5 - j6 : (j10 == -9223372036854775807L || sf2Var.n == -9223372036854775807L) ? j9 != -9223372036854775807L ? j9 : 3 * sf2Var.m : j10) + T;
            }
            long j14 = j5 + T;
            long j15 = et6.j(j2, T, j14);
            td3 td3Var = b().c;
            boolean z4 = false;
            boolean z5 = td3Var.d == -3.4028235E38f && td3Var.e == -3.4028235E38f && j9 == -9223372036854775807L && j10 == -9223372036854775807L;
            sd3 a = this.r.a();
            a.a = et6.i0(j15);
            a.d = z5 ? 1.0f : this.r.d;
            a.e = z5 ? 1.0f : this.r.e;
            td3 td3Var2 = new td3(a);
            this.r = td3Var2;
            if (j6 == -9223372036854775807L) {
                j6 = j14 - et6.T(td3Var2.a);
            }
            if (z2) {
                j4 = j6;
            } else {
                nf2 u = u(sf2Var.s, j6);
                if (u != null) {
                    j3 = u.e;
                } else if (sj2Var.isEmpty()) {
                    j4 = 0;
                } else {
                    pf2 pf2Var = (pf2) sj2Var.get(et6.d(sj2Var, Long.valueOf(j6), true));
                    nf2 u2 = u(pf2Var.t, j6);
                    j3 = u2 != null ? u2.e : pf2Var.e;
                }
                j4 = j3;
            }
            if (b == 2 && sf2Var.f) {
                z4 = true;
            }
            uv5Var = new uv5(j8, i0, j12, sf2Var.u, j11, j4, true, !z3, z4, cp9Var, b(), this.r);
        } else {
            if (j6 == -9223372036854775807L || sj2Var.isEmpty()) {
                j = 0;
            } else {
                if (!z2 && j6 != j5) {
                    j6 = ((pf2) sj2Var.get(et6.d(sj2Var, Long.valueOf(j6), true))).e;
                }
                j = j6;
            }
            long j16 = sf2Var.u;
            uv5Var = new uv5(j8, i0, j16, j16, 0L, j, true, false, true, cp9Var, b(), null);
        }
        p(uv5Var);
    }
}
