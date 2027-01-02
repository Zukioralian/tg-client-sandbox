package org.telegram.ui.Opexgram;
import android.os.RemoteException;
import java.lang.ref.WeakReference;

public final class ui3 implements xx4 {
    public final WeakReference a;
    public final WeakReference b;

    public ui3(wi3 wi3Var, ky4 ky4Var) {
        this.a = new WeakReference(wi3Var);
        this.b = new WeakReference(ky4Var);
    }

    @Override // xx4
    public final void A(gb5 gb5Var) {
    }

    @Override // xx4
    public final void C(vx4 vx4Var) {
        wi3 g = g();
        if (g != null) {
            g.t();
            if (((ky4) this.b.get()) == null) {
                return;
            }
            g.f(vx4Var);
        }
    }

    @Override // xx4
    public final void D(tu3 tu3Var) {
    }

    @Override // xx4
    public final void E(int i, int i2) {
        wi3 g = g();
        if (g != null) {
            g.t();
            if (((ky4) this.b.get()) == null) {
                return;
            }
            g.d(new iy(i, i2, (byte) 3));
        }
    }

    @Override // xx4
    public final void a(int i) {
        wi3 g = g();
        if (g != null) {
            g.t();
            if (((ky4) this.b.get()) == null) {
                return;
            }
            gy4 gy4Var = g.s;
            hx4 hx4Var = gy4Var.a;
            int i2 = gy4Var.b;
            qr5 qr5Var = gy4Var.c;
            yx4 yx4Var = gy4Var.d;
            yx4 yx4Var2 = gy4Var.e;
            int i3 = gy4Var.f;
            jx4 jx4Var = gy4Var.g;
            int i4 = gy4Var.h;
            boolean z = gy4Var.i;
            kg6 kg6Var = gy4Var.j;
            int i5 = gy4Var.k;
            uv6 uv6Var = gy4Var.l;
            he3 he3Var = gy4Var.m;
            float f = gy4Var.n;
            float f2 = gy4Var.o;
            fm fmVar = gy4Var.q;
            n61 n61Var = gy4Var.r;
            tf1 tf1Var = gy4Var.s;
            int i6 = gy4Var.t;
            boolean z2 = gy4Var.u;
            boolean z3 = gy4Var.v;
            int i7 = gy4Var.w;
            boolean z4 = gy4Var.x;
            boolean z5 = gy4Var.y;
            int i8 = gy4Var.z;
            int i9 = gy4Var.A;
            he3 he3Var2 = gy4Var.B;
            long j = gy4Var.C;
            long j2 = gy4Var.D;
            long j3 = gy4Var.E;
            nm6 nm6Var = gy4Var.F;
            km6 km6Var = gy4Var.G;
            wy8.p(kg6Var.p() || qr5Var.a.b < kg6Var.o());
            g.s = new gy4(hx4Var, i2, qr5Var, yx4Var, yx4Var2, i3, jx4Var, i4, z, uv6Var, kg6Var, i5, he3Var, f, f2, fmVar, i, n61Var, tf1Var, i6, z2, z3, i7, i8, i9, z4, z5, he3Var2, j, j2, j3, nm6Var, km6Var);
            g.c.a(true, true);
            try { if (false) OpexgramThrow.declare(RemoteException.class);
                g.h.k.getClass();
            } catch (RemoteException e) {
                ak7.d("MediaSessionImpl", "Exception in using media1 API", e);
            }
        }
    }

    @Override // xx4
    public final void b(int i) {
        wi3 g = g();
        if (g != null) {
            g.t();
            if (((ky4) this.b.get()) == null) {
                return;
            }
            gy4 gy4Var = g.s;
            g.s = gy4Var.b(gy4Var.w, i, gy4Var.v);
            g.c.a(true, true);
            try { if (false) OpexgramThrow.declare(RemoteException.class);
                pj3 pj3Var = (pj3) g.h.k.e;
                wi3 wi3Var = pj3Var.i;
                wi3Var.t();
                pj3Var.P(wi3Var.t);
            } catch (RemoteException e) {
                ak7.d("MediaSessionImpl", "Exception in using media1 API", e);
            }
        }
    }

    @Override // xx4
    public final void c(wx4 wx4Var) {
    }

    @Override // xx4
    public final void d(boolean z) {
    }

    @Override // xx4
    public final void e(boolean z) {
    }

    @Override // xx4
    public final void f(int i) {
    }

    public final wi3 g() {
        return (wi3) this.a.get();
    }

    @Override // xx4
    public final void j(fm fmVar) {
        wi3 g = g();
        if (g != null) {
            g.t();
            if (((ky4) this.b.get()) == null) {
                return;
            }
            gy4 gy4Var = g.s;
            hx4 hx4Var = gy4Var.a;
            int i = gy4Var.b;
            qr5 qr5Var = gy4Var.c;
            yx4 yx4Var = gy4Var.d;
            yx4 yx4Var2 = gy4Var.e;
            int i2 = gy4Var.f;
            jx4 jx4Var = gy4Var.g;
            int i3 = gy4Var.h;
            boolean z = gy4Var.i;
            kg6 kg6Var = gy4Var.j;
            int i4 = gy4Var.k;
            uv6 uv6Var = gy4Var.l;
            he3 he3Var = gy4Var.m;
            float f = gy4Var.n;
            float f2 = gy4Var.o;
            int i5 = gy4Var.p;
            n61 n61Var = gy4Var.r;
            tf1 tf1Var = gy4Var.s;
            int i6 = gy4Var.t;
            boolean z2 = gy4Var.u;
            boolean z3 = gy4Var.v;
            int i7 = gy4Var.w;
            boolean z4 = gy4Var.x;
            boolean z5 = gy4Var.y;
            int i8 = gy4Var.z;
            int i9 = gy4Var.A;
            he3 he3Var2 = gy4Var.B;
            long j = gy4Var.C;
            long j2 = gy4Var.D;
            long j3 = gy4Var.E;
            nm6 nm6Var = gy4Var.F;
            km6 km6Var = gy4Var.G;
            wy8.p(kg6Var.p() || qr5Var.a.b < kg6Var.o());
            g.s = new gy4(hx4Var, i, qr5Var, yx4Var, yx4Var2, i2, jx4Var, i3, z, uv6Var, kg6Var, i4, he3Var, f, f2, fmVar, i5, n61Var, tf1Var, i6, z2, z3, i7, i8, i9, z4, z5, he3Var2, j, j2, j3, nm6Var, km6Var);
            g.c.a(true, true);
            try { if (false) OpexgramThrow.declare(RemoteException.class);
                pj3 pj3Var = (pj3) g.h.k.e;
                wi3 wi3Var = pj3Var.i;
                wi3Var.t();
                wi3Var.t.z().getClass();
                ((di3) pj3Var.o.b).a.setPlaybackToLocal(fmVar.b());
            } catch (RemoteException e) {
                ak7.d("MediaSessionImpl", "Exception in using media1 API", e);
            }
        }
    }

    @Override // xx4
    public final void l(boolean z) {
        wi3 g = g();
        if (g != null) {
            g.t();
            if (((ky4) this.b.get()) == null) {
                return;
            }
            gy4 gy4Var = g.s;
            hx4 hx4Var = gy4Var.a;
            int i = gy4Var.b;
            qr5 qr5Var = gy4Var.c;
            yx4 yx4Var = gy4Var.d;
            yx4 yx4Var2 = gy4Var.e;
            int i2 = gy4Var.f;
            jx4 jx4Var = gy4Var.g;
            int i3 = gy4Var.h;
            boolean z2 = gy4Var.i;
            kg6 kg6Var = gy4Var.j;
            int i4 = gy4Var.k;
            uv6 uv6Var = gy4Var.l;
            he3 he3Var = gy4Var.m;
            float f = gy4Var.n;
            float f2 = gy4Var.o;
            int i5 = gy4Var.p;
            fm fmVar = gy4Var.q;
            n61 n61Var = gy4Var.r;
            tf1 tf1Var = gy4Var.s;
            int i6 = gy4Var.t;
            boolean z3 = gy4Var.u;
            boolean z4 = gy4Var.v;
            int i7 = gy4Var.w;
            boolean z5 = gy4Var.x;
            int i8 = gy4Var.z;
            int i9 = gy4Var.A;
            he3 he3Var2 = gy4Var.B;
            long j = gy4Var.C;
            long j2 = gy4Var.D;
            long j3 = gy4Var.E;
            nm6 nm6Var = gy4Var.F;
            km6 km6Var = gy4Var.G;
            wy8.p(kg6Var.p() || qr5Var.a.b < kg6Var.o());
            g.s = new gy4(hx4Var, i, qr5Var, yx4Var, yx4Var2, i2, jx4Var, i3, z2, uv6Var, kg6Var, i4, he3Var, f, f2, fmVar, i5, n61Var, tf1Var, i6, z3, z4, i7, i8, i9, z5, z, he3Var2, j, j2, j3, nm6Var, km6Var);
            g.c.a(true, true);
            try { if (false) OpexgramThrow.declare(RemoteException.class);
                g.h.k.getClass();
            } catch (RemoteException e) {
                ak7.d("MediaSessionImpl", "Exception in using media1 API", e);
            }
            g.r();
        }
    }

    @Override // xx4
    public final void n(int i, boolean z) {
        wi3 g = g();
        if (g != null) {
            g.t();
            if (((ky4) this.b.get()) == null) {
                return;
            }
            gy4 gy4Var = g.s;
            g.s = gy4Var.b(i, gy4Var.z, z);
            g.c.a(true, true);
            try { if (false) OpexgramThrow.declare(RemoteException.class);
                pj3 pj3Var = (pj3) g.h.k.e;
                wi3 wi3Var = pj3Var.i;
                wi3Var.t();
                pj3Var.P(wi3Var.t);
            } catch (RemoteException e) {
                ak7.d("MediaSessionImpl", "Exception in using media1 API", e);
            }
        }
    }

    @Override // xx4
    public final void o(float f) {
        wi3 g = g();
        if (g == null) {
            return;
        }
        g.t();
        gy4 gy4Var = g.s;
        hx4 hx4Var = gy4Var.a;
        int i = gy4Var.b;
        qr5 qr5Var = gy4Var.c;
        yx4 yx4Var = gy4Var.d;
        yx4 yx4Var2 = gy4Var.e;
        int i2 = gy4Var.f;
        jx4 jx4Var = gy4Var.g;
        int i3 = gy4Var.h;
        boolean z = gy4Var.i;
        kg6 kg6Var = gy4Var.j;
        int i4 = gy4Var.k;
        uv6 uv6Var = gy4Var.l;
        he3 he3Var = gy4Var.m;
        float f2 = gy4Var.n;
        int i5 = gy4Var.p;
        fm fmVar = gy4Var.q;
        n61 n61Var = gy4Var.r;
        tf1 tf1Var = gy4Var.s;
        int i6 = gy4Var.t;
        boolean z2 = gy4Var.u;
        boolean z3 = gy4Var.v;
        int i7 = gy4Var.w;
        boolean z4 = gy4Var.x;
        boolean z5 = gy4Var.y;
        int i8 = gy4Var.z;
        int i9 = gy4Var.A;
        he3 he3Var2 = gy4Var.B;
        long j = gy4Var.C;
        long j2 = gy4Var.D;
        long j3 = gy4Var.E;
        nm6 nm6Var = gy4Var.F;
        km6 km6Var = gy4Var.G;
        if (f != 0.0f) {
            f2 = f;
        }
        wy8.p(kg6Var.p() || qr5Var.a.b < kg6Var.o());
        g.s = new gy4(hx4Var, i, qr5Var, yx4Var, yx4Var2, i2, jx4Var, i3, z, uv6Var, kg6Var, i4, he3Var, f, f2, fmVar, i5, n61Var, tf1Var, i6, z2, z3, i7, i8, i9, z4, z5, he3Var2, j, j2, j3, nm6Var, km6Var);
        g.c.a(true, true);
        try { if (false) OpexgramThrow.declare(RemoteException.class);
            g.h.k.getClass();
        } catch (RemoteException e) {
            ak7.d("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    @Override // xx4
    public final void onIsPlayingChanged(boolean z) {
        wi3 g = g();
        if (g != null) {
            g.t();
            if (((ky4) this.b.get()) == null) {
                return;
            }
            gy4 gy4Var = g.s;
            hx4 hx4Var = gy4Var.a;
            int i = gy4Var.b;
            qr5 qr5Var = gy4Var.c;
            yx4 yx4Var = gy4Var.d;
            yx4 yx4Var2 = gy4Var.e;
            int i2 = gy4Var.f;
            jx4 jx4Var = gy4Var.g;
            int i3 = gy4Var.h;
            boolean z2 = gy4Var.i;
            kg6 kg6Var = gy4Var.j;
            int i4 = gy4Var.k;
            uv6 uv6Var = gy4Var.l;
            he3 he3Var = gy4Var.m;
            float f = gy4Var.n;
            float f2 = gy4Var.o;
            int i5 = gy4Var.p;
            fm fmVar = gy4Var.q;
            n61 n61Var = gy4Var.r;
            tf1 tf1Var = gy4Var.s;
            int i6 = gy4Var.t;
            boolean z3 = gy4Var.u;
            boolean z4 = gy4Var.v;
            int i7 = gy4Var.w;
            boolean z5 = gy4Var.y;
            int i8 = gy4Var.z;
            int i9 = gy4Var.A;
            he3 he3Var2 = gy4Var.B;
            long j = gy4Var.C;
            long j2 = gy4Var.D;
            long j3 = gy4Var.E;
            nm6 nm6Var = gy4Var.F;
            km6 km6Var = gy4Var.G;
            wy8.p(kg6Var.p() || qr5Var.a.b < kg6Var.o());
            g.s = new gy4(hx4Var, i, qr5Var, yx4Var, yx4Var2, i2, jx4Var, i3, z2, uv6Var, kg6Var, i4, he3Var, f, f2, fmVar, i5, n61Var, tf1Var, i6, z3, z4, i7, i8, i9, z, z5, he3Var2, j, j2, j3, nm6Var, km6Var);
            g.c.a(true, true);
            try { if (false) OpexgramThrow.declare(RemoteException.class);
                pj3 pj3Var = (pj3) g.h.k.e;
                wi3 wi3Var = pj3Var.i;
                wi3Var.t();
                pj3Var.P(wi3Var.t);
            } catch (RemoteException e) {
                ak7.d("MediaSessionImpl", "Exception in using media1 API", e);
            }
            g.r();
        }
    }

    @Override // xx4
    public final void onPlaybackParametersChanged(jx4 jx4Var) {
        wi3 g = g();
        if (g != null) {
            g.t();
            if (((ky4) this.b.get()) == null) {
                return;
            }
            gy4 gy4Var = g.s;
            hx4 hx4Var = gy4Var.a;
            int i = gy4Var.b;
            qr5 qr5Var = gy4Var.c;
            yx4 yx4Var = gy4Var.d;
            yx4 yx4Var2 = gy4Var.e;
            int i2 = gy4Var.f;
            int i3 = gy4Var.h;
            boolean z = gy4Var.i;
            kg6 kg6Var = gy4Var.j;
            int i4 = gy4Var.k;
            uv6 uv6Var = gy4Var.l;
            he3 he3Var = gy4Var.m;
            float f = gy4Var.n;
            float f2 = gy4Var.o;
            int i5 = gy4Var.p;
            fm fmVar = gy4Var.q;
            n61 n61Var = gy4Var.r;
            tf1 tf1Var = gy4Var.s;
            int i6 = gy4Var.t;
            boolean z2 = gy4Var.u;
            boolean z3 = gy4Var.v;
            int i7 = gy4Var.w;
            boolean z4 = gy4Var.x;
            boolean z5 = gy4Var.y;
            int i8 = gy4Var.z;
            int i9 = gy4Var.A;
            he3 he3Var2 = gy4Var.B;
            long j = gy4Var.C;
            long j2 = gy4Var.D;
            long j3 = gy4Var.E;
            nm6 nm6Var = gy4Var.F;
            km6 km6Var = gy4Var.G;
            wy8.p(kg6Var.p() || qr5Var.a.b < kg6Var.o());
            g.s = new gy4(hx4Var, i, qr5Var, yx4Var, yx4Var2, i2, jx4Var, i3, z, uv6Var, kg6Var, i4, he3Var, f, f2, fmVar, i5, n61Var, tf1Var, i6, z2, z3, i7, i8, i9, z4, z5, he3Var2, j, j2, j3, nm6Var, km6Var);
            g.c.a(true, true);
            try { if (false) OpexgramThrow.declare(RemoteException.class);
                pj3 pj3Var = (pj3) g.h.k.e;
                wi3 wi3Var = pj3Var.i;
                wi3Var.t();
                pj3Var.P(wi3Var.t);
            } catch (RemoteException e) {
                ak7.d("MediaSessionImpl", "Exception in using media1 API", e);
            }
        }
    }

    @Override // xx4
    public final void onPlaybackStateChanged(int i) {
        wi3 g = g();
        if (g != null) {
            g.t();
            ky4 ky4Var = (ky4) this.b.get();
            if (ky4Var == null) {
                return;
            }
            gy4 gy4Var = g.s;
            hx4 N = ky4Var.N();
            int i2 = gy4Var.b;
            qr5 qr5Var = gy4Var.c;
            yx4 yx4Var = gy4Var.d;
            yx4 yx4Var2 = gy4Var.e;
            int i3 = gy4Var.f;
            jx4 jx4Var = gy4Var.g;
            int i4 = gy4Var.h;
            boolean z = gy4Var.i;
            kg6 kg6Var = gy4Var.j;
            int i5 = gy4Var.k;
            uv6 uv6Var = gy4Var.l;
            he3 he3Var = gy4Var.m;
            float f = gy4Var.n;
            float f2 = gy4Var.o;
            int i6 = gy4Var.p;
            fm fmVar = gy4Var.q;
            n61 n61Var = gy4Var.r;
            tf1 tf1Var = gy4Var.s;
            int i7 = gy4Var.t;
            boolean z2 = gy4Var.u;
            boolean z3 = gy4Var.v;
            int i8 = gy4Var.w;
            boolean z4 = gy4Var.y;
            int i9 = gy4Var.z;
            he3 he3Var2 = gy4Var.B;
            long j = gy4Var.C;
            long j2 = gy4Var.D;
            long j3 = gy4Var.E;
            nm6 nm6Var = gy4Var.F;
            km6 km6Var = gy4Var.G;
            boolean z5 = false;
            if (i == 3 && z3 && i9 == 0) {
                z5 = true;
            }
            wy8.p(kg6Var.p() || qr5Var.a.b < kg6Var.o());
            g.s = new gy4(N, i2, qr5Var, yx4Var, yx4Var2, i3, jx4Var, i4, z, uv6Var, kg6Var, i5, he3Var, f, f2, fmVar, i6, n61Var, tf1Var, i7, z2, z3, i8, i9, i, z5, z4, he3Var2, j, j2, j3, nm6Var, km6Var);
            g.c.a(true, true);
            try { if (false) OpexgramThrow.declare(RemoteException.class);
                nj3 nj3Var = g.h.k;
                ky4Var.N();
                pj3 pj3Var = (pj3) nj3Var.e;
                wi3 wi3Var = pj3Var.i;
                wi3Var.t();
                pj3Var.P(wi3Var.t);
            } catch (RemoteException e) {
                ak7.d("MediaSessionImpl", "Exception in using media1 API", e);
            }
        }
    }

    @Override // xx4
    public final void onPlayerError(hx4 hx4Var) {
        wi3 g = g();
        if (g != null) {
            g.t();
            if (((ky4) this.b.get()) == null) {
                return;
            }
            gy4 gy4Var = g.s;
            int i = gy4Var.b;
            qr5 qr5Var = gy4Var.c;
            yx4 yx4Var = gy4Var.d;
            yx4 yx4Var2 = gy4Var.e;
            int i2 = gy4Var.f;
            jx4 jx4Var = gy4Var.g;
            int i3 = gy4Var.h;
            boolean z = gy4Var.i;
            kg6 kg6Var = gy4Var.j;
            int i4 = gy4Var.k;
            uv6 uv6Var = gy4Var.l;
            he3 he3Var = gy4Var.m;
            float f = gy4Var.n;
            float f2 = gy4Var.o;
            int i5 = gy4Var.p;
            fm fmVar = gy4Var.q;
            n61 n61Var = gy4Var.r;
            tf1 tf1Var = gy4Var.s;
            int i6 = gy4Var.t;
            boolean z2 = gy4Var.u;
            boolean z3 = gy4Var.v;
            int i7 = gy4Var.w;
            boolean z4 = gy4Var.x;
            boolean z5 = gy4Var.y;
            int i8 = gy4Var.z;
            int i9 = gy4Var.A;
            he3 he3Var2 = gy4Var.B;
            long j = gy4Var.C;
            long j2 = gy4Var.D;
            long j3 = gy4Var.E;
            nm6 nm6Var = gy4Var.F;
            km6 km6Var = gy4Var.G;
            wy8.p(kg6Var.p() || qr5Var.a.b < kg6Var.o());
            g.s = new gy4(hx4Var, i, qr5Var, yx4Var, yx4Var2, i2, jx4Var, i3, z, uv6Var, kg6Var, i4, he3Var, f, f2, fmVar, i5, n61Var, tf1Var, i6, z2, z3, i7, i8, i9, z4, z5, he3Var2, j, j2, j3, nm6Var, km6Var);
            g.c.a(true, true);
            try { if (false) OpexgramThrow.declare(RemoteException.class);
                pj3 pj3Var = (pj3) g.h.k.e;
                wi3 wi3Var = pj3Var.i;
                wi3Var.t();
                pj3Var.P(wi3Var.t);
            } catch (RemoteException e) {
                ak7.d("MediaSessionImpl", "Exception in using media1 API", e);
            }
        }
    }

    @Override // xx4
    public final void onPlayerStateChanged(boolean z, int i) {
    }

    @Override // xx4
    public final void onPositionDiscontinuity(yx4 yx4Var, yx4 yx4Var2, int i) {
        wi3 g = g();
        if (g != null) {
            g.t();
            if (((ky4) this.b.get()) == null) {
                return;
            }
            gy4 gy4Var = g.s;
            hx4 hx4Var = gy4Var.a;
            int i2 = gy4Var.b;
            qr5 qr5Var = gy4Var.c;
            jx4 jx4Var = gy4Var.g;
            int i3 = gy4Var.h;
            boolean z = gy4Var.i;
            kg6 kg6Var = gy4Var.j;
            int i4 = gy4Var.k;
            uv6 uv6Var = gy4Var.l;
            he3 he3Var = gy4Var.m;
            float f = gy4Var.n;
            float f2 = gy4Var.o;
            int i5 = gy4Var.p;
            fm fmVar = gy4Var.q;
            n61 n61Var = gy4Var.r;
            tf1 tf1Var = gy4Var.s;
            int i6 = gy4Var.t;
            boolean z2 = gy4Var.u;
            boolean z3 = gy4Var.v;
            int i7 = gy4Var.w;
            boolean z4 = gy4Var.x;
            boolean z5 = gy4Var.y;
            int i8 = gy4Var.z;
            int i9 = gy4Var.A;
            he3 he3Var2 = gy4Var.B;
            long j = gy4Var.C;
            long j2 = gy4Var.D;
            long j3 = gy4Var.E;
            nm6 nm6Var = gy4Var.F;
            km6 km6Var = gy4Var.G;
            wy8.p(kg6Var.p() || qr5Var.a.b < kg6Var.o());
            g.s = new gy4(hx4Var, i2, qr5Var, yx4Var, yx4Var2, i, jx4Var, i3, z, uv6Var, kg6Var, i4, he3Var, f, f2, fmVar, i5, n61Var, tf1Var, i6, z2, z3, i7, i8, i9, z4, z5, he3Var2, j, j2, j3, nm6Var, km6Var);
            g.c.a(true, true);
            try { if (false) OpexgramThrow.declare(RemoteException.class);
                pj3 pj3Var = (pj3) g.h.k.e;
                wi3 wi3Var = pj3Var.i;
                wi3Var.t();
                pj3Var.P(wi3Var.t);
            } catch (RemoteException e) {
                ak7.d("MediaSessionImpl", "Exception in using media1 API", e);
            }
        }
    }

    @Override // xx4
    public final void onRenderedFirstFrame() {
        wi3 g = g();
        if (g != null) {
            g.t();
            di diVar = g.g.b;
            sj2 z = diVar.z();
            for (int i = 0; i < z.size(); i++) {
                rh3 rh3Var = (rh3) z.get(i);
                diVar.Z();
                g.c(rh3Var, new wb3((byte) 5));
            }
        }
    }

    @Override // xx4
    public final void onRepeatModeChanged(int i) {
        wi3 g = g();
        if (g != null) {
            g.t();
            if (((ky4) this.b.get()) == null) {
                return;
            }
            gy4 gy4Var = g.s;
            hx4 hx4Var = gy4Var.a;
            int i2 = gy4Var.b;
            qr5 qr5Var = gy4Var.c;
            yx4 yx4Var = gy4Var.d;
            yx4 yx4Var2 = gy4Var.e;
            int i3 = gy4Var.f;
            jx4 jx4Var = gy4Var.g;
            boolean z = gy4Var.i;
            kg6 kg6Var = gy4Var.j;
            int i4 = gy4Var.k;
            uv6 uv6Var = gy4Var.l;
            he3 he3Var = gy4Var.m;
            float f = gy4Var.n;
            float f2 = gy4Var.o;
            int i5 = gy4Var.p;
            fm fmVar = gy4Var.q;
            n61 n61Var = gy4Var.r;
            tf1 tf1Var = gy4Var.s;
            int i6 = gy4Var.t;
            boolean z2 = gy4Var.u;
            boolean z3 = gy4Var.v;
            int i7 = gy4Var.w;
            boolean z4 = gy4Var.x;
            boolean z5 = gy4Var.y;
            int i8 = gy4Var.z;
            int i9 = gy4Var.A;
            he3 he3Var2 = gy4Var.B;
            long j = gy4Var.C;
            long j2 = gy4Var.D;
            long j3 = gy4Var.E;
            nm6 nm6Var = gy4Var.F;
            km6 km6Var = gy4Var.G;
            wy8.p(kg6Var.p() || qr5Var.a.b < kg6Var.o());
            g.s = new gy4(hx4Var, i2, qr5Var, yx4Var, yx4Var2, i3, jx4Var, i, z, uv6Var, kg6Var, i4, he3Var, f, f2, fmVar, i5, n61Var, tf1Var, i6, z2, z3, i7, i8, i9, z4, z5, he3Var2, j, j2, j3, nm6Var, km6Var);
            g.c.a(true, true);
            try { if (false) OpexgramThrow.declare(RemoteException.class);
                g.h.k.o(i);
            } catch (RemoteException e) {
                ak7.d("MediaSessionImpl", "Exception in using media1 API", e);
            }
        }
    }

    @Override // xx4
    public final void onTrackSelectionParametersChanged(km6 km6Var) {
        wi3 g = g();
        if (g != null) {
            g.t();
            if (((ky4) this.b.get()) == null) {
                return;
            }
            g.s = g.s.d(km6Var);
            g.c.a(true, true);
            g.d(new wb3(km6Var, (byte) 6));
        }
    }

    @Override // xx4
    public final void onTracksChanged(nm6 nm6Var) {
        wi3 g = g();
        if (g != null) {
            g.t();
            if (((ky4) this.b.get()) == null) {
                return;
            }
            g.s = g.s.a(nm6Var);
            g.c.a(true, false);
            g.d(new wb3(nm6Var, (byte) 4));
        }
    }

    @Override // xx4
    public final void onVideoSizeChanged(uv6 uv6Var) {
        wi3 g = g();
        if (g == null) {
            return;
        }
        g.t();
        gy4 gy4Var = g.s;
        hx4 hx4Var = gy4Var.a;
        int i = gy4Var.b;
        qr5 qr5Var = gy4Var.c;
        yx4 yx4Var = gy4Var.d;
        yx4 yx4Var2 = gy4Var.e;
        int i2 = gy4Var.f;
        jx4 jx4Var = gy4Var.g;
        int i3 = gy4Var.h;
        boolean z = gy4Var.i;
        kg6 kg6Var = gy4Var.j;
        int i4 = gy4Var.k;
        he3 he3Var = gy4Var.m;
        float f = gy4Var.n;
        float f2 = gy4Var.o;
        int i5 = gy4Var.p;
        fm fmVar = gy4Var.q;
        n61 n61Var = gy4Var.r;
        tf1 tf1Var = gy4Var.s;
        int i6 = gy4Var.t;
        boolean z2 = gy4Var.u;
        boolean z3 = gy4Var.v;
        int i7 = gy4Var.w;
        boolean z4 = gy4Var.x;
        boolean z5 = gy4Var.y;
        int i8 = gy4Var.z;
        int i9 = gy4Var.A;
        he3 he3Var2 = gy4Var.B;
        long j = gy4Var.C;
        long j2 = gy4Var.D;
        long j3 = gy4Var.E;
        nm6 nm6Var = gy4Var.F;
        km6 km6Var = gy4Var.G;
        wy8.p(kg6Var.p() || qr5Var.a.b < kg6Var.o());
        g.s = new gy4(hx4Var, i, qr5Var, yx4Var, yx4Var2, i2, jx4Var, i3, z, uv6Var, kg6Var, i4, he3Var, f, f2, fmVar, i5, n61Var, tf1Var, i6, z2, z3, i7, i8, i9, z4, z5, he3Var2, j, j2, j3, nm6Var, km6Var);
        g.c.a(true, true);
        try { if (false) OpexgramThrow.declare(RemoteException.class);
            g.h.k.getClass();
        } catch (RemoteException e) {
            ak7.d("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    @Override // xx4
    public final void p(int i, zd3 zd3Var) {
        wi3 g = g();
        if (g != null) {
            g.t();
            if (((ky4) this.b.get()) == null) {
                return;
            }
            gy4 gy4Var = g.s;
            hx4 hx4Var = gy4Var.a;
            qr5 qr5Var = gy4Var.c;
            yx4 yx4Var = gy4Var.d;
            yx4 yx4Var2 = gy4Var.e;
            int i2 = gy4Var.f;
            jx4 jx4Var = gy4Var.g;
            int i3 = gy4Var.h;
            boolean z = gy4Var.i;
            kg6 kg6Var = gy4Var.j;
            int i4 = gy4Var.k;
            uv6 uv6Var = gy4Var.l;
            he3 he3Var = gy4Var.m;
            float f = gy4Var.n;
            float f2 = gy4Var.o;
            int i5 = gy4Var.p;
            fm fmVar = gy4Var.q;
            n61 n61Var = gy4Var.r;
            tf1 tf1Var = gy4Var.s;
            int i6 = gy4Var.t;
            boolean z2 = gy4Var.u;
            boolean z3 = gy4Var.v;
            int i7 = gy4Var.w;
            boolean z4 = gy4Var.x;
            boolean z5 = gy4Var.y;
            int i8 = gy4Var.z;
            int i9 = gy4Var.A;
            he3 he3Var2 = gy4Var.B;
            long j = gy4Var.C;
            long j2 = gy4Var.D;
            long j3 = gy4Var.E;
            nm6 nm6Var = gy4Var.F;
            km6 km6Var = gy4Var.G;
            wy8.p(kg6Var.p() || qr5Var.a.b < kg6Var.o());
            g.s = new gy4(hx4Var, i, qr5Var, yx4Var, yx4Var2, i2, jx4Var, i3, z, uv6Var, kg6Var, i4, he3Var, f, f2, fmVar, i5, n61Var, tf1Var, i6, z2, z3, i7, i8, i9, z4, z5, he3Var2, j, j2, j3, nm6Var, km6Var);
            g.c.a(true, true);
            try { if (false) OpexgramThrow.declare(RemoteException.class);
                g.h.k.l(zd3Var);
            } catch (RemoteException e) {
                ak7.d("MediaSessionImpl", "Exception in using media1 API", e);
            }
        }
    }

    @Override // xx4
    public final void s(boolean z) {
        wi3 g = g();
        if (g != null) {
            g.t();
            if (((ky4) this.b.get()) == null) {
                return;
            }
            gy4 gy4Var = g.s;
            hx4 hx4Var = gy4Var.a;
            int i = gy4Var.b;
            qr5 qr5Var = gy4Var.c;
            yx4 yx4Var = gy4Var.d;
            yx4 yx4Var2 = gy4Var.e;
            int i2 = gy4Var.f;
            jx4 jx4Var = gy4Var.g;
            int i3 = gy4Var.h;
            kg6 kg6Var = gy4Var.j;
            int i4 = gy4Var.k;
            uv6 uv6Var = gy4Var.l;
            he3 he3Var = gy4Var.m;
            float f = gy4Var.n;
            float f2 = gy4Var.o;
            int i5 = gy4Var.p;
            fm fmVar = gy4Var.q;
            n61 n61Var = gy4Var.r;
            tf1 tf1Var = gy4Var.s;
            int i6 = gy4Var.t;
            boolean z2 = gy4Var.u;
            boolean z3 = gy4Var.v;
            int i7 = gy4Var.w;
            boolean z4 = gy4Var.x;
            boolean z5 = gy4Var.y;
            int i8 = gy4Var.z;
            int i9 = gy4Var.A;
            he3 he3Var2 = gy4Var.B;
            long j = gy4Var.C;
            long j2 = gy4Var.D;
            long j3 = gy4Var.E;
            nm6 nm6Var = gy4Var.F;
            km6 km6Var = gy4Var.G;
            wy8.p(kg6Var.p() || qr5Var.a.b < kg6Var.o());
            g.s = new gy4(hx4Var, i, qr5Var, yx4Var, yx4Var2, i2, jx4Var, i3, z, uv6Var, kg6Var, i4, he3Var, f, f2, fmVar, i5, n61Var, tf1Var, i6, z2, z3, i7, i8, i9, z4, z5, he3Var2, j, j2, j3, nm6Var, km6Var);
            g.c.a(true, true);
            try { if (false) OpexgramThrow.declare(RemoteException.class);
                g.h.k.p(z);
            } catch (RemoteException e) {
                ak7.d("MediaSessionImpl", "Exception in using media1 API", e);
            }
        }
    }

    @Override // xx4
    public final void u(n61 n61Var) {
        wi3 g = g();
        if (g != null) {
            g.t();
            if (((ky4) this.b.get()) == null) {
                return;
            }
            gy4 gy4Var = g.s;
            hx4 hx4Var = gy4Var.a;
            int i = gy4Var.b;
            qr5 qr5Var = gy4Var.c;
            yx4 yx4Var = gy4Var.d;
            yx4 yx4Var2 = gy4Var.e;
            int i2 = gy4Var.f;
            jx4 jx4Var = gy4Var.g;
            int i3 = gy4Var.h;
            boolean z = gy4Var.i;
            kg6 kg6Var = gy4Var.j;
            int i4 = gy4Var.k;
            uv6 uv6Var = gy4Var.l;
            he3 he3Var = gy4Var.m;
            float f = gy4Var.n;
            float f2 = gy4Var.o;
            int i5 = gy4Var.p;
            fm fmVar = gy4Var.q;
            tf1 tf1Var = gy4Var.s;
            int i6 = gy4Var.t;
            boolean z2 = gy4Var.u;
            boolean z3 = gy4Var.v;
            int i7 = gy4Var.w;
            boolean z4 = gy4Var.x;
            boolean z5 = gy4Var.y;
            int i8 = gy4Var.z;
            int i9 = gy4Var.A;
            he3 he3Var2 = gy4Var.B;
            long j = gy4Var.C;
            long j2 = gy4Var.D;
            long j3 = gy4Var.E;
            nm6 nm6Var = gy4Var.F;
            km6 km6Var = gy4Var.G;
            wy8.p(kg6Var.p() || qr5Var.a.b < kg6Var.o());
            g.s = new gy4(hx4Var, i, qr5Var, yx4Var, yx4Var2, i2, jx4Var, i3, z, uv6Var, kg6Var, i4, he3Var, f, f2, fmVar, i5, n61Var, tf1Var, i6, z2, z3, i7, i8, i9, z4, z5, he3Var2, j, j2, j3, nm6Var, km6Var);
            g.c.a(true, true);
        }
    }

    @Override // xx4
    public final void w(hx4 hx4Var) {
    }

    @Override // xx4
    public final void x(he3 he3Var) {
        wi3 g = g();
        if (g != null) {
            g.t();
            if (((ky4) this.b.get()) == null) {
                return;
            }
            gy4 gy4Var = g.s;
            hx4 hx4Var = gy4Var.a;
            int i = gy4Var.b;
            qr5 qr5Var = gy4Var.c;
            yx4 yx4Var = gy4Var.d;
            yx4 yx4Var2 = gy4Var.e;
            int i2 = gy4Var.f;
            jx4 jx4Var = gy4Var.g;
            int i3 = gy4Var.h;
            boolean z = gy4Var.i;
            kg6 kg6Var = gy4Var.j;
            int i4 = gy4Var.k;
            uv6 uv6Var = gy4Var.l;
            he3 he3Var2 = gy4Var.m;
            float f = gy4Var.n;
            float f2 = gy4Var.o;
            int i5 = gy4Var.p;
            fm fmVar = gy4Var.q;
            n61 n61Var = gy4Var.r;
            tf1 tf1Var = gy4Var.s;
            int i6 = gy4Var.t;
            boolean z2 = gy4Var.u;
            boolean z3 = gy4Var.v;
            int i7 = gy4Var.w;
            boolean z4 = gy4Var.x;
            boolean z5 = gy4Var.y;
            int i8 = gy4Var.z;
            int i9 = gy4Var.A;
            long j = gy4Var.C;
            long j2 = gy4Var.D;
            long j3 = gy4Var.E;
            nm6 nm6Var = gy4Var.F;
            km6 km6Var = gy4Var.G;
            wy8.p(kg6Var.p() || qr5Var.a.b < kg6Var.o());
            g.s = new gy4(hx4Var, i, qr5Var, yx4Var, yx4Var2, i2, jx4Var, i3, z, uv6Var, kg6Var, i4, he3Var2, f, f2, fmVar, i5, n61Var, tf1Var, i6, z2, z3, i7, i8, i9, z4, z5, he3Var, j, j2, j3, nm6Var, km6Var);
            g.c.a(true, true);
            try { if (false) OpexgramThrow.declare(RemoteException.class);
                g.h.k.r();
            } catch (RemoteException e) {
                ak7.d("MediaSessionImpl", "Exception in using media1 API", e);
            }
        }
    }

    @Override // xx4
    public final void y(he3 he3Var) {
        wi3 g = g();
        if (g == null) {
            return;
        }
        g.t();
        gy4 gy4Var = g.s;
        hx4 hx4Var = gy4Var.a;
        int i = gy4Var.b;
        qr5 qr5Var = gy4Var.c;
        yx4 yx4Var = gy4Var.d;
        yx4 yx4Var2 = gy4Var.e;
        int i2 = gy4Var.f;
        jx4 jx4Var = gy4Var.g;
        int i3 = gy4Var.h;
        boolean z = gy4Var.i;
        kg6 kg6Var = gy4Var.j;
        int i4 = gy4Var.k;
        uv6 uv6Var = gy4Var.l;
        float f = gy4Var.n;
        float f2 = gy4Var.o;
        int i5 = gy4Var.p;
        fm fmVar = gy4Var.q;
        n61 n61Var = gy4Var.r;
        tf1 tf1Var = gy4Var.s;
        int i6 = gy4Var.t;
        boolean z2 = gy4Var.u;
        boolean z3 = gy4Var.v;
        int i7 = gy4Var.w;
        boolean z4 = gy4Var.x;
        boolean z5 = gy4Var.y;
        int i8 = gy4Var.z;
        int i9 = gy4Var.A;
        he3 he3Var2 = gy4Var.B;
        long j = gy4Var.C;
        long j2 = gy4Var.D;
        long j3 = gy4Var.E;
        nm6 nm6Var = gy4Var.F;
        km6 km6Var = gy4Var.G;
        wy8.p(kg6Var.p() || qr5Var.a.b < kg6Var.o());
        g.s = new gy4(hx4Var, i, qr5Var, yx4Var, yx4Var2, i2, jx4Var, i3, z, uv6Var, kg6Var, i4, he3Var, f, f2, fmVar, i5, n61Var, tf1Var, i6, z2, z3, i7, i8, i9, z4, z5, he3Var2, j, j2, j3, nm6Var, km6Var);
        g.c.a(true, true);
        try { if (false) OpexgramThrow.declare(RemoteException.class);
            g.h.k.n(he3Var);
        } catch (RemoteException e) {
            ak7.d("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    @Override // xx4
    public final void z(kg6 kg6Var, int i) {
        km6 km6Var;
        boolean z;
        wi3 g = g();
        if (g != null) {
            g.t();
            ky4 ky4Var = (ky4) this.b.get();
            if (ky4Var == null) {
                return;
            }
            qr5 J0 = ky4Var.J0();
            if (i == 0 && g.s.j.p()) {
                gy4 gy4Var = g.s;
                hx4 hx4Var = gy4Var.a;
                int i2 = gy4Var.b;
                qr5 qr5Var = gy4Var.c;
                int i3 = gy4Var.f;
                jx4 jx4Var = gy4Var.g;
                int i4 = gy4Var.h;
                boolean z2 = gy4Var.i;
                kg6 kg6Var2 = gy4Var.j;
                int i5 = gy4Var.k;
                uv6 uv6Var = gy4Var.l;
                he3 he3Var = gy4Var.m;
                float f = gy4Var.n;
                float f2 = gy4Var.o;
                int i6 = gy4Var.p;
                fm fmVar = gy4Var.q;
                n61 n61Var = gy4Var.r;
                tf1 tf1Var = gy4Var.s;
                int i7 = gy4Var.t;
                boolean z3 = gy4Var.u;
                boolean z4 = gy4Var.v;
                int i8 = gy4Var.w;
                boolean z5 = gy4Var.x;
                boolean z6 = gy4Var.y;
                int i9 = gy4Var.z;
                int i10 = gy4Var.A;
                he3 he3Var2 = gy4Var.B;
                long j = gy4Var.C;
                long j2 = gy4Var.D;
                long j3 = gy4Var.E;
                nm6 nm6Var = gy4Var.F;
                km6 km6Var2 = gy4Var.G;
                yx4 yx4Var = gy4Var.e;
                yx4 yx4Var2 = J0.a;
                if (kg6Var2.p()) {
                    km6Var = km6Var2;
                } else {
                    km6Var = km6Var2;
                    if (qr5Var.a.b >= kg6Var2.o()) {
                        z = false;
                        wy8.p(z);
                        g.s = new gy4(hx4Var, i2, qr5Var, yx4Var, yx4Var2, i3, jx4Var, i4, z2, uv6Var, kg6Var2, i5, he3Var, f, f2, fmVar, i6, n61Var, tf1Var, i7, z3, z4, i8, i9, i10, z5, z6, he3Var2, j, j2, j3, nm6Var, km6Var);
                    }
                }
                z = true;
                wy8.p(z);
                g.s = new gy4(hx4Var, i2, qr5Var, yx4Var, yx4Var2, i3, jx4Var, i4, z2, uv6Var, kg6Var2, i5, he3Var, f, f2, fmVar, i6, n61Var, tf1Var, i7, z3, z4, i8, i9, i10, z5, z6, he3Var2, j, j2, j3, nm6Var, km6Var);
            }
            g.s = g.s.c(kg6Var, J0, i);
            g.c.a(false, true);
            try { if (false) OpexgramThrow.declare(RemoteException.class);
                g.h.k.q(kg6Var);
            } catch (RemoteException e) {
                ak7.d("MediaSessionImpl", "Exception in using media1 API", e);
            }
        }
    }
}
