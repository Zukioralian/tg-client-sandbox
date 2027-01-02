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
        this.F = (short) j;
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

    public final void A0(kg6 kg6Var, uk3 uk3Var, kg6 kg6Var2, uk3 uk3Var2, long j, boolean z) throws gr1 {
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

    public final void E(int i) throws IOException, gr1 {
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

    public final void G() throws gr1 {
        t(this.z.b(), true);
    }

    public final void H(cs1 cs1Var) throws gr1 {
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

    public final void I() throws gr1 {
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

    public final void K(int i, int i2, yu5 yu5Var) throws gr1 {
        this.U.a(1);
        il3 il3Var = this.z;
        il3Var.getClass();
        wy8.g(i >= 0 && i <= i2 && i2 <= il3Var.c.size());
        il3Var.k = yu5Var;
        il3Var.f(i, i2);
        t(il3Var.b(), false);
    }

    public final void L() throws gr1 {
        float speed = this.t.getPlaybackParameters().a;
        se3 period = this.y.i;
        se3 readingPeriod = this.y.f();
        boolean changedReadPeriod = true;
        lm6 playingSelection = null;
        lm6 selection;
        while (true) {
            if (period == null || !period.e) {
                return;
            }
            selection = period.j(speed, this.T.a, this.T.l);
            if (period == this.y.i) {
                playingSelection = selection;
            }
            lm6 previousSelection = period.o;
            is1[] tracks = (is1[]) selection.d;
            boolean equivalent = ((is1[]) previousSelection.d).length == tracks.length;
            for (int i = 0; equivalent && i < tracks.length; i++) {
                equivalent = selection.c(previousSelection, i);
            }
            if (!equivalent) {
                break;
            }
            if (period == readingPeriod) {
                changedReadPeriod = false;
            }
            period = period.m;
        }
        if (changedReadPeriod) {
            se3 playingPeriod = this.y.i;
            boolean recreateStreams = (this.y.s(playingPeriod) & 1) != 0;
            boolean[] streamResetFlags = new boolean[this.a.length];
            playingSelection.getClass();
            long position = playingPeriod.a(playingSelection, this.T.s, recreateStreams, streamResetFlags);
            boolean discontinuity = this.T.e != 4 && position != this.T.s;
            ix4 previous = this.T;
            this.T = w(previous.b, position, previous.c, previous.d, discontinuity, 5);
            if (discontinuity) {
                O(position, true);
            }
            f();
            boolean[] wasEnabled = new boolean[this.a.length];
            for (int i = 0; i < this.a.length; i++) {
                gc5 holder = this.a[i];
                int before = holder.b();
                wasEnabled[i] = holder.i();
                ij5 stream = playingPeriod.c[i];
                cc5 renderer = holder.a;
                if (gc5.j(renderer)) {
                    if (stream != renderer.getStream()) {
                        holder.a(renderer, this.t);
                    } else if (streamResetFlags[i]) {
                        renderer.resetPosition(this.i0, true);
                    }
                }
                cc5 secondary = holder.c;
                if (secondary != null && gc5.j(secondary)) {
                    if (stream != secondary.getStream()) {
                        holder.a(secondary, this.t);
                    } else if (streamResetFlags[i]) {
                        secondary.resetPosition(this.i0, true);
                    }
                }
                if (before - holder.b() > 0) {
                    F(i, false);
                }
                this.g0 -= before - holder.b();
            }
            j(this.i0, wasEnabled);
            Y(playingPeriod);
        } else {
            this.y.s(period);
            if (period.e) {
                long position = Math.max(period.g.b, this.i0 - period.p);
                if (this.K) {
                    for (int i = 0; i < this.a.length; i++) {
                        if (this.y.k[i] == period && this.a[i].g(period)) {
                            f();
                            break;
                        }
                    }
                }
                period.a(selection, position, false, new boolean[period.j.length]);
            }
        }
        s(true);
        if (this.T.e != 4) {
            B();
            z0();
            this.h.h(2);
        }
    }

    public final void M(boolean resetRenderers, boolean resetPosition, boolean releaseSources, boolean resetError) {
        this.h.g(2);
        this.Q = false;
        if (this.R != null) {
            this.U.a(1);
            this.R = null;
        }
        this.m0 = null;
        B0(false, true);
        this.t.b = false;
        fh3 standaloneClock = (fh3) this.t.c;
        if (standaloneClock.a) {
            standaloneClock.a(standaloneClock.getPositionUs());
            standaloneClock.a = false;
        }
        this.i0 = 1000000000000L;
        try {
            for (int i = 0; i < this.a.length; i++) {
                g(i);
            }
            this.p0 = -9223372036854775807L;
        } catch (gr1 | RuntimeException error) {
            ak7.d("ExoPlayerImplInternal", "Disable failed.", error);
        }
        if (resetRenderers) {
            for (gc5 holder : this.a) {
                try {
                    holder.m();
                } catch (RuntimeException error) {
                    ak7.d("ExoPlayerImplInternal", "Reset failed.", error);
                }
            }
        }
        this.g0 = 0;
        uk3 periodId = this.T.b;
        long position = this.T.s;
        kg6 timeline = this.T.a;
        long requestedPosition = periodId.c() || timeline.p() || timeline.g(periodId.a, this.r).f
                ? this.T.c : this.T.s;
        boolean resetTracks = false;
        if (resetPosition) {
            this.h0 = null;
            Pair first = l(timeline);
            periodId = (uk3) first.first;
            position = ((Long) first.second).longValue();
            requestedPosition = -9223372036854775807L;
            resetTracks = !periodId.equals(this.T.b);
        }
        this.y.b();
        this.a0 = false;
        timeline = this.T.a;
        if (releaseSources && timeline instanceof my4) {
            my4 playlist = (my4) timeline;
            kg6[] children = new kg6[playlist.k.length];
            for (int i = 0; i < children.length; i++) {
                children[i] = new ly4(playlist.k[i]);
            }
            timeline = new my4(children, playlist.l, this.z.k);
            if (periodId.b != -1) {
                timeline.g(periodId.a, this.r);
                timeline.m(this.r.c, this.p, 0L);
                if (this.p.a()) {
                    periodId = new uk3(periodId.d, periodId.a);
                }
            }
        }
        ix4 previous = this.T;
        this.T = new ix4(timeline, periodId, requestedPosition, position, previous.e,
                resetError ? null : previous.f, false,
                resetTracks ? cm6.d : previous.h, resetTracks ? this.e : previous.i,
                resetTracks ? gb5.e : previous.j, periodId, previous.l, previous.m,
                previous.n, previous.o, position, 0L, position, 0L, false);
        if (releaseSources) {
            ue3 queue = this.y;
            if (!queue.q.isEmpty()) {
                ArrayList released = new ArrayList();
                for (int i = 0; i < queue.q.size(); i++) {
                    ((se3) queue.q.get(i)).i();
                }
                queue.q = released;
                queue.m = null;
                queue.p();
            }
            il3 sources = this.z;
            HashMap sourceMap = sources.g;
            for (Object value : sourceMap.values()) {
                gl3 child = (gl3) value;
                try {
                    ((bv) child.a).q(child.b);
                } catch (RuntimeException error) {
                    ak7.d("MediaSourceList", "Failed to release child source.", error);
                }
                ((bv) child.a).t(child.c);
                ((bv) child.a).s(child.c);
            }
            sourceMap.clear();
            sources.h.clear();
            sources.l = false;
        }
    }

    public final void N() {
        se3 se3Var = this.y.i;
        this.X = se3Var != null && se3Var.g.h && this.W;
    }

    public final void O(long j, boolean z) throws gr1 {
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
        for (se3 se3Var2 = this.y.i; se3Var2 != null; se3Var2 = se3Var2.m) {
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

    public final void S(long operationStartTime) {
        long interval = 1000L;
        if (!this.H && !this.P) {
            if (this.T.e != 3 || q0()) {
                interval = s0;
            }
        } else {
            if (!this.H) {
                this.O.getClass();
            }
            if (this.T.e != 3) {
                interval = s0;
            }
            for (gc5 holder : this.a) {
                cc5 renderer = holder.a;
                long duration = gc5.j(renderer)
                        ? renderer.getDurationToProgressUs(this.i0, this.j0) : Long.MAX_VALUE;
                cc5 secondary = holder.c;
                if (secondary != null && secondary.getState() != 0) {
                    duration = Math.min(duration, secondary.getDurationToProgressUs(this.i0, this.j0));
                }
                interval = Math.min(interval, et6.i0(duration));
            }
            if (this.T.m()) {
                se3 playing = this.y.i;
                se3 next = playing == null ? null : playing.m;
                if (next != null && this.i0 + et6.T(interval) * this.T.o.a >= next.e()) {
                    interval = Math.min(interval, s0);
                }
            }
        }
        this.h.a.sendEmptyMessageAtTime(2, operationStartTime + interval);
    }

    public final void T(boolean z) throws gr1 {
        uk3 uk3Var = this.y.i.g.a;
        long V = V(uk3Var, this.T.s, true, false);
        if (V != this.T.s) {
            ix4 ix4Var = this.T;
            this.T = w(uk3Var, V, ix4Var.c, ix4Var.d, z, 5);
        }
    }

    public final void U(fs1 seek) throws gr1 {
        if (this.Q) {
            if (this.R != null) {
                this.S++;
                this.U.a(1);
            }
            this.R = seek;
            return;
        }
        this.U.a(1);
        Pair resolved = Q(this.T.a, seek, true, this.b0, this.c0, this.p, this.r);
        uk3 periodId;
        long position;
        long requestedPosition;
        boolean adjusted;
        if (resolved == null) {
            Pair first = l(this.T.a);
            periodId = (uk3) first.first;
            position = ((Long) first.second).longValue();
            requestedPosition = -9223372036854775807L;
            adjusted = !this.T.a.p();
        } else {
            long contentPosition = ((Long) resolved.second).longValue();
            requestedPosition = seek.c == -9223372036854775807L ? -9223372036854775807L : contentPosition;
            periodId = this.y.u(this.T, this.T.a, resolved.first, contentPosition, true, false);
            if (periodId.c()) {
                this.T.a.g(periodId.a, this.r);
                if (this.r.e(periodId.b) == periodId.c) {
                    this.r.getClass();
                    t6 unused = t6.c;
                }
                this.r.getClass();
                t6.c.a(periodId.b).getClass();
                position = 0L;
                adjusted = true;
                requestedPosition = Math.max(requestedPosition, 0L);
            } else {
                position = contentPosition;
                adjusted = seek.c == -9223372036854775807L;
            }
        }
        try {
            if (this.T.a.p()) {
                this.h0 = seek;
            } else if (resolved == null) {
                if (this.T.e != 1) {
                    m0(4);
                }
                M(false, true, false, true);
            } else {
                long seekPosition = position;
                if (periodId.equals(this.T.b)) {
                    se3 playing = this.y.i;
                    if (playing != null && playing.e && seekPosition != 0) {
                        if (this.P && this.p.l != -9223372036854775807L) {
                            this.O.getClass();
                        }
                        seekPosition = playing.a.h(seekPosition, this.N);
                    }
                    if (et6.i0(seekPosition) == et6.i0(this.T.s) && (this.T.e == 2 || this.T.e == 3)) {
                        position = this.T.s;
                        return;
                    }
                }
                long newPosition = V(periodId, seekPosition, y(), this.T.e == 4);
                adjusted |= position != newPosition;
                position = newPosition;
                ix4 previous = this.T;
                A0(previous.a, periodId, previous.a, previous.b, requestedPosition, true);
            }
        } finally {
            this.T = w(periodId, position, requestedPosition, position, adjusted, 2);
        }
    }

    public final long V(uk3 uk3Var, long j, boolean z, boolean z2) throws gr1 {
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

    public final void W(iy4 iy4Var) throws gr1 {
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
    public final void Z(fm fmVar, boolean z) throws gr1 {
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

    public final void a0(int i) throws gr1 {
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

    public final void c(bs1 bs1Var, int i) throws gr1 {
        this.U.a(1);
        il3 il3Var = this.z;
        if (i == -1) {
            i = il3Var.c.size();
        }
        t(il3Var.a(i, bs1Var.a, bs1Var.b), false);
    }

    public final void c0(zr1 zr1Var) throws gr1 {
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

    public final void d() throws gr1 {
        for (gc5 gc5Var : this.a) {
            wk5 wk5Var = this.P ? this.O : null;
            gc5Var.a.handleMessage(18, wk5Var);
            cc5 cc5Var = gc5Var.c;
            if (cc5Var != null) {
                cc5Var.handleMessage(18, wk5Var);
            }
        }
    }

    public final void d0(bs1 bs1Var) throws gr1 {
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

    public final void e0(boolean z) throws gr1 {
        this.W = z;
        N();
        if (this.X && y()) {
            T(true);
            s(false);
        }
    }

    public final void f() throws gr1 {
        if (!this.K || !e()) {
            return;
        }
        for (gc5 holder : this.a) {
            int before = holder.b();
            if (holder.f()) {
                byte state = holder.d;
                boolean primary = state == 5 || state == 2;
                byte remainingState = state == 5 || state == 3 ? (byte) 1 : (byte) 0;
                try {
                    cc5 renderer = primary ? holder.a : holder.c;
                    renderer.getClass();
                    holder.a(renderer, this.t);
                } catch (RuntimeException error) {
                    ak7.d("RendererHolder", "Disable prewarming failed.", error);
                }
                try {
                    holder.k(primary);
                } catch (RuntimeException error) {
                    ak7.d("RendererHolder", "Reset prewarming failed.", error);
                }
                holder.d = remainingState;
            }
            this.g0 -= before - holder.b();
        }
        this.p0 = -9223372036854775807L;
    }

    public final void f0(jx4 jx4Var) throws gr1 {
        this.h.g(16);
        ed1 ed1Var = this.t;
        ed1Var.setPlaybackParameters(jx4Var);
        jx4 playbackParameters = ed1Var.getPlaybackParameters();
        v(playbackParameters, playbackParameters.a, true, true);
    }

    public final void g(int i) throws gr1 {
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

    public final void h() throws gr1, IOException {
        this.w.getClass();
        long operationStart = SystemClock.uptimeMillis();
        this.h.g(2);
        if (this.T.e == 1 || this.T.e == 4) {
            return;
        }
        if (!this.T.a.p() && this.z.l) {
            this.y.r(this.i0);
            ue3 queue = this.y;
            se3 loading = queue.l;
            if (loading == null || (!loading.g.i && loading.g()
                    && loading.g.e != -9223372036854775807L && queue.n < 100)) {
                te3 nextInfo = loading == null
                        ? queue.h(this.T.a, this.T.b, this.T.c, this.T.s, -9223372036854775807L)
                        : queue.e(this.T.a, loading, this.i0);
                if (nextInfo != null) {
                    long offset = loading == null ? 1000000000000L
                            : loading.p + loading.g.e - nextInfo.b;
                    se3 next = null;
                    for (int i = 0; i < queue.q.size(); i++) {
                        te3 cached = ((se3) queue.q.get(i)).g;
                        if ((cached.e == -9223372036854775807L || cached.e == nextInfo.e)
                                && cached.b == nextInfo.b && cached.a.equals(nextInfo.a)) {
                            next = (se3) queue.q.remove(i);
                            break;
                        }
                    }
                    if (next == null) {
                        gs1 owner = (gs1) queue.e.b;
                        owner.f.getClass();
                        di allocator = new di(owner.f, owner.G);
                        owner.o0.getClass();
                        next = new se3(owner.b, offset, owner.d, allocator, owner.z, nextInfo, owner.e);
                    } else {
                        next.g = nextInfo;
                        next.p = offset;
                    }
                    if (loading == null) {
                        queue.i = next;
                        Arrays.fill(queue.j, next);
                        Arrays.fill(queue.k, next);
                    } else if (next != loading.m) {
                        loading.b();
                        loading.m = next;
                        loading.c();
                    }
                    queue.o = null;
                    queue.l = next;
                    queue.n++;
                    queue.q();
                    if (!next.d) {
                        next.d = true;
                        next.a.q(this, nextInfo.b);
                    } else if (next.e) {
                        this.h.c(8, next.a).b();
                    }
                    if (this.y.i == next) {
                        O(nextInfo.b, true);
                    }
                    s(false);
                }
            }
            if (this.a0) {
                this.a0 = x(this.y.l);
                v0();
            } else {
                B();
            }
            queue = this.y;
            se3 prewarming = queue.c();
            if (!this.X && this.K && !this.q0 && !e() && prewarming != null
                    && prewarming == queue.d() && prewarming.m != null && prewarming.m.e) {
                se3 next = prewarming.m;
                wy8.p(next.e);
                if ((long) ((next.e() - this.i0) / this.t.getPlaybackParameters().a) <= 10000000L) {
                    for (int i = 0; i < queue.k.length; i++) {
                        queue.k[i].getClass();
                        queue.k[i] = queue.k[i].m;
                        queue.q();
                    }
                    prewarming = queue.c();
                    if (prewarming != null) {
                        lm6 selection = prewarming.o;
                        for (int i = 0; i < this.a.length; i++) {
                            gc5 holder = this.a[i];
                            if (selection.d(i) && holder.c != null && !holder.f()) {
                                wy8.p(!holder.f());
                                if (gc5.j(holder.a)) {
                                    holder.d = (byte) 4;
                                } else if (holder.c != null && holder.c.getState() != 0) {
                                    holder.d = (byte) 5;
                                } else {
                                    holder.d = holder.d == 0 ? (byte) 2 : (byte) 3;
                                }
                                i(prewarming, i, false, prewarming.e());
                            }
                        }
                        if (e()) {
                            this.p0 = prewarming.a.o();
                            if (!prewarming.g()) {
                                queue.s(prewarming);
                                s(false);
                                B();
                            }
                        }
                    }
                }
            }
            queue = this.y;
            se3 reading = queue.d();
            if (reading != null) {
                if (reading.m != null && !this.X) {
                    se3 currentReading = queue.d();
                    boolean canAdvance = currentReading.e;
                    if (canAdvance) {
                        for (gc5 holder : this.a) {
                            if (!holder.d(currentReading, holder.a) || !holder.d(currentReading, holder.c)) {
                                canAdvance = false;
                                break;
                            }
                        }
                    }
                    if (canAdvance && e() && queue.c() == queue.d()) {
                        canAdvance = false;
                    }
                    se3 next = reading.m;
                    if (canAdvance && !next.e && this.i0 < next.e()) {
                        canAdvance = false;
                    }
                    if (canAdvance && next.e) {
                        wy8.p(next.e);
                        canAdvance = (long) ((next.e() - this.i0) / this.t.getPlaybackParameters().a) <= 10000000L;
                    }
                    if (canAdvance) {
                        lm6 oldSelection = reading.o;
                        for (int i = 0; i < queue.j.length; i++) {
                            if (queue.k[i] == queue.j[i]) {
                                queue.j[i].getClass();
                                queue.k[i] = queue.j[i].m;
                            }
                            queue.j[i].getClass();
                            queue.j[i] = queue.j[i].m;
                            queue.q();
                            queue.j[i].getClass();
                        }
                        se3 newReading = queue.j[0];
                        newReading.getClass();
                        lm6 newSelection = newReading.o;
                        kg6 timeline = this.T.a;
                        A0(timeline, newReading.g.a, timeline, reading.g.a, -9223372036854775807L, false);
                        boolean discontinuity = newReading.e && ((this.K && this.p0 != -9223372036854775807L)
                                || newReading.a.o() != -9223372036854775807L);
                        boolean drainAll = false;
                        if (discontinuity) {
                            this.p0 = -9223372036854775807L;
                            boolean seamless = this.K && !this.q0;
                            if (seamless) {
                                is1[] tracks = (is1[]) newSelection.d;
                                for (int i = 0; i < this.a.length; i++) {
                                    if (newSelection.d(i) && this.a[i].a.getTrackType() != -2
                                            && !ev3.a(tracks[i].m().t, tracks[i].m().l) && !this.a[i].f()) {
                                        seamless = false;
                                        break;
                                    }
                                }
                            }
                            drainAll = !seamless;
                        }
                        if (drainAll) {
                            long endPosition = newReading.e();
                            for (gc5 holder : this.a) {
                                if (gc5.j(holder.a) && holder.d != 5 && holder.d != 2) {
                                    gc5.n(holder.a, endPosition);
                                }
                                if (holder.c != null && holder.c.getState() != 0 && holder.d != 4 && holder.d != 3) {
                                    gc5.n(holder.c, endPosition);
                                }
                            }
                            if (!newReading.g()) {
                                queue.s(newReading);
                                s(false);
                                B();
                            }
                        } else {
                            for (gc5 holder : this.a) {
                                int index = holder.b;
                                cc5 renderer = holder.c;
                                if (renderer == null || holder.d == 4 || holder.d == 3
                                        || (holder.d == 0 && gc5.j(holder.a))) {
                                    renderer = holder.a;
                                }
                                if (oldSelection.d(index) && !renderer.isCurrentStreamFinal()
                                        && (!newSelection.d(index)
                                        || !Objects.equals(((fc5[]) newSelection.c)[index], ((fc5[]) oldSelection.c)[index])
                                        || holder.a.getTrackType() == -2 || holder.f())) {
                                    gc5.n(renderer, newReading.e());
                                }
                            }
                        }
                    }
                } else if (reading.g.i || this.X) {
                    for (gc5 holder : this.a) {
                        if (holder.h(reading)) {
                            cc5 renderer = holder.c(reading);
                            renderer.getClass();
                            if (renderer.hasReadStreamToEnd()) {
                                long duration = reading.g.e;
                                long endPosition = duration == -9223372036854775807L || duration == Long.MIN_VALUE
                                        ? -9223372036854775807L : duration + reading.p;
                                renderer = holder.c(reading);
                                renderer.getClass();
                                gc5.n(renderer, endPosition);
                            }
                        }
                    }
                }
            }
            queue = this.y;
            reading = queue.d();
            if (reading != null && queue.i != reading) {
                boolean needsEnable = false;
                for (int i = 0; i < this.a.length; i++) {
                    if (!reading.h[i]) {
                        needsEnable = true;
                        break;
                    }
                }
                if (needsEnable) {
                    reading = queue.d();
                    lm6 selection = reading.o;
                    boolean allEnabled = true;
                    for (gc5 holder : this.a) {
                        int before = holder.b();
                        int result = holder.l(holder.a, reading, selection, this.t);
                        int secondaryResult = holder.l(holder.c, reading, selection, this.t);
                        if (result == 1) {
                            result = secondaryResult;
                        }
                        if ((result & 2) != 0 && this.f0) {
                            this.f0 = false;
                            if (this.T.p) {
                                this.h.h(2);
                            }
                        }
                        this.g0 -= before - holder.b();
                        allEnabled &= (result & 1) != 0;
                    }
                    if (allEnabled) {
                        for (int i = 0; i < this.a.length; i++) {
                            if (selection.d(i) && !this.a[i].h(reading)) {
                                i(reading, i, false, reading.e());
                            }
                        }
                        Y(queue.d());
                    }
                }
            }
            queue = this.y;
            boolean advanced = false;
            while (q0() && !this.X && queue.i != null && queue.i.m != null
                    && this.i0 >= queue.i.m.e()) {
                se3 next = queue.i.m;
                boolean ready = true;
                for (int i = 0; i < this.a.length; i++) {
                    if (!next.h[i]) {
                        ready = false;
                        break;
                    }
                }
                if (!ready) {
                    break;
                }
                if (advanced) {
                    D(-1);
                }
                this.q0 = false;
                se3 playing = queue.a();
                playing.getClass();
                uk3 oldId = this.T.b;
                te3 info = playing.g;
                uk3 newId = info.a;
                boolean onlyNextAdChanged = oldId.a.equals(newId.a) && oldId.b == -1
                        && newId.b == -1 && oldId.e != newId.e;
                this.T = w(newId, info.b, info.d, info.b, !onlyNextAdChanged, 0);
                N();
                z0();
                for (int i = 0; i < this.a.length; i++) {
                    gc5 holder = this.a[i];
                    if (this.K && holder.f() && playing == queue.k[i]) {
                        byte state = holder.d;
                        if (state == 4 || state == 5) {
                            holder.c.getClass();
                            if (state == 5) {
                                holder.c.handleMessage(17, holder.a);
                            } else {
                                holder.a.handleMessage(17, holder.c);
                            }
                            holder.d = holder.d == 5 ? (byte) 0 : (byte) 1;
                        } else if (state == 2) {
                            holder.d = (byte) 0;
                        } else if (state == 3) {
                            holder.d = (byte) 1;
                        }
                    }
                }
                if (this.T.e == 3) {
                    s0();
                }
                lm6 selection = queue.i.o;
                for (int i = 0; i < this.a.length; i++) {
                    if (selection.d(i)) {
                        gc5 holder = this.a[i];
                        if (gc5.j(holder.a)) {
                            holder.a.enableMayRenderStartOfStream();
                        } else if (holder.c != null && holder.c.getState() != 0) {
                            holder.c.enableMayRenderStartOfStream();
                        }
                    }
                }
                advanced = true;
            }
            this.o0.getClass();
        }
        se3 playing = this.y.i;
        if (playing == null) {
            S(operationStart);
            return;
        }
        Trace.beginSection("doSomeWork");
        z0();
        boolean renderersEnded = true;
        boolean renderersReady = true;
        boolean activeVideo = false;
        if (playing.e) {
            this.w.getClass();
            this.j0 = et6.T(SystemClock.elapsedRealtime());
            playing.a.l(this.T.s - this.s);
            for (int i = 0; i < this.a.length; i++) {
                gc5 holder = this.a[i];
                if (holder.b() == 0) {
                    F(i, false);
                    continue;
                }
                if (gc5.j(holder.a)) {
                    holder.a.render(this.i0, this.j0);
                }
                if (holder.c != null && holder.c.getState() != 0) {
                    holder.c.render(this.i0, this.j0);
                }
                renderersEnded = renderersEnded && holder.e();
                if (this.Q && holder.i() && (holder.a.getTrackType() == 2 || holder.a.getTrackType() == 4)
                        && !holder.e()) {
                    activeVideo = true;
                }
                cc5 renderer = holder.c(playing);
                boolean ready = renderer == null || renderer.hasReadStreamToEnd() || renderer.isReady() || renderer.isEnded();
                F(i, ready);
                renderersReady &= ready;
                if (!ready) {
                    E(i);
                }
            }
            if (this.Q && !activeVideo && !this.h.a.hasMessages(37)) {
                this.h.a(37).b();
            }
        } else {
            playing.a.i();
        }
        long duration = playing.g.e;
        boolean finished = renderersEnded && playing.e
                && (duration == -9223372036854775807L || duration <= this.T.s);
        if (finished && this.X) {
            this.X = false;
            int suppression = this.T.n;
            this.U.a(0);
            y0(this.L.c(this.T.e, false), suppression, 5, false);
        }
        boolean becameReady = false;
        if (finished && playing.g.i) {
            m0(4);
            u0();
        } else if (this.T.e == 2) {
            boolean shouldStart;
            if (this.g0 == 0) {
                shouldStart = A();
            } else if (!renderersReady) {
                shouldStart = false;
            } else if (!this.T.g) {
                shouldStart = true;
            } else {
                se3 loading = this.y.l;
                se3 current = this.y.i;
                long targetOffset = r0(this.T.a, current.g.a) ? this.E.h : -9223372036854775807L;
                boolean bufferedToEnd = loading.g() && loading.g.i;
                boolean pendingAd = loading.g.a.c() && !loading.e;
                shouldStart = bufferedToEnd || pendingAd;
                if (!shouldStart) {
                    long bufferedDuration = n(loading.d());
                    dd1 loadControl = this.f;
                    loadControl.getClass();
                    ud3 localConfiguration = this.T.a.m(this.T.a.g(current.g.a.a, loadControl.b).c,
                            loadControl.a, 0L).b.b;
                    boolean local = false;
                    if (localConfiguration != null) {
                        String scheme = localConfiguration.a.getScheme();
                        local = TextUtils.isEmpty(scheme) || dd1.q.contains(scheme);
                    }
                    long playoutDuration = et6.H(this.t.getPlaybackParameters().a, bufferedDuration);
                    long minimum = this.Y ? (local ? loadControl.k : loadControl.j)
                            : (local ? loadControl.i : loadControl.h);
                    if (targetOffset != -9223372036854775807L) {
                        minimum = Math.min(targetOffset / 2, minimum);
                    }
                    shouldStart = minimum <= 0 || playoutDuration >= minimum;
                    if (!shouldStart && !(local && loadControl.l)) {
                        int allocated = loadControl.b(this.G);
                        cd1 state = (cd1) loadControl.o.get(this.G);
                        state.getClass();
                        shouldStart = allocated >= state.c;
                    }
                }
            }
            if (shouldStart) {
                becameReady = true;
                m0(3);
                this.m0 = null;
                if (q0()) {
                    B0(false, false);
                    this.t.b = true;
                    ((fh3) this.t.c).b();
                    s0();
                }
            }
        }
        if (!becameReady && this.T.e == 3 && (this.g0 == 0 ? !A() : !renderersReady)) {
            B0(q0(), false);
            m0(2);
            if (this.Y) {
                for (se3 period = this.y.i; period != null; period = period.m) {
                    for (is1 track : (is1[]) period.o.d) {
                        if (track != null) {
                            track.s();
                        }
                    }
                }
                bd1 speedControl = this.E;
                if (speedControl.h != -9223372036854775807L) {
                    speedControl.h += speedControl.b;
                    if (speedControl.g != -9223372036854775807L && speedControl.h > speedControl.g) {
                        speedControl.h = speedControl.g;
                    }
                    speedControl.l = -9223372036854775807L;
                }
            }
            u0();
        }
        boolean stuck = false;
        if (this.T.e == 2) {
            for (int i = 0; i < this.a.length; i++) {
                if (this.a[i].h(playing)) {
                    E(i);
                }
            }
            stuck = !this.T.g && this.T.r < 500000L && x(this.y.l) && q0();
        }
        if (!stuck) {
            this.n0 = -9223372036854775807L;
        } else if (this.n0 == -9223372036854775807L) {
            this.w.getClass();
            this.n0 = SystemClock.elapsedRealtime();
        } else {
            this.w.getClass();
            if (SystemClock.elapsedRealtime() - this.n0 >= 4000L) {
                throw new ea6(0, 4000);
            }
        }
        boolean isPlaying = q0() && this.T.e == 3;
        boolean sleeping = this.f0 && this.e0 && isPlaying;
        if (this.T.p != sleeping) {
            this.T = this.T.i(sleeping);
        }
        this.e0 = false;
        int state = this.T.e;
        if (!sleeping && state != 4 && (isPlaying || state == 2 || (state == 3 && this.g0 != 0))) {
            S(operationStart);
        }
        Trace.endSection();
    }

    public final void h0(int i) throws gr1 {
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
        try {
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
        } catch (gr1 e) {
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
            int errorCode = 1000;
            if (e6.b == 1) {
                errorCode = e6.a ? 3001 : 3003;
            } else if (e6.b == 4) {
                errorCode = e6.a ? 3002 : 3004;
            }
            r(e6, errorCode);
        } catch (IOException e7) {
            r(e7, 2000);
        }
        D(message.what);
        return true;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public final void i(se3 se3Var, int i, boolean z, long j) throws gr1 {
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

    public final void i0(boolean z) throws gr1 {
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

    public final void j(long position, boolean[] wasEnabled) throws gr1 {
        wy8.p(!y());
        se3 reading = this.y.d();
        lm6 selection = reading.o;
        for (int i = 0; i < this.a.length; i++) {
            if (!selection.d(i)) {
                this.a[i].m();
            }
        }
        for (int i = 0; i < this.a.length; i++) {
            if (selection.d(i) && !this.a[i].h(reading)) {
                i(reading, i, wasEnabled[i], position);
            }
        }
    }

    public final void j0(wk5 wk5Var) throws gr1 {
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

    public final void k0(boolean z) throws gr1 {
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

    public final void l0(yu5 yu5Var) throws gr1 {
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

    public final void n0(su6 su6Var) throws gr1 {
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

    public final void o(int i) throws gr1 {
        ix4 ix4Var = this.T;
        y0(i, ix4Var.n, ix4Var.m, ix4Var.l);
    }

    public final void o0(Object obj, az0 az0Var) throws gr1 {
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

    public final void p() throws gr1 {
        p0(this.r0);
    }

    public final void p0(float f) throws gr1 {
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

    public final void s0() throws gr1 {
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

    public final void t(kg6 timeline, boolean sourceRefresh) throws gr1 {
        ix4 previous = this.T;
        uk3 oldPeriodId = previous.b;
        es1 update;
        if (timeline.p()) {
            uk3 emptyId = ix4.u;
            boolean changed = !emptyId.equals(oldPeriodId) || previous.s != 0;
            boolean report = changed && sourceRefresh && !previous.a.p()
                    && !previous.a.g(oldPeriodId.a, this.r).f;
            update = new es1(emptyId, 0L, -9223372036854775807L, false, true, false, changed, report, 4);
        } else {
            Object periodUid = oldPeriodId.a;
            boolean placeholder = previous.a.p() || previous.a.g(oldPeriodId.a, this.r).f;
            long oldContentPosition = oldPeriodId.c() || placeholder ? previous.c : previous.s;
            long contentPosition = oldContentPosition;
            int defaultWindow = -1;
            boolean forceBuffering = false;
            boolean endPlayback = false;
            boolean setTargetOffset = false;
            fs1 pendingSeek = this.h0;
            if (pendingSeek != null) {
                Pair resolved = Q(timeline, pendingSeek, true, this.b0, this.c0, this.p, this.r);
                if (resolved == null) {
                    endPlayback = true;
                    defaultWindow = timeline.a(this.c0);
                } else {
                    if (pendingSeek.c == -9223372036854775807L) {
                        defaultWindow = timeline.g(resolved.first, this.r).c;
                    } else {
                        periodUid = resolved.first;
                        contentPosition = ((Long) resolved.second).longValue();
                        setTargetOffset = true;
                    }
                    forceBuffering = previous.e == 4;
                }
            } else if (previous.a.p()) {
                defaultWindow = timeline.a(this.c0);
            } else if (timeline.b(periodUid) == -1) {
                defaultWindow = R(this.p, this.r, this.b0, this.c0, periodUid, previous.a, timeline);
                if (defaultWindow == -1) {
                    endPlayback = true;
                    defaultWindow = timeline.a(this.c0);
                }
            } else if (oldContentPosition == -9223372036854775807L) {
                defaultWindow = timeline.g(periodUid, this.r).c;
            } else if (placeholder) {
                previous.a.g(oldPeriodId.a, this.r);
                if (previous.a.m(this.r.c, this.p, 0L).m == previous.a.b(oldPeriodId.a)) {
                    long windowPosition = oldContentPosition + this.r.e;
                    int window = timeline.g(periodUid, this.r).c;
                    Pair resolved = timeline.i(this.p, this.r, window, windowPosition);
                    periodUid = resolved.first;
                    contentPosition = ((Long) resolved.second).longValue();
                } else if (timeline.g(periodUid, this.r).d != -9223372036854775807L) {
                    contentPosition = et6.j(contentPosition, 0L, this.r.d - 1);
                }
                setTargetOffset = true;
            }
            long requestedPosition = contentPosition;
            if (defaultWindow != -1) {
                Pair resolved = timeline.i(this.p, this.r, defaultWindow, -9223372036854775807L);
                periodUid = resolved.first;
                contentPosition = ((Long) resolved.second).longValue();
                requestedPosition = -9223372036854775807L;
            }
            uk3 periodId = this.y.u(previous, timeline, periodUid, contentPosition, this.M, placeholder);
            boolean laterCuePoint = periodId.e == -1 || (oldPeriodId.e != -1 && periodId.e >= oldPeriodId.e);
            boolean sameUid = oldPeriodId.a.equals(periodUid);
            boolean onlyNextAdChanged = sameUid && !oldPeriodId.c() && !periodId.c() && laterCuePoint;
            if (!placeholder && oldContentPosition == requestedPosition && oldPeriodId.a.equals(periodId.a)) {
                timeline.g(periodId.a, this.r);
                if (oldPeriodId.c()) {
                    this.r.g(oldPeriodId.b);
                }
                if (periodId.c()) {
                    this.r.g(periodId.b);
                }
            }
            if (onlyNextAdChanged) {
                periodId = oldPeriodId;
            }
            long position = contentPosition;
            if (periodId.c()) {
                if (periodId.equals(oldPeriodId)) {
                    position = previous.s;
                } else {
                    timeline.g(periodId.a, this.r);
                    if (periodId.c == this.r.e(periodId.b)) {
                        t6 unused = t6.c;
                    }
                    position = 0L;
                }
            } else if (sameUid && oldPeriodId.c()) {
                timeline.g(periodUid, this.r).getClass();
                r6 adGroup = t6.c.a(oldPeriodId.b);
                adGroup.getClass();
                if ((previous.c == -9223372036854775807L || previous.c < 0)
                        && adGroup.a > oldPeriodId.c && adGroup.d[oldPeriodId.c] == 2) {
                    long duration = timeline.g(periodUid, this.r).d;
                    position = duration != -9223372036854775807L
                            ? Math.min(duration - 1, contentPosition) : contentPosition;
                    requestedPosition = position;
                }
            }
            boolean changed = !periodId.equals(previous.b) || position != previous.s;
            int reason = timeline.b(previous.b.a) == -1 ? 4 : 3;
            if (periodId.a.equals(previous.b.a) && periodId.b != -1) {
                timeline.g(periodId.a, this.r).getClass();
                r6 adGroup = t6.c.a(periodId.b);
                if (periodId.c >= adGroup.d.length || adGroup.d[periodId.c] != 2) {
                    reason = 0;
                }
            }
            boolean report = changed && sourceRefresh && !previous.a.p()
                    && !previous.a.g(previous.b.a, this.r).f;
            update = new es1(periodId, position, requestedPosition, forceBuffering, endPlayback,
                    setTargetOffset, changed, report, reason);
        }
        uk3 periodId = update.a;
        long position = update.b;
        try {
            if (update.e) {
                if (this.T.e != 1) {
                    m0(4);
                }
                M(false, false, false, true);
            }
            for (gc5 holder : this.a) {
                holder.a.setTimeline(timeline);
                if (holder.c != null) {
                    holder.c.setTimeline(timeline);
                }
            }
            if (!update.g) {
                long[] readingPositions = new long[this.a.length];
                for (int i = 0; i < this.a.length; i++) {
                    readingPositions[i] = m(this.y.j[i], i);
                }
                long[] prewarmingPositions = new long[this.a.length];
                for (int i = 0; i < this.a.length; i++) {
                    prewarmingPositions[i] = m(this.y.k[i], i);
                }
                int result = this.y.x(timeline, this.i0, readingPositions, prewarmingPositions);
                if ((result & 1) != 0) {
                    T(false);
                } else if ((result & 2) != 0) {
                    f();
                }
            } else if (!timeline.p()) {
                for (se3 period = this.y.i; period != null; period = period.m) {
                    if (period.g.a.equals(periodId)) {
                        period.g = this.y.l(timeline, period.g);
                    }
                }
                position = V(periodId, position, y(), update.d);
            }
        } finally {
            ix4 current = this.T;
            A0(timeline, periodId, current.a, current.b,
                    update.f ? position : -9223372036854775807L, false);
            if (update.g || update.c != this.T.c) {
                this.T = w(periodId, position, update.c, update.h ? position : this.T.d, update.h, update.i);
            }
            N();
            P(timeline, this.T.a);
            this.T = this.T.j(timeline);
            if (!timeline.p()) {
                this.h0 = null;
            }
            s(false);
            this.h.h(2);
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

    public final void u(re3 re3Var) throws gr1 {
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

    public final void u0() throws gr1 {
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

    public final void v(jx4 jx4Var, float f, boolean z, boolean z2) throws gr1 {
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
                ds1Var.e = (byte) i;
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

    public final void x0(int i, int i2, List list) throws gr1 {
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

    public final void y0(int i, int i2, int i3, boolean z) throws gr1 {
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

    public final void z0() throws gr1 {
        se3 playing = this.y.i;
        if (playing == null) {
            return;
        }
        long discontinuity = playing.e ? playing.a.o() : -9223372036854775807L;
        if (discontinuity != -9223372036854775807L) {
            if (!playing.g()) {
                this.y.s(playing);
                f();
                s(false);
                B();
            }
            O(discontinuity, true);
            if (discontinuity != this.T.s) {
                ix4 previous = this.T;
                this.T = w(previous.b, discontinuity, previous.c, discontinuity, true, 5);
            }
        } else {
            ed1 clock = this.t;
            boolean readingAhead = y();
            fh3 standalone = (fh3) clock.c;
            cc5 renderer = (cc5) clock.e;
            if (renderer == null || renderer.isEnded() || (readingAhead && renderer.getState() != 2)
                    || (!renderer.isReady() && (readingAhead || renderer.hasReadStreamToEnd()))) {
                clock.a = true;
                if (clock.b) {
                    standalone.b();
                }
            } else {
                l83 rendererClock = (l83) clock.f;
                rendererClock.getClass();
                long rendererPosition = rendererClock.getPositionUs();
                boolean synchronize = true;
                if (clock.a) {
                    if (rendererPosition < standalone.getPositionUs()) {
                        if (standalone.a) {
                            standalone.a(standalone.getPositionUs());
                            standalone.a = false;
                        }
                        synchronize = false;
                    } else {
                        clock.a = false;
                        if (clock.b) {
                            standalone.b();
                        }
                    }
                }
                if (synchronize) {
                    standalone.a(rendererPosition);
                    jx4 parameters = rendererClock.getPlaybackParameters();
                    if (!parameters.equals((jx4) standalone.e)) {
                        standalone.setPlaybackParameters(parameters);
                        ((gs1) clock.d).h.c(16, parameters).b();
                    }
                }
            }
            this.i0 = clock.getPositionUs();
            long position = this.i0 - playing.p;
            if (!this.v.isEmpty() && !this.T.b.c()) {
                if (this.l0) {
                    this.l0 = false;
                }
                this.T.a.b(this.T.b.a);
                int index = Math.min(this.k0, this.v.size());
                if (index > 0 && this.v.get(index - 1) != null) {
                    be4.c();
                    return;
                }
                if (index < this.v.size() && this.v.get(index) != null) {
                    be4.c();
                    return;
                }
                this.k0 = index;
            }
            if (this.t.hasSkippedSilenceSinceLastCall()) {
                ix4 previous = this.T;
                this.T = w(previous.b, position, previous.c, position, !this.U.d, 6);
            } else {
                this.T.s = position;
                this.T.t = SystemClock.elapsedRealtime();
            }
        }
        this.T.q = this.y.l.d();
        this.T.r = n(this.T.q);
        ix4 current = this.T;
        if (!current.l || current.e != 3 || !r0(current.a, current.b) || current.o.a != 1.0f) {
            return;
        }
        bd1 control = this.E;
        long liveOffset = k(current.a, current.b.a, current.s);
        long bufferedDuration = this.T.r;
        float speed = 1.0f;
        if (control.c != -9223372036854775807L) {
            long possibleOffset = liveOffset - bufferedDuration;
            long previousMinimum = control.m;
            if (previousMinimum == -9223372036854775807L) {
                control.m = possibleOffset;
                control.n = 0L;
            } else {
                control.m = Math.max(possibleOffset,
                        (long) (possibleOffset * 9.999871E-4f + previousMinimum * 0.999f));
                control.n = (long) (9.999871E-4f * Math.abs(possibleOffset - control.m) + control.n * 0.999f);
            }
            if (control.l != -9223372036854775807L && SystemClock.elapsedRealtime() - control.l < 1000L) {
                speed = control.k;
            } else {
                control.l = SystemClock.elapsedRealtime();
                long safeOffset = control.m + control.n * 3;
                long targetOffset;
                if (control.h > safeOffset) {
                    float interval = et6.T(1000L);
                    long reduction = (long) ((control.k - 1.0f) * interval)
                            + (long) ((control.i - 1.0f) * interval);
                    targetOffset = Math.max(Math.max(safeOffset, control.e), control.h - reduction);
                    control.h = targetOffset;
                } else {
                    targetOffset = et6.j(liveOffset - (long) (Math.max(0.0f, control.k - 1.0f) / 1.0E-7f),
                            control.h, safeOffset);
                    control.h = targetOffset;
                    if (control.g != -9223372036854775807L && targetOffset > control.g) {
                        targetOffset = control.g;
                        control.h = targetOffset;
                    }
                }
                long error = liveOffset - targetOffset;
                if (Math.abs(error) < control.a) {
                    control.k = 1.0f;
                } else {
                    speed = et6.h(1.0E-7f * error + 1.0f, control.j, control.i);
                    control.k = speed;
                }
            }
        }
        if (this.t.getPlaybackParameters().a != speed) {
            jx4 parameters = new jx4(speed, this.T.o.b);
            this.h.g(16);
            this.t.setPlaybackParameters(parameters);
            v(this.T.o, this.t.getPlaybackParameters().a, false, false);
        }
    }
}
