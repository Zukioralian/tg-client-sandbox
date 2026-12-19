package org.telegram.ui.Opexgram;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import java.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import org.telegram.tgnet.ConnectionsManager;

public final class xr1 implements jr1, zx4 {
    public final jk2 A;
    public final short B;
    public final gf C;
    public final da6 D;
    public final wr1 E;
    public final pr1 F;
    public final pr1 G;
    public int H;
    public boolean I;
    public int J;
    public byte K;
    public boolean L;
    public final wk5 M;
    public mm5 N;
    public yu5 O;
    public vx4 P;
    public he3 Q;
    public he3 R;
    public t02 S;
    public Surface T;
    public Surface U;
    public SurfaceHolder V;
    public boolean W;
    public TextureView X;
    public final boolean Y;
    public ew5 Z;
    public final jg6 a;
    public fm a0;
    public final lm6 b;
    public float b0;
    public final vx4 c;
    public float c0;
    public final az0 d;
    public boolean d0;
    public final Context e;
    public n61 e0;
    public final xr1 f;
    public final boolean f0;
    public final cc5[] g;
    public boolean g0;
    public final cc5[] h;
    public final int h0;
    public final d63 i;
    public boolean i0;
    public final cc6 j;
    public final tf1 j0;
    public final mr1 k;
    public uv6 k0;
    public final gs1 l;
    public final short l0;
    public final ox2 m;
    public final short m0;
    public final CopyOnWriteArraySet n;
    public final short n0;
    public final hg6 o;
    public he3 o0;
    public final ArrayList p;
    public ix4 p0;
    public final boolean q;
    public int q0;
    public final tk3 r;
    public long r0;
    public final xa1 s;
    public zr0 s0;
    public final Looper t;
    public final ArrayList t0;
    public final gb1 u;
    public final ac6 v;
    public final sr1 w;
    public final tr1 x;
    public final ax1 y;
    public final h07 z;

    static {
        ae3.a("media3.exoplayer");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [int, short] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, xr1] */
    /* JADX WARN: Type inference failed for: r1v12, types: [xr1] */
    /* JADX WARN: Type inference failed for: r4v12, types: [int, short] */
    /* JADX WARN: Type inference failed for: r4v6, types: [int, short] */
    /* JADX WARN: Type inference failed for: r4v9, types: [int, short] */
    public xr1(hr1 hr1Var) {
        int i;
        byte b;
        xr1 xr1Var;
        byte b2 = 0;
        xr1 obj = new Object();
        obj.a = new jg6();
        obj.t0 = new ArrayList();
        obj.d = new az0();
        try {
            ak7.e("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(obj)) + " [AndroidXMedia3/1.11.1] [" + et6.a + "]");
            Context context = hr1Var.a;
            ac6 ac6Var = hr1Var.b;
            obj.e = context.getApplicationContext();
            hr1Var.h.getClass();
            obj.s = new xa1(ac6Var);
            obj.h0 = hr1Var.j;
            obj.a0 = hr1Var.k;
            obj.Y = hr1Var.l;
            obj.d0 = false;
            obj.B = hr1Var.u;
            sr1 sr1Var = new sr1(obj);
            obj.w = sr1Var;
            obj.x = new tr1();
            Handler handler = new Handler(hr1Var.i);
            nd1 nd1Var = (nd1) hr1Var.c.get();
            Handler handler2 = handler;
            cc5[] createRenderers = nd1Var.createRenderers(handler2, sr1Var, sr1Var, sr1Var, sr1Var);
            obj.g = createRenderers;
            wy8.p(createRenderers.length > 0);
            obj.h = new cc5[createRenderers.length];
            int i2 = 0;
            while (true) {
                cc5[] cc5VarArr = obj.h;
                if (i2 >= cc5VarArr.length) {
                    break;
                }
                cc5 cc5Var = obj.g[i2];
                sr1 sr1Var2 = obj.w;
                Handler handler3 = handler2;
                handler2 = handler3;
                cc5VarArr[i2] = nd1Var.createSecondaryRenderer(cc5Var, handler3, sr1Var2, sr1Var2, sr1Var2, sr1Var2);
                i2++;
            }
            d63 d63Var = (d63) hr1Var.e.get();
            obj.i = d63Var;
            obj.r = (tk3) hr1Var.d.get();
            gb1 d = gb1.d(hr1Var.g.b);
            obj.u = d;
            obj.q = hr1Var.m;
            obj.N = hr1Var.n;
            obj.l0 = hr1Var.p;
            obj.m0 = hr1Var.q;
            obj.n0 = hr1Var.r;
            obj.M = hr1Var.o;
            Looper looper = hr1Var.i;
            obj.t = looper;
            obj.v = ac6Var;
            obj.f = obj;
            obj.m = new ox2(new CopyOnWriteArraySet(), looper, looper.getThread(), ac6Var, new cn1((xr1) obj), true);
            CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
            obj.n = copyOnWriteArraySet;
            obj.p = new ArrayList();
            obj.O = new yu5();
            cc5[] cc5VarArr2 = obj.g;
            lm6 lm6Var = new lm6(new fc5[cc5VarArr2.length], new is1[cc5VarArr2.length], nm6.b, null);
            obj.b = lm6Var;
            obj.o = new hg6();
            ux4 ux4Var = new ux4();
            ux4Var.a.d(1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32);
            d63Var.getClass();
            ux4Var.a(29, true);
            vx4 b3 = ux4Var.b();
            obj.c = b3;
            ux4 ux4Var2 = new ux4();
            k50 k50Var = ux4Var2.a;
            k50Var.c(b3.a);
            k50Var.b(4);
            k50Var.b(10);
            obj.P = ux4Var2.b();
            obj.j = ac6Var.a(looper, null);
            mr1 mr1Var = new mr1(obj, b2);
            obj.k = mr1Var;
            obj.p0 = ix4.k(lm6Var);
            obj.s.M(obj, looper);
            ey4 ey4Var = new ey4(hr1Var.B);
            gs1 gs1Var = new gs1(obj.e, obj.g, obj.h, d63Var, lm6Var, (dd1) hr1Var.f.get(), d, obj.H, obj.I, obj.s, obj.N, hr1Var.s, hr1Var.t, hr1Var.C, looper, ac6Var, mr1Var, ey4Var, obj.x, hr1Var.D);
            cc6 cc6Var = gs1Var.h;
            obj.l = gs1Var;
            Looper looper2 = gs1Var.n;
            obj.b0 = 1.0f;
            obj.H = 0;
            he3 he3Var = he3.M;
            obj.Q = he3Var;
            obj.R = he3Var;
            obj.o0 = he3Var;
            obj.q0 = -1;
            obj.e0 = n61.d;
            obj.f0 = true;
            obj.q(obj.s);
            d.a(new Handler(looper), obj.s);
            copyOnWriteArraySet.add(obj.w);
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 31) {
                try {
                    Context context2 = obj.e;
                    boolean z = hr1Var.z;
                    cc6 a = ac6Var.a(gs1Var.n, null);
                    i = i3;
                    b = 1;
                    b9 b9Var = new b9((Object) context2, z, (Object) obj, (Object) ey4Var, (byte) 14);
                    xr1Var = obj;
                    a.e(b9Var);
                } catch (Throwable th) {
                    th = th;
                    obj = obj;
                    obj.d.e();
                    throw th;
                }
            } else {
                i = i3;
                b = 1;
                xr1Var = obj;
            }
            xr1 xr1Var2 = xr1Var;
            try {
                gf gfVar = new gf((Object) 0, looper2, looper, ac6Var, new mr1(xr1Var, b));
                xr1Var2.C = gfVar;
                gfVar.i(new mn1(xr1Var2, b));
                ax1 ax1Var = new ax1(hr1Var.a, looper2, hr1Var.i, xr1Var2.w, ac6Var);
                xr1Var2.y = ax1Var;
                ax1Var.z();
                boolean z2 = (hr1Var.v == Integer.MAX_VALUE || hr1Var.w == Integer.MAX_VALUE || hr1Var.x == Integer.MAX_VALUE || hr1Var.y == Integer.MAX_VALUE) ? 0 : b;
                h07 h07Var = new h07(context, looper2, ac6Var);
                xr1Var2.z = h07Var;
                if (h07Var.a != z2) {
                    h07Var.a = z2;
                    h07Var.b(z2, h07Var.b);
                }
                xr1Var2.A = new jk2(context, looper2, ac6Var);
                xr1Var2.j0 = tf1.c;
                xr1Var2.k0 = uv6.d;
                xr1Var2.Z = ew5.c;
                xr1Var2.E = i >= 34 ? new wr1(xr1Var2, context) : null;
                xr1Var2.F = new pr1((byte) 0);
                xr1Var2.G = new pr1((byte) 0);
                obj = xr1Var2;
                obj.D = new da6(obj, xr1Var2.w, xr1Var2.v, hr1Var.v, hr1Var.w, hr1Var.x, hr1Var.y);
                cc6Var.c(38, obj.M).b();
                fm fmVar = obj.a0;
                cc6Var.getClass();
                bc6 d2 = cc6.d();
                d2.a = cc6Var.a.obtainMessage(31, 0, 0, fmVar);
                d2.b();
                obj.e1(b, 3, obj.a0);
                obj.e1(2, 4, Integer.valueOf(obj.Y ? 1 : 0));
                obj.e1(2, 5, 0);
                obj.e1(b, 9, Boolean.valueOf(obj.d0));
                obj.e1(6, 8, obj.x);
                obj.e1(-1, 16, Integer.valueOf(obj.h0));
                obj.d.e();
            } catch (Throwable th2) {
                th = th2;
                obj = xr1Var2;
                obj.d.e();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static long R0(ix4 ix4Var) {
        jg6 jg6Var = new jg6();
        hg6 hg6Var = new hg6();
        ix4Var.a.g(ix4Var.b.a, hg6Var);
        long j = ix4Var.c;
        return j == -9223372036854775807L ? ix4Var.a.m(hg6Var.c, jg6Var, 0L).k : hg6Var.e + j;
    }

    public static ix4 U0(ix4 ix4Var, int i) {
        ix4 h = ix4Var.h(i);
        return (i == 1 || i == 4) ? h.b(false) : h;
    }

    @Override // zx4
    public final void A() {
        q1();
    }

    @Override // zx4
    public final void A0(int i) {
        q1();
    }

    @Override // zx4
    public final void B(int i, int i2) {
        q1();
    }

    @Override // zx4
    public final void B0() {
        int e;
        if (q0().p() || d()) {
            q1();
            return;
        }
        if (!S0()) {
            if (H0() && m0()) {
                b1(e0(), -9223372036854775807L, false);
                return;
            } else {
                q1();
                return;
            }
        }
        kg6 q0 = q0();
        if (q0.p()) {
            e = -1;
        } else {
            int e0 = e0();
            q1();
            int i = this.H;
            if (i == 1) {
                i = 0;
            }
            q1();
            e = q0.e(e0, i, this.I);
        }
        if (e == -1) {
            q1();
        } else if (e == e0()) {
            b1(e0(), -9223372036854775807L, true);
        } else {
            b1(e, -9223372036854775807L, false);
        }
    }

    @Override // zx4
    public final void C(int i) {
        q1();
    }

    @Override // zx4
    public final void C0() {
        q1();
        long currentPosition = getCurrentPosition() + this.m0;
        long duration = getDuration();
        if (duration != -9223372036854775807L) {
            currentPosition = Math.min(currentPosition, duration);
        }
        c1(Math.max(currentPosition, 0L));
    }

    @Override // zx4
    public final int D() {
        q1();
        if (d()) {
            return this.p0.b.c;
        }
        return -1;
    }

    @Override // zx4
    public final void D0() {
        q1();
        long currentPosition = getCurrentPosition() + (-this.l0);
        long duration = getDuration();
        if (duration != -9223372036854775807L) {
            currentPosition = Math.min(currentPosition, duration);
        }
        c1(Math.max(currentPosition, 0L));
    }

    @Override // zx4
    public final void E(int i, int i2, List list) {
        q1();
        wy8.g(i >= 0 && i2 >= i);
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        if (i > size) {
            return;
        }
        int min = Math.min(i2, size);
        if (min - i == list.size()) {
            for (int i3 = i; i3 < min; i3++) {
                if (((ur1) arrayList.get(i3)).b.k.a((zd3) list.get(i3 - i))) {
                }
            }
            this.J++;
            cc6 cc6Var = this.l.h;
            cc6Var.getClass();
            bc6 d = cc6.d();
            d.a = cc6Var.a.obtainMessage(27, i, min, list);
            d.b();
            for (int i4 = i; i4 < min; i4++) {
                ur1 ur1Var = (ur1) arrayList.get(i4);
                kg6 kg6Var = ur1Var.c;
                zd3 zd3Var = (zd3) list.get(i4 - i);
                ur1Var.c = kg6Var instanceof ng6 ? new ng6(((ng6) kg6Var).e, zd3Var) : new ng6(kg6Var, zd3Var);
            }
            o1(this.p0.j(new my4(arrayList, this.O)), 0, false, 4, -9223372036854775807L, -1, false);
            return;
        }
        ArrayList L0 = L0(list);
        if (!this.p0.a.p()) {
            ix4 Z0 = Z0(J0(this.p0, min, L0), i, min);
            o1(Z0, 0, !Z0.b.a.equals(this.p0.b.a), 4, O0(Z0), -1, false);
        } else {
            boolean z = this.q0 == -1;
            q1();
            g1(-9223372036854775807L, L0, z, -1);
        }
    }

    @Override // zx4
    public final he3 E0() {
        q1();
        return this.Q;
    }

    @Override // zx4
    public final void F(km6 km6Var) {
        q1();
        d63 d63Var = this.i;
        d63Var.getClass();
        km6 y0 = y0();
        if (!km6Var.equals(((oe1) d63Var).f)) {
            d63Var.b(km6Var);
        }
        if (y0.equals(km6Var)) {
            return;
        }
        this.m.e(19, new rs0(km6Var, (byte) 29));
    }

    @Override // zx4
    public final void F0(List list) {
        q1();
        ArrayList L0 = L0(list);
        q1();
        g1(-9223372036854775807L, L0, true, -1);
    }

    @Override // zx4
    public final boolean G() {
        return true;
    }

    @Override // zx4
    public final long G0() {
        q1();
        return this.l0;
    }

    @Override // zx4
    public final void H(int i) {
        I(i, i + 1);
    }

    @Override // zx4
    public final boolean H0() {
        kg6 q0 = q0();
        return !q0.p() && q0.m(e0(), this.a, 0L).a();
    }

    @Override // zx4
    public final void I(int i, int i2) {
        q1();
        wy8.g(i >= 0 && i2 >= i);
        int size = this.p.size();
        int min = Math.min(i2, size);
        if (i >= size || i == min) {
            return;
        }
        ix4 Z0 = Z0(this.p0, i, min);
        o1(Z0, 0, !Z0.b.a.equals(this.p0.b.a), 4, O0(Z0), -1, false);
    }

    public final void I0(int i, List list) {
        q1();
        wy8.g(i >= 0);
        int min = Math.min(i, this.p.size());
        if (!this.p0.a.p()) {
            o1(J0(this.p0, min, list), 0, false, 5, -9223372036854775807L, -1, false);
            return;
        }
        boolean z = this.q0 == -1;
        q1();
        g1(-9223372036854775807L, list, z, -1);
    }

    @Override // zx4
    public final void J(long j, int i, List list) {
        q1();
        ArrayList L0 = L0(list);
        q1();
        g1(j, L0, false, i);
    }

    public final ix4 J0(ix4 ix4Var, int i, List list) {
        kg6 kg6Var = ix4Var.a;
        this.J++;
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (true) {
            int size = list.size();
            ArrayList arrayList2 = this.p;
            if (i2 >= size) {
                this.O = this.O.b(i, arrayList.size());
                my4 my4Var = new my4(arrayList2, this.O);
                ix4 V0 = V0(ix4Var, my4Var, Q0(kg6Var, my4Var, P0(ix4Var), N0(ix4Var)));
                yu5 yu5Var = this.O;
                cc6 cc6Var = this.l.h;
                bs1 bs1Var = new bs1(arrayList, yu5Var, -1, -9223372036854775807L);
                cc6Var.getClass();
                bc6 d = cc6.d();
                d.a = cc6Var.a.obtainMessage(18, i, 0, bs1Var);
                d.b();
                return V0;
            }
            hl3 hl3Var = new hl3((wk3) list.get(i2), this.q);
            arrayList.add(hl3Var);
            arrayList2.add(i2 + i, new ur1(hl3Var.b, hl3Var.a));
            i2++;
        }
    }

    @Override // zx4
    public final void K(SurfaceHolder surfaceHolder) {
        q1();
        if (surfaceHolder == null) {
            q1();
            a1();
            i1(null);
            X0(0, 0);
            return;
        }
        a1();
        this.W = true;
        this.V = surfaceHolder;
        surfaceHolder.addCallback(this.w);
        Surface surface = surfaceHolder.getSurface();
        if (surface == null || !surface.isValid()) {
            i1(null);
            X0(0, 0);
        } else {
            i1(surface);
            Rect surfaceFrame = surfaceHolder.getSurfaceFrame();
            X0(surfaceFrame.width(), surfaceFrame.height());
        }
    }

    public final he3 K0() {
        kg6 q0 = q0();
        if (q0.p()) {
            return this.o0;
        }
        zd3 zd3Var = q0.m(e0(), this.a, 0L).b;
        fe3 a = this.o0.a();
        he3 he3Var = zd3Var.d;
        if (he3Var != null) {
            sj2 sj2Var = he3Var.L;
            byte[] bArr = he3Var.k;
            CharSequence charSequence = he3Var.a;
            if (charSequence != null) {
                a.a = charSequence;
            }
            CharSequence charSequence2 = he3Var.b;
            if (charSequence2 != null) {
                a.b = charSequence2;
            }
            CharSequence charSequence3 = he3Var.c;
            if (charSequence3 != null) {
                a.c = charSequence3;
            }
            CharSequence charSequence4 = he3Var.d;
            if (charSequence4 != null) {
                a.d = charSequence4;
            }
            CharSequence charSequence5 = he3Var.e;
            if (charSequence5 != null) {
                a.e = charSequence5;
            }
            CharSequence charSequence6 = he3Var.f;
            if (charSequence6 != null) {
                a.f = charSequence6;
            }
            CharSequence charSequence7 = he3Var.g;
            if (charSequence7 != null) {
                a.g = charSequence7;
            }
            Long l = he3Var.h;
            if (l != null) {
                wy8.g(l.longValue() >= 0);
                a.h = l;
            }
            f85 f85Var = he3Var.i;
            if (f85Var != null) {
                a.i = f85Var;
            }
            f85 f85Var2 = he3Var.j;
            if (f85Var2 != null) {
                a.j = f85Var2;
            }
            Uri uri = he3Var.n;
            if (uri != null || bArr != null) {
                a.n = uri;
                a.b(bArr, he3Var.m);
                a.l = he3Var.l;
            }
            Integer num = he3Var.o;
            if (num != null) {
                a.o = num;
            }
            Integer num2 = he3Var.p;
            if (num2 != null) {
                a.p = num2;
            }
            Integer num3 = he3Var.q;
            if (num3 != null) {
                a.q = num3;
            }
            Boolean bool = he3Var.r;
            if (bool != null) {
                a.r = bool;
            }
            Boolean bool2 = he3Var.s;
            if (bool2 != null) {
                a.s = bool2;
            }
            Integer num4 = he3Var.t;
            if (num4 != null) {
                a.t = num4;
            }
            Integer num5 = he3Var.u;
            if (num5 != null) {
                a.t = num5;
            }
            Integer num6 = he3Var.v;
            if (num6 != null) {
                a.u = num6;
            }
            Integer num7 = he3Var.w;
            if (num7 != null) {
                a.v = num7;
            }
            Integer num8 = he3Var.x;
            if (num8 != null) {
                a.w = num8;
            }
            Integer num9 = he3Var.y;
            if (num9 != null) {
                a.x = num9;
            }
            Integer num10 = he3Var.z;
            if (num10 != null) {
                a.y = num10;
            }
            CharSequence charSequence8 = he3Var.A;
            if (charSequence8 != null) {
                a.z = charSequence8;
            }
            CharSequence charSequence9 = he3Var.B;
            if (charSequence9 != null) {
                a.A = charSequence9;
            }
            CharSequence charSequence10 = he3Var.C;
            if (charSequence10 != null) {
                a.B = charSequence10;
            }
            CharSequence charSequence11 = he3Var.D;
            if (charSequence11 != null) {
                a.C = charSequence11;
            }
            Integer num11 = he3Var.E;
            if (num11 != null) {
                a.D = num11;
            }
            Integer num12 = he3Var.F;
            if (num12 != null) {
                a.E = num12;
            }
            CharSequence charSequence12 = he3Var.G;
            if (charSequence12 != null) {
                a.F = charSequence12;
            }
            CharSequence charSequence13 = he3Var.H;
            if (charSequence13 != null) {
                a.G = charSequence13;
            }
            CharSequence charSequence14 = he3Var.I;
            if (charSequence14 != null) {
                a.H = charSequence14;
            }
            Integer num13 = he3Var.J;
            if (num13 != null) {
                a.I = num13;
            }
            Bundle bundle = he3Var.K;
            if (bundle != null) {
                a.J = bundle;
            }
            if (!sj2Var.isEmpty()) {
                a.K = sj2.q(sj2Var);
            }
        }
        return new he3(a);
    }

    @Override // zx4
    public final void L(float f) {
        q1();
        float h = et6.h(f, 0.0f, 1.0f);
        float f2 = this.b0;
        if (f2 == h) {
            return;
        }
        if (h != 0.0f) {
            f2 = h;
        }
        this.c0 = f2;
        this.b0 = h;
        this.l.h.c(32, Float.valueOf(h)).b();
        this.m.e(22, new lr1(h, (byte) 0));
    }

    public final ArrayList L0(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            arrayList.add(this.r.d((zd3) list.get(i)));
        }
        return arrayList;
    }

    @Override // zx4
    public final void M() {
        if (q0().p() || d()) {
            q1();
            return;
        }
        boolean T0 = T0();
        if (H0() && !V()) {
            if (T0) {
                d1();
                return;
            } else {
                q1();
                return;
            }
        }
        if (T0) {
            long currentPosition = getCurrentPosition();
            q1();
            if (currentPosition <= this.n0) {
                d1();
                return;
            }
        }
        c1(0L);
    }

    public final iy4 M0(hy4 hy4Var) {
        int P0 = P0(this.p0);
        kg6 kg6Var = this.p0.a;
        if (P0 == -1) {
            P0 = 0;
        }
        gs1 gs1Var = this.l;
        return new iy4(gs1Var, hy4Var, kg6Var, P0, gs1Var.n);
    }

    @Override // zx4
    public final hx4 N() {
        q1();
        return this.p0.f;
    }

    public final long N0(ix4 ix4Var) {
        uk3 uk3Var = ix4Var.b;
        long j = ix4Var.c;
        kg6 kg6Var = ix4Var.a;
        if (!uk3Var.c()) {
            return et6.i0(O0(ix4Var));
        }
        Object obj = ix4Var.b.a;
        hg6 hg6Var = this.o;
        kg6Var.g(obj, hg6Var);
        if (j == -9223372036854775807L) {
            return et6.i0(kg6Var.m(P0(ix4Var), this.a, 0L).k);
        }
        return et6.i0(j) + et6.i0(hg6Var.e);
    }

    @Override // zx4
    public final void O(boolean z) {
        q1();
        n1(1, z);
    }

    public final long O0(ix4 ix4Var) {
        if (ix4Var.a.p()) {
            return et6.T(this.r0);
        }
        long l = ix4Var.p ? ix4Var.l() : ix4Var.s;
        if (ix4Var.b.c()) {
            return l;
        }
        kg6 kg6Var = ix4Var.a;
        Object obj = ix4Var.b.a;
        hg6 hg6Var = this.o;
        kg6Var.g(obj, hg6Var);
        return l + hg6Var.e;
    }

    @Override // zx4
    public final void P(int i) {
        b1(i, -9223372036854775807L, false);
    }

    public final int P0(ix4 ix4Var) {
        return ix4Var.a.p() ? this.q0 : ix4Var.a.g(ix4Var.b.a, this.o).c;
    }

    @Override // zx4
    public final long Q() {
        q1();
        return this.m0;
    }

    public final Pair Q0(kg6 kg6Var, my4 my4Var, int i, long j) {
        long j2 = -9223372036854775807L;
        int i2 = -1;
        if (kg6Var.p() || my4Var.p()) {
            if (kg6Var.p() || !my4Var.p()) {
                i2 = i;
                j2 = j;
            }
            return W0(my4Var, i2, j2);
        }
        Pair i3 = kg6Var.i(this.a, this.o, i, et6.T(j));
        Object obj = i3.first;
        if (my4Var.b(obj) != -1) {
            return i3;
        }
        int R = gs1.R(this.a, this.o, this.H, this.I, obj, kg6Var, my4Var);
        if (R == -1) {
            return W0(my4Var, -1, -9223372036854775807L);
        }
        jg6 jg6Var = this.a;
        my4Var.m(R, jg6Var, 0L);
        return W0(my4Var, R, et6.i0(jg6Var.k));
    }

    @Override // zx4
    public final long R() {
        q1();
        return N0(this.p0);
    }

    @Override // zx4
    public final void S(int i, List list) {
        q1();
        I0(i, L0(list));
    }

    public final boolean S0() {
        int e;
        kg6 q0 = q0();
        if (q0.p()) {
            e = -1;
        } else {
            int e0 = e0();
            q1();
            int i = this.H;
            if (i == 1) {
                i = 0;
            }
            q1();
            e = q0.e(e0, i, this.I);
        }
        return e != -1;
    }

    @Override // zx4
    public final void T() {
        q1();
        if (this.b0 == 0.0f) {
            float f = this.c0;
            if (f != 0.0f) {
                L(f);
            }
        }
    }

    public final boolean T0() {
        int k;
        kg6 q0 = q0();
        if (q0.p()) {
            k = -1;
        } else {
            int e0 = e0();
            q1();
            int i = this.H;
            if (i == 1) {
                i = 0;
            }
            q1();
            k = q0.k(e0, i, this.I);
        }
        return k != -1;
    }

    @Override // zx4
    public final long U() {
        q1();
        if (!d()) {
            return z0();
        }
        ix4 ix4Var = this.p0;
        return ix4Var.k.equals(ix4Var.b) ? et6.i0(this.p0.q) : getDuration();
    }

    @Override // zx4
    public final boolean V() {
        kg6 q0 = q0();
        return !q0.p() && q0.m(e0(), this.a, 0L).g;
    }

    public final ix4 V0(ix4 ix4Var, kg6 kg6Var, Pair pair) {
        cm6 cm6Var;
        lm6 lm6Var;
        List list;
        wy8.g(kg6Var.p() || pair != null);
        kg6 kg6Var2 = ix4Var.a;
        long N0 = N0(ix4Var);
        ix4 j = ix4Var.j(kg6Var);
        if (kg6Var.p()) {
            uk3 uk3Var = ix4.u;
            long T = et6.T(this.r0);
            cm6 cm6Var2 = cm6.d;
            lm6 lm6Var2 = this.b;
            qj2 qj2Var = sj2.b;
            ix4 c = j.d(uk3Var, T, T, T, 0L, cm6Var2, lm6Var2, gb5.e).c(uk3Var);
            c.q = c.s;
            return c;
        }
        Object obj = j.b.a;
        String str = et6.a;
        boolean equals = obj.equals(pair.first);
        uk3 uk3Var2 = !equals ? new uk3(pair.first) : j.b;
        long longValue = ((Long) pair.second).longValue();
        long T2 = et6.T(N0);
        if (!kg6Var2.p()) {
            T2 -= kg6Var2.g(obj, this.o).e;
            if (equals && T2 - longValue == 1 && T2 == kg6Var2.g(obj, this.o).d) {
                T2--;
            }
        }
        if (!equals || longValue < T2) {
            uk3 uk3Var3 = uk3Var2;
            wy8.p(!uk3Var3.c());
            if (equals) {
                cm6Var = j.h;
                lm6Var = j.i;
                list = j.j;
            } else {
                cm6Var = cm6.d;
                lm6Var = this.b;
                qj2 qj2Var2 = sj2.b;
                list = gb5.e;
            }
            ix4 c2 = j.d(uk3Var3, longValue, longValue, longValue, 0L, cm6Var, lm6Var, list).c(uk3Var3);
            c2.q = longValue;
            return c2;
        }
        if (longValue != T2) {
            uk3 uk3Var4 = uk3Var2;
            wy8.p(!uk3Var4.c());
            long max = Math.max(0L, j.r - (longValue - T2));
            long j2 = j.q;
            if (j.k.equals(j.b)) {
                j2 = longValue + max;
            }
            ix4 d = j.d(uk3Var4, longValue, longValue, longValue, max, j.h, j.i, j.j);
            d.q = j2;
            return d;
        }
        int b = kg6Var.b(j.k.a);
        if (b != -1 && kg6Var.f(b, this.o, false).c == kg6Var.g(uk3Var2.a, this.o).c) {
            return j;
        }
        kg6Var.g(uk3Var2.a, this.o);
        boolean c3 = uk3Var2.c();
        hg6 hg6Var = this.o;
        long a = c3 ? hg6Var.a(uk3Var2.b, uk3Var2.c) : hg6Var.d;
        uk3 uk3Var5 = uk3Var2;
        ix4 c4 = j.d(uk3Var5, j.s, j.s, j.d, a - j.s, j.h, j.i, j.j).c(uk3Var5);
        c4.q = a;
        return c4;
    }

    @Override // zx4
    public final void W() {
        int e;
        kg6 q0 = q0();
        if (q0.p()) {
            e = -1;
        } else {
            int e0 = e0();
            q1();
            int i = this.H;
            if (i == 1) {
                i = 0;
            }
            q1();
            e = q0.e(e0, i, this.I);
        }
        if (e == -1) {
            q1();
        } else if (e == e0()) {
            b1(e0(), -9223372036854775807L, true);
        } else {
            b1(e, -9223372036854775807L, false);
        }
    }

    public final Pair W0(kg6 kg6Var, int i, long j) {
        if (kg6Var.p()) {
            this.q0 = i;
            if (j == -9223372036854775807L) {
                j = 0;
            }
            this.r0 = j;
            return null;
        }
        if (i == -1 || i >= kg6Var.o()) {
            i = kg6Var.a(this.I);
            j = et6.i0(kg6Var.m(i, this.a, 0L).k);
        }
        return kg6Var.i(this.a, this.o, i, et6.T(j));
    }

    @Override // zx4
    public final void X(int i) {
        q1();
    }

    public final void X0(int i, int i2) {
        ew5 ew5Var = this.Z;
        if (i == ew5Var.a && i2 == ew5Var.b) {
            return;
        }
        this.Z = new ew5(i, i2);
        zr0 zr0Var = this.s0;
        if (zr0Var != null) {
            zr0Var.execute(new bj((Object) this, i, i2, (byte) 5));
            return;
        }
        this.m.e(24, new iy(i, i2, (byte) 1));
        e1(2, 14, new ew5(i, i2));
    }

    @Override // zx4
    public final nm6 Y() {
        q1();
        return (nm6) this.p0.i.e;
    }

    public final void Y0() {
        boolean z;
        ak7.e("ExoPlayerImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + et6.a + "] [" + ae3.b() + "]");
        q1();
        this.y.z();
        this.z.c(false);
        this.A.a(false);
        wr1 wr1Var = this.E;
        if (wr1Var != null && Build.VERSION.SDK_INT >= 34) {
            wr1Var.a();
        }
        da6 da6Var = this.D;
        da6Var.f.f();
        da6Var.a.i0(da6Var.b);
        gs1 gs1Var = this.l;
        if (gs1Var.V || !gs1Var.n.getThread().isAlive()) {
            z = true;
        } else {
            gs1Var.V = true;
            az0 az0Var = new az0(gs1Var.w);
            gs1Var.h.c(7, az0Var).b();
            z = az0Var.c(gs1Var.F);
        }
        if (!z) {
            this.m.e(10, new cn1((byte) 12));
        }
        this.m.d();
        this.j.f();
        gb1 gb1Var = this.u;
        xa1 xa1Var = this.s;
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) gb1Var.c.b;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            ot otVar = (ot) it.next();
            if (otVar.b == xa1Var) {
                otVar.c = true;
                copyOnWriteArrayList.remove(otVar);
            }
        }
        ix4 ix4Var = this.p0;
        if (ix4Var.p) {
            ix4Var = ix4Var.a();
            this.p0 = ix4Var;
        }
        ix4 U0 = U0(ix4Var, 1);
        this.p0 = U0;
        ix4 c = U0.c(U0.b);
        this.p0 = c;
        c.q = c.s;
        this.p0.r = 0L;
        xa1 xa1Var2 = this.s;
        cc6 cc6Var = xa1Var2.l;
        cc6Var.getClass();
        cc6Var.e(new i31(xa1Var2, (byte) 5));
        a1();
        Surface surface = this.U;
        if (surface != null) {
            surface.release();
            this.U = null;
        }
        this.e0 = n61.d;
        this.i0 = true;
        if (this.p0.a.p()) {
            return;
        }
        ix4 ix4Var2 = this.p0;
        boolean z2 = ix4Var2.a.b(ix4Var2.b.a) != -1;
        Locale locale = Locale.US;
        ix4 ix4Var3 = this.p0;
        wy8.o(String.format(locale, "periodUid %s not found in timeline %s with size %d", ix4Var3.b.a, ix4Var3.a.getClass().getName(), Integer.valueOf(this.p0.a.o())), z2);
    }

    @Override // zx4
    public final he3 Z() {
        q1();
        return this.R;
    }

    public final ix4 Z0(ix4 ix4Var, int i, int i2) {
        ArrayList arrayList;
        int P0 = P0(ix4Var);
        long N0 = N0(ix4Var);
        kg6 kg6Var = ix4Var.a;
        this.J++;
        int i3 = i2 - 1;
        while (true) {
            arrayList = this.p;
            if (i3 < i) {
                break;
            }
            arrayList.remove(i3);
            i3--;
        }
        yu5 yu5Var = this.O;
        int i4 = i2 - i;
        int[] iArr = yu5Var.b;
        int[] iArr2 = new int[iArr.length - i4];
        int i5 = 0;
        for (int i6 = 0; i6 < iArr.length; i6++) {
            int i7 = iArr[i6];
            if (i7 < i || i7 >= i2) {
                int i8 = i6 - i5;
                if (i7 >= i) {
                    i7 -= i4;
                }
                iArr2[i8] = i7;
            } else {
                i5++;
            }
        }
        this.O = new yu5(iArr2, new Random(yu5Var.a.nextLong()));
        my4 my4Var = new my4(arrayList, this.O);
        ix4 V0 = V0(ix4Var, my4Var, Q0(kg6Var, my4Var, P0, N0));
        int i9 = V0.e;
        if (i9 != 1 && i9 != 4 && P0 >= i && P0 < i2) {
            if (gs1.R(this.a, this.o, this.H, this.I, ix4Var.b.a, kg6Var, my4Var) == -1) {
                V0 = U0(V0, 4);
            }
        }
        yu5 yu5Var2 = this.O;
        cc6 cc6Var = this.l.h;
        cc6Var.getClass();
        bc6 d = cc6.d();
        d.a = cc6Var.a.obtainMessage(20, i, i2, yu5Var2);
        d.b();
        return V0;
    }

    @Override // zx4
    public final void a() {
        q1();
        ix4 ix4Var = this.p0;
        if (ix4Var.e != 1) {
            return;
        }
        ix4 f = ix4Var.f(null);
        ix4 U0 = U0(f, f.a.p() ? 4 : 2);
        this.J++;
        this.l.h.a(29).b();
        o1(U0, 1, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // zx4
    public final n61 a0() {
        q1();
        return this.e0;
    }

    public final void a1() {
        TextureView textureView = this.X;
        sr1 sr1Var = this.w;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != sr1Var) {
                ak7.f("ExoPlayerImpl", "SurfaceTextureListener already unset or replaced.");
            } else {
                this.X.setSurfaceTextureListener(null);
            }
            this.X = null;
        }
        SurfaceHolder surfaceHolder = this.V;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(sr1Var);
            this.V = null;
        }
    }

    @Override // zx4
    public final void b(float f) {
        setPlaybackParameters(new jx4(f, getPlaybackParameters().b));
    }

    @Override // zx4
    public final void b0(fm fmVar, boolean z) {
        q1();
        if (this.i0) {
            return;
        }
        boolean equals = Objects.equals(this.a0, fmVar);
        ox2 ox2Var = this.m;
        if (!equals) {
            this.a0 = fmVar;
            e1(1, 3, fmVar);
            ox2Var.c(20, new rs0(fmVar, (byte) 28));
        }
        fm fmVar2 = this.a0;
        cc6 cc6Var = this.l.h;
        cc6Var.getClass();
        bc6 d = cc6.d();
        d.a = cc6Var.a.obtainMessage(31, z ? 1 : 0, 0, fmVar2);
        d.b();
        ox2Var.b();
    }

    public final void b1(int i, long j, boolean z) {
        q1();
        if (i != -1) {
            wy8.g(i >= 0);
            kg6 kg6Var = this.p0.a;
            if (kg6Var.p() || i < kg6Var.o()) {
                xa1 xa1Var = this.s;
                if (!xa1Var.n) {
                    wc G = xa1Var.G();
                    xa1Var.n = true;
                    xa1Var.L(G, -1, new rs0(G, (byte) 13));
                }
                this.J++;
                if (d()) {
                    ak7.f("ExoPlayerImpl", "seekTo ignored because an ad is playing");
                    ds1 ds1Var = new ds1(this.p0);
                    ds1Var.a(1);
                    xr1 xr1Var = this.k.b;
                    xr1Var.j.e(new uk1(xr1Var, ds1Var, (byte) 8));
                    return;
                }
                ix4 ix4Var = this.p0;
                int i2 = ix4Var.e;
                if (i2 == 3 || (i2 == 4 && !kg6Var.p())) {
                    ix4Var = this.p0.h(2);
                }
                int e0 = e0();
                ix4 V0 = V0(ix4Var, kg6Var, W0(kg6Var, i, j));
                this.l.h.c(3, new fs1(kg6Var, i, et6.T(j))).b();
                o1(V0, 0, true, 1, O0(V0), e0, z);
            }
        }
    }

    @Override // zx4
    public final int c() {
        q1();
        return 0;
    }

    @Override // zx4
    public final void c0(he3 he3Var) {
        q1();
        he3Var.getClass();
        if (he3Var.equals(this.R)) {
            return;
        }
        this.R = he3Var;
        this.m.e(15, new mr1(this, (byte) 3));
    }

    public final void c1(long j) {
        b1(e0(), j, false);
    }

    @Override // zx4
    public final boolean d() {
        q1();
        return this.p0.b.c();
    }

    @Override // zx4
    public final int d0() {
        q1();
        if (d()) {
            return this.p0.b.b;
        }
        return -1;
    }

    public final void d1() {
        int k;
        kg6 q0 = q0();
        if (q0.p()) {
            k = -1;
        } else {
            int e0 = e0();
            q1();
            int i = this.H;
            if (i == 1) {
                i = 0;
            }
            q1();
            k = q0.k(e0, i, this.I);
        }
        if (k == -1) {
            q1();
        } else if (k == e0()) {
            b1(e0(), -9223372036854775807L, true);
        } else {
            b1(k, -9223372036854775807L, false);
        }
    }

    @Override // zx4
    public final long e() {
        kg6 q0 = q0();
        if (q0.p()) {
            return -9223372036854775807L;
        }
        int e0 = e0();
        jg6 jg6Var = this.a;
        if (q0.m(e0, jg6Var, 0L).e == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return (et6.E(jg6Var.f) - jg6Var.e) - R();
    }

    @Override // zx4
    public final int e0() {
        q1();
        int P0 = P0(this.p0);
        if (P0 == -1) {
            return 0;
        }
        return P0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e1(int i, int i2, Object obj) {
        for (cc5 cc5Var : this.g) {
            if (i == -1 || cc5Var.getTrackType() == i) {
                iy4 M0 = M0(cc5Var);
                wy8.p(!M0.f);
                M0.c = i2;
                wy8.p(!M0.f);
                M0.d = obj;
                M0.b();
            }
        }
        for (cc5 cc5Var2 : this.h) {
            if (cc5Var2 != null && (i == -1 || cc5Var2.getTrackType() == i)) {
                iy4 M02 = M0(cc5Var2);
                wy8.p(!M02.f);
                M02.c = i2;
                wy8.p(!M02.f);
                M02.d = obj;
                M02.b();
            }
        }
    }

    @Override // zx4
    public final long f() {
        q1();
        return et6.i0(this.p0.r);
    }

    @Override // zx4
    public final boolean f0(int i) {
        q1();
        return this.P.a(i);
    }

    public final void f1(wk3 wk3Var, boolean z) {
        q1();
        List singletonList = Collections.singletonList(wk3Var);
        q1();
        g1(-9223372036854775807L, singletonList, z, -1);
    }

    @Override // zx4
    public final int g() {
        q1();
        return this.p0.e;
    }

    @Override // zx4
    public final void g0(int i) {
        q1();
        if (this.H != i) {
            this.H = i;
            this.l.h.b(11, i, 0).b();
            u8 u8Var = new u8(i, (byte) 2);
            ox2 ox2Var = this.m;
            ox2Var.c(8, u8Var);
            m1();
            ox2Var.b();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g1(long j, List list, boolean z, int i) {
        long j2;
        int i2;
        int i3;
        int i4 = i;
        int P0 = P0(this.p0);
        long currentPosition = getCurrentPosition();
        this.J++;
        ArrayList arrayList = this.p;
        arrayList.clear();
        ArrayList arrayList2 = new ArrayList();
        for (int i5 = 0; i5 < list.size(); i5++) {
            hl3 hl3Var = new hl3((wk3) list.get(i5), this.q);
            arrayList2.add(hl3Var);
            arrayList.add(i5, new ur1(hl3Var.b, hl3Var.a));
        }
        this.O = this.O.a().b(0, arrayList2.size());
        my4 my4Var = new my4(arrayList, this.O);
        boolean p = my4Var.p();
        int i6 = my4Var.g;
        if (!p && i4 >= i6) {
            throw new vu0();
        }
        if (z) {
            i4 = my4Var.a(this.I);
            j2 = -9223372036854775807L;
        } else {
            if (i4 == -1) {
                i2 = P0;
                j2 = currentPosition;
                ix4 V0 = V0(this.p0, my4Var, W0(my4Var, i2, j2));
                i3 = V0.e;
                if (i3 != 1) {
                    i3 = 1;
                } else {
                    if (!my4Var.p()) {
                        if (i2 != -1) {
                            if (i2 < i6) {
                                i3 = 2;
                            }
                        }
                    }
                    i3 = 4;
                }
                ix4 U0 = U0(V0, i3);
                this.l.h.c(17, new bs1(arrayList2, this.O, i2, et6.T(j2))).b();
                o1(U0, 0, this.p0.b.a.equals(U0.b.a) && !this.p0.a.p(), 4, O0(U0), -1, false);
            }
            j2 = j;
        }
        i2 = i4;
        ix4 V02 = V0(this.p0, my4Var, W0(my4Var, i2, j2));
        i3 = V02.e;
        if (i3 != 1) {
        }
        ix4 U02 = U0(V02, i3);
        this.l.h.c(17, new bs1(arrayList2, this.O, i2, et6.T(j2))).b();
        o1(U02, 0, this.p0.b.a.equals(U02.b.a) && !this.p0.a.p(), 4, O0(U02), -1, false);
    }

    @Override // zx4
    public final long getCurrentPosition() {
        q1();
        return et6.i0(O0(this.p0));
    }

    @Override // zx4
    public final long getDuration() {
        q1();
        if (!d()) {
            return r();
        }
        ix4 ix4Var = this.p0;
        uk3 uk3Var = ix4Var.b;
        kg6 kg6Var = ix4Var.a;
        Object obj = uk3Var.a;
        hg6 hg6Var = this.o;
        kg6Var.g(obj, hg6Var);
        return et6.i0(hg6Var.a(uk3Var.b, uk3Var.c));
    }

    @Override // zx4
    public final jx4 getPlaybackParameters() {
        q1();
        return this.p0.o;
    }

    @Override // zx4
    public final void h(int i, long j) {
        b1(i, j, false);
    }

    @Override // zx4
    public final void h0(boolean z) {
        q1();
    }

    public final void h1(mm5 mm5Var) {
        q1();
        if (mm5Var == null) {
            mm5Var = mm5.f;
        }
        if (this.N.equals(mm5Var)) {
            return;
        }
        this.N = mm5Var;
        this.l.h.c(5, mm5Var).b();
    }

    @Override // zx4
    public final vx4 i() {
        q1();
        return this.P;
    }

    @Override // zx4
    public final void i0(xx4 xx4Var) {
        q1();
        xx4Var.getClass();
        ox2 ox2Var = this.m;
        if (ox2Var.i) {
            wy8.p(Thread.currentThread() == ox2Var.a);
        }
        CopyOnWriteArraySet copyOnWriteArraySet = ox2Var.d;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            nx2 nx2Var = (nx2) it.next();
            if (nx2Var.a.equals(xx4Var)) {
                mx2 mx2Var = ox2Var.c;
                nx2Var.d = true;
                if (mx2Var != null && nx2Var.c) {
                    nx2Var.c = false;
                    mx2Var.a(nx2Var.a, nx2Var.b.g());
                }
                copyOnWriteArraySet.remove(nx2Var);
            }
        }
    }

    public final void i1(Surface surface) {
        Surface surface2 = this.T;
        boolean z = true;
        boolean z2 = (surface2 == null || surface2 == surface) ? false : true;
        long j = z2 ? this.B : -9223372036854775807L;
        gs1 gs1Var = this.l;
        if (!gs1Var.V && gs1Var.n.getThread().isAlive()) {
            az0 az0Var = new az0(gs1Var.w);
            gs1Var.h.c(30, new Pair(surface, az0Var)).b();
            if (j != -9223372036854775807L) {
                z = az0Var.c(j);
            }
        }
        if (z2) {
            Surface surface3 = this.T;
            Surface surface4 = this.U;
            if (surface3 == surface4) {
                try {
                    surface4.release();
                } catch (Throwable unused) {
                }
                this.U = null;
            }
        }
        this.T = surface;
        if (z) {
            return;
        }
        l1(new gr1(2, new vx0("Detaching surface timed out."), 1003));
    }

    @Override // zx4
    public final boolean isLoading() {
        q1();
        return this.p0.g;
    }

    @Override // zx4
    public final boolean isPlaying() {
        return g() == 3 && k() && n0() == 0;
    }

    @Override // zx4
    public final void j(zd3 zd3Var, long j) {
        J(j, 0, sj2.u(zd3Var));
    }

    @Override // zx4
    public final void j0(zd3 zd3Var) {
        F0(sj2.u(zd3Var));
    }

    public final void j1(Surface surface) {
        q1();
        a1();
        i1(surface);
        int i = surface == null ? 0 : -1;
        X0(i, i);
    }

    @Override // zx4
    public final boolean k() {
        q1();
        return this.p0.l;
    }

    @Override // zx4
    public final void k0(int i, int i2) {
        if (i != i2) {
            l0(i, i + 1, i2);
        }
    }

    public final void k1(TextureView textureView) {
        q1();
        if (textureView == null) {
            q1();
            a1();
            i1(null);
            X0(0, 0);
            return;
        }
        a1();
        this.X = textureView;
        if (textureView.getSurfaceTextureListener() != null) {
            ak7.f("ExoPlayerImpl", "Replacing existing SurfaceTextureListener.");
        }
        textureView.setSurfaceTextureListener(this.w);
        SurfaceTexture surfaceTexture = textureView.isAvailable() ? textureView.getSurfaceTexture() : null;
        if (surfaceTexture == null) {
            i1(null);
            X0(0, 0);
        } else {
            Surface surface = new Surface(surfaceTexture);
            i1(surface);
            this.U = surface;
            X0(textureView.getWidth(), textureView.getHeight());
        }
    }

    @Override // zx4
    public final void l() {
        I(0, ConnectionsManager.DEFAULT_DATACENTER_ID);
    }

    @Override // zx4
    public final void l0(int i, int i2, int i3) {
        q1();
        wy8.g(i >= 0 && i <= i2 && i3 >= 0);
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        int min = Math.min(i2, size);
        int min2 = Math.min(i3, size - (min - i));
        if (i >= size || i == min || i == min2) {
            return;
        }
        kg6 q0 = q0();
        this.J++;
        et6.S(i, min, min2, arrayList);
        yu5 yu5Var = this.O;
        yu5Var.getClass();
        this.O = yu5Var;
        my4 my4Var = new my4(arrayList, this.O);
        ix4 ix4Var = this.p0;
        ix4 V0 = V0(ix4Var, my4Var, Q0(q0, my4Var, P0(ix4Var), N0(this.p0)));
        yu5 yu5Var2 = this.O;
        gs1 gs1Var = this.l;
        gs1Var.getClass();
        gs1Var.h.c(19, new cs1(i, min, min2, yu5Var2)).b();
        o1(V0, 0, false, 5, -9223372036854775807L, -1, false);
    }

    public final void l1(gr1 gr1Var) {
        ix4 ix4Var = this.p0;
        ix4 c = ix4Var.c(ix4Var.b);
        c.q = c.s;
        c.r = 0L;
        ix4 U0 = U0(c, 1);
        if (gr1Var != null) {
            U0 = U0.f(gr1Var);
        }
        this.J++;
        this.l.h.a(6).b();
        o1(U0, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // zx4
    public final zd3 m() {
        kg6 q0 = q0();
        if (q0.p()) {
            return null;
        }
        return q0.m(e0(), this.a, 0L).b;
    }

    @Override // zx4
    public final boolean m0() {
        kg6 q0 = q0();
        return !q0.p() && q0.m(e0(), this.a, 0L).h;
    }

    public final void m1() {
        vx4 vx4Var = this.P;
        String str = et6.a;
        xr1 xr1Var = this.f;
        boolean d = xr1Var.d();
        boolean V = xr1Var.V();
        boolean T0 = xr1Var.T0();
        boolean S0 = xr1Var.S0();
        boolean H0 = xr1Var.H0();
        boolean m0 = xr1Var.m0();
        boolean p = xr1Var.q0().p();
        ux4 ux4Var = new ux4();
        ux4Var.a.c(this.c.a);
        boolean z = !d;
        ux4Var.a(4, z);
        boolean z2 = false;
        ux4Var.a(5, V && !d);
        ux4Var.a(6, T0 && !d);
        ux4Var.a(7, !p && (T0 || !H0 || V) && !d);
        ux4Var.a(8, S0 && !d);
        ux4Var.a(9, !p && (S0 || (H0 && m0)) && !d);
        ux4Var.a(10, z);
        ux4Var.a(11, V && !d);
        if (V && !d) {
            z2 = true;
        }
        ux4Var.a(12, z2);
        vx4 b = ux4Var.b();
        this.P = b;
        if (b.equals(vx4Var)) {
            return;
        }
        this.m.c(13, new mr1(this, (byte) 2));
    }

    @Override // zx4
    public final void n(boolean z) {
        q1();
        if (this.I != z) {
            this.I = z;
            this.l.h.b(12, z ? 1 : 0, 0).b();
            nr1 nr1Var = new nr1((byte) 0, z);
            ox2 ox2Var = this.m;
            ox2Var.c(9, nr1Var);
            m1();
            ox2Var.b();
        }
    }

    @Override // zx4
    public final int n0() {
        q1();
        return this.p0.n;
    }

    public final void n1(int i, boolean z) {
        ix4 ix4Var = this.p0;
        int i2 = ix4Var.n;
        int i3 = (i2 != 1 || z) ? 0 : 1;
        if (ix4Var.l == z && i2 == i3 && ix4Var.m == i) {
            return;
        }
        this.J++;
        if (ix4Var.p) {
            ix4Var = ix4Var.a();
        }
        ix4 e = ix4Var.e(i, i3, z);
        this.l.h.b(1, z ? 1 : 0, (i3 << 4) | i).b();
        o1(e, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // zx4
    public final int o() {
        if (!f0(16)) {
            return 0;
        }
        long U = U();
        long duration = getDuration();
        if (U == -9223372036854775807L || duration == -9223372036854775807L) {
            return 0;
        }
        if (duration == 0) {
            return 100;
        }
        String str = et6.a;
        long d = zt8.d(U, 100L);
        return et6.i(wr8.d((d == Long.MAX_VALUE || d == Long.MIN_VALUE) ? U / (duration / 100) : d / duration), 0, 100);
    }

    @Override // zx4
    public final void o0(List list) {
        S(ConnectionsManager.DEFAULT_DATACENTER_ID, list);
    }

    public final void o1(final ix4 ix4Var, int i, boolean z, int i2, long j, int i3, boolean z2) {
        int i4;
        Pair pair;
        int i5;
        zd3 zd3Var;
        int i6;
        boolean z3;
        boolean z4;
        int i7;
        int i8;
        Object obj;
        zd3 zd3Var2;
        Object obj2;
        long j2;
        long j3;
        long j4;
        long R0;
        Object obj3;
        zd3 zd3Var3;
        Object obj4;
        ix4 ix4Var2 = this.p0;
        this.p0 = ix4Var;
        if (!ix4Var.a.p()) {
            wy8.o(String.format(Locale.US, "periodUid %s not found in timeline %s with size %d", ix4Var.b.a, ix4Var.a.getClass().getName(), Integer.valueOf(ix4Var.a.o())), ix4Var.a.b(ix4Var.b.a) != -1);
        }
        boolean equals = ix4Var2.a.equals(ix4Var.a);
        jg6 jg6Var = this.a;
        hg6 hg6Var = this.o;
        kg6 kg6Var = ix4Var2.a;
        uk3 uk3Var = ix4Var2.b;
        kg6 kg6Var2 = ix4Var.a;
        uk3 uk3Var2 = ix4Var.b;
        if (kg6Var2.p() && kg6Var.p()) {
            pair = new Pair(Boolean.FALSE, -1);
            i4 = 0;
        } else {
            i4 = 0;
            if (kg6Var2.p() != kg6Var.p()) {
                pair = new Pair(Boolean.TRUE, 3);
            } else if (kg6Var.m(kg6Var.g(uk3Var.a, hg6Var).c, jg6Var, 0L).a.equals(kg6Var2.m(kg6Var2.g(uk3Var2.a, hg6Var).c, jg6Var, 0L).a)) {
                pair = (z && i2 == 0 && uk3Var.d < uk3Var2.d) ? new Pair(Boolean.TRUE, 0) : (z && i2 == 1 && z2) ? new Pair(Boolean.TRUE, 2) : new Pair(Boolean.FALSE, -1);
            } else {
                if (z) {
                    i5 = 1;
                    if (i2 != 0) {
                        if (i2 == 1) {
                            i5 = 2;
                        }
                    }
                    pair = new Pair(Boolean.TRUE, Integer.valueOf(i5));
                }
                if (equals) {
                    le6.d();
                    return;
                } else {
                    i5 = 3;
                    pair = new Pair(Boolean.TRUE, Integer.valueOf(i5));
                }
            }
        }
        boolean booleanValue = ((Boolean) pair.first).booleanValue();
        int intValue = ((Integer) pair.second).intValue();
        if (booleanValue) {
            zd3Var = !ix4Var.a.p() ? ix4Var.a.m(ix4Var.a.g(ix4Var.b.a, this.o).c, this.a, 0L).b : null;
            this.o0 = he3.M;
        } else {
            zd3Var = null;
        }
        if (booleanValue || !ix4Var2.j.equals(ix4Var.j)) {
            fe3 a = this.o0.a();
            List list = ix4Var.j;
            for (int i9 = i4; i9 < list.size(); i9++) {
                tu3 tu3Var = (tu3) list.get(i9);
                int i10 = i4;
                while (true) {
                    su3[] su3VarArr = tu3Var.a;
                    if (i10 < su3VarArr.length) {
                        su3VarArr[i10].b(a);
                        i10++;
                    }
                }
            }
            this.o0 = new he3(a);
        }
        he3 K0 = K0();
        boolean equals2 = K0.equals(this.Q);
        this.Q = K0;
        int i11 = ix4Var2.l != ix4Var.l ? 1 : i4;
        int i12 = ix4Var2.e != ix4Var.e ? 1 : i4;
        if (i12 != 0 || i11 != 0) {
            p1();
        }
        int i13 = ix4Var2.g != ix4Var.g ? 1 : i4;
        if (!equals) {
            this.m.c(i4, new f60(ix4Var, i));
        }
        if (z) {
            hg6 hg6Var2 = new hg6();
            if (ix4Var2.a.p()) {
                i6 = i11;
                z3 = equals2;
                z4 = booleanValue;
                i7 = i3;
                i8 = i7;
                obj = null;
                zd3Var2 = null;
                obj2 = null;
            } else {
                Object obj5 = ix4Var2.b.a;
                ix4Var2.a.g(obj5, hg6Var2);
                int i14 = hg6Var2.c;
                int b = ix4Var2.a.b(obj5);
                i6 = i11;
                z3 = equals2;
                z4 = booleanValue;
                obj = ix4Var2.a.m(i14, this.a, 0L).a;
                zd3Var2 = this.a.b;
                obj2 = obj5;
                i7 = i14;
                i8 = b;
            }
            uk3 uk3Var3 = ix4Var2.b;
            if (i2 == 0) {
                boolean c = uk3Var3.c();
                uk3 uk3Var4 = ix4Var2.b;
                if (c) {
                    j4 = hg6Var2.a(uk3Var4.b, uk3Var4.c);
                    R0 = R0(ix4Var2);
                } else if (uk3Var4.e != -1) {
                    j4 = R0(this.p0);
                    R0 = j4;
                } else {
                    j2 = hg6Var2.e;
                    j3 = hg6Var2.d;
                    j4 = j2 + j3;
                    R0 = j4;
                }
            } else if (uk3Var3.c()) {
                j4 = ix4Var2.s;
                R0 = R0(ix4Var2);
            } else {
                j2 = hg6Var2.e;
                j3 = ix4Var2.s;
                j4 = j2 + j3;
                R0 = j4;
            }
            long i0 = et6.i0(j4);
            long i02 = et6.i0(R0);
            uk3 uk3Var5 = ix4Var2.b;
            yx4 yx4Var = new yx4(obj, i7, zd3Var2, obj2, i8, i0, i02, uk3Var5.b, uk3Var5.c);
            jg6 jg6Var2 = this.a;
            int e0 = e0();
            int s = s();
            if (this.p0.a.p()) {
                obj3 = null;
                zd3Var3 = null;
                obj4 = null;
            } else {
                ix4 ix4Var3 = this.p0;
                Object obj6 = ix4Var3.b.a;
                ix4Var3.a.g(obj6, this.o);
                s = this.p0.a.b(obj6);
                Object obj7 = this.p0.a.m(e0, jg6Var2, 0L).a;
                zd3Var3 = jg6Var2.b;
                obj4 = obj6;
                obj3 = obj7;
            }
            int i15 = s;
            long i03 = et6.i0(j);
            long i04 = this.p0.b.c() ? et6.i0(R0(this.p0)) : i03;
            uk3 uk3Var6 = this.p0.b;
            this.m.c(11, new or1(yx4Var, new yx4(obj3, e0, zd3Var3, obj4, i15, i03, i04, uk3Var6.b, uk3Var6.c), i2));
        } else {
            i6 = i11;
            z3 = equals2;
            z4 = booleanValue;
        }
        final byte b2 = 7;
        if (z4) {
            this.m.c(1, new yb(zd3Var, intValue, b2));
        }
        if (ix4Var2.f != ix4Var.f) {
            this.m.c(10, new lx2() { // from class: kr1
                public final void invoke(Object obj8) {
                    byte b3 = b2;
                    ix4 ix4Var4 = ix4Var;
                    xx4 xx4Var = (xx4) obj8;
                    switch (b3) {
                        case 0:
                            xx4Var.e(ix4Var4.g);
                            xx4Var.l(ix4Var4.g);
                            break;
                        case 1:
                            xx4Var.onPlayerStateChanged(ix4Var4.l, ix4Var4.e);
                            break;
                        case 2:
                            xx4Var.onPlaybackStateChanged(ix4Var4.e);
                            break;
                        case 3:
                            xx4Var.n(ix4Var4.m, ix4Var4.l);
                            break;
                        case 4:
                            xx4Var.b(ix4Var4.n);
                            break;
                        case 5:
                            xx4Var.onIsPlayingChanged(ix4Var4.m());
                            break;
                        case 6:
                            xx4Var.onPlaybackParametersChanged(ix4Var4.o);
                            break;
                        case 7:
                            xx4Var.w(ix4Var4.f);
                            break;
                        case 8:
                            xx4Var.onPlayerError(ix4Var4.f);
                            break;
                        default:
                            xx4Var.onTracksChanged((nm6) ix4Var4.i.e);
                            break;
                    }
                }
            });
            if (ix4Var.f != null) {
                final byte b3 = 8;
                this.m.c(10, new lx2() { // from class: kr1
                    public final void invoke(Object obj8) {
                        byte b32 = b3;
                        ix4 ix4Var4 = ix4Var;
                        xx4 xx4Var = (xx4) obj8;
                        switch (b32) {
                            case 0:
                                xx4Var.e(ix4Var4.g);
                                xx4Var.l(ix4Var4.g);
                                break;
                            case 1:
                                xx4Var.onPlayerStateChanged(ix4Var4.l, ix4Var4.e);
                                break;
                            case 2:
                                xx4Var.onPlaybackStateChanged(ix4Var4.e);
                                break;
                            case 3:
                                xx4Var.n(ix4Var4.m, ix4Var4.l);
                                break;
                            case 4:
                                xx4Var.b(ix4Var4.n);
                                break;
                            case 5:
                                xx4Var.onIsPlayingChanged(ix4Var4.m());
                                break;
                            case 6:
                                xx4Var.onPlaybackParametersChanged(ix4Var4.o);
                                break;
                            case 7:
                                xx4Var.w(ix4Var4.f);
                                break;
                            case 8:
                                xx4Var.onPlayerError(ix4Var4.f);
                                break;
                            default:
                                xx4Var.onTracksChanged((nm6) ix4Var4.i.e);
                                break;
                        }
                    }
                });
            }
        }
        lm6 lm6Var = ix4Var2.i;
        lm6 lm6Var2 = ix4Var.i;
        if (lm6Var != lm6Var2) {
            d63 d63Var = this.i;
            gf gfVar = (gf) lm6Var2.f;
            d63Var.getClass();
            d63Var.c = gfVar;
            final byte b4 = 9;
            this.m.c(2, new lx2() { // from class: kr1
                public final void invoke(Object obj8) {
                    byte b32 = b4;
                    ix4 ix4Var4 = ix4Var;
                    xx4 xx4Var = (xx4) obj8;
                    switch (b32) {
                        case 0:
                            xx4Var.e(ix4Var4.g);
                            xx4Var.l(ix4Var4.g);
                            break;
                        case 1:
                            xx4Var.onPlayerStateChanged(ix4Var4.l, ix4Var4.e);
                            break;
                        case 2:
                            xx4Var.onPlaybackStateChanged(ix4Var4.e);
                            break;
                        case 3:
                            xx4Var.n(ix4Var4.m, ix4Var4.l);
                            break;
                        case 4:
                            xx4Var.b(ix4Var4.n);
                            break;
                        case 5:
                            xx4Var.onIsPlayingChanged(ix4Var4.m());
                            break;
                        case 6:
                            xx4Var.onPlaybackParametersChanged(ix4Var4.o);
                            break;
                        case 7:
                            xx4Var.w(ix4Var4.f);
                            break;
                        case 8:
                            xx4Var.onPlayerError(ix4Var4.f);
                            break;
                        default:
                            xx4Var.onTracksChanged((nm6) ix4Var4.i.e);
                            break;
                    }
                }
            });
        }
        if (!z3) {
            this.m.c(14, new rs0(this.Q, (byte) 27));
        }
        if (i13 != 0) {
            final byte b5 = 0;
            this.m.c(3, new lx2() { // from class: kr1
                public final void invoke(Object obj8) {
                    byte b32 = b5;
                    ix4 ix4Var4 = ix4Var;
                    xx4 xx4Var = (xx4) obj8;
                    switch (b32) {
                        case 0:
                            xx4Var.e(ix4Var4.g);
                            xx4Var.l(ix4Var4.g);
                            break;
                        case 1:
                            xx4Var.onPlayerStateChanged(ix4Var4.l, ix4Var4.e);
                            break;
                        case 2:
                            xx4Var.onPlaybackStateChanged(ix4Var4.e);
                            break;
                        case 3:
                            xx4Var.n(ix4Var4.m, ix4Var4.l);
                            break;
                        case 4:
                            xx4Var.b(ix4Var4.n);
                            break;
                        case 5:
                            xx4Var.onIsPlayingChanged(ix4Var4.m());
                            break;
                        case 6:
                            xx4Var.onPlaybackParametersChanged(ix4Var4.o);
                            break;
                        case 7:
                            xx4Var.w(ix4Var4.f);
                            break;
                        case 8:
                            xx4Var.onPlayerError(ix4Var4.f);
                            break;
                        default:
                            xx4Var.onTracksChanged((nm6) ix4Var4.i.e);
                            break;
                    }
                }
            });
        }
        if (i12 != 0 || i6 != 0) {
            final byte b6 = 1;
            this.m.c(-1, new lx2() { // from class: kr1
                public final void invoke(Object obj8) {
                    byte b32 = b6;
                    ix4 ix4Var4 = ix4Var;
                    xx4 xx4Var = (xx4) obj8;
                    switch (b32) {
                        case 0:
                            xx4Var.e(ix4Var4.g);
                            xx4Var.l(ix4Var4.g);
                            break;
                        case 1:
                            xx4Var.onPlayerStateChanged(ix4Var4.l, ix4Var4.e);
                            break;
                        case 2:
                            xx4Var.onPlaybackStateChanged(ix4Var4.e);
                            break;
                        case 3:
                            xx4Var.n(ix4Var4.m, ix4Var4.l);
                            break;
                        case 4:
                            xx4Var.b(ix4Var4.n);
                            break;
                        case 5:
                            xx4Var.onIsPlayingChanged(ix4Var4.m());
                            break;
                        case 6:
                            xx4Var.onPlaybackParametersChanged(ix4Var4.o);
                            break;
                        case 7:
                            xx4Var.w(ix4Var4.f);
                            break;
                        case 8:
                            xx4Var.onPlayerError(ix4Var4.f);
                            break;
                        default:
                            xx4Var.onTracksChanged((nm6) ix4Var4.i.e);
                            break;
                    }
                }
            });
        }
        final byte b7 = 4;
        if (i12 != 0) {
            final byte b8 = 2;
            this.m.c(4, new lx2() { // from class: kr1
                public final void invoke(Object obj8) {
                    byte b32 = b8;
                    ix4 ix4Var4 = ix4Var;
                    xx4 xx4Var = (xx4) obj8;
                    switch (b32) {
                        case 0:
                            xx4Var.e(ix4Var4.g);
                            xx4Var.l(ix4Var4.g);
                            break;
                        case 1:
                            xx4Var.onPlayerStateChanged(ix4Var4.l, ix4Var4.e);
                            break;
                        case 2:
                            xx4Var.onPlaybackStateChanged(ix4Var4.e);
                            break;
                        case 3:
                            xx4Var.n(ix4Var4.m, ix4Var4.l);
                            break;
                        case 4:
                            xx4Var.b(ix4Var4.n);
                            break;
                        case 5:
                            xx4Var.onIsPlayingChanged(ix4Var4.m());
                            break;
                        case 6:
                            xx4Var.onPlaybackParametersChanged(ix4Var4.o);
                            break;
                        case 7:
                            xx4Var.w(ix4Var4.f);
                            break;
                        case 8:
                            xx4Var.onPlayerError(ix4Var4.f);
                            break;
                        default:
                            xx4Var.onTracksChanged((nm6) ix4Var4.i.e);
                            break;
                    }
                }
            });
        }
        final byte b9 = 5;
        if (i6 != 0 || ix4Var2.m != ix4Var.m) {
            final byte b10 = 3;
            this.m.c(5, new lx2() { // from class: kr1
                public final void invoke(Object obj8) {
                    byte b32 = b10;
                    ix4 ix4Var4 = ix4Var;
                    xx4 xx4Var = (xx4) obj8;
                    switch (b32) {
                        case 0:
                            xx4Var.e(ix4Var4.g);
                            xx4Var.l(ix4Var4.g);
                            break;
                        case 1:
                            xx4Var.onPlayerStateChanged(ix4Var4.l, ix4Var4.e);
                            break;
                        case 2:
                            xx4Var.onPlaybackStateChanged(ix4Var4.e);
                            break;
                        case 3:
                            xx4Var.n(ix4Var4.m, ix4Var4.l);
                            break;
                        case 4:
                            xx4Var.b(ix4Var4.n);
                            break;
                        case 5:
                            xx4Var.onIsPlayingChanged(ix4Var4.m());
                            break;
                        case 6:
                            xx4Var.onPlaybackParametersChanged(ix4Var4.o);
                            break;
                        case 7:
                            xx4Var.w(ix4Var4.f);
                            break;
                        case 8:
                            xx4Var.onPlayerError(ix4Var4.f);
                            break;
                        default:
                            xx4Var.onTracksChanged((nm6) ix4Var4.i.e);
                            break;
                    }
                }
            });
        }
        final byte b11 = 6;
        if (ix4Var2.n != ix4Var.n) {
            this.m.c(6, new lx2() { // from class: kr1
                public final void invoke(Object obj8) {
                    byte b32 = b7;
                    ix4 ix4Var4 = ix4Var;
                    xx4 xx4Var = (xx4) obj8;
                    switch (b32) {
                        case 0:
                            xx4Var.e(ix4Var4.g);
                            xx4Var.l(ix4Var4.g);
                            break;
                        case 1:
                            xx4Var.onPlayerStateChanged(ix4Var4.l, ix4Var4.e);
                            break;
                        case 2:
                            xx4Var.onPlaybackStateChanged(ix4Var4.e);
                            break;
                        case 3:
                            xx4Var.n(ix4Var4.m, ix4Var4.l);
                            break;
                        case 4:
                            xx4Var.b(ix4Var4.n);
                            break;
                        case 5:
                            xx4Var.onIsPlayingChanged(ix4Var4.m());
                            break;
                        case 6:
                            xx4Var.onPlaybackParametersChanged(ix4Var4.o);
                            break;
                        case 7:
                            xx4Var.w(ix4Var4.f);
                            break;
                        case 8:
                            xx4Var.onPlayerError(ix4Var4.f);
                            break;
                        default:
                            xx4Var.onTracksChanged((nm6) ix4Var4.i.e);
                            break;
                    }
                }
            });
        }
        if (ix4Var2.m() != ix4Var.m()) {
            this.m.c(7, new lx2() { // from class: kr1
                public final void invoke(Object obj8) {
                    byte b32 = b9;
                    ix4 ix4Var4 = ix4Var;
                    xx4 xx4Var = (xx4) obj8;
                    switch (b32) {
                        case 0:
                            xx4Var.e(ix4Var4.g);
                            xx4Var.l(ix4Var4.g);
                            break;
                        case 1:
                            xx4Var.onPlayerStateChanged(ix4Var4.l, ix4Var4.e);
                            break;
                        case 2:
                            xx4Var.onPlaybackStateChanged(ix4Var4.e);
                            break;
                        case 3:
                            xx4Var.n(ix4Var4.m, ix4Var4.l);
                            break;
                        case 4:
                            xx4Var.b(ix4Var4.n);
                            break;
                        case 5:
                            xx4Var.onIsPlayingChanged(ix4Var4.m());
                            break;
                        case 6:
                            xx4Var.onPlaybackParametersChanged(ix4Var4.o);
                            break;
                        case 7:
                            xx4Var.w(ix4Var4.f);
                            break;
                        case 8:
                            xx4Var.onPlayerError(ix4Var4.f);
                            break;
                        default:
                            xx4Var.onTracksChanged((nm6) ix4Var4.i.e);
                            break;
                    }
                }
            });
        }
        if (!ix4Var2.o.equals(ix4Var.o)) {
            this.m.c(12, new lx2() { // from class: kr1
                public final void invoke(Object obj8) {
                    byte b32 = b11;
                    ix4 ix4Var4 = ix4Var;
                    xx4 xx4Var = (xx4) obj8;
                    switch (b32) {
                        case 0:
                            xx4Var.e(ix4Var4.g);
                            xx4Var.l(ix4Var4.g);
                            break;
                        case 1:
                            xx4Var.onPlayerStateChanged(ix4Var4.l, ix4Var4.e);
                            break;
                        case 2:
                            xx4Var.onPlaybackStateChanged(ix4Var4.e);
                            break;
                        case 3:
                            xx4Var.n(ix4Var4.m, ix4Var4.l);
                            break;
                        case 4:
                            xx4Var.b(ix4Var4.n);
                            break;
                        case 5:
                            xx4Var.onIsPlayingChanged(ix4Var4.m());
                            break;
                        case 6:
                            xx4Var.onPlaybackParametersChanged(ix4Var4.o);
                            break;
                        case 7:
                            xx4Var.w(ix4Var4.f);
                            break;
                        case 8:
                            xx4Var.onPlayerError(ix4Var4.f);
                            break;
                        default:
                            xx4Var.onTracksChanged((nm6) ix4Var4.i.e);
                            break;
                    }
                }
            });
        }
        m1();
        this.m.b();
        if (ix4Var2.p != ix4Var.p) {
            Iterator it = this.n.iterator();
            while (it.hasNext()) {
                ((sr1) it.next()).a.p1();
            }
        }
    }

    @Override // zx4
    public final long p() {
        q1();
        return this.n0;
    }

    @Override // zx4
    public final int p0() {
        q1();
        return this.H;
    }

    public final void p1() {
        int g = g();
        jk2 jk2Var = this.A;
        h07 h07Var = this.z;
        boolean z = false;
        if (g != 1) {
            if (g == 2 || g == 3) {
                q1();
                boolean z2 = this.p0.p;
                if (k() && !z2) {
                    z = true;
                }
                h07Var.c(z);
                jk2Var.a(k());
                return;
            }
            if (g != 4) {
                le6.d();
                return;
            }
        }
        h07Var.c(false);
        jk2Var.a(false);
    }

    @Override // zx4
    public final void pause() {
        O(false);
    }

    @Override // zx4
    public final void play() {
        O(true);
    }

    @Override // zx4
    public final void q(xx4 xx4Var) {
        xx4Var.getClass();
        this.m.a(xx4Var);
    }

    @Override // zx4
    public final kg6 q0() {
        q1();
        return this.p0.a;
    }

    public final void q1() {
        this.d.b();
        Thread currentThread = Thread.currentThread();
        Looper looper = this.t;
        if (currentThread != looper.getThread()) {
            String name = Thread.currentThread().getName();
            String name2 = looper.getThread().getName();
            String str = et6.a;
            Locale locale = Locale.US;
            String l = w80.l("Player is accessed on the wrong thread.\nCurrent thread: '", name, "'\nExpected thread: '", name2, "'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread");
            if (this.f0) {
                le6.f(l);
            } else {
                ak7.g("ExoPlayerImpl", l, this.g0 ? null : new IllegalStateException());
                this.g0 = true;
            }
        }
    }

    @Override // zx4
    public final long r() {
        kg6 q0 = q0();
        if (q0.p()) {
            return -9223372036854775807L;
        }
        return et6.i0(q0.m(e0(), this.a, 0L).l);
    }

    @Override // zx4
    public final boolean r0() {
        q1();
        return false;
    }

    @Override // zx4
    public final int s() {
        q1();
        if (!this.p0.a.p()) {
            ix4 ix4Var = this.p0;
            return ix4Var.a.b(ix4Var.b.a);
        }
        int i = this.q0;
        if (i == -1) {
            return 0;
        }
        return i;
    }

    @Override // zx4
    public final void s0(int i, zd3 zd3Var) {
        E(i, i + 1, sj2.u(zd3Var));
    }

    @Override // zx4
    public final void seekTo(long j) {
        c1(j);
    }

    @Override // zx4
    public final void setPlaybackParameters(jx4 jx4Var) {
        q1();
        if (this.p0.o.equals(jx4Var)) {
            return;
        }
        ix4 g = this.p0.g(jx4Var);
        this.J++;
        this.l.h.c(4, jx4Var).b();
        o1(g, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // zx4
    public final void stop() {
        q1();
        l1(null);
        qj2 qj2Var = sj2.b;
        this.e0 = new n61(this.p0.s, gb5.e);
    }

    @Override // zx4
    public final uv6 t() {
        q1();
        return this.k0;
    }

    @Override // zx4
    public final Looper t0() {
        return this.t;
    }

    @Override // zx4
    public final void u() {
        d1();
    }

    @Override // zx4
    public final void u0() {
        q1();
        if (this.b0 != 0.0f) {
            L(0.0f);
        }
    }

    @Override // zx4
    public final float v() {
        q1();
        return this.b0;
    }

    @Override // zx4
    public final void v0(zd3 zd3Var) {
        F0(sj2.u(zd3Var));
    }

    @Override // zx4
    public final void w() {
        b1(e0(), -9223372036854775807L, false);
    }

    @Override // zx4
    public final void w0() {
        q1();
    }

    @Override // zx4
    public final fm x() {
        q1();
        return this.a0;
    }

    @Override // zx4
    public final boolean x0() {
        q1();
        return this.I;
    }

    @Override // zx4
    public final void y(int i, boolean z) {
        q1();
    }

    @Override // zx4
    public final km6 y0() {
        q1();
        return ((oe1) this.i).f;
    }

    @Override // zx4
    public final tf1 z() {
        q1();
        return this.j0;
    }

    @Override // zx4
    public final long z0() {
        q1();
        if (this.p0.a.p()) {
            return this.r0;
        }
        ix4 ix4Var = this.p0;
        long j = 0;
        if (ix4Var.k.d != ix4Var.b.d) {
            return et6.i0(ix4Var.a.m(e0(), this.a, 0L).l);
        }
        long j2 = ix4Var.q;
        if (this.p0.k.c()) {
            ix4 ix4Var2 = this.p0;
            ix4Var2.a.g(ix4Var2.k.a, this.o).d(this.p0.k.b);
        } else {
            j = j2;
        }
        ix4 ix4Var3 = this.p0;
        kg6 kg6Var = ix4Var3.a;
        Object obj = ix4Var3.k.a;
        hg6 hg6Var = this.o;
        kg6Var.g(obj, hg6Var);
        return et6.i0(j + hg6Var.e);
    }
}
