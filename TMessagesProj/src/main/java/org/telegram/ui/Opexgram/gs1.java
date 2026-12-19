package org.telegram.ui.Opexgram;
import android.content.Context;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Pair;
import androidx.car.app.navigation.model.Maneuver;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

public final class gs1 implements Handler.Callback, qe3, su6 {
    public static final long s0 = et6.i0(10000);
    public final bd1 E;
    public final short F;
    public final ey4 G;
    public final boolean H;
    public final xa1 I;
    public final cc6 J;
    public final boolean K;
    public final rm L;
    public boolean M;
    public mm5 N;
    public wk5 O;
    public boolean P;
    public boolean Q;
    public fs1 R;
    public int S;
    public ix4 T;
    public ds1 U;
    public boolean V;
    public boolean W;
    public boolean X;
    public boolean Y;
    public long Z;
    public final gc5[] a;
    public boolean a0;
    public final ec5[] b;
    public int b0;
    public final boolean[] c;
    public boolean c0;
    public final d63 d;
    public boolean d0;
    public final lm6 e;
    public boolean e0;
    public final dd1 f;
    public boolean f0;
    public int g0;
    public final cc6 h;
    public fs1 h0;
    public long i0;
    public long j0;
    public int k0;
    public final jq9 l;
    public boolean l0;
    public gr1 m0;
    public final Looper n;
    public long n0;
    public ir1 o0;
    public final jg6 p;
    public long p0;
    public boolean q0;
    public final hg6 r;
    public float r0;
    public final long s;
    public final ed1 t;
    public final ArrayList v;
    public final ac6 w;
    public final mr1 x;
    public final ue3 y;
    public final il3 z;

    /* JADX WARN: Type inference failed for: r10v5, types: [int, short] */
    public gs1(Context context, cc5[] cc5VarArr, cc5[] cc5VarArr2, d63 d63Var, lm6 lm6Var, dd1 dd1Var, gb1 gb1Var, int i, boolean z, xa1 xa1Var, mm5 mm5Var, bd1 bd1Var, long j, boolean z2, Looper looper, ac6 ac6Var, mr1 mr1Var, ey4 ey4Var, final su6 su6Var, boolean z3) {
        Looper looper2;
        ir1 ir1Var = ir1.a;
        this.p0 = -9223372036854775807L;
        this.x = mr1Var;
        this.d = d63Var;
        this.e = lm6Var;
        this.f = dd1Var;
        this.b0 = i;
        this.c0 = z;
        this.N = mm5Var;
        this.E = bd1Var;
        this.F = (int) j;
        boolean z4 = false;
        this.W = false;
        this.H = z2;
        this.w = ac6Var;
        this.G = ey4Var;
        this.o0 = ir1Var;
        this.I = xa1Var;
        this.r0 = 1.0f;
        this.O = wk5.b;
        this.M = z3;
        this.n0 = -9223372036854775807L;
        this.Z = -9223372036854775807L;
        this.s = dd1Var.m;
        gg6 gg6Var = kg6.a;
        ix4 k = ix4.k(lm6Var);
        this.T = k;
        this.U = new ds1(k);
        this.b = new ec5[cc5VarArr.length];
        this.c = new boolean[cc5VarArr.length];
        oe1 oe1Var = (oe1) d63Var;
        oe1Var.getClass();
        this.a = new gc5[cc5VarArr.length];
        boolean z5 = false;
        for (int i2 = 0; i2 < cc5VarArr.length; i2++) {
            cc5VarArr[i2].init(i2, ey4Var, ac6Var);
            this.b[i2] = cc5VarArr[i2].getCapabilities();
            this.b[i2].setListener(oe1Var);
            cc5 cc5Var = cc5VarArr2[i2];
            if (cc5Var != null) {
                cc5Var.init(i2, ey4Var, ac6Var);
                z5 = true;
            }
            this.a[i2] = new gc5(cc5VarArr[i2], cc5VarArr2[i2], i2);
        }
        this.K = z5;
        this.t = new ed1(this, ac6Var);
        this.v = new ArrayList();
        this.p = new jg6();
        this.r = new hg6();
        oe1 oe1Var2 = (oe1) d63Var;
        wy8.p(oe1Var2.a == null);
        oe1Var2.a = this;
        oe1Var2.b = gb1Var;
        oe1Var2.g = oe1Var2.f;
        this.l0 = true;
        cc6 a = ac6Var.a(looper, null);
        this.J = a;
        this.y = new ue3(xa1Var, a, new rr1(this, (byte) 4), cc5VarArr.length);
        this.z = new il3(this, xa1Var, a, ey4Var, gb1Var);
        jq9 jq9Var = new jq9();
        this.l = jq9Var;
        synchronized (jq9Var.b) {
            looper2 = (Looper) jq9Var.c;
            if (looper2 == null) {
                if (jq9Var.a == 0 && ((HandlerThread) jq9Var.d) == null) {
                    z4 = true;
                }
                wy8.p(z4);
                HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
                jq9Var.d = handlerThread;
                handlerThread.start();
                looper2 = ((HandlerThread) jq9Var.d).getLooper();
                jq9Var.c = looper2;
            }
            jq9Var.a++;
        }
        this.n = looper2;
        cc6 a2 = ac6Var.a(looper2, this);
        this.h = a2;
        this.L = new rm(context, looper2, this);
        a2.c(35, new su6() { // from class: yr1
            @Override // su6
            public final void onVideoFrameAboutToBeRendered(long j2, long j3, t02 t02Var, MediaFormat mediaFormat) {
                su6Var.onVideoFrameAboutToBeRendered(j2, j3, t02Var, mediaFormat);
                gs1.this.onVideoFrameAboutToBeRendered(j2, j3, t02Var, mediaFormat);
            }
        }).b();
        a2.c(39, new zr1(this)).b();
    }

    public static Pair Q(kg6 kg6Var, fs1 fs1Var, boolean z, int i, boolean z2, jg6 jg6Var, hg6 hg6Var) {
        int R;
        kg6 kg6Var2 = fs1Var.a;
        if (kg6Var.p()) {
            return null;
        }
        kg6 kg6Var3 = kg6Var2.p() ? kg6Var : kg6Var2;
        try {
            Pair i2 = kg6Var3.i(jg6Var, hg6Var, fs1Var.b, fs1Var.c);
            if (!kg6Var.equals(kg6Var3)) {
                if (kg6Var.b(i2.first) == -1) {
                    if (!z || (R = R(jg6Var, hg6Var, i, z2, i2.first, kg6Var3, kg6Var)) == -1) {
                        return null;
                    }
                    return kg6Var.i(jg6Var, hg6Var, R, -9223372036854775807L);
                }
                if (kg6Var3.g(i2.first, hg6Var).f && kg6Var3.m(hg6Var.c, jg6Var, 0L).m == kg6Var3.b(i2.first)) {
                    return kg6Var.i(jg6Var, hg6Var, kg6Var.g(i2.first, hg6Var).c, fs1Var.c);
                }
            }
            return i2;
        } catch (IndexOutOfBoundsException unused) {
            return null;
        }
    }

    public static int R(jg6 jg6Var, hg6 hg6Var, int i, boolean z, Object obj, kg6 kg6Var, kg6 kg6Var2) {
        jg6 jg6Var2 = jg6Var;
        kg6 kg6Var3 = kg6Var;
        Object obj2 = kg6Var3.m(kg6Var3.g(obj, hg6Var).c, jg6Var, 0L).a;
        for (int i2 = 0; i2 < kg6Var2.o(); i2++) {
            if (kg6Var2.m(i2, jg6Var, 0L).a.equals(obj2)) {
                return i2;
            }
        }
        int b = kg6Var3.b(obj);
        int h = kg6Var3.h();
        int i3 = -1;
        int i4 = 0;
        while (i4 < h && i3 == -1) {
            kg6 kg6Var4 = kg6Var3;
            int d = kg6Var4.d(b, hg6Var, jg6Var2, i, z);
            if (d == -1) {
                break;
            }
            i3 = kg6Var2.b(kg6Var4.l(d));
            i4++;
            kg6Var3 = kg6Var4;
            b = d;
            jg6Var2 = jg6Var;
        }
        if (i3 == -1) {
            return -1;
        }
        return kg6Var2.f(i3, hg6Var, false).c;
    }

    public static boolean x(se3 se3Var) {
        if (se3Var != null) {
            try {
                w63 w63Var = se3Var.a;
                if (se3Var.e) {
                    for (ij5 ij5Var : se3Var.c) {
                        if (ij5Var != null) {
                            ij5Var.b();
                        }
                    }
                } else {
                    w63Var.i();
                }
                if ((!se3Var.e ? 0L : w63Var.g()) != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public final boolean A() {
        se3 se3Var = this.y.i;
        long j = se3Var.g.e;
        if (se3Var.e) {
            return j == -9223372036854775807L || this.T.s < j || !q0();
        }
        return false;
    }

    public final void A0(kg6 kg6Var, uk3 uk3Var, kg6 kg6Var2, uk3 uk3Var2, long j, boolean z) {
        boolean r0 = r0(kg6Var, uk3Var);
        Object obj = uk3Var.a;
        if (!r0) {
            jx4 jx4Var = uk3Var.c() ? jx4.d : this.T.o;
            ed1 ed1Var = this.t;
            if (ed1Var.getPlaybackParameters().equals(jx4Var)) {
                return;
            }
            this.h.g(16);
            ed1Var.setPlaybackParameters(jx4Var);
            v(this.T.o, jx4Var.a, false, false);
            return;
        }
        hg6 hg6Var = this.r;
        int i = kg6Var.g(obj, hg6Var).c;
        jg6 jg6Var = this.p;
        kg6Var.n(i, jg6Var);
        td3 td3Var = jg6Var.i;
        String str = et6.a;
        bd1 bd1Var = this.E;
        bd1Var.getClass();
        bd1Var.c = et6.T(td3Var.a);
        bd1Var.f = et6.T(td3Var.b);
        bd1Var.g = et6.T(td3Var.c);
        float f = td3Var.d;
        if (f == -3.4028235E38f) {
            f = 0.97f;
        }
        bd1Var.j = f;
        float f2 = td3Var.e;
        if (f2 == -3.4028235E38f) {
            f2 = 1.03f;
        }
        bd1Var.i = f2;
        if (f == 1.0f && f2 == 1.0f) {
            bd1Var.c = -9223372036854775807L;
        }
        bd1Var.a();
        if (j != -9223372036854775807L) {
            bd1Var.d = k(kg6Var, obj, j);
            bd1Var.a();
            return;
        }
        if (!Objects.equals(!kg6Var2.p() ? kg6Var2.m(kg6Var2.g(uk3Var2.a, hg6Var).c, jg6Var, 0L).a : null, jg6Var.a) || z) {
            bd1Var.d = -9223372036854775807L;
            bd1Var.a();
        }
    }

    public final void B() {
        boolean c;
        if (x(this.y.l)) {
            se3 se3Var = this.y.l;
            long n = n(!se3Var.e ? 0L : se3Var.a.g());
            se3 se3Var2 = this.y.i;
            long j = r0(this.T.a, se3Var.g.a) ? this.E.h : -9223372036854775807L;
            ey4 ey4Var = this.G;
            kg6 kg6Var = this.T.a;
            uk3 uk3Var = se3Var.g.a;
            float f = this.t.getPlaybackParameters().a;
            boolean z = this.T.l;
            iy2 iy2Var = new iy2(ey4Var, kg6Var, uk3Var, n, f, this.Y, j);
            c = this.f.c(iy2Var);
            se3 se3Var3 = this.y.i;
            if (!c && se3Var3.e && n < 500000 && this.s > 0) {
                se3Var3.a.l(this.T.s);
                c = this.f.c(iy2Var);
            }
        } else {
            c = false;
        }
        this.a0 = c;
        if (c) {
            se3 se3Var4 = this.y.l;
            se3Var4.getClass();
            yy2 yy2Var = new yy2();
            yy2Var.a = this.i0 - se3Var4.p;
            float f2 = this.t.getPlaybackParameters().a;
            wy8.g(f2 > 0.0f || f2 == -3.4028235E38f);
            yy2Var.b = f2;
            long j2 = this.Z;
            wy8.g(j2 >= 0 || j2 == -9223372036854775807L);
            yy2Var.c = j2;
            zy2 zy2Var = new zy2(yy2Var);
            wy8.p(se3Var4.m == null);
            se3Var4.a.s(zy2Var);
        }
        v0();
    }

    public final void B0(boolean z, boolean z2) {
        long j;
        this.Y = z;
        if (!z || z2) {
            j = -9223372036854775807L;
        } else {
            this.w.getClass();
            j = SystemClock.elapsedRealtime();
        }
        this.Z = j;
    }

    public final void C() {
        ue3 ue3Var = this.y;
        ue3Var.p();
        se3 se3Var = ue3Var.m;
        if (se3Var != null) {
            w63 w63Var = se3Var.a;
            if ((!se3Var.d || se3Var.e) && !w63Var.isLoading()) {
                kg6 kg6Var = this.T.a;
                if (se3Var.e) {
                    w63Var.t();
                }
                Iterator it = this.f.o.values().iterator();
                while (it.hasNext()) {
                    if (((cd1) it.next()).b) {
                        return;
                    }
                }
                if (!se3Var.d) {
                    long j = se3Var.g.b;
                    se3Var.d = true;
                    w63Var.q(this, j);
                    return;
                }
                yy2 yy2Var = new yy2();
                yy2Var.a = this.i0 - se3Var.p;
                float f = this.t.getPlaybackParameters().a;
                wy8.g(f > 0.0f || f == -3.4028235E38f);
                yy2Var.b = f;
                long j2 = this.Z;
                wy8.g(j2 >= 0 || j2 == -9223372036854775807L);
                yy2Var.c = j2;
                zy2 zy2Var = new zy2(yy2Var);
                wy8.p(se3Var.m == null);
                w63Var.s(zy2Var);
            }
        }
    }

    public final void D(int i) {
        ds1 ds1Var = this.U;
        ix4 ix4Var = this.T;
        boolean z = ds1Var.a | (ds1Var.b != ix4Var);
        ds1Var.a = z;
        ds1Var.b = ix4Var;
        if (z) {
            if (!ix4Var.a.p()) {
                ix4 ix4Var2 = this.T;
                boolean z2 = ix4Var2.a.b(ix4Var2.b.a) != -1;
                Locale locale = Locale.US;
                ix4 ix4Var3 = this.T;
                wy8.o(String.format(locale, "periodUid %s not found in timeline %s with size %d triggered by msg %d", ix4Var3.b.a, ix4Var3.a.getClass().getName(), Integer.valueOf(this.T.a.o()), Integer.valueOf(i)), z2);
            }
            ds1 ds1Var2 = this.U;
            xr1 xr1Var = this.x.b;
            xr1Var.j.e(new uk1(xr1Var, ds1Var2, (byte) 8));
            this.U = new ds1(this.T);
        }
    }

    public final void E(int i) {
        gc5 gc5Var = this.a[i];
        try {
            se3 se3Var = this.y.i;
            se3Var.getClass();
            cc5 c = gc5Var.c(se3Var);
            c.getClass();
            c.maybeThrowStreamError();
        } catch (IOException | RuntimeException e) {
            int trackType = gc5Var.a.getTrackType();
            if (trackType != 3 && trackType != 5) {
                throw e;
            }
            lm6 lm6Var = this.y.i.o;
            ak7.d("ExoPlayerImplInternal", "Disabling track due to error: ".concat(t02.c(((is1[]) lm6Var.d)[i].m())), e);
            lm6 lm6Var2 = new lm6((fc5[]) ((fc5[]) lm6Var.c).clone(), (is1[]) ((is1[]) lm6Var.d).clone(), (nm6) lm6Var.e, (gf) lm6Var.f);
            ((fc5[]) lm6Var2.c)[i] = null;
            ((is1[]) lm6Var2.d)[i] = null;
            g(i);
            se3 se3Var2 = this.y.i;
            se3Var2.a(lm6Var2, this.T.s, false, new boolean[se3Var2.j.length]);
        }
    }

    public final void F(int i, boolean z) {
        boolean[] zArr = this.c;
        if (zArr[i] != z) {
            zArr[i] = z;
            this.J.e(new cx0((Object) this, i, z, (byte) 1));
        }
    }

    public final void G() {
        t(this.z.b(), true);
    }

    public final void H(cs1 cs1Var) {
        kg6 b;
        this.U.a(1);
        int i = cs1Var.a;
        int i2 = cs1Var.b;
        int i3 = cs1Var.c;
        yu5 yu5Var = cs1Var.d;
        il3 il3Var = this.z;
        ArrayList arrayList = il3Var.c;
        wy8.g(i >= 0 && i <= i2 && i2 <= arrayList.size() && i3 >= 0);
        il3Var.k = yu5Var;
        if (i == i2 || i == i3) {
            b = il3Var.b();
        } else {
            int min = Math.min(i, i3);
            int max = Math.max(((i2 - i) + i3) - 1, i2 - 1);
            int i4 = ((hl3) arrayList.get(min)).d;
            et6.S(i, i2, i3, arrayList);
            while (min <= max) {
                hl3 hl3Var = (hl3) arrayList.get(min);
                hl3Var.d = i4;
                i4 += hl3Var.a.o.e.o();
                min++;
            }
            b = il3Var.b();
        }
        t(b, false);
    }

    public final void I() {
        this.U.a(1);
        M(false, false, false, true);
        dd1 dd1Var = this.f;
        ConcurrentHashMap concurrentHashMap = dd1Var.o;
        long id = Thread.currentThread().getId();
        long j = dd1Var.p;
        wy8.o("Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).", j == -1 || j == id);
        dd1Var.p = id;
        ey4 ey4Var = this.G;
        cd1 cd1Var = (cd1) concurrentHashMap.get(ey4Var);
        if (cd1Var == null) {
            cd1 cd1Var2 = new cd1();
            cd1Var2.a = 1;
            concurrentHashMap.put(ey4Var, cd1Var2);
        } else {
            cd1Var.a++;
        }
        cd1 cd1Var3 = (cd1) concurrentHashMap.get(ey4Var);
        cd1Var3.getClass();
        Integer num = (Integer) dd1Var.n.get(ey4Var.a);
        int intValue = (num == null || num.intValue() == -1) ? -1 : num.intValue();
        if (intValue == -1) {
            intValue = 13107200;
        }
        cd1Var3.c = intValue;
        cd1Var3.b = false;
        m0(this.T.a.p() ? 4 : 2);
        ix4 ix4Var = this.T;
        boolean z = ix4Var.l;
        y0(this.L.c(ix4Var.e, z), ix4Var.n, ix4Var.m, z);
        il3 il3Var = this.z;
        ArrayList arrayList = il3Var.c;
        wy8.p(!il3Var.l);
        for (int i = 0; i < arrayList.size(); i++) {
            hl3 hl3Var = (hl3) arrayList.get(i);
            il3Var.e(hl3Var);
            il3Var.h.add(hl3Var);
        }
        il3Var.l = true;
        this.h.h(2);
    }

    public final void J(az0 az0Var) {
        lx5 lx5Var;
        try {
            M(true, false, true, false);
            gc5[] gc5VarArr = this.a;
            for (int i = 0; i < gc5VarArr.length; i++) {
                this.b[i].clearListener();
                gc5 gc5Var = gc5VarArr[i];
                gc5Var.a.release();
                gc5Var.e = false;
                cc5 cc5Var = gc5Var.c;
                if (cc5Var != null) {
                    cc5Var.release();
                    gc5Var.f = false;
                }
            }
            dd1 dd1Var = this.f;
            ey4 ey4Var = this.G;
            ConcurrentHashMap concurrentHashMap = dd1Var.o;
            cd1 cd1Var = (cd1) concurrentHashMap.get(ey4Var);
            if (cd1Var != null) {
                int i2 = cd1Var.a - 1;
                cd1Var.a = i2;
                if (i2 == 0) {
                    concurrentHashMap.remove(ey4Var);
                    dd1Var.d();
                }
            }
            if (dd1Var.o.isEmpty()) {
                dd1Var.p = -1L;
            }
            rm rmVar = this.L;
            rmVar.c = null;
            rmVar.a();
            rmVar.b(0);
            oe1 oe1Var = (oe1) this.d;
            if (oe1Var.h != null) {
                wy8.o("DefaultTrackSelector is accessed on the wrong thread.", Thread.currentThread().equals(oe1Var.h));
            }
            if (Build.VERSION.SDK_INT >= 32 && (lx5Var = oe1Var.i) != null) {
                lx5Var.e();
                oe1Var.i = null;
            }
            oe1Var.a = null;
            oe1Var.b = null;
            m0(1);
        } finally {
            this.h.f();
            this.l.a();
            az0Var.e();
        }
    }

    public final void K(int i, int i2, yu5 yu5Var) {
        this.U.a(1);
        il3 il3Var = this.z;
        il3Var.getClass();
        wy8.g(i >= 0 && i <= i2 && i2 <= il3Var.c.size());
        il3Var.k = yu5Var;
        il3Var.f(i, i2);
        t(il3Var.b(), false);
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x018d A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void L() {
        int i;
        int i2;
        boolean z;
        float f = this.t.getPlaybackParameters().a;
        ue3 ue3Var = this.y;
        se3 se3Var = ue3Var.i;
        se3 f2 = ue3Var.f();
        lm6 lm6Var = null;
        se3 se3Var2 = se3Var;
        boolean z2 = true;
        while (se3Var2 != null && se3Var2.e) {
            ix4 ix4Var = this.T;
            lm6 j = se3Var2.j(f, ix4Var.a, ix4Var.l);
            lm6 lm6Var2 = se3Var2 == this.y.i ? j : lm6Var;
            lm6 lm6Var3 = se3Var2.o;
            is1[] is1VarArr = (is1[]) j.d;
            boolean z3 = false;
            if (((is1[]) lm6Var3.d).length == is1VarArr.length) {
                int i3 = 0;
                while (i3 < is1VarArr.length) {
                    if (j.c(lm6Var3, i3)) {
                        i3++;
                        lm6Var2 = lm6Var2;
                        j = j;
                    }
                }
                lm6 lm6Var4 = lm6Var2;
                if (se3Var2 == f2) {
                    z2 = false;
                }
                se3Var2 = se3Var2.m;
                lm6Var = lm6Var4;
            }
            ue3 ue3Var2 = this.y;
            if (z2) {
                se3 se3Var3 = ue3Var2.i;
                boolean z4 = (ue3Var2.s(se3Var3) & 1) != 0;
                boolean[] zArr = new boolean[this.a.length];
                lm6Var2.getClass();
                long a = se3Var3.a(lm6Var2, this.T.s, z4, zArr);
                ix4 ix4Var2 = this.T;
                if (ix4Var2.e == 4 || a == ix4Var2.s) {
                    z = false;
                } else {
                    z = false;
                    z3 = true;
                }
                ix4 ix4Var3 = this.T;
                boolean z5 = z;
                i = 4;
                this.T = w(ix4Var3.b, a, ix4Var3.c, ix4Var3.d, z3, 5);
                if (z3) {
                    O(a, true);
                }
                f();
                boolean[] zArr2 = new boolean[this.a.length];
                int i4 = z5;
                while (true) {
                    gc5[] gc5VarArr = this.a;
                    if (i4 >= gc5VarArr.length) {
                        break;
                    }
                    int b = gc5VarArr[i4].b();
                    zArr2[i4] = this.a[i4].i();
                    gc5 gc5Var = this.a[i4];
                    ij5 ij5Var = se3Var3.c[i4];
                    ed1 ed1Var = this.t;
                    long j2 = this.i0;
                    boolean z6 = zArr[i4];
                    cc5 cc5Var = gc5Var.a;
                    if (gc5.j(cc5Var)) {
                        if (ij5Var != cc5Var.getStream()) {
                            gc5Var.a(cc5Var, ed1Var);
                        } else if (z6) {
                            cc5Var.resetPosition(j2, true);
                        }
                    }
                    cc5 cc5Var2 = gc5Var.c;
                    if (cc5Var2 != null && gc5.j(cc5Var2)) {
                        if (ij5Var != cc5Var2.getStream()) {
                            gc5Var.a(cc5Var2, ed1Var);
                        } else if (z6) {
                            cc5Var2.resetPosition(j2, true);
                        }
                    }
                    if (b - this.a[i4].b() > 0) {
                        F(i4, z5);
                    }
                    this.g0 -= b - this.a[i4].b();
                    i4++;
                }
                j(this.i0, zArr2);
                Y(se3Var3);
            } else {
                i = 4;
                ue3Var2.s(se3Var2);
                if (se3Var2.e) {
                    long max = Math.max(se3Var2.g.b, this.i0 - se3Var2.p);
                    if (this.K) {
                        int i5 = 0;
                        while (true) {
                            gc5[] gc5VarArr2 = this.a;
                            if (i5 < gc5VarArr2.length) {
                                if (this.y.k[i5] == se3Var2 && gc5VarArr2[i5].g(se3Var2)) {
                                    f();
                                    break;
                                }
                                i5++;
                            } else {
                                break;
                            }
                        }
                    }
                    i2 = 4;
                    se3Var2.a(j, max, false, new boolean[se3Var2.j.length]);
                    s(true);
                    if (this.T.e == i2) {
                        B();
                        z0();
                        this.h.h(2);
                        return;
                    }
                    return;
                }
            }
            i2 = i;
            s(true);
            if (this.T.e == i2) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void M(boolean z, boolean z2, boolean z3, boolean z4) {
        long j;
        long j2;
        long j3;
        boolean z5;
        kg6 kg6Var;
        kg6 kg6Var2;
        uk3 uk3Var;
        cm6 cm6Var;
        lm6 lm6Var;
        List list;
        this.h.g(2);
        this.Q = false;
        if (this.R != null) {
            this.U.a(1);
            this.R = null;
        }
        this.m0 = null;
        B0(false, true);
        ed1 ed1Var = this.t;
        ed1Var.b = false;
        fh3 fh3Var = (fh3) ed1Var.c;
        if (fh3Var.a) {
            fh3Var.a(fh3Var.getPositionUs());
            fh3Var.a = false;
        }
        this.i0 = 1000000000000L;
        for (int i = 0; i < this.a.length; i++) {
            try {
                g(i);
            } catch (gr1 | RuntimeException e) {
                ak7.d("ExoPlayerImplInternal", "Disable failed.", e);
            }
        }
        this.p0 = -9223372036854775807L;
        if (z) {
            for (gc5 gc5Var : this.a) {
                try {
                    gc5Var.m();
                } catch (RuntimeException e2) {
                    ak7.d("ExoPlayerImplInternal", "Reset failed.", e2);
                }
            }
        }
        this.g0 = 0;
        ix4 ix4Var = this.T;
        uk3 uk3Var2 = ix4Var.b;
        long j4 = ix4Var.s;
        if (!this.T.b.c()) {
            ix4 ix4Var2 = this.T;
            hg6 hg6Var = this.r;
            uk3 uk3Var3 = ix4Var2.b;
            kg6 kg6Var3 = ix4Var2.a;
            if (!kg6Var3.p() && !kg6Var3.g(uk3Var3.a, hg6Var).f) {
                j = this.T.s;
                if (z2) {
                    j2 = j4;
                    j3 = j;
                    z5 = false;
                } else {
                    this.h0 = null;
                    Pair l = l(this.T.a);
                    uk3Var2 = (uk3) l.first;
                    long longValue = ((Long) l.second).longValue();
                    z5 = uk3Var2.equals(this.T.b) ? false : true;
                    j2 = longValue;
                    j3 = -9223372036854775807L;
                }
                this.y.b();
                this.a0 = false;
                kg6Var = this.T.a;
                if (z3 || !(kg6Var instanceof my4)) {
                    kg6Var2 = kg6Var;
                } else {
                    my4 my4Var = (my4) kg6Var;
                    yu5 yu5Var = this.z.k;
                    kg6[] kg6VarArr = my4Var.k;
                    kg6[] kg6VarArr2 = new kg6[kg6VarArr.length];
                    for (int i2 = 0; i2 < kg6VarArr.length; i2++) {
                        kg6VarArr2[i2] = new ly4(kg6VarArr[i2]);
                    }
                    kg6Var2 = new my4(kg6VarArr2, my4Var.l, yu5Var);
                    if (uk3Var2.b != -1) {
                        kg6Var2.g(uk3Var2.a, this.r);
                        int i3 = this.r.c;
                        jg6 jg6Var = this.p;
                        kg6Var2.m(i3, jg6Var, 0L);
                        if (jg6Var.a()) {
                            uk3Var = new uk3(uk3Var2.d, uk3Var2.a);
                            ix4 ix4Var3 = this.T;
                            int i4 = ix4Var3.e;
                            gr1 gr1Var = z4 ? null : ix4Var3.f;
                            if (z5) {
                                cm6Var = cm6.d;
                                lm6Var = this.e;
                                qj2 qj2Var = sj2.b;
                                list = gb5.e;
                            } else {
                                cm6Var = ix4Var3.h;
                                lm6Var = ix4Var3.i;
                                list = ix4Var3.j;
                            }
                            this.T = new ix4(kg6Var2, uk3Var, j3, j2, i4, gr1Var, false, cm6Var, lm6Var, list, uk3Var, ix4Var3.l, ix4Var3.m, ix4Var3.n, ix4Var3.o, j2, 0L, j2, 0L, false);
                            if (z3) {
                                ue3 ue3Var = this.y;
                                if (!ue3Var.q.isEmpty()) {
                                    ArrayList arrayList = new ArrayList();
                                    for (int i5 = 0; i5 < ue3Var.q.size(); i5++) {
                                        ((se3) ue3Var.q.get(i5)).i();
                                    }
                                    ue3Var.q = arrayList;
                                    ue3Var.m = null;
                                    ue3Var.p();
                                }
                                il3 il3Var = this.z;
                                HashMap hashMap = il3Var.g;
                                for (gl3 gl3Var : hashMap.values()) {
                                    try {
                                        ((bv) gl3Var.a).q(gl3Var.b);
                                    } catch (RuntimeException e3) {
                                        ak7.d("MediaSourceList", "Failed to release child source.", e3);
                                    }
                                    wk3 wk3Var = gl3Var.a;
                                    fl3 fl3Var = gl3Var.c;
                                    ((bv) wk3Var).t(fl3Var);
                                    ((bv) gl3Var.a).s(fl3Var);
                                }
                                hashMap.clear();
                                il3Var.h.clear();
                                il3Var.l = false;
                                return;
                            }
                            return;
                        }
                    }
                }
                uk3Var = uk3Var2;
                ix4 ix4Var32 = this.T;
                int i42 = ix4Var32.e;
                if (z4) {
                }
                if (z5) {
                }
                this.T = new ix4(kg6Var2, uk3Var, j3, j2, i42, gr1Var, false, cm6Var, lm6Var, list, uk3Var, ix4Var32.l, ix4Var32.m, ix4Var32.n, ix4Var32.o, j2, 0L, j2, 0L, false);
                if (z3) {
                }
            }
        }
        j = this.T.c;
        if (z2) {
        }
        this.y.b();
        this.a0 = false;
        kg6Var = this.T.a;
        if (z3) {
        }
        kg6Var2 = kg6Var;
        uk3Var = uk3Var2;
        ix4 ix4Var322 = this.T;
        int i422 = ix4Var322.e;
        if (z4) {
        }
        if (z5) {
        }
        this.T = new ix4(kg6Var2, uk3Var, j3, j2, i422, gr1Var, false, cm6Var, lm6Var, list, uk3Var, ix4Var322.l, ix4Var322.m, ix4Var322.n, ix4Var322.o, j2, 0L, j2, 0L, false);
        if (z3) {
        }
    }

    public final void N() {
        se3 se3Var = this.y.i;
        this.X = se3Var != null && se3Var.g.h && this.W;
    }

    public final void O(long j, boolean z) {
        se3 se3Var = this.y.i;
        long j2 = j + (se3Var == null ? 1000000000000L : se3Var.p);
        this.i0 = j2;
        ((fh3) this.t.c).a(j2);
        for (gc5 gc5Var : this.a) {
            long j3 = this.i0;
            cc5 c = gc5Var.c(se3Var);
            if (c != null) {
                c.resetPosition(j3, z);
            }
        }
        for (se3 se3Var2 = r0.i; se3Var2 != null; se3Var2 = se3Var2.m) {
            for (is1 is1Var : (is1[]) se3Var2.o.d) {
                if (is1Var != null) {
                    is1Var.r();
                }
            }
        }
    }

    public final void P(kg6 kg6Var, kg6 kg6Var2) {
        if (kg6Var.p() && kg6Var2.p()) {
            return;
        }
        ArrayList arrayList = this.v;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
        } else {
            xu0.u(arrayList.get(size));
            throw null;
        }
    }

    public final void S(long j) {
        boolean z = this.H;
        long j2 = s0;
        if (!z) {
            if (!this.P) {
                if (this.T.e != 3 || q0()) {
                    r2 = j2;
                }
                this.h.a.sendEmptyMessageAtTime(2, j + r2);
            }
            this.O.getClass();
        }
        r2 = this.T.e != 3 ? j2 : 1000L;
        for (gc5 gc5Var : this.a) {
            long j3 = this.i0;
            long j4 = this.j0;
            cc5 cc5Var = gc5Var.c;
            cc5 cc5Var2 = gc5Var.a;
            long durationToProgressUs = gc5.j(cc5Var2) ? cc5Var2.getDurationToProgressUs(j3, j4) : Long.MAX_VALUE;
            if (cc5Var != null && cc5Var.getState() != 0) {
                durationToProgressUs = Math.min(durationToProgressUs, cc5Var.getDurationToProgressUs(j3, j4));
            }
            r2 = Math.min(r2, et6.i0(durationToProgressUs));
        }
        if (this.T.m()) {
            se3 se3Var = this.y.i;
            if ((se3Var != null ? se3Var.m : null) != null) {
                if ((et6.T(r2) * this.T.o.a) + this.i0 >= r1.e()) {
                    r2 = Math.min(r2, j2);
                }
            }
        }
        this.h.a.sendEmptyMessageAtTime(2, j + r2);
    }

    public final void T(boolean z) {
        uk3 uk3Var = this.y.i.g.a;
        long V = V(uk3Var, this.T.s, true, false);
        if (V != this.T.s) {
            ix4 ix4Var = this.T;
            this.T = w(uk3Var, V, ix4Var.c, ix4Var.d, z, 5);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(15:28|(7:(5:67|68|(1:90)(3:74|(1:78)|79)|80|(1:89)(4:86|87|19|20))(1:30)|46|47|48|18|19|20)|31|32|(1:34)(1:63)|35|36|(1:38)(1:61)|39|40|41|42|43|44|45) */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0193, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0194, code lost:
    
        r2 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0195, code lost:
    
        r5 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0197, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0199, code lost:
    
        r0 = th;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void U(fs1 fs1Var) {
        uk3 u;
        boolean z;
        long j;
        long j2;
        boolean z2;
        uk3 uk3Var;
        long j3;
        long j4;
        long j5;
        long j6;
        ix4 ix4Var;
        int i;
        long j7;
        int i2;
        long j8;
        uk3 uk3Var2;
        long j9;
        long V;
        ix4 ix4Var2;
        uk3 uk3Var3;
        kg6 kg6Var;
        long j10;
        gs1 gs1Var = this;
        if (gs1Var.Q) {
            if (gs1Var.R != null) {
                gs1Var.S++;
                gs1Var.U.a(1);
            }
            gs1Var.R = fs1Var;
            return;
        }
        gs1Var.U.a(1);
        Pair Q = Q(gs1Var.T.a, fs1Var, true, gs1Var.b0, gs1Var.c0, gs1Var.p, gs1Var.r);
        if (Q == null) {
            Pair l = gs1Var.l(gs1Var.T.a);
            u = (uk3) l.first;
            j2 = ((Long) l.second).longValue();
            z = !gs1Var.T.a.p();
            j = -9223372036854775807L;
        } else {
            Object obj = Q.first;
            long longValue = ((Long) Q.second).longValue();
            long j11 = fs1Var.c == -9223372036854775807L ? -9223372036854775807L : longValue;
            ue3 ue3Var = gs1Var.y;
            ix4 ix4Var3 = gs1Var.T;
            u = ue3Var.u(ix4Var3, ix4Var3.a, obj, longValue, true, false);
            if (u.c()) {
                gs1Var.T.a.g(u.a, gs1Var.r);
                if (gs1Var.r.e(u.b) == u.c) {
                    gs1Var.r.getClass();
                    t6 t6Var = t6.c;
                }
                gs1Var.r.getClass();
                t6.c.a(u.b).getClass();
                z = true;
                j = Math.max(j11, 0L);
                j2 = 0;
            } else {
                z = fs1Var.c == -9223372036854775807L;
                j = j11;
                j2 = longValue;
            }
        }
        try {
            try {
                if (gs1Var.T.a.p()) {
                    gs1Var.h0 = fs1Var;
                } else {
                    ix4 ix4Var4 = gs1Var.T;
                    if (Q == null) {
                        if (ix4Var4.e != 1) {
                            gs1Var.m0(4);
                        }
                        gs1Var.M(false, true, false, true);
                    } else {
                        try {
                            if (u.equals(ix4Var4.b)) {
                                try {
                                    se3 se3Var = gs1Var.y.i;
                                    if (se3Var == null || !se3Var.e || j2 == 0) {
                                        j6 = j2;
                                    } else {
                                        w63 w63Var = se3Var.a;
                                        long j12 = gs1Var.p.l;
                                        if (gs1Var.P && j12 != -9223372036854775807L) {
                                            gs1Var.O.getClass();
                                        }
                                        j6 = w63Var.h(j2, gs1Var.N);
                                    }
                                    if (et6.i0(j6) == et6.i0(gs1Var.T.s) && ((i = (ix4Var = gs1Var.T).e) == 2 || i == 3)) {
                                        j7 = ix4Var.s;
                                        i2 = 2;
                                        j8 = j7;
                                        z2 = z;
                                        uk3Var2 = u;
                                        j9 = j;
                                        gs1Var.T = gs1Var.w(uk3Var2, j7, j9, j8, z2, i2);
                                    }
                                    z2 = z;
                                    uk3Var = u;
                                    j5 = j;
                                } catch (Throwable th) {
                                    th = th;
                                    z2 = z;
                                    uk3Var = u;
                                    j5 = j;
                                    j3 = j5;
                                    j4 = j2;
                                    gs1Var.T = gs1Var.w(uk3Var, j4, j3, j4, z2, 2);
                                    throw th;
                                }
                            } else {
                                z2 = z;
                                uk3Var = u;
                                j5 = j;
                                j6 = j2;
                            }
                            gs1Var.A0(kg6Var, uk3Var3, kg6Var, ix4Var2.b, j10, true);
                            uk3Var2 = uk3Var3;
                            j9 = j10;
                            j7 = V;
                            i2 = 2;
                            j8 = j7;
                            gs1Var = this;
                            gs1Var.T = gs1Var.w(uk3Var2, j7, j9, j8, z2, i2);
                        } catch (Throwable th2) {
                            th = th2;
                            uk3Var = uk3Var3;
                            j3 = j10;
                            j4 = V;
                            gs1Var.T = gs1Var.w(uk3Var, j4, j3, j4, z2, 2);
                            throw th;
                        }
                        V = gs1Var.V(uk3Var, j6, gs1Var.y(), gs1Var.T.e == 4);
                        z2 |= j2 != V;
                        ix4Var2 = gs1Var.T;
                        uk3Var3 = uk3Var;
                        kg6Var = ix4Var2.a;
                        j10 = j5;
                    }
                }
                z2 = z;
                uk3Var2 = u;
                j7 = j2;
                j9 = j;
                i2 = 2;
                j8 = j7;
                gs1Var = this;
                gs1Var.T = gs1Var.w(uk3Var2, j7, j9, j8, z2, i2);
            } catch (Throwable th3) {
                th = th3;
                z2 = z;
                uk3Var = u;
                j4 = j2;
                j3 = j;
            }
        } catch (Throwable th4) {
            th = th4;
            z2 = z;
            uk3Var = u;
            j3 = j;
        }
    }

    public final long V(uk3 uk3Var, long j, boolean z, boolean z2) {
        ue3 ue3Var;
        u0();
        boolean z3 = true;
        B0(false, true);
        if (z2 || this.T.e == 3) {
            m0(2);
        }
        se3 se3Var = this.y.i;
        se3 se3Var2 = se3Var;
        while (se3Var2 != null && !uk3Var.equals(se3Var2.g.a)) {
            se3Var2 = se3Var2.m;
        }
        if (z || se3Var != se3Var2 || (se3Var2 != null && se3Var2.p + j < 0)) {
            for (int i = 0; i < this.a.length; i++) {
                g(i);
            }
            this.p0 = -9223372036854775807L;
            if (se3Var2 != null) {
                while (true) {
                    ue3Var = this.y;
                    if (ue3Var.i == se3Var2) {
                        break;
                    }
                    ue3Var.a();
                }
                ue3Var.s(se3Var2);
                se3Var2.p = 1000000000000L;
                wy8.p(!y());
                j(this.y.d().e(), new boolean[this.a.length]);
                Y(se3Var2);
            }
        }
        f();
        if (this.P) {
            for (gc5 gc5Var : this.a) {
                if (gc5Var.i() && (gc5Var.a.getTrackType() == 2 || gc5Var.a.getTrackType() == 4)) {
                    this.Q = true;
                    break;
                }
            }
        }
        ue3 ue3Var2 = this.y;
        if (se3Var2 != null) {
            ue3Var2.s(se3Var2);
            if (!se3Var2.e) {
                se3Var2.g = se3Var2.g.b(j, -9223372036854775807L);
            } else if (se3Var2.f) {
                if (this.P) {
                    this.O.getClass();
                    if (!this.T.a.p() && se3Var2.g.a.equals(this.T.b)) {
                        long j2 = se3Var2.p + j;
                        boolean z4 = true;
                        for (gc5 gc5Var2 : this.a) {
                            if (gc5Var2.i()) {
                                cc5 c = gc5Var2.c(se3Var2);
                                z4 &= c != null && c.supportsResetPositionWithoutKeyFrameReset(j2);
                            }
                        }
                        if (z4) {
                            w63 w63Var = se3Var2.a;
                            long j3 = this.T.s;
                            mm5 mm5Var = mm5.e;
                            if (w63Var.h(j3, mm5Var) == se3Var2.a.h(j, mm5Var)) {
                                z3 = false;
                            }
                        }
                    }
                }
                j = se3Var2.a.k(j);
                se3Var2.a.l(j - this.s);
            }
            O(j, z3);
            B();
        } else {
            ue3Var2.b();
            O(j, true);
        }
        s(false);
        this.h.h(2);
        return j;
    }

    public final void W(iy4 iy4Var) {
        iy4Var.getClass();
        cc6 cc6Var = this.h;
        if (iy4Var.e != this.n) {
            cc6Var.c(15, iy4Var).b();
            return;
        }
        synchronized (iy4Var) {
        }
        try {
            iy4Var.a.handleMessage(iy4Var.c, iy4Var.d);
            iy4Var.a(true);
            int i = this.T.e;
            if (i == 3 || i == 2) {
                cc6Var.h(2);
            }
        } catch (Throwable th) {
            iy4Var.a(true);
            throw th;
        }
    }

    public final void X(iy4 iy4Var) {
        Looper looper = iy4Var.e;
        if (looper.getThread().isAlive()) {
            this.w.a(looper, null).e(new mn1(this, iy4Var));
        } else {
            ak7.f("TAG", "Trying to send message on a dead thread.");
            iy4Var.a(false);
        }
    }

    public final void Y(se3 se3Var) {
        for (int i = 0; i < this.a.length; i++) {
            se3Var.h[i] = true;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0059, code lost:
    
        if (r7.a == 1) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Z(fm fmVar, boolean z) {
        byte b;
        lx5 lx5Var;
        gs1 gs1Var;
        oe1 oe1Var = (oe1) this.d;
        if (!oe1Var.j.equals(fmVar)) {
            oe1Var.j = fmVar;
            if (oe1Var.g.A0 && Build.VERSION.SDK_INT >= 32 && (lx5Var = oe1Var.i) != null && lx5Var.b && (gs1Var = oe1Var.a) != null) {
                gs1Var.h.c(10, null).b();
            }
        }
        if (!z) {
            fmVar = null;
        }
        rm rmVar = this.L;
        if (!Objects.equals(rmVar.d, fmVar)) {
            rmVar.d = fmVar;
            if (fmVar != null) {
                int i = fmVar.c;
                b = 3;
                switch (i) {
                    case 0:
                        ak7.f("AudioFocusManager", "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default.");
                        b = 1;
                        break;
                    case 1:
                    case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                        b = 1;
                        break;
                    case 2:
                    case 4:
                        b = 2;
                        break;
                    case 3:
                        break;
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                    case 12:
                    case 13:
                        break;
                    case 11:
                        break;
                    case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                    default:
                        yz4.t(i, "Unidentified audio usage: ", "AudioFocusManager");
                        break;
                    case 16:
                        b = 4;
                        break;
                }
                rmVar.f = b;
                wy8.f("Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.", b != 1 || b == 0);
            }
            b = 0;
            rmVar.f = b;
            wy8.f("Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.", b != 1 || b == 0);
        }
        ix4 ix4Var = this.T;
        boolean z2 = ix4Var.l;
        y0(rmVar.c(ix4Var.e, z2), ix4Var.n, ix4Var.m, z2);
    }

    @Override // qe3
    public final void a(re3 re3Var) {
        this.h.c(8, re3Var).b();
    }

    public final void a0(int i) {
        for (gc5 gc5Var : this.a) {
            cc5 cc5Var = gc5Var.a;
            if (cc5Var.getTrackType() == 1 || cc5Var.getTrackType() == 2) {
                cc5Var.handleMessage(10, Integer.valueOf(i));
                cc5 cc5Var2 = gc5Var.c;
                if (cc5Var2 != null) {
                    cc5Var2.handleMessage(10, Integer.valueOf(i));
                }
            }
        }
    }

    @Override // zq5
    public final void b(ar5 ar5Var) {
        this.h.c(9, (re3) ar5Var).b();
    }

    public final void b0(boolean z, az0 az0Var) {
        if (this.d0 != z) {
            this.d0 = z;
            if (!z) {
                for (gc5 gc5Var : this.a) {
                    gc5Var.m();
                }
            }
        }
        if (az0Var != null) {
            az0Var.e();
        }
    }

    public final void c(bs1 bs1Var, int i) {
        this.U.a(1);
        il3 il3Var = this.z;
        if (i == -1) {
            i = il3Var.c.size();
        }
        t(il3Var.a(i, bs1Var.a, bs1Var.b), false);
    }

    public final void c0(zr1 zr1Var) {
        for (gc5 gc5Var : this.a) {
            cc5 cc5Var = gc5Var.a;
            if (cc5Var.getTrackType() == 4) {
                cc5Var.handleMessage(23, zr1Var);
                cc5 cc5Var2 = gc5Var.c;
                if (cc5Var2 != null) {
                    cc5Var2.handleMessage(23, zr1Var);
                }
            }
        }
    }

    public final void d() {
        for (gc5 gc5Var : this.a) {
            wk5 wk5Var = this.P ? this.O : null;
            gc5Var.a.handleMessage(18, wk5Var);
            cc5 cc5Var = gc5Var.c;
            if (cc5Var != null) {
                cc5Var.handleMessage(18, wk5Var);
            }
        }
    }

    public final void d0(bs1 bs1Var) {
        this.U.a(1);
        int i = bs1Var.c;
        yu5 yu5Var = bs1Var.b;
        ArrayList arrayList = bs1Var.a;
        if (i != -1) {
            this.h0 = new fs1(new my4(arrayList, yu5Var), bs1Var.c, bs1Var.d);
        }
        il3 il3Var = this.z;
        ArrayList arrayList2 = il3Var.c;
        il3Var.f(0, arrayList2.size());
        t(il3Var.a(arrayList2.size(), arrayList, yu5Var), false);
    }

    public final boolean e() {
        if (this.K) {
            for (gc5 gc5Var : this.a) {
                if (gc5Var.f()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void e0(boolean z) {
        this.W = z;
        N();
        if (this.X && y()) {
            T(true);
            s(false);
        }
    }

    public final void f() {
        cc5 cc5Var;
        if (this.K && e()) {
            for (gc5 gc5Var : this.a) {
                int b = gc5Var.b();
                ed1 ed1Var = this.t;
                if (gc5Var.f()) {
                    byte b2 = gc5Var.d;
                    byte b3 = 1;
                    boolean z = b2 == 5 || b2 == 2;
                    if (b2 != 5 && b2 != 3) {
                        b3 = 0;
                    }
                    if (z) {
                        try {
                            cc5Var = gc5Var.a;
                        } catch (RuntimeException e) {
                            ak7.d("RendererHolder", "Disable prewarming failed.", e);
                        }
                    } else {
                        cc5Var = gc5Var.c;
                        cc5Var.getClass();
                    }
                    gc5Var.a(cc5Var, ed1Var);
                    try {
                        gc5Var.k(z);
                    } catch (RuntimeException e2) {
                        ak7.d("RendererHolder", "Reset prewarming failed.", e2);
                    }
                    gc5Var.d = b3;
                }
                this.g0 -= b - gc5Var.b();
            }
            this.p0 = -9223372036854775807L;
        }
    }

    public final void f0(jx4 jx4Var) {
        this.h.g(16);
        ed1 ed1Var = this.t;
        ed1Var.setPlaybackParameters(jx4Var);
        jx4 playbackParameters = ed1Var.getPlaybackParameters();
        v(playbackParameters, playbackParameters.a, true, true);
    }

    public final void g(int i) {
        gc5[] gc5VarArr = this.a;
        int b = gc5VarArr[i].b();
        gc5 gc5Var = gc5VarArr[i];
        cc5 cc5Var = gc5Var.a;
        ed1 ed1Var = this.t;
        gc5Var.a(cc5Var, ed1Var);
        cc5 cc5Var2 = gc5Var.c;
        if (cc5Var2 != null) {
            byte b2 = gc5Var.d;
            boolean z = true;
            if (b2 != 5 && b2 != 1 && b2 != 3) {
                z = false;
            }
            gc5Var.a(cc5Var2, ed1Var);
            gc5Var.k(false);
            if (z) {
                cc5 cc5Var3 = gc5Var.a;
                cc5Var2.getClass();
                cc5Var2.handleMessage(17, cc5Var3);
            }
        }
        gc5Var.d = (byte) 0;
        F(i, false);
        this.g0 -= b;
    }

    public final void g0(ir1 ir1Var) {
        this.o0 = ir1Var;
        kg6 kg6Var = this.T.a;
        ue3 ue3Var = this.y;
        ue3Var.getClass();
        ir1Var.getClass();
        if (ue3Var.q.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < ue3Var.q.size(); i++) {
            ((se3) ue3Var.q.get(i)).i();
        }
        ue3Var.q = arrayList;
        ue3Var.m = null;
        ue3Var.p();
    }

    /* JADX WARN: Code restructure failed: missing block: B:489:0x08a0, code lost:
    
        if (r4 >= r5.c) goto L468;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x02fb, code lost:
    
        if (((long) ((r4.e() - r30.i0) / r30.t.getPlaybackParameters().a)) <= r18) goto L151;
     */
    /* JADX WARN: Removed duplicated region for block: B:202:0x04be  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0551  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x056d  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x0935  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x09a5  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x09b3  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x09c2  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x09cd  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x07ae  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x08f1  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:476:0x0864  */
    /* JADX WARN: Removed duplicated region for block: B:480:0x0877  */
    /* JADX WARN: Removed duplicated region for block: B:486:0x0889  */
    /* JADX WARN: Removed duplicated region for block: B:488:0x088f  */
    /* JADX WARN: Removed duplicated region for block: B:490:0x088c  */
    /* JADX WARN: Removed duplicated region for block: B:492:0x086c  */
    /* JADX WARN: Removed duplicated region for block: B:499:0x08ca  */
    /* JADX WARN: Removed duplicated region for block: B:506:0x0579  */
    /* JADX WARN: Removed duplicated region for block: B:509:0x0598  */
    /* JADX WARN: Removed duplicated region for block: B:519:0x05d5  */
    /* JADX WARN: Removed duplicated region for block: B:556:0x062d  */
    /* JADX WARN: Removed duplicated region for block: B:560:0x0638  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h() {
        long j;
        int i;
        boolean z;
        boolean z2;
        long j2;
        boolean z3;
        ix4 ix4Var;
        long j3;
        boolean z4;
        boolean z5;
        long j4;
        boolean z6;
        boolean z7;
        ix4 ix4Var2;
        int i2;
        long j5;
        te3 e;
        se3 se3Var;
        long j6;
        int i3;
        se3 d;
        se3 d2;
        byte b;
        gc5[] gc5VarArr;
        ue3 ue3Var;
        boolean z8;
        se3 se3Var2;
        se3 se3Var3;
        int i4;
        se3 a;
        boolean z9;
        byte b2;
        int i5;
        int i6;
        int i7;
        boolean z10;
        se3[] se3VarArr;
        byte b3;
        se3 se3Var4;
        byte b4;
        byte b5;
        se3 c;
        se3 se3Var5;
        boolean z11;
        lm6 lm6Var;
        long j7;
        boolean z12;
        this.w.getClass();
        long uptimeMillis = SystemClock.uptimeMillis();
        this.h.g(2);
        ix4 ix4Var3 = this.T;
        int i8 = ix4Var3.e;
        if (i8 == 1 || i8 == 4) {
            return;
        }
        int i9 = 0;
        if (ix4Var3.a.p() || !this.z.l) {
            j = uptimeMillis;
            i = 5;
        } else {
            this.y.r(this.i0);
            ue3 ue3Var2 = this.y;
            se3 se3Var6 = ue3Var2.l;
            if (se3Var6 == null || (!se3Var6.g.i && se3Var6.g() && ue3Var2.l.g.e != -9223372036854775807L && ue3Var2.n < 100)) {
                ue3 ue3Var3 = this.y;
                long j8 = this.i0;
                ix4 ix4Var4 = this.T;
                j5 = -9223372036854775807L;
                se3 se3Var7 = ue3Var3.l;
                if (se3Var7 == null) {
                    j = uptimeMillis;
                    e = ue3Var3.h(ix4Var4.a, ix4Var4.b, ix4Var4.c, ix4Var4.s, -9223372036854775807L);
                } else {
                    j = uptimeMillis;
                    e = ue3Var3.e(ix4Var4.a, se3Var7, j8);
                }
                if (e != null) {
                    ue3 ue3Var4 = this.y;
                    se3 se3Var8 = ue3Var4.l;
                    long j9 = se3Var8 == null ? 1000000000000L : (se3Var8.p + se3Var8.g.e) - e.b;
                    int i10 = 0;
                    while (true) {
                        if (i10 >= ue3Var4.q.size()) {
                            se3Var = null;
                            break;
                        }
                        te3 te3Var = ((se3) ue3Var4.q.get(i10)).g;
                        long j10 = te3Var.e;
                        long j11 = e.e;
                        if ((j10 == -9223372036854775807L || j10 == j11) && te3Var.b == e.b && te3Var.a.equals(e.a)) {
                            se3Var = (se3) ue3Var4.q.remove(i10);
                            break;
                        }
                        i10++;
                    }
                    if (se3Var == null) {
                        gs1 gs1Var = (gs1) ue3Var4.e.b;
                        ec5[] ec5VarArr = gs1Var.b;
                        d63 d63Var = gs1Var.d;
                        dd1 dd1Var = gs1Var.f;
                        ey4 ey4Var = gs1Var.G;
                        dd1Var.getClass();
                        di diVar = new di(dd1Var, ey4Var);
                        il3 il3Var = gs1Var.z;
                        lm6 lm6Var2 = gs1Var.e;
                        gs1Var.o0.getClass();
                        se3Var = new se3(ec5VarArr, j9, d63Var, diVar, il3Var, e, lm6Var2);
                    } else {
                        se3Var.g = e;
                        se3Var.p = j9;
                    }
                    se3 se3Var9 = ue3Var4.l;
                    if (se3Var9 == null) {
                        ue3Var4.i = se3Var;
                        Arrays.fill(ue3Var4.j, se3Var);
                        Arrays.fill(ue3Var4.k, se3Var);
                    } else if (se3Var != se3Var9.m) {
                        se3Var9.b();
                        se3Var9.m = se3Var;
                        se3Var9.c();
                    }
                    ue3Var4.o = null;
                    ue3Var4.l = se3Var;
                    ue3Var4.n++;
                    ue3Var4.q();
                    if (!se3Var.d) {
                        long j12 = e.b;
                        se3Var.d = true;
                        se3Var.a.q(this, j12);
                    } else if (se3Var.e) {
                        this.h.c(8, se3Var.a).b();
                    }
                    if (this.y.i == se3Var) {
                        O(e.b, true);
                    }
                    s(false);
                }
            } else {
                j5 = -9223372036854775807L;
                j = uptimeMillis;
            }
            if (this.a0) {
                this.a0 = x(this.y.l);
                v0();
            } else {
                B();
            }
            ue3 ue3Var5 = this.y;
            long j13 = 10000000;
            if (!this.X && this.K && !this.q0 && !e() && (c = ue3Var5.c()) != null && c == ue3Var5.d() && (se3Var5 = c.m) != null && (z11 = se3Var5.e)) {
                wy8.p(z11);
                if (((long) ((se3Var5.e() - this.i0) / this.t.getPlaybackParameters().a)) > 10000000) {
                    j6 = 10000000;
                    i3 = 0;
                } else {
                    int i11 = 0;
                    while (true) {
                        se3[] se3VarArr2 = ue3Var5.k;
                        if (i11 >= se3VarArr2.length) {
                            break;
                        }
                        se3 se3Var10 = se3VarArr2[i11];
                        se3Var10.getClass();
                        se3VarArr2[i11] = se3Var10.m;
                        ue3Var5.q();
                        i11++;
                    }
                    gc5[] gc5VarArr2 = this.a;
                    i9 = 0;
                    se3 c2 = ue3Var5.c();
                    if (c2 != null) {
                        lm6 lm6Var3 = c2.o;
                        boolean z13 = false;
                        while (i9 < gc5VarArr2.length) {
                            if (lm6Var3.d(i9)) {
                                gc5 gc5Var = gc5VarArr2[i9];
                                if (gc5Var.c == null || gc5Var.f()) {
                                    lm6Var = lm6Var3;
                                    j7 = j13;
                                    z12 = false;
                                } else {
                                    gc5 gc5Var2 = gc5VarArr2[i9];
                                    wy8.p(!gc5Var2.f());
                                    if (gc5.j(gc5Var2.a)) {
                                        gc5Var2.d = (byte) 4;
                                    } else {
                                        cc5 cc5Var = gc5Var2.c;
                                        if (cc5Var != null && cc5Var.getState() != 0) {
                                            gc5Var2.d = (byte) 5;
                                        } else if (gc5Var2.d == 0) {
                                            gc5Var2.d = (byte) 2;
                                        } else {
                                            gc5Var2.d = (byte) 3;
                                        }
                                    }
                                    lm6Var = lm6Var3;
                                    j7 = j13;
                                    z12 = false;
                                    i(c2, i9, false, c2.e());
                                }
                            } else {
                                lm6Var = lm6Var3;
                                j7 = j13;
                                z12 = z13;
                            }
                            i9++;
                            z13 = z12;
                            lm6Var3 = lm6Var;
                            j13 = j7;
                        }
                        j6 = j13;
                        boolean z14 = z13;
                        i3 = z14;
                        if (e()) {
                            this.p0 = c2.a.o();
                            i3 = z14;
                            if (!c2.g()) {
                                ue3Var5.s(c2);
                                s(z14);
                                B();
                                i3 = z14;
                            }
                        }
                    }
                }
                boolean z15 = this.K;
                gc5[] gc5VarArr3 = this.a;
                ue3 ue3Var6 = this.y;
                d = ue3Var6.d();
                if (d != null) {
                    if (d.m != null && !this.X) {
                        se3 d3 = ue3Var6.d();
                        if (d3.e) {
                            gc5[] gc5VarArr4 = this.a;
                            int length = gc5VarArr4.length;
                            int i12 = i3;
                            while (true) {
                                if (i12 < length) {
                                    gc5 gc5Var3 = gc5VarArr4[i12];
                                    if (!gc5Var3.d(d3, gc5Var3.a) || !gc5Var3.d(d3, gc5Var3.c)) {
                                        break;
                                    } else {
                                        i12++;
                                    }
                                } else if (!e() || ue3Var6.c() != ue3Var6.d()) {
                                    se3 se3Var11 = d.m;
                                    if (se3Var11.e || this.i0 >= se3Var11.e()) {
                                        boolean z16 = d.m.e;
                                        if (z16) {
                                            wy8.p(z16);
                                        }
                                        lm6 lm6Var4 = d.o;
                                        int i13 = i3;
                                        while (true) {
                                            se3VarArr = ue3Var6.j;
                                            if (i13 >= se3VarArr.length) {
                                                break;
                                            }
                                            se3[] se3VarArr3 = ue3Var6.k;
                                            se3 se3Var12 = se3VarArr3[i13];
                                            se3 se3Var13 = se3VarArr[i13];
                                            if (se3Var12 == se3Var13) {
                                                se3Var13.getClass();
                                                se3VarArr3[i13] = se3Var13.m;
                                            }
                                            se3 se3Var14 = se3VarArr[i13];
                                            se3Var14.getClass();
                                            se3VarArr[i13] = se3Var14.m;
                                            ue3Var6.q();
                                            se3VarArr[i13].getClass();
                                            i13++;
                                        }
                                        se3 se3Var15 = se3VarArr[i3];
                                        se3Var15.getClass();
                                        lm6 lm6Var5 = se3Var15.o;
                                        kg6 kg6Var = this.T.a;
                                        long j14 = j5;
                                        A0(kg6Var, se3Var15.g.a, kg6Var, d.g.a, -9223372036854775807L, false);
                                        if (se3Var15.e && ((z15 && this.p0 != j14) || se3Var15.a.o() != j14)) {
                                            this.p0 = j14;
                                            boolean z17 = z15 && !this.q0;
                                            if (z17) {
                                                int i14 = 0;
                                                while (true) {
                                                    if (i14 >= gc5VarArr3.length) {
                                                        break;
                                                    }
                                                    boolean d4 = lm6Var5.d(i14);
                                                    is1[] is1VarArr = (is1[]) lm6Var5.d;
                                                    if (d4 && gc5VarArr3[i14].a.getTrackType() != -2 && !ev3.a(is1VarArr[i14].m().t, is1VarArr[i14].m().l) && !gc5VarArr3[i14].f()) {
                                                        z17 = false;
                                                        break;
                                                    }
                                                    i14++;
                                                }
                                            }
                                            if (!z17) {
                                                long e2 = se3Var15.e();
                                                int length2 = gc5VarArr3.length;
                                                int i15 = 0;
                                                while (i15 < length2) {
                                                    gc5 gc5Var4 = gc5VarArr3[i15];
                                                    cc5 cc5Var2 = gc5Var4.c;
                                                    cc5 cc5Var3 = gc5Var4.a;
                                                    if (gc5.j(cc5Var3) && (b5 = gc5Var4.d) != 5 && b5 != 2) {
                                                        gc5.n(cc5Var3, e2);
                                                    }
                                                    if (cc5Var2 == null || cc5Var2.getState() == 0 || (b4 = gc5Var4.d) == 4 || b4 == 3) {
                                                        se3Var4 = se3Var15;
                                                    } else {
                                                        se3Var4 = se3Var15;
                                                        gc5.n(cc5Var2, e2);
                                                    }
                                                    i15++;
                                                    se3Var15 = se3Var4;
                                                }
                                                se3 se3Var16 = se3Var15;
                                                if (!se3Var16.g()) {
                                                    ue3Var6.s(se3Var16);
                                                    s(false);
                                                    B();
                                                }
                                            }
                                        }
                                        for (gc5 gc5Var5 : gc5VarArr3) {
                                            long e3 = se3Var15.e();
                                            cc5 cc5Var4 = gc5Var5.a;
                                            int i16 = gc5Var5.b;
                                            boolean d5 = lm6Var4.d(i16);
                                            boolean d6 = lm6Var5.d(i16);
                                            cc5 cc5Var5 = gc5Var5.c;
                                            if (cc5Var5 == null || (b3 = gc5Var5.d) == 4 || b3 == 3 || (b3 == 0 && gc5.j(cc5Var4))) {
                                                cc5Var5 = cc5Var4;
                                            }
                                            if (d5 && !cc5Var5.isCurrentStreamFinal()) {
                                                boolean z18 = cc5Var4.getTrackType() == -2;
                                                fc5 fc5Var = ((fc5[]) lm6Var4.c)[i16];
                                                fc5 fc5Var2 = ((fc5[]) lm6Var5.c)[i16];
                                                if (!d6 || !Objects.equals(fc5Var2, fc5Var) || z18 || gc5Var5.f()) {
                                                    gc5.n(cc5Var5, e3);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else if (d.g.i || this.X) {
                        for (gc5 gc5Var6 : gc5VarArr3) {
                            if (gc5Var6.h(d)) {
                                cc5 c3 = gc5Var6.c(d);
                                c3.getClass();
                                if (c3.hasReadStreamToEnd()) {
                                    long j15 = d.g.e;
                                    long j16 = (j15 == j5 || j15 == Long.MIN_VALUE) ? j5 : j15 + d.p;
                                    cc5 c4 = gc5Var6.c(d);
                                    c4.getClass();
                                    gc5.n(c4, j16);
                                }
                            }
                        }
                    }
                }
                ue3 ue3Var7 = this.y;
                d2 = ue3Var7.d();
                if (d2 != null && ue3Var7.i != d2) {
                    for (i7 = 0; i7 < this.a.length; i7++) {
                        if (!d2.h[i7]) {
                            se3 d7 = ue3Var7.d();
                            lm6 lm6Var6 = d7.o;
                            gc5[] gc5VarArr5 = this.a;
                            boolean z19 = true;
                            for (gc5 gc5Var7 : gc5VarArr5) {
                                int b6 = gc5Var7.b();
                                ed1 ed1Var = this.t;
                                int l = gc5Var7.l(gc5Var7.a, d7, lm6Var6, ed1Var);
                                int l2 = gc5Var7.l(gc5Var7.c, d7, lm6Var6, ed1Var);
                                if (l == 1) {
                                    l = l2;
                                }
                                if ((l & 2) != 0 && (z10 = this.f0) && z10) {
                                    this.f0 = false;
                                    if (this.T.p) {
                                        this.h.h(2);
                                    }
                                }
                                this.g0 -= b6 - gc5Var7.b();
                                z19 &= (l & 1) != 0;
                            }
                            if (z19) {
                                for (int i17 = 0; i17 < gc5VarArr5.length; i17++) {
                                    if (lm6Var6.d(i17) && !gc5VarArr5[i17].h(d7)) {
                                        i(d7, i17, false, d7.e());
                                    }
                                }
                            }
                            b = 3;
                            if (z19) {
                                Y(ue3Var7.d());
                            }
                            gc5VarArr = this.a;
                            ue3Var = this.y;
                            z8 = false;
                            loop9: while (q0() && !this.X && (se3Var2 = ue3Var.i) != null && (se3Var3 = se3Var2.m) != null && this.i0 >= se3Var3.e()) {
                                for (i4 = 0; i4 < this.a.length; i4++) {
                                    if (!se3Var3.h[i4]) {
                                        break loop9;
                                    }
                                }
                                if (z8) {
                                    D(-1);
                                }
                                this.q0 = false;
                                a = ue3Var.a();
                                a.getClass();
                                if (this.T.b.a.equals(a.g.a.a)) {
                                    uk3 uk3Var = this.T.b;
                                    if (uk3Var.b == -1) {
                                        uk3 uk3Var2 = a.g.a;
                                        if (uk3Var2.b == -1 && uk3Var.e != uk3Var2.e) {
                                            z9 = true;
                                            te3 te3Var2 = a.g;
                                            uk3 uk3Var3 = te3Var2.a;
                                            boolean z20 = z9;
                                            long j17 = te3Var2.b;
                                            b2 = b;
                                            this.T = w(uk3Var3, j17, te3Var2.d, j17, !z20, 0);
                                            N();
                                            z0();
                                            for (i5 = 0; i5 < gc5VarArr.length; i5++) {
                                                if ((!this.K ? false : this.a[i5].f()) && a == ue3Var.k[i5]) {
                                                    gc5 gc5Var8 = gc5VarArr[i5];
                                                    byte b7 = gc5Var8.d;
                                                    if (b7 == 4 || b7 == 5) {
                                                        boolean z21 = b7 == 5;
                                                        cc5 cc5Var6 = gc5Var8.a;
                                                        cc5 cc5Var7 = gc5Var8.c;
                                                        if (z21) {
                                                            cc5Var7.getClass();
                                                            cc5Var7.handleMessage(17, cc5Var6);
                                                        } else {
                                                            cc5Var7.getClass();
                                                            cc5Var6.handleMessage(17, cc5Var7);
                                                        }
                                                        gc5Var8.d = gc5Var8.d == 5 ? (byte) 0 : (byte) 1;
                                                    } else if (b7 == 2) {
                                                        gc5Var8.d = (byte) 0;
                                                    } else if (b7 == b2) {
                                                        gc5Var8.d = (byte) 1;
                                                    }
                                                }
                                            }
                                            if (this.T.e == b2) {
                                                s0();
                                            }
                                            lm6 lm6Var7 = ue3Var.i.o;
                                            for (i6 = 0; i6 < gc5VarArr.length; i6++) {
                                                if (lm6Var7.d(i6)) {
                                                    gc5 gc5Var9 = gc5VarArr[i6];
                                                    cc5 cc5Var8 = gc5Var9.c;
                                                    cc5 cc5Var9 = gc5Var9.a;
                                                    if (gc5.j(cc5Var9)) {
                                                        cc5Var9.enableMayRenderStartOfStream();
                                                    } else if (cc5Var8 != null && cc5Var8.getState() != 0) {
                                                        cc5Var8.enableMayRenderStartOfStream();
                                                    }
                                                }
                                            }
                                            b = b2;
                                            z8 = true;
                                        }
                                    }
                                }
                                z9 = false;
                                te3 te3Var22 = a.g;
                                uk3 uk3Var32 = te3Var22.a;
                                boolean z202 = z9;
                                long j172 = te3Var22.b;
                                b2 = b;
                                this.T = w(uk3Var32, j172, te3Var22.d, j172, !z202, 0);
                                N();
                                z0();
                                while (i5 < gc5VarArr.length) {
                                }
                                if (this.T.e == b2) {
                                }
                                lm6 lm6Var72 = ue3Var.i.o;
                                while (i6 < gc5VarArr.length) {
                                }
                                b = b2;
                                z8 = true;
                            }
                            i = 5;
                            this.o0.getClass();
                        }
                    }
                }
                b = 3;
                gc5VarArr = this.a;
                ue3Var = this.y;
                z8 = false;
                loop9: while (q0()) {
                    while (i4 < this.a.length) {
                    }
                    if (z8) {
                    }
                    this.q0 = false;
                    a = ue3Var.a();
                    a.getClass();
                    if (this.T.b.a.equals(a.g.a.a)) {
                    }
                    z9 = false;
                    te3 te3Var222 = a.g;
                    uk3 uk3Var322 = te3Var222.a;
                    boolean z2022 = z9;
                    long j1722 = te3Var222.b;
                    b2 = b;
                    this.T = w(uk3Var322, j1722, te3Var222.d, j1722, !z2022, 0);
                    N();
                    z0();
                    while (i5 < gc5VarArr.length) {
                    }
                    if (this.T.e == b2) {
                    }
                    lm6 lm6Var722 = ue3Var.i.o;
                    while (i6 < gc5VarArr.length) {
                    }
                    b = b2;
                    z8 = true;
                }
                i = 5;
                this.o0.getClass();
            }
            j6 = 10000000;
            i3 = i9;
            boolean z152 = this.K;
            gc5[] gc5VarArr32 = this.a;
            ue3 ue3Var62 = this.y;
            d = ue3Var62.d();
            if (d != null) {
            }
            ue3 ue3Var72 = this.y;
            d2 = ue3Var72.d();
            if (d2 != null) {
                while (i7 < this.a.length) {
                }
            }
            b = 3;
            gc5VarArr = this.a;
            ue3Var = this.y;
            z8 = false;
            loop9: while (q0()) {
            }
            i = 5;
            this.o0.getClass();
        }
        se3 se3Var17 = this.y.i;
        long j18 = j;
        if (se3Var17 == null) {
            S(j18);
            return;
        }
        Trace.beginSection("doSomeWork");
        z0();
        if (se3Var17.e) {
            this.w.getClass();
            this.j0 = et6.T(SystemClock.elapsedRealtime());
            se3Var17.a.l(this.T.s - this.s);
            int i18 = 0;
            boolean z22 = false;
            z = true;
            z2 = true;
            while (true) {
                gc5[] gc5VarArr6 = this.a;
                if (i18 >= gc5VarArr6.length) {
                    break;
                }
                gc5 gc5Var10 = gc5VarArr6[i18];
                if (gc5Var10.b() == 0) {
                    F(i18, false);
                } else {
                    long j19 = this.i0;
                    long j20 = this.j0;
                    cc5 cc5Var10 = gc5Var10.c;
                    cc5 cc5Var11 = gc5Var10.a;
                    if (gc5.j(cc5Var11)) {
                        cc5Var11.render(j19, j20);
                    }
                    if (cc5Var10 != null && cc5Var10.getState() != 0) {
                        cc5Var10.render(j19, j20);
                    }
                    boolean z23 = z2 && gc5Var10.e();
                    boolean z24 = (this.Q && gc5Var10.i() && (gc5Var10.a.getTrackType() == 2 || gc5Var10.a.getTrackType() == 4) && !gc5Var10.e()) ? true : z22;
                    cc5 c5 = gc5Var10.c(se3Var17);
                    boolean z25 = c5 == null || c5.hasReadStreamToEnd() || c5.isReady() || c5.isEnded();
                    F(i18, z25);
                    z = z && z25;
                    if (!z25) {
                        E(i18);
                    }
                    z22 = z24;
                    z2 = z23;
                }
                i18++;
            }
            if (this.Q && !z22 && !this.h.a.hasMessages(37)) {
                this.h.a(37).b();
            }
        } else {
            se3Var17.a.i();
            z = true;
            z2 = true;
        }
        long j21 = se3Var17.g.e;
        if (z2 && se3Var17.e) {
            j2 = -9223372036854775807L;
            if (j21 == -9223372036854775807L || j21 <= this.T.s) {
                z3 = true;
                if (z3 && this.X) {
                    this.X = false;
                    int i19 = this.T.n;
                    this.U.a(0);
                    y0(this.L.c(this.T.e, false), i19, i, false);
                }
                if (z3 || !se3Var17.g.i) {
                    ix4Var = this.T;
                    if (ix4Var.e != 2) {
                        ue3 ue3Var8 = this.y;
                        if (this.g0 == 0) {
                            z6 = A();
                            j3 = j2;
                        } else {
                            if (z) {
                                if (ix4Var.g) {
                                    se3 se3Var18 = ue3Var8.i;
                                    long j22 = r0(ix4Var.a, se3Var18.g.a) ? this.E.h : j2;
                                    se3 se3Var19 = ue3Var8.l;
                                    boolean z26 = se3Var19.g() && se3Var19.g.i;
                                    boolean z27 = se3Var19.g.a.c() && !se3Var19.e;
                                    if (!z26 && !z27) {
                                        long n = n(se3Var19.d());
                                        dd1 dd1Var2 = this.f;
                                        ey4 ey4Var2 = this.G;
                                        kg6 kg6Var2 = this.T.a;
                                        uk3 uk3Var4 = se3Var18.g.a;
                                        float f = this.t.getPlaybackParameters().a;
                                        j3 = j2;
                                        boolean z28 = this.T.l;
                                        boolean z29 = this.Y;
                                        dd1Var2.getClass();
                                        long j23 = j22;
                                        ud3 ud3Var = kg6Var2.m(kg6Var2.g(uk3Var4.a, dd1Var2.b).c, dd1Var2.a, 0L).b.b;
                                        if (ud3Var != null) {
                                            String scheme = ud3Var.a.getScheme();
                                            if (TextUtils.isEmpty(scheme) || dd1.q.contains(scheme)) {
                                                z5 = true;
                                                long H = et6.H(f, n);
                                                j4 = !z29 ? z5 ? dd1Var2.k : dd1Var2.j : z5 ? dd1Var2.i : dd1Var2.h;
                                                if (j23 != j3) {
                                                    j4 = Math.min(j23 / 2, j4);
                                                }
                                                if (j4 > 0 && H < j4) {
                                                    if (!(!z5 ? dd1Var2.l : false)) {
                                                        int b8 = dd1Var2.b(ey4Var2);
                                                        cd1 cd1Var = (cd1) dd1Var2.o.get(ey4Var2);
                                                        cd1Var.getClass();
                                                    }
                                                }
                                                z6 = true;
                                            }
                                        }
                                        z5 = false;
                                        long H2 = et6.H(f, n);
                                        if (!z29) {
                                        }
                                        if (j23 != j3) {
                                        }
                                        if (j4 > 0) {
                                            if (!(!z5 ? dd1Var2.l : false)) {
                                            }
                                        }
                                        z6 = true;
                                    }
                                }
                                j3 = j2;
                                z6 = true;
                            } else {
                                j3 = j2;
                            }
                            z6 = false;
                        }
                        if (z6) {
                            m0(3);
                            this.m0 = null;
                            if (q0()) {
                                B0(false, false);
                                ed1 ed1Var2 = this.t;
                                z4 = true;
                                ed1Var2.b = true;
                                ((fh3) ed1Var2.c).b();
                                s0();
                                if (this.T.e == 2) {
                                    int i20 = 0;
                                    while (true) {
                                        gc5[] gc5VarArr7 = this.a;
                                        if (i20 >= gc5VarArr7.length) {
                                            break;
                                        }
                                        if (gc5VarArr7[i20].h(se3Var17)) {
                                            E(i20);
                                        }
                                        i20++;
                                    }
                                    ix4 ix4Var5 = this.T;
                                    if (!ix4Var5.g && ix4Var5.r < 500000 && x(this.y.l) && q0()) {
                                        long j24 = this.n0;
                                        ac6 ac6Var = this.w;
                                        if (j24 == -9223372036854775807L) {
                                            ac6Var.getClass();
                                            this.n0 = SystemClock.elapsedRealtime();
                                        } else {
                                            ac6Var.getClass();
                                            if (SystemClock.elapsedRealtime() - this.n0 >= 4000) {
                                                throw new ea6(0, 4000);
                                            }
                                        }
                                        boolean z30 = (q0() || this.T.e != 3) ? false : z4;
                                        z7 = (!this.f0 && this.e0 && z30) ? z4 : false;
                                        ix4Var2 = this.T;
                                        if (ix4Var2.p != z7) {
                                            ix4Var2 = ix4Var2.i(z7);
                                            this.T = ix4Var2;
                                        }
                                        this.e0 = false;
                                        if (!z7 && (i2 = ix4Var2.e) != 4 && (z30 || i2 == 2 || (i2 == 3 && this.g0 != 0))) {
                                            S(j18);
                                        }
                                        Trace.endSection();
                                    }
                                }
                                this.n0 = -9223372036854775807L;
                                if (q0()) {
                                }
                                if (!this.f0) {
                                }
                                ix4Var2 = this.T;
                                if (ix4Var2.p != z7) {
                                }
                                this.e0 = false;
                                if (!z7) {
                                    S(j18);
                                }
                                Trace.endSection();
                            }
                        }
                    } else {
                        j3 = j2;
                    }
                    z4 = true;
                    if (this.T.e == 3 && (this.g0 != 0 ? !z : !A())) {
                        B0(q0(), false);
                        m0(2);
                        if (this.Y) {
                            for (se3 se3Var20 = this.y.i; se3Var20 != null; se3Var20 = se3Var20.m) {
                                for (is1 is1Var : (is1[]) se3Var20.o.d) {
                                    if (is1Var != null) {
                                        is1Var.s();
                                    }
                                }
                            }
                            bd1 bd1Var = this.E;
                            long j25 = bd1Var.h;
                            if (j25 != j3) {
                                long j26 = j25 + bd1Var.b;
                                bd1Var.h = j26;
                                long j27 = bd1Var.g;
                                if (j27 != j3 && j26 > j27) {
                                    bd1Var.h = j27;
                                }
                                bd1Var.l = j3;
                            }
                        }
                        u0();
                    }
                    if (this.T.e == 2) {
                    }
                    this.n0 = -9223372036854775807L;
                    if (q0()) {
                    }
                    if (!this.f0) {
                    }
                    ix4Var2 = this.T;
                    if (ix4Var2.p != z7) {
                    }
                    this.e0 = false;
                    if (!z7) {
                    }
                    Trace.endSection();
                }
                m0(4);
                u0();
                z4 = true;
                if (this.T.e == 2) {
                }
                this.n0 = -9223372036854775807L;
                if (q0()) {
                }
                if (!this.f0) {
                }
                ix4Var2 = this.T;
                if (ix4Var2.p != z7) {
                }
                this.e0 = false;
                if (!z7) {
                }
                Trace.endSection();
            }
        } else {
            j2 = -9223372036854775807L;
        }
        z3 = false;
        if (z3) {
            this.X = false;
            int i192 = this.T.n;
            this.U.a(0);
            y0(this.L.c(this.T.e, false), i192, i, false);
        }
        if (z3) {
        }
        ix4Var = this.T;
        if (ix4Var.e != 2) {
        }
        z4 = true;
        if (this.T.e == 3) {
            B0(q0(), false);
            m0(2);
            if (this.Y) {
            }
            u0();
        }
        if (this.T.e == 2) {
        }
        this.n0 = -9223372036854775807L;
        if (q0()) {
        }
        if (!this.f0) {
        }
        ix4Var2 = this.T;
        if (ix4Var2.p != z7) {
        }
        this.e0 = false;
        if (!z7) {
        }
        Trace.endSection();
    }

    public final void h0(int i) {
        this.b0 = i;
        kg6 kg6Var = this.T.a;
        ue3 ue3Var = this.y;
        ue3Var.g = i;
        int w = ue3Var.w(kg6Var);
        if ((w & 1) != 0) {
            T(true);
        } else if ((w & 2) != 0) {
            f();
        }
        s(false);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i;
        cc6 cc6Var;
        int i2;
        se3 se3Var;
        uk3 uk3Var;
        try {
            switch (message.what) {
                case 1:
                    boolean z = message.arg1 != 0;
                    int i3 = message.arg2;
                    this.U.a(1);
                    y0(this.L.c(this.T.e, z), i3 >> 4, i3 & 15, z);
                    break;
                case 2:
                    h();
                    break;
                case 3:
                    U((fs1) message.obj);
                    break;
                case 4:
                    f0((jx4) message.obj);
                    break;
                case 5:
                    this.N = (mm5) message.obj;
                    break;
                case 6:
                    t0(false, true);
                    break;
                case 7:
                    J((az0) message.obj);
                    return true;
                case 8:
                    u((re3) message.obj);
                    break;
                case 9:
                    q((re3) message.obj);
                    break;
                case 10:
                    this.d.a((km6) message.obj);
                    L();
                    break;
                case 11:
                    h0(message.arg1);
                    break;
                case 12:
                    k0(message.arg1 != 0);
                    break;
                case 13:
                    b0(message.arg1 != 0, (az0) message.obj);
                    break;
                case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                    W((iy4) message.obj);
                    break;
                case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                    X((iy4) message.obj);
                    break;
                case 16:
                    jx4 jx4Var = (jx4) message.obj;
                    v(jx4Var, jx4Var.a, true, false);
                    break;
                case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                    d0((bs1) message.obj);
                    break;
                case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                    c((bs1) message.obj, message.arg1);
                    break;
                case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                    H((cs1) message.obj);
                    break;
                case 20:
                    K(message.arg1, message.arg2, (yu5) message.obj);
                    break;
                case 21:
                    l0((yu5) message.obj);
                    break;
                case 22:
                    G();
                    break;
                case 23:
                    e0(message.arg1 != 0);
                    break;
                case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                    this.M = message.arg1 != 0;
                    break;
                case Maneuver.TYPE_FORK_LEFT /* 25 */:
                    L();
                    T(true);
                    break;
                case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                    L();
                    T(true);
                    break;
                case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                    x0(message.arg1, message.arg2, (List) message.obj);
                    break;
                case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                    g0((ir1) message.obj);
                    break;
                case Maneuver.TYPE_MERGE_SIDE_UNSPECIFIED /* 29 */:
                    I();
                    break;
                case 30:
                    Pair pair = (Pair) message.obj;
                    o0(pair.first, (az0) pair.second);
                    break;
                case 31:
                    Z((fm) message.obj, message.arg1 != 0);
                    break;
                case 32:
                    p0(((Float) message.obj).floatValue());
                    break;
                case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CW_WITH_ANGLE /* 33 */:
                    o(message.arg1);
                    break;
                case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CCW /* 34 */:
                    p();
                    break;
                case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CCW_WITH_ANGLE /* 35 */:
                    n0((su6) message.obj);
                    break;
                case Maneuver.TYPE_STRAIGHT /* 36 */:
                    i0(((Boolean) message.obj).booleanValue());
                    break;
                case Maneuver.TYPE_FERRY_BOAT /* 37 */:
                    this.Q = false;
                    fs1 fs1Var = this.R;
                    if (fs1Var != null) {
                        U(fs1Var);
                        this.R = null;
                        break;
                    }
                    break;
                case Maneuver.TYPE_FERRY_TRAIN /* 38 */:
                    j0((wk5) message.obj);
                    break;
                case Maneuver.TYPE_DESTINATION /* 39 */:
                    c0((zr1) message.obj);
                    break;
                case Maneuver.TYPE_DESTINATION_STRAIGHT /* 40 */:
                    a0(message.arg1);
                    break;
                default:
                    return false;
            }
        } catch (cl1 e) {
            r(e, e.a);
        } catch (gr1 e2) {
            e = e2;
            byte b = e.p;
            ue3 ue3Var = this.y;
            if (b == 1 && e.w == null) {
                gc5 gc5Var = this.a[e.s];
                se3 se3Var2 = ue3Var.i;
                while (true) {
                    if (se3Var2 == null) {
                        se3Var2 = ue3Var.d();
                        break;
                    }
                    if (gc5Var.h(se3Var2)) {
                        break;
                    }
                    se3Var2 = se3Var2.m;
                }
                if (se3Var2 != null) {
                    e = e.a(se3Var2.g.a);
                }
            }
            int i4 = e.s;
            byte b2 = e.p;
            cc6 cc6Var2 = this.h;
            if (b2 == 1 && (uk3Var = e.w) != null && z(i4, uk3Var)) {
                this.q0 = true;
                f();
                se3 k = ue3Var.k(i4);
                se3 se3Var3 = ue3Var.i;
                if (se3Var3 != k) {
                    while (se3Var3 != null) {
                        se3 se3Var4 = se3Var3.m;
                        if (se3Var4 == k) {
                            break;
                        }
                        se3Var3 = se3Var4;
                    }
                }
                ue3Var.s(se3Var3);
                if (this.T.e != 4) {
                    B();
                    cc6Var2.h(2);
                }
            } else {
                gr1 gr1Var = this.m0;
                if (gr1Var != null) {
                    gr1Var.addSuppressed(e);
                    e = this.m0;
                }
                if (e.p != 1 || ue3Var.i == ue3Var.f()) {
                    cc6Var = cc6Var2;
                } else {
                    se3 se3Var5 = ue3Var.i;
                    while (true) {
                        if (se3Var5 == null) {
                            se3Var5 = ue3Var.d();
                            break;
                        }
                        if (se3Var5.g.a.equals(e.w)) {
                            break;
                        }
                        se3Var5 = se3Var5.m;
                    }
                    while (true) {
                        se3Var = ue3Var.i;
                        if (se3Var == se3Var5) {
                            break;
                        }
                        ue3Var.a();
                    }
                    wy8.k(se3Var);
                    D(message.what);
                    te3 te3Var = se3Var.g;
                    uk3 uk3Var2 = te3Var.a;
                    long j = te3Var.b;
                    cc6Var = cc6Var2;
                    this.T = w(uk3Var2, j, te3Var.d, j, true, 0);
                }
                if (e.x && (this.m0 == null || (i2 = e.a) == 5004 || i2 == 5003)) {
                    ak7.g("ExoPlayerImplInternal", "Recoverable renderer error", e);
                    if (this.m0 == null) {
                        this.m0 = e;
                    }
                    bc6 c = cc6Var.c(25, e);
                    Handler handler = cc6Var.a;
                    Message message2 = c.a;
                    message2.getClass();
                    handler.sendMessageAtFrontOfQueue(message2);
                    c.a();
                } else {
                    ak7.d("ExoPlayerImplInternal", "Playback error", e);
                    t0(true, false);
                    this.T = this.T.f(e);
                }
            }
        } catch (RuntimeException e3) {
            gr1 gr1Var2 = new gr1(2, e3, ((e3 instanceof IllegalStateException) || (e3 instanceof IllegalArgumentException)) ? 1004 : 1000);
            ak7.d("ExoPlayerImplInternal", "Playback error", gr1Var2);
            t0(true, false);
            this.T = this.T.f(gr1Var2);
        } catch (rv e4) {
            r(e4, 1002);
        } catch (v81 e5) {
            r(e5, e5.a);
        } catch (wr4 e6) {
            boolean z2 = e6.a;
            byte b3 = e6.b;
            if (b3 == 1) {
                i = z2 ? 3001 : 3003;
            } else {
                if (b3 == 4) {
                    i = z2 ? 3002 : 3004;
                }
                r(e6, r3);
            }
            r3 = i;
            r(e6, r3);
        } catch (IOException e7) {
            r(e7, 2000);
        }
        D(message.what);
        return true;
    }

    public final void i(se3 se3Var, int i, boolean z, long j) {
        gc5 gc5Var = this.a[i];
        if (gc5Var.i()) {
            return;
        }
        boolean z2 = se3Var == this.y.i;
        lm6 lm6Var = se3Var.o;
        fc5 fc5Var = ((fc5[]) lm6Var.c)[i];
        is1 is1Var = ((is1[]) lm6Var.d)[i];
        boolean z3 = q0() && this.T.e == 3;
        boolean z4 = !z && z3;
        this.g0++;
        ij5 ij5Var = se3Var.c[i];
        long j2 = this.i0;
        long j3 = se3Var.p;
        uk3 uk3Var = se3Var.g.a;
        cc5 cc5Var = gc5Var.c;
        int length = is1Var != null ? is1Var.length() : 0;
        t02[] t02VarArr = new t02[length];
        for (int i2 = 0; i2 < length; i2++) {
            is1Var.getClass();
            t02VarArr[i2] = is1Var.i(i2);
        }
        byte b = gc5Var.d;
        ed1 ed1Var = this.t;
        if (b == 0 || b == 2 || b == 5) {
            gc5Var.e = true;
            gc5Var.a.enable(fc5Var, t02VarArr, ij5Var, j2, z4, z2, j, j3, uk3Var);
            ed1Var.a(gc5Var.a);
        } else {
            gc5Var.f = true;
            cc5Var.getClass();
            cc5Var.enable(fc5Var, t02VarArr, ij5Var, j2, z4, z2, j, j3, uk3Var);
            ed1Var.a(cc5Var);
        }
        as1 as1Var = new as1(this);
        cc5 c = gc5Var.c(se3Var);
        c.getClass();
        c.handleMessage(11, as1Var);
        if (z3 && z2) {
            gc5Var.o();
        }
    }

    public final void i0(boolean z) {
        if (!z) {
            fs1 fs1Var = this.R;
            cc6 cc6Var = this.h;
            if (fs1Var != null && this.Q && !cc6Var.a.hasMessages(37)) {
                this.S++;
            }
            int i = this.S;
            if (i > 0) {
                this.J.e(new v8((Object) this, i, (byte) 25));
            }
            this.S = 0;
            this.Q = false;
            cc6Var.g(37);
            fs1 fs1Var2 = this.R;
            if (fs1Var2 != null) {
                U(fs1Var2);
                this.R = null;
                this.Q = false;
            }
        }
        this.P = z;
        d();
    }

    public final void j(long j, boolean[] zArr) {
        gc5[] gc5VarArr;
        gs1 gs1Var;
        long j2;
        wy8.p(!y());
        se3 d = this.y.d();
        lm6 lm6Var = d.o;
        int i = 0;
        while (true) {
            gc5VarArr = this.a;
            if (i >= gc5VarArr.length) {
                break;
            }
            if (!lm6Var.d(i)) {
                gc5VarArr[i].m();
            }
            i++;
        }
        int i2 = 0;
        while (i2 < gc5VarArr.length) {
            if (!lm6Var.d(i2) || gc5VarArr[i2].h(d)) {
                gs1Var = this;
                j2 = j;
            } else {
                gs1Var = this;
                j2 = j;
                gs1Var.i(d, i2, zArr[i2], j2);
            }
            i2++;
            this = gs1Var;
            j = j2;
        }
    }

    public final void j0(wk5 wk5Var) {
        this.O = wk5Var;
        d();
    }

    public final long k(kg6 kg6Var, Object obj, long j) {
        hg6 hg6Var = this.r;
        int i = kg6Var.g(obj, hg6Var).c;
        jg6 jg6Var = this.p;
        kg6Var.n(i, jg6Var);
        if (jg6Var.e != -9223372036854775807L && jg6Var.a() && jg6Var.h) {
            return et6.T(et6.E(jg6Var.f) - jg6Var.e) - (j + hg6Var.e);
        }
        return -9223372036854775807L;
    }

    public final void k0(boolean z) {
        this.c0 = z;
        kg6 kg6Var = this.T.a;
        ue3 ue3Var = this.y;
        ue3Var.h = z;
        int w = ue3Var.w(kg6Var);
        if ((w & 1) != 0) {
            T(true);
        } else if ((w & 2) != 0) {
            f();
        }
        s(false);
    }

    public final Pair l(kg6 kg6Var) {
        long j = 0;
        if (kg6Var.p()) {
            return Pair.create(ix4.u, 0L);
        }
        int a = kg6Var.a(this.c0);
        Pair i = kg6Var.i(this.p, this.r, a, -9223372036854775807L);
        uk3 u = this.y.u(this.T, kg6Var, i.first, 0L, true, false);
        long longValue = ((Long) i.second).longValue();
        if (u.c()) {
            Object obj = u.a;
            hg6 hg6Var = this.r;
            kg6Var.g(obj, hg6Var);
            if (u.c == hg6Var.e(u.b)) {
                t6 t6Var = t6.c;
            }
        } else {
            j = longValue;
        }
        return Pair.create(u, Long.valueOf(j));
    }

    public final void l0(yu5 yu5Var) {
        this.U.a(1);
        il3 il3Var = this.z;
        int size = il3Var.c.size();
        if (yu5Var.c() != size) {
            yu5Var = yu5Var.a().b(0, size);
        }
        il3Var.k = yu5Var;
        t(il3Var.b(), false);
    }

    public final long m(se3 se3Var, int i) {
        if (se3Var == null) {
            return 0L;
        }
        if (se3Var.e) {
            gc5[] gc5VarArr = this.a;
            if (gc5VarArr[i].h(se3Var)) {
                cc5 c = gc5VarArr[i].c(se3Var);
                Objects.requireNonNull(c);
                return c.getReadingPositionUs();
            }
        }
        return se3Var.p;
    }

    public final void m0(int i) {
        ix4 ix4Var = this.T;
        if (ix4Var.e != i) {
            if (i != 2) {
                this.n0 = -9223372036854775807L;
            }
            if (i != 3 && ix4Var.p) {
                ix4Var = ix4Var.i(false);
                this.T = ix4Var;
            }
            this.T = ix4Var.h(i);
        }
    }

    public final long n(long j) {
        se3 se3Var = this.y.l;
        if (se3Var == null) {
            return 0L;
        }
        return Math.max(0L, j - (this.i0 - se3Var.p));
    }

    public final void n0(su6 su6Var) {
        for (gc5 gc5Var : this.a) {
            cc5 cc5Var = gc5Var.a;
            if (cc5Var.getTrackType() == 2 || cc5Var.getTrackType() == 4) {
                cc5Var.handleMessage(7, su6Var);
                cc5 cc5Var2 = gc5Var.c;
                if (cc5Var2 != null) {
                    cc5Var2.handleMessage(7, su6Var);
                }
            }
        }
    }

    public final void o(int i) {
        ix4 ix4Var = this.T;
        y0(i, ix4Var.n, ix4Var.m, ix4Var.l);
    }

    public final void o0(Object obj, az0 az0Var) {
        for (gc5 gc5Var : this.a) {
            cc5 cc5Var = gc5Var.a;
            if (cc5Var.getTrackType() == 2) {
                byte b = gc5Var.d;
                if (b == 5 || b == 3 || b == 1) {
                    cc5 cc5Var2 = gc5Var.c;
                    cc5Var2.getClass();
                    cc5Var2.handleMessage(1, obj);
                } else {
                    cc5Var.handleMessage(1, obj);
                }
            }
        }
        int i = this.T.e;
        if (i == 3 || i == 2) {
            this.h.h(2);
        }
        if (az0Var != null) {
            az0Var.e();
        }
    }

    @Override // su6
    public final void onVideoFrameAboutToBeRendered(long j, long j2, t02 t02Var, MediaFormat mediaFormat) {
        if (this.Q) {
            this.h.a(37).b();
        }
    }

    public final void p() {
        p0(this.r0);
    }

    public final void p0(float f) {
        this.r0 = f;
        float f2 = f * this.L.g;
        for (gc5 gc5Var : this.a) {
            cc5 cc5Var = gc5Var.a;
            if (cc5Var.getTrackType() == 1) {
                cc5Var.handleMessage(2, Float.valueOf(f2));
                cc5 cc5Var2 = gc5Var.c;
                if (cc5Var2 != null) {
                    cc5Var2.handleMessage(2, Float.valueOf(f2));
                }
            }
        }
    }

    public final void q(re3 re3Var) {
        ue3 ue3Var = this.y;
        se3 se3Var = ue3Var.l;
        if (se3Var != null && se3Var.a == re3Var) {
            ue3Var.r(this.i0);
            B();
            return;
        }
        se3 se3Var2 = ue3Var.m;
        if (se3Var2 == null || se3Var2.a != re3Var) {
            return;
        }
        C();
    }

    public final boolean q0() {
        ix4 ix4Var = this.T;
        return ix4Var.l && ix4Var.n == 0;
    }

    public final void r(IOException iOException, int i) {
        gr1 gr1Var = new gr1(0, iOException, i);
        se3 se3Var = this.y.i;
        if (se3Var != null) {
            gr1Var = gr1Var.a(se3Var.g.a);
        }
        ak7.d("ExoPlayerImplInternal", "Playback error", gr1Var);
        t0(false, false);
        this.T = this.T.f(gr1Var);
    }

    public final boolean r0(kg6 kg6Var, uk3 uk3Var) {
        if (uk3Var.c() || kg6Var.p()) {
            return false;
        }
        int i = kg6Var.g(uk3Var.a, this.r).c;
        jg6 jg6Var = this.p;
        kg6Var.n(i, jg6Var);
        return jg6Var.a() && jg6Var.h && jg6Var.e != -9223372036854775807L;
    }

    public final void s(boolean z) {
        se3 se3Var = this.y.l;
        uk3 uk3Var = se3Var == null ? this.T.b : se3Var.g.a;
        boolean equals = this.T.k.equals(uk3Var);
        if (!equals) {
            this.T = this.T.c(uk3Var);
        }
        ix4 ix4Var = this.T;
        ix4Var.q = se3Var == null ? ix4Var.s : se3Var.d();
        ix4 ix4Var2 = this.T;
        ix4Var2.r = n(ix4Var2.q);
        if ((!equals || z) && se3Var != null && se3Var.e) {
            w0(se3Var.g.a, se3Var.o);
        }
    }

    public final void s0() {
        se3 se3Var = this.y.i;
        if (se3Var == null) {
            return;
        }
        lm6 lm6Var = se3Var.o;
        int i = 0;
        while (true) {
            gc5[] gc5VarArr = this.a;
            if (i >= gc5VarArr.length) {
                return;
            }
            if (lm6Var.d(i)) {
                gc5VarArr[i].o();
            }
            i++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:196:0x0303, code lost:
    
        if (r6 != 2) goto L149;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:41:0x03fe  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0449  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x041f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0422  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0400  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0466  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x04b1  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0485  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0487  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0468  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(kg6 kg6Var, boolean z) {
        ue3 ue3Var;
        boolean z2;
        uk3 uk3Var;
        long j;
        kg6 kg6Var2;
        jg6 jg6Var;
        long j2;
        int i;
        long j3;
        int i2;
        boolean z3;
        boolean z4;
        boolean z5;
        int i3;
        boolean z6;
        ix4 ix4Var;
        hg6 hg6Var;
        boolean z7;
        ue3 ue3Var2;
        long j4;
        kg6 kg6Var3;
        long j5;
        long j6;
        int i4;
        kg6 kg6Var4;
        es1 es1Var;
        int i5;
        long longValue;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        kg6 kg6Var5;
        uk3 uk3Var2;
        gc5[] gc5VarArr;
        ue3 ue3Var3;
        boolean z12;
        long j7;
        long j8;
        ix4 ix4Var2 = this.T;
        fs1 fs1Var = this.h0;
        ue3 ue3Var4 = this.y;
        int i6 = this.b0;
        boolean z13 = this.c0;
        jg6 jg6Var2 = this.p;
        hg6 hg6Var2 = this.r;
        boolean z14 = this.M;
        if (kg6Var.p()) {
            uk3 uk3Var3 = ix4.u;
            boolean z15 = (uk3Var3.equals(ix4Var2.b) && ix4Var2.s == 0) ? false : true;
            kg6Var3 = kg6Var;
            es1Var = new es1(uk3Var3, 0L, -9223372036854775807L, false, true, false, z15, z15 && z && !ix4Var2.a.p() && !ix4Var2.a.g(ix4Var2.b.a, hg6Var2).f, 4);
        } else {
            uk3 uk3Var4 = ix4Var2.b;
            Object obj = uk3Var4.a;
            kg6 kg6Var6 = ix4Var2.a;
            if (kg6Var6.p() || kg6Var6.g(uk3Var4.a, hg6Var2).f) {
                ue3Var = ue3Var4;
                z2 = true;
            } else {
                ue3Var = ue3Var4;
                z2 = false;
            }
            long j9 = (ix4Var2.b.c() || z2) ? ix4Var2.c : ix4Var2.s;
            if (fs1Var != null) {
                uk3Var = uk3Var4;
                j = 1;
                kg6Var2 = kg6Var;
                Pair Q = Q(kg6Var2, fs1Var, true, i6, z13, jg6Var2, hg6Var2);
                if (Q == null) {
                    i = kg6Var2.a(z13);
                    longValue = j9;
                    z11 = true;
                    z10 = false;
                    z9 = false;
                } else {
                    long j10 = fs1Var.c;
                    Object obj2 = Q.first;
                    if (j10 == -9223372036854775807L) {
                        i = kg6Var2.g(obj2, hg6Var2).c;
                        longValue = j9;
                        z8 = false;
                    } else {
                        longValue = ((Long) Q.second).longValue();
                        obj = obj2;
                        i = -1;
                        z8 = true;
                    }
                    z9 = ix4Var2.e == 4;
                    z10 = z8;
                    z11 = false;
                }
                z4 = z11;
                z5 = z10;
                z3 = z9;
                i2 = -1;
                long j11 = longValue;
                jg6Var = jg6Var2;
                j2 = j11;
            } else {
                uk3Var = uk3Var4;
                j = 1;
                kg6Var2 = kg6Var;
                if (ix4Var2.a.p()) {
                    i = kg6Var2.a(z13);
                    jg6Var = jg6Var2;
                } else if (kg6Var2.b(obj) == -1) {
                    int R = R(jg6Var2, hg6Var2, i6, z13, obj, ix4Var2.a, kg6Var2);
                    jg6Var = jg6Var2;
                    kg6Var2 = kg6Var2;
                    hg6Var2 = hg6Var2;
                    if (R == -1) {
                        i3 = kg6Var2.a(z13);
                        z6 = true;
                    } else {
                        i3 = R;
                        z6 = false;
                    }
                    z4 = z6;
                    obj = obj;
                    i = i3;
                    j2 = j9;
                    i2 = -1;
                    z3 = false;
                    z5 = false;
                } else {
                    jg6Var = jg6Var2;
                    if (j9 == -9223372036854775807L) {
                        int i7 = kg6Var2.g(obj, hg6Var2).c;
                        obj = obj;
                        i = i7;
                    } else if (z2) {
                        ix4Var2.a.g(uk3Var.a, hg6Var2);
                        if (ix4Var2.a.m(hg6Var2.c, jg6Var, 0L).m == ix4Var2.a.b(uk3Var.a)) {
                            Pair i8 = kg6Var2.i(jg6Var, hg6Var2, kg6Var2.g(obj, hg6Var2).c, j9 + hg6Var2.e);
                            obj = i8.first;
                            j3 = ((Long) i8.second).longValue();
                        } else if (kg6Var2.g(obj, hg6Var2).d != -9223372036854775807L) {
                            j3 = et6.j(j9, 0L, hg6Var2.d - 1);
                            obj = obj;
                        } else {
                            obj = obj;
                            j3 = j9;
                        }
                        j2 = j3;
                        i = -1;
                        i2 = -1;
                        z3 = false;
                        z4 = false;
                        z5 = true;
                    } else {
                        obj = obj;
                        j2 = j9;
                        i = -1;
                        i2 = -1;
                        z3 = false;
                        z4 = false;
                        z5 = false;
                    }
                }
                j2 = j9;
                i2 = -1;
                z3 = false;
                z4 = false;
                z5 = false;
            }
            if (i != i2) {
                Pair i9 = kg6Var2.i(jg6Var, hg6Var2, i, -9223372036854775807L);
                obj = i9.first;
                j2 = ((Long) i9.second).longValue();
                ix4Var = ix4Var2;
                hg6Var = hg6Var2;
                z7 = z14;
                ue3Var2 = ue3Var;
                j4 = -9223372036854775807L;
            } else {
                ix4Var = ix4Var2;
                hg6Var = hg6Var2;
                z7 = z14;
                ue3Var2 = ue3Var;
                j4 = j2;
            }
            Object obj3 = obj;
            uk3 u = ue3Var2.u(ix4Var, kg6Var, obj3, j2, z7, z2);
            ix4 ix4Var3 = ix4Var;
            kg6Var3 = kg6Var;
            int i10 = u.e;
            boolean z16 = i10 == i2 || ((i5 = uk3Var.e) != i2 && i10 >= i5);
            boolean equals = uk3Var.a.equals(obj3);
            boolean z17 = equals && !uk3Var.c() && !u.c() && z16;
            if (!z2 && j9 == j4) {
                Object obj4 = uk3Var.a;
                int i11 = uk3Var.b;
                if (obj4.equals(u.a)) {
                    kg6Var3.g(u.a, hg6Var);
                    if (uk3Var.c()) {
                        hg6Var.g(i11);
                    }
                    if (u.c()) {
                        hg6Var.g(u.b);
                    }
                }
            }
            if (z17) {
                u = uk3Var;
            }
            if (!u.c()) {
                if (equals && uk3Var.c()) {
                    kg6Var3.g(obj3, hg6Var).getClass();
                    r6 a = t6.c.a(uk3Var.b);
                    a.getClass();
                    long j12 = ix4Var3.c;
                    if (j12 == -9223372036854775807L || 0 > j12) {
                        int i12 = a.a;
                        int i13 = uk3Var.c;
                        if (i12 > i13 && a.d[i13] == 2) {
                            long j13 = kg6Var3.g(obj3, hg6Var).d;
                            j5 = j13 != -9223372036854775807L ? Math.min(j13 - j, j2) : j2;
                            j6 = j5;
                        }
                    }
                }
                j5 = j2;
                j6 = j4;
            } else if (u.equals(uk3Var)) {
                j6 = j4;
                j5 = ix4Var3.s;
            } else {
                kg6Var3.g(u.a, hg6Var);
                if (u.c == hg6Var.e(u.b)) {
                    t6 t6Var = t6.c;
                }
                j6 = j4;
                j5 = 0;
            }
            boolean z18 = (u.equals(ix4Var3.b) && j5 == ix4Var3.s) ? false : true;
            int i14 = kg6Var3.b(ix4Var3.b.a) == -1 ? 4 : 3;
            Object obj5 = u.a;
            Object obj6 = ix4Var3.b.a;
            boolean equals2 = obj5.equals(obj6);
            kg6 kg6Var7 = obj6;
            if (equals2) {
                kg6Var7 = obj6;
                if (u.b != -1) {
                    kg6Var3.g(u.a, hg6Var).getClass();
                    r6 a2 = t6.c.a(u.b);
                    int i15 = u.c;
                    int[] iArr = a2.d;
                    if (i15 < iArr.length) {
                        int i16 = iArr[i15];
                        kg6Var7 = i15;
                    }
                    i4 = 0;
                    kg6Var4 = i15;
                    es1Var = new es1(u, j5, j6, z3, z4, z5, z18, (z18 || !z || ix4Var3.a.p() || ix4Var3.a.g(ix4Var3.b.a, hg6Var).f) ? false : true, i4);
                }
            }
            i4 = i14;
            kg6Var4 = kg6Var7;
            es1Var = new es1(u, j5, j6, z3, z4, z5, z18, (z18 || !z || ix4Var3.a.p() || ix4Var3.a.g(ix4Var3.b.a, hg6Var).f) ? false : true, i4);
        }
        uk3 uk3Var5 = es1Var.a;
        long j14 = es1Var.b;
        try {
            if (es1Var.e) {
                if (this.T.e != 1) {
                    m0(4);
                }
                M(false, false, false, true);
            }
            for (gc5 gc5Var : this.a) {
                gc5Var.a.setTimeline(kg6Var3);
                cc5 cc5Var = gc5Var.c;
                if (cc5Var != null) {
                    cc5Var.setTimeline(kg6Var3);
                }
            }
            try {
                if (es1Var.g) {
                    kg6 kg6Var8 = kg6Var3;
                    if (!kg6Var8.p()) {
                        try {
                            for (se3 se3Var = this.y.i; se3Var != null; se3Var = se3Var.m) {
                                if (se3Var.g.a.equals(uk3Var5)) {
                                    se3Var.g = this.y.l(kg6Var8, se3Var.g);
                                }
                            }
                            uk3Var2 = uk3Var5;
                        } catch (Throwable th) {
                            th = th;
                            uk3Var2 = uk3Var5;
                        }
                        try {
                            j14 = V(uk3Var2, j14, y(), es1Var.d);
                            ix4 ix4Var4 = this.T;
                            uk3 uk3Var6 = uk3Var2;
                            A0(kg6Var, uk3Var6, ix4Var4.a, ix4Var4.b, !es1Var.f ? j14 : -9223372036854775807L, false);
                            if (!es1Var.g || es1Var.c != this.T.c) {
                                long j15 = es1Var.c;
                                z12 = es1Var.h;
                                if (z12) {
                                    j7 = this.T.d;
                                    j8 = j14;
                                } else {
                                    j8 = j14;
                                    j7 = j8;
                                }
                                this.T = w(uk3Var6, j8, j15, j7, z12, es1Var.i);
                            }
                            N();
                            P(kg6Var, this.T.a);
                            this.T = this.T.j(kg6Var);
                            if (!kg6Var.p()) {
                                this.h0 = null;
                            }
                            s(false);
                            this.h.h(2);
                        } catch (Throwable th2) {
                            th = th2;
                            j14 = j14;
                            kg6Var5 = kg6Var8;
                            ix4 ix4Var5 = this.T;
                            kg6 kg6Var9 = ix4Var5.a;
                            uk3 uk3Var7 = ix4Var5.b;
                            uk3 uk3Var8 = uk3Var2;
                            A0(kg6Var5, uk3Var8, kg6Var9, uk3Var7, !es1Var.f ? j14 : -9223372036854775807L, false);
                            if (!es1Var.g) {
                            }
                            long j16 = es1Var.c;
                            boolean z19 = es1Var.h;
                            this.T = w(uk3Var8, j14, j16, !z19 ? j14 : this.T.d, z19, es1Var.i);
                            N();
                            P(kg6Var5, this.T.a);
                            this.T = this.T.j(kg6Var5);
                            if (!kg6Var5.p()) {
                            }
                            s(false);
                            this.h.h(2);
                            throw th;
                        }
                    }
                } else {
                    try {
                        long[] jArr = new long[this.a.length];
                        int i17 = 0;
                        while (true) {
                            gc5VarArr = this.a;
                            if (i17 >= gc5VarArr.length) {
                                break;
                            }
                            jArr[i17] = m(this.y.j[i17], i17);
                            i17++;
                        }
                        long[] jArr2 = new long[gc5VarArr.length];
                        int i18 = 0;
                        while (true) {
                            int length = this.a.length;
                            ue3Var3 = this.y;
                            if (i18 >= length) {
                                break;
                            }
                            jArr2[i18] = m(ue3Var3.k[i18], i18);
                            i18++;
                        }
                        int x = ue3Var3.x(kg6Var3, this.i0, jArr, jArr2);
                        if ((x & 1) != 0) {
                            T(false);
                        } else if ((x & 2) != 0) {
                            f();
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        kg6Var4 = kg6Var3;
                        kg6Var5 = kg6Var4;
                        uk3Var2 = uk3Var5;
                        ix4 ix4Var52 = this.T;
                        kg6 kg6Var92 = ix4Var52.a;
                        uk3 uk3Var72 = ix4Var52.b;
                        uk3 uk3Var82 = uk3Var2;
                        A0(kg6Var5, uk3Var82, kg6Var92, uk3Var72, !es1Var.f ? j14 : -9223372036854775807L, false);
                        if (!es1Var.g || es1Var.c != this.T.c) {
                            long j162 = es1Var.c;
                            boolean z192 = es1Var.h;
                            this.T = w(uk3Var82, j14, j162, !z192 ? j14 : this.T.d, z192, es1Var.i);
                        }
                        N();
                        P(kg6Var5, this.T.a);
                        this.T = this.T.j(kg6Var5);
                        if (!kg6Var5.p()) {
                            this.h0 = null;
                        }
                        s(false);
                        this.h.h(2);
                        throw th;
                    }
                }
                uk3Var2 = uk3Var5;
                ix4 ix4Var42 = this.T;
                uk3 uk3Var62 = uk3Var2;
                A0(kg6Var, uk3Var62, ix4Var42.a, ix4Var42.b, !es1Var.f ? j14 : -9223372036854775807L, false);
                if (!es1Var.g) {
                }
                long j152 = es1Var.c;
                z12 = es1Var.h;
                if (z12) {
                }
                this.T = w(uk3Var62, j8, j152, j7, z12, es1Var.i);
                N();
                P(kg6Var, this.T.a);
                this.T = this.T.j(kg6Var);
                if (!kg6Var.p()) {
                }
                s(false);
                this.h.h(2);
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th = th5;
            kg6Var5 = kg6Var3;
        }
    }

    public final void t0(boolean z, boolean z2) {
        M(z || !this.d0, false, true, false);
        this.U.a(z2 ? 1 : 0);
        dd1 dd1Var = this.f;
        ConcurrentHashMap concurrentHashMap = dd1Var.o;
        ey4 ey4Var = this.G;
        cd1 cd1Var = (cd1) concurrentHashMap.get(ey4Var);
        if (cd1Var != null) {
            int i = cd1Var.a - 1;
            cd1Var.a = i;
            if (i == 0) {
                concurrentHashMap.remove(ey4Var);
                dd1Var.d();
            }
        }
        this.L.c(1, this.T.l);
        m0(1);
    }

    public final void u(re3 re3Var) {
        se3 se3Var;
        gs1 gs1Var;
        ue3 ue3Var = this.y;
        se3 se3Var2 = ue3Var.l;
        ed1 ed1Var = this.t;
        if (se3Var2 == null || se3Var2.a != re3Var) {
            int i = 0;
            while (true) {
                if (i >= ue3Var.q.size()) {
                    se3Var = null;
                    break;
                }
                se3Var = (se3) ue3Var.q.get(i);
                if (se3Var.a == re3Var) {
                    break;
                } else {
                    i++;
                }
            }
            if (se3Var != null) {
                wy8.p(!se3Var.e);
                float f = ed1Var.getPlaybackParameters().a;
                ix4 ix4Var = this.T;
                se3Var.f(f, ix4Var.a, ix4Var.l);
                se3 se3Var3 = ue3Var.m;
                if (se3Var3 == null || se3Var3.a != re3Var) {
                    return;
                }
                C();
                return;
            }
            return;
        }
        se3Var2.getClass();
        if (!se3Var2.e) {
            float f2 = ed1Var.getPlaybackParameters().a;
            ix4 ix4Var2 = this.T;
            se3Var2.f(f2, ix4Var2.a, ix4Var2.l);
        }
        w0(se3Var2.g.a, se3Var2.o);
        if (se3Var2 == ue3Var.i) {
            O(se3Var2.g.b, true);
            wy8.p(!y());
            j(ue3Var.d().e(), new boolean[this.a.length]);
            Y(se3Var2);
            ix4 ix4Var3 = this.T;
            uk3 uk3Var = ix4Var3.b;
            long j = se3Var2.g.b;
            gs1Var = this;
            gs1Var.T = w(uk3Var, j, ix4Var3.c, j, false, 5);
        } else {
            gs1Var = this;
        }
        gs1Var.B();
    }

    public final void u0() {
        ed1 ed1Var = this.t;
        ed1Var.b = false;
        fh3 fh3Var = (fh3) ed1Var.c;
        if (fh3Var.a) {
            fh3Var.a(fh3Var.getPositionUs());
            fh3Var.a = false;
        }
        for (gc5 gc5Var : this.a) {
            cc5 cc5Var = gc5Var.c;
            cc5 cc5Var2 = gc5Var.a;
            if (gc5.j(cc5Var2) && cc5Var2.getState() == 2) {
                cc5Var2.stop();
            }
            if (cc5Var != null && cc5Var.getState() != 0 && cc5Var.getState() == 2) {
                cc5Var.stop();
            }
        }
    }

    public final void v(jx4 jx4Var, float f, boolean z, boolean z2) {
        int i;
        if (z) {
            if (z2) {
                this.U.a(1);
            }
            this.T = this.T.g(jx4Var);
        }
        float f2 = jx4Var.a;
        se3 se3Var = this.y.i;
        while (true) {
            i = 0;
            if (se3Var == null) {
                break;
            }
            is1[] is1VarArr = (is1[]) se3Var.o.d;
            int length = is1VarArr.length;
            while (i < length) {
                is1 is1Var = is1VarArr[i];
                if (is1Var != null) {
                    is1Var.p(f2);
                }
                i++;
            }
            se3Var = se3Var.m;
        }
        gc5[] gc5VarArr = this.a;
        int length2 = gc5VarArr.length;
        while (i < length2) {
            gc5 gc5Var = gc5VarArr[i];
            float f3 = jx4Var.a;
            gc5Var.a.setPlaybackSpeed(f, f3);
            cc5 cc5Var = gc5Var.c;
            if (cc5Var != null) {
                cc5Var.setPlaybackSpeed(f, f3);
            }
            i++;
        }
    }

    public final void v0() {
        se3 se3Var = this.y.l;
        boolean z = this.a0 || (se3Var != null && se3Var.a.isLoading());
        ix4 ix4Var = this.T;
        if (z != ix4Var.g) {
            this.T = ix4Var.b(z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ix4 w(uk3 uk3Var, long j, long j2, long j3, boolean z, int i) {
        gb5 gb5Var;
        se3 se3Var;
        boolean z2;
        this.l0 = (!this.l0 && j == this.T.s && uk3Var.equals(this.T.b)) ? false : true;
        N();
        ix4 ix4Var = this.T;
        cm6 cm6Var = ix4Var.h;
        lm6 lm6Var = ix4Var.i;
        List list = ix4Var.j;
        if (this.z.l) {
            se3 se3Var2 = this.y.i;
            if (se3Var2 == null) {
                cm6Var = cm6.d;
                lm6Var = this.e;
            } else {
                cm6Var = se3Var2.n;
                lm6Var = se3Var2.o;
            }
            is1[] is1VarArr = (is1[]) lm6Var.d;
            pj2 pj2Var = new pj2(4);
            boolean z3 = false;
            for (is1 is1Var : is1VarArr) {
                if (is1Var != null) {
                    tu3 tu3Var = is1Var.i(0).m;
                    if (tu3Var == null) {
                        pj2Var.c(new tu3(new su3[0]));
                    } else {
                        pj2Var.c(tu3Var);
                        z3 = true;
                    }
                }
            }
            if (z3) {
                gb5Var = pj2Var.f();
            } else {
                qj2 qj2Var = sj2.b;
                gb5Var = gb5.e;
            }
            list = gb5Var;
            if (se3Var2 != null) {
                te3 te3Var = se3Var2.g;
                if (te3Var.d != j2) {
                    se3Var2.g = te3Var.a(j2);
                }
            }
            gc5[] gc5VarArr = this.a;
            if (!y() && (se3Var = this.y.i) != null) {
                lm6 lm6Var2 = se3Var.o;
                int i2 = 0;
                boolean z4 = false;
                while (true) {
                    if (i2 >= gc5VarArr.length) {
                        z2 = true;
                        break;
                    }
                    if (lm6Var2.d(i2)) {
                        if (gc5VarArr[i2].a.getTrackType() != 1) {
                            z2 = false;
                            break;
                        }
                        if (((fc5[]) lm6Var2.c)[i2].a != 0) {
                            z4 = true;
                        }
                    }
                    i2++;
                }
                boolean z5 = z4 && z2;
                if (z5 != this.f0) {
                    this.f0 = z5;
                    if (!z5 && this.T.p) {
                        this.h.h(2);
                    }
                }
            }
        } else if (!uk3Var.equals(ix4Var.b)) {
            cm6Var = cm6.d;
            lm6Var = this.e;
            qj2 qj2Var2 = sj2.b;
            list = gb5.e;
        }
        lm6 lm6Var3 = lm6Var;
        List list2 = list;
        cm6 cm6Var2 = cm6Var;
        if (z) {
            ds1 ds1Var = this.U;
            if (!ds1Var.d || ds1Var.e == 5) {
                ds1Var.a = true;
                ds1Var.d = true;
                ds1Var.e = i;
            } else {
                wy8.g(i == 5);
            }
        }
        ix4 ix4Var2 = this.T;
        return ix4Var2.d(uk3Var, j, j2, j3, n(ix4Var2.q), cm6Var2, lm6Var3, list2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c0 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void w0(uk3 uk3Var, lm6 lm6Var) {
        boolean z;
        int length;
        int i;
        se3 se3Var = this.y.l;
        se3Var.getClass();
        n(se3Var.d());
        if (r0(this.T.a, se3Var.g.a)) {
            long j = this.E.h;
        }
        kg6 kg6Var = this.T.a;
        float f = this.t.getPlaybackParameters().a;
        boolean z2 = this.T.l;
        is1[] is1VarArr = (is1[]) lm6Var.d;
        dd1 dd1Var = this.f;
        dd1Var.getClass();
        wj2 wj2Var = dd1Var.n;
        ey4 ey4Var = this.G;
        Integer num = (Integer) wj2Var.get(ey4Var.a);
        int intValue = (num == null || num.intValue() == -1) ? -1 : num.intValue();
        cd1 cd1Var = (cd1) dd1Var.o.get(ey4Var);
        cd1Var.getClass();
        if (intValue == -1) {
            ud3 ud3Var = kg6Var.m(kg6Var.g(uk3Var.a, dd1Var.b).c, dd1Var.a, 0L).b.b;
            if (ud3Var != null) {
                String scheme = ud3Var.a.getScheme();
                if (TextUtils.isEmpty(scheme) || dd1.q.contains(scheme)) {
                    z = true;
                    length = is1VarArr.length;
                    i = 0;
                    int i2 = 0;
                    while (true) {
                        int i3 = 13107200;
                        if (i >= length) {
                            is1 is1Var = is1VarArr[i];
                            if (is1Var != null) {
                                switch (is1Var.c().c) {
                                    case -2:
                                        i3 = 0;
                                        i2 += i3;
                                        break;
                                    case -1:
                                    case 1:
                                        i2 += i3;
                                        break;
                                    case 0:
                                        i3 = 144310272;
                                        i2 += i3;
                                        break;
                                    case 2:
                                        i3 = z ? 19660800 : 131072000;
                                        i2 += i3;
                                        break;
                                    case 3:
                                    case 5:
                                    case 6:
                                        i3 = 131072;
                                        i2 += i3;
                                        break;
                                    case 4:
                                        i3 = 26214400;
                                        i2 += i3;
                                        break;
                                    default:
                                        eu4.f();
                                        break;
                                }
                                return;
                            }
                            i++;
                        } else {
                            intValue = et6.i(i2, 13107200, 210239488);
                        }
                    }
                }
            }
            z = false;
            length = is1VarArr.length;
            i = 0;
            int i22 = 0;
            while (true) {
                int i32 = 13107200;
                if (i >= length) {
                }
                i++;
            }
        }
        cd1Var.c = intValue;
        dd1Var.d();
    }

    public final void x0(int i, int i2, List list) {
        this.U.a(1);
        il3 il3Var = this.z;
        il3Var.getClass();
        ArrayList arrayList = il3Var.c;
        wy8.g(i >= 0 && i <= i2 && i2 <= arrayList.size());
        wy8.g(list.size() == i2 - i);
        for (int i3 = i; i3 < i2; i3++) {
            ((hl3) arrayList.get(i3)).a.f((zd3) list.get(i3 - i));
        }
        t(il3Var.b(), false);
    }

    public final boolean y() {
        for (int i = 0; i < this.a.length; i++) {
            ue3 ue3Var = this.y;
            if (ue3Var.i != ue3Var.j[i]) {
                return true;
            }
        }
        return false;
    }

    public final void y0(int i, int i2, int i3, boolean z) {
        boolean z2 = z && i != -1;
        if (i == -1) {
            i3 = 2;
        } else if (i3 == 2) {
            i3 = 1;
        }
        boolean z3 = this.P;
        if (i == 0) {
            i2 = 1;
        } else if (i2 == 1) {
            i2 = z3 ? 4 : 0;
        }
        ix4 ix4Var = this.T;
        if (ix4Var.l == z2 && ix4Var.n == i2 && ix4Var.m == i3) {
            return;
        }
        this.T = ix4Var.e(i3, i2, z2);
        B0(false, false);
        ue3 ue3Var = this.y;
        for (se3 se3Var = ue3Var.i; se3Var != null; se3Var = se3Var.m) {
            for (is1 is1Var : (is1[]) se3Var.o.d) {
                if (is1Var != null) {
                    is1Var.h(z2);
                }
            }
        }
        if (!q0()) {
            u0();
            z0();
            ix4 ix4Var2 = this.T;
            if (ix4Var2.p) {
                this.T = ix4Var2.i(false);
            }
            ue3Var.r(this.i0);
            return;
        }
        int i4 = this.T.e;
        cc6 cc6Var = this.h;
        if (i4 != 3) {
            if (i4 == 2) {
                cc6Var.h(2);
            }
        } else {
            ed1 ed1Var = this.t;
            ed1Var.b = true;
            ((fh3) ed1Var.c).b();
            s0();
            cc6Var.h(2);
        }
    }

    public final boolean z(int i, uk3 uk3Var) {
        ue3 ue3Var = this.y;
        se3 se3Var = ue3Var.k[i];
        if (se3Var == null || !se3Var.g.a.equals(uk3Var)) {
            return false;
        }
        return this.a[i].g(ue3Var.k[i]);
    }

    public final void z0() {
        long j;
        float f;
        long j2;
        se3 se3Var = this.y.i;
        if (se3Var != null) {
            long o = se3Var.e ? se3Var.a.o() : -9223372036854775807L;
            if (o != -9223372036854775807L) {
                if (!se3Var.g()) {
                    this.y.s(se3Var);
                    f();
                    s(false);
                    B();
                }
                O(o, true);
                if (o != this.T.s) {
                    ix4 ix4Var = this.T;
                    this.T = w(ix4Var.b, o, ix4Var.c, o, true, 5);
                }
            } else {
                ed1 ed1Var = this.t;
                boolean y = y();
                fh3 fh3Var = (fh3) ed1Var.c;
                cc5 cc5Var = (cc5) ed1Var.e;
                if (cc5Var == null || cc5Var.isEnded() || ((y && ((cc5) ed1Var.e).getState() != 2) || (!((cc5) ed1Var.e).isReady() && (y || ((cc5) ed1Var.e).hasReadStreamToEnd())))) {
                    ed1Var.a = true;
                    if (ed1Var.b) {
                        fh3Var.b();
                    }
                } else {
                    l83 l83Var = (l83) ed1Var.f;
                    l83Var.getClass();
                    long positionUs = l83Var.getPositionUs();
                    if (ed1Var.a) {
                        if (positionUs >= fh3Var.getPositionUs()) {
                            ed1Var.a = false;
                            if (ed1Var.b) {
                                fh3Var.b();
                            }
                        } else if (fh3Var.a) {
                            fh3Var.a(fh3Var.getPositionUs());
                            fh3Var.a = false;
                        }
                    }
                    fh3Var.a(positionUs);
                    jx4 playbackParameters = l83Var.getPlaybackParameters();
                    if (!playbackParameters.equals((jx4) fh3Var.e)) {
                        fh3Var.setPlaybackParameters(playbackParameters);
                        ((gs1) ed1Var.d).h.c(16, playbackParameters).b();
                    }
                }
                long positionUs2 = ed1Var.getPositionUs();
                this.i0 = positionUs2;
                long j3 = positionUs2 - se3Var.p;
                long j4 = this.T.s;
                if (!this.v.isEmpty() && !this.T.b.c()) {
                    if (this.l0) {
                        this.l0 = false;
                    }
                    ix4 ix4Var2 = this.T;
                    ix4Var2.a.b(ix4Var2.b.a);
                    int min = Math.min(this.k0, this.v.size());
                    if (min > 0 && this.v.get(min - 1) != null) {
                        be4.c();
                        return;
                    } else {
                        if (min < this.v.size() && this.v.get(min) != null) {
                            be4.c();
                            return;
                        }
                        this.k0 = min;
                    }
                }
                if (this.t.hasSkippedSilenceSinceLastCall()) {
                    boolean z = !this.U.d;
                    ix4 ix4Var3 = this.T;
                    this.T = w(ix4Var3.b, j3, ix4Var3.c, j3, z, 6);
                } else {
                    ix4 ix4Var4 = this.T;
                    ix4Var4.s = j3;
                    ix4Var4.t = SystemClock.elapsedRealtime();
                }
            }
            this.T.q = this.y.l.d();
            ix4 ix4Var5 = this.T;
            ix4Var5.r = n(ix4Var5.q);
            ix4 ix4Var6 = this.T;
            if (ix4Var6.l && ix4Var6.e == 3 && r0(ix4Var6.a, ix4Var6.b)) {
                ix4 ix4Var7 = this.T;
                float f2 = 1.0f;
                if (ix4Var7.o.a == 1.0f) {
                    bd1 bd1Var = this.E;
                    long k = k(ix4Var7.a, ix4Var7.b.a, ix4Var7.s);
                    long j5 = this.T.r;
                    if (bd1Var.c != -9223372036854775807L) {
                        long j6 = k - j5;
                        long j7 = bd1Var.m;
                        if (j7 == -9223372036854775807L) {
                            bd1Var.m = j6;
                            bd1Var.n = 0L;
                        } else {
                            bd1Var.m = Math.max(j6, (long) ((j6 * 9.999871E-4f) + (j7 * 0.999f)));
                            bd1Var.n = (long) ((9.999871E-4f * Math.abs(j6 - r9)) + (bd1Var.n * 0.999f));
                        }
                        if (bd1Var.l != -9223372036854775807L) {
                            j = 1000;
                            if (SystemClock.elapsedRealtime() - bd1Var.l < 1000) {
                                f2 = bd1Var.k;
                            }
                        } else {
                            j = 1000;
                        }
                        bd1Var.l = SystemClock.elapsedRealtime();
                        long j8 = (bd1Var.n * 3) + bd1Var.m;
                        if (bd1Var.h > j8) {
                            float T = et6.T(j);
                            f = 1.0E-7f;
                            long[] jArr = {j8, bd1Var.e, bd1Var.h - (((long) ((bd1Var.k - 1.0f) * T)) + ((long) ((bd1Var.i - 1.0f) * T)))};
                            j2 = jArr[0];
                            for (int i = 1; i < 3; i++) {
                                long j9 = jArr[i];
                                if (j9 > j2) {
                                    j2 = j9;
                                }
                            }
                            bd1Var.h = j2;
                        } else {
                            f = 1.0E-7f;
                            j2 = et6.j(k - ((long) (Math.max(0.0f, bd1Var.k - 1.0f) / 1.0E-7f)), bd1Var.h, j8);
                            bd1Var.h = j2;
                            long j10 = bd1Var.g;
                            if (j10 != -9223372036854775807L && j2 > j10) {
                                bd1Var.h = j10;
                                j2 = j10;
                            }
                        }
                        long j11 = k - j2;
                        if (Math.abs(j11) < bd1Var.a) {
                            bd1Var.k = 1.0f;
                        } else {
                            f2 = et6.h((f * j11) + 1.0f, bd1Var.j, bd1Var.i);
                            bd1Var.k = f2;
                        }
                    }
                    if (this.t.getPlaybackParameters().a != f2) {
                        jx4 jx4Var = new jx4(f2, this.T.o.b);
                        this.h.g(16);
                        this.t.setPlaybackParameters(jx4Var);
                        v(this.T.o, this.t.getPlaybackParameters().a, false, false);
                    }
                }
            }
        }
    }
}
