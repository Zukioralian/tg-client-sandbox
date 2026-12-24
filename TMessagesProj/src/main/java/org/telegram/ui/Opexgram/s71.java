package org.telegram.ui.Opexgram;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import java.util.Objects;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public final class s71 extends bv {
    public final HashMap A;
    public sj2 B;
    public kz2 C;
    public final Uri D;
    public s81 E;
    public di F;
    public um6 G;
    public IOException H;
    public Handler I;
    public j71 J;
    public boolean K;
    public long L;
    public long M;
    public long N;
    public int O;
    public long P;
    public int Q;
    public zd3 R;
    public td3 S;
    public final boolean i;
    public final q81 j;
    public final ni3 k;
    public final wf8 l;
    public final jl1 m;
    public final kf9 n;
    public final ir5 o;
    public final short p;
    public final int q;
    public final gg r;
    public final xr4 s;
    public final zd7 t;
    public final Object u;
    public final SparseArray v;
    public final o71 w;
    public final o71 x;
    public final j53 y;
    public final ty2 z;

    static {
        ae3.a("media3.exoplayer.dash");
    }

    /* JADX WARN: Type inference failed for: r2v10, types: [o71] */
    /* JADX WARN: Type inference failed for: r2v9, types: [o71] */
    /* JADX WARN: Type inference failed for: r3v1, types: [int, short] */
    public s71(zd3 zd3Var, q81 q81Var, xr4 xr4Var, ni3 ni3Var, wf8 wf8Var, jl1 jl1Var, kf9 kf9Var, long j, long j2) {
        this.R = zd3Var;
        this.S = zd3Var.c;
        Uri uri = zd3Var.b.a;
        this.D = uri;
        this.J = null;
        this.j = q81Var;
        this.s = xr4Var;
        this.k = ni3Var;
        this.m = jl1Var;
        this.n = kf9Var;
        this.p = (short) ((int) j);
        this.q = (int) j2;
        this.l = wf8Var;
        this.o = new ir5((byte) 6);
        final byte b = 0;
        this.i = false;
        this.r = i(null);
        this.u = new Object();
        this.B = sj2.u(new kz2(uri));
        this.A = new HashMap();
        this.v = new SparseArray();
        this.y = new j53(this, (byte) 9);
        this.P = -9223372036854775807L;
        this.N = -9223372036854775807L;
        this.t = new zd7(this);
        this.z = new vg5(this, (byte) 14);
        this.w = new Runnable(this) { // from class: o71
            public final /* synthetic */ s71 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                s71 s71Var = this.b;
                switch (b2) {
                    case 0:
                        s71Var.D();
                        break;
                    default:
                        try {
                            s71Var.z(false);
                            break;
                        } catch (Exception e) {
                            s71Var.H = new IOException(e);
                        }
                }
            }
        };
        final byte b2 = 1;
        this.x = new Runnable(this) { // from class: o71
            public final /* synthetic */ s71 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                s71 s71Var = this.b;
                switch (b22) {
                    case 0:
                        s71Var.D();
                        break;
                    default:
                        try {
                            s71Var.z(false);
                            break;
                        } catch (Exception e) {
                            s71Var.H = new IOException(e);
                        }
                }
            }
        };
    }

    public static boolean v(tu4 tu4Var) {
        List list = tu4Var.c;
        for (int i = 0; i < list.size(); i++) {
            int i2 = ((u6) list.get(i)).b;
            if (i2 == 1 || i2 == 2) {
                return true;
            }
        }
        return false;
    }

    public final void A(d4 d4Var, xr4 xr4Var) {
        s81 s81Var = this.E;
        Uri parse = Uri.parse(d4Var.c);
        Map map = Collections.EMPTY_MAP;
        wy8.l(parse, "The uri must be set.");
        this.F.W(new yr4(s81Var, new y81(parse, 1, null, map, 0L, -1L, null, 1), 5, xr4Var), new p71(this), 1);
    }

    public final kz2 B() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = this.A;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            if (((Long) ((Map.Entry) it.next()).getValue()).longValue() <= elapsedRealtime) {
                it.remove();
            }
        }
        kz2 kz2Var = this.C;
        if (kz2Var != null && !hashMap.containsKey(kz2Var.b)) {
            for (int i = 0; i < this.B.size(); i++) {
                kz2 kz2Var2 = (kz2) this.B.get(i);
                if (kz2Var2.b.equals(this.C.b)) {
                    this.C = kz2Var2;
                    return kz2Var2;
                }
            }
        }
        kz2 kz2Var3 = (kz2) this.B.get(0);
        kz2Var3.getClass();
        long j = Long.MAX_VALUE;
        for (int i2 = 0; i2 < this.B.size(); i2++) {
            kz2 kz2Var4 = (kz2) this.B.get(i2);
            Long l = (Long) hashMap.get(kz2Var4.b);
            if (l == null) {
                this.C = kz2Var4;
                return kz2Var4;
            }
            if (l.longValue() < j) {
                j = l.longValue();
                kz2Var3 = kz2Var4;
            }
        }
        this.C = kz2Var3;
        return kz2Var3;
    }

    public final synchronized void C(td3 td3Var) {
        this.S = td3Var;
    }

    public final void D() {
        kz2 B;
        this.I.removeCallbacks(this.w);
        if (this.F.H()) {
            return;
        }
        if (this.F.L()) {
            this.K = true;
            return;
        }
        synchronized (this.u) {
            B = B();
        }
        Uri uri = B.a;
        this.K = false;
        Map map = Collections.EMPTY_MAP;
        wy8.l(uri, "The uri must be set.");
        yr4 yr4Var = new yr4(this.E, new y81(uri, 1, null, map, 0L, -1L, null, 1), 4, this.s);
        zd7 zd7Var = this.t;
        this.n.getClass();
        this.F.W(yr4Var, zd7Var, 3);
    }

    @Override // wk3
    public final boolean a(zd3 zd3Var) {
        ud3 ud3Var = b().b;
        ud3Var.getClass();
        ud3 ud3Var2 = zd3Var.b;
        return ud3Var2 != null && ud3Var2.a.equals(ud3Var.a) && ud3Var2.e.equals(ud3Var.e) && Objects.equals(ud3Var2.c, ud3Var.c);
    }

    @Override // wk3
    public final synchronized zd3 b() {
        return this.R;
    }

    @Override // wk3
    public final void c() {
        this.z.b();
    }

    @Override // wk3
    public final synchronized void f(zd3 zd3Var) {
        this.R = zd3Var;
        this.S = zd3Var.c;
    }

    @Override // wk3
    public final re3 g(uk3 uk3Var, di diVar, long j) {
        int intValue = ((Integer) uk3Var.a).intValue() - this.Q;
        gg i = i(uk3Var);
        gl1 gl1Var = new gl1(this.d.c, 0, uk3Var);
        int i2 = this.Q + intValue;
        j71 j71Var = this.J;
        um6 um6Var = this.G;
        long j2 = this.N;
        ey4 ey4Var = this.g;
        ey4Var.getClass();
        n71 n71Var = new n71(i2, j71Var, this.o, intValue, this.k, um6Var, this.m, gl1Var, this.n, i, j2, this.z, diVar, this.l, this.y, ey4Var);
        this.v.put(i2, n71Var);
        return n71Var;
    }

    @Override // wk3
    public final void h(re3 re3Var) {
        n71 n71Var = (n71) re3Var;
        cy4 cy4Var = n71Var.t;
        cy4Var.n = true;
        cy4Var.d.removeCallbacksAndMessages(null);
        for (ht0 ht0Var : n71Var.z) {
            ht0Var.D(n71Var);
        }
        n71Var.y = null;
        this.v.remove(n71Var.a);
    }

    @Override // bv
    public final void o(um6 um6Var) {
        this.G = um6Var;
        Looper myLooper = Looper.myLooper();
        ey4 ey4Var = this.g;
        ey4Var.getClass();
        jl1 jl1Var = this.m;
        jl1Var.g(myLooper, ey4Var);
        jl1Var.a();
        if (this.i) {
            z(false);
            return;
        }
        this.E = this.j.createDataSource();
        this.F = new di("DashMediaSource");
        this.I = et6.q(null);
        D();
    }

    @Override // bv
    public final void r() {
        this.K = false;
        this.E = null;
        di diVar = this.F;
        if (diVar != null) {
            diVar.Q(null);
            this.F = null;
        }
        C(b().c);
        this.L = 0L;
        this.M = 0L;
        synchronized (this.u) {
            this.B = sj2.u(new kz2(this.D));
            this.A.clear();
            this.C = null;
        }
        this.H = null;
        Handler handler = this.I;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.I = null;
        }
        this.N = -9223372036854775807L;
        this.O = 0;
        this.P = -9223372036854775807L;
        this.v.clear();
        ir5 ir5Var = this.o;
        ((HashMap) ir5Var.b).clear();
        ((HashMap) ir5Var.c).clear();
        ((HashMap) ir5Var.d).clear();
        this.m.release();
    }

    public final synchronized td3 u() {
        return this.S;
    }

    public final void w() {
        boolean z;
        di diVar = this.F;
        p71 p71Var = new p71(this);
        synchronized (km7.b) {
            z = km7.c;
        }
        if (z) {
            p71Var.a();
            return;
        }
        if (diVar == null) {
            diVar = new di("SntpClient");
        }
        diVar.W(new wv3((byte) 22), new vn5(p71Var, (byte) 1), 1);
    }

    public final void x(yr4 yr4Var, long j, long j2) {
        ly2 ly2Var = new ly2(yr4Var.a, yr4Var.b, j);
        y56 y56Var = yr4Var.d;
        ly2Var.d = y56Var.c;
        ly2Var.e = y56Var.d;
        ly2Var.f = j2;
        ly2Var.g = y56Var.b;
        my2 my2Var = new my2(ly2Var);
        this.n.getClass();
        this.r.l(my2Var, yr4Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void y(IOException iOException) {
        ak7.d("DashMediaSource", "Failed to resolve time offset.", iOException);
        this.N = System.currentTimeMillis() - SystemClock.elapsedRealtime();
        z(true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:85:0x0191, code lost:

        r14 = r14;
     */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x03d6  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0409  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0426  */
    /* JADX WARN: Removed duplicated region for block: B:253:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0418  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x03dd  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x03e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void z(boolean z) {
        tu4 tu4Var;
        long j;
        long j2;
        s71 s71Var;
        long j3;
        boolean z2;
        long j4;
        j71 j71Var;
        boolean z3;
        long j5;
        long j6;
        tu4 tu4Var2;
        long j7;
        int i;
        long j8;
        td3 td3Var;
        float f;
        long j9;
        float f2;
        long j10;
        SparseArray sparseArray;
        int i2;
        boolean z4;
        SparseArray sparseArray2;
        ht0[] ht0VarArr;
        o71 o71Var = this.x;
        long j11 = this.q;
        SparseArray sparseArray3 = this.v;
        boolean z5 = false;
        int i3 = 0;
        while (i3 < sparseArray3.size()) {
            int keyAt = sparseArray3.keyAt(i3);
            if (keyAt >= this.Q) {
                n71 n71Var = (n71) sparseArray3.valueAt(i3);
                j71 j71Var2 = this.J;
                int i4 = keyAt - this.Q;
                n71Var.G = j71Var2;
                n71Var.H = i4;
                cy4 cy4Var = n71Var.t;
                cy4Var.l = z5;
                cy4Var.f = j71Var2;
                Iterator it = cy4Var.e.entrySet().iterator();
                while (it.hasNext()) {
                    int i5 = i3;
                    if (((Long) ((Map.Entry) it.next()).getKey()).longValue() < cy4Var.f.h) {
                        it.remove();
                    }
                    i3 = i5;
                }
                i2 = i3;
                ht0[] ht0VarArr2 = n71Var.z;
                if (ht0VarArr2 != null) {
                    int length = ht0VarArr2.length;
                    int i6 = 0;
                    while (i6 < length) {
                        kb1 kb1Var = ht0VarArr2[i6].e;
                        ib1[] ib1VarArr = kb1Var.h;
                        try {
                            kb1Var.j = j71Var2;
                            kb1Var.k = i4;
                            long d = j71Var2.d(i4);
                            ArrayList a = kb1Var.a();
                            sparseArray2 = sparseArray3;
                            ht0VarArr = ht0VarArr2;
                            int i7 = 0;
                            while (i7 < ib1VarArr.length) {
                                try {
                                    ib1[] ib1VarArr2 = ib1VarArr;
                                    ib1VarArr2[i7] = ib1VarArr2[i7].a(d, (xc5) a.get(kb1Var.i.j(i7)));
                                    i7++;
                                    ib1VarArr = ib1VarArr2;
                                } catch (rv e) {
                                    e = e;
                                    kb1Var.l = e;
                                    i6++;
                                    sparseArray3 = sparseArray2;
                                    ht0VarArr2 = ht0VarArr;
                                }
                            }
                        } catch (rv e2) {
                            e = e2;
                            sparseArray2 = sparseArray3;
                            ht0VarArr = ht0VarArr2;
                        }
                        i6++;
                        sparseArray3 = sparseArray2;
                        ht0VarArr2 = ht0VarArr;
                    }
                    sparseArray = sparseArray3;
                    z4 = true;
                    n71Var.y.b(n71Var);
                } else {
                    sparseArray = sparseArray3;
                    z4 = true;
                }
                n71Var.I = j71Var2.b(i4).d;
                for (kq1 kq1Var : n71Var.E) {
                    Iterator it2 = n71Var.I.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            lq1 lq1Var = (lq1) it2.next();
                            if (lq1Var.a().equals(kq1Var.e.a())) {
                                kq1Var.c(lq1Var, (j71Var2.d && i4 == j71Var2.l.size() + (-1)) ? z4 : false);
                            }
                        }
                    }
                }
            } else {
                sparseArray = sparseArray3;
                i2 = i3;
            }
            i3 = i2 + 1;
            sparseArray3 = sparseArray;
            z5 = false;
        }
        int i8 = 1;
        tu4 b = this.J.b(0);
        int size = this.J.l.size() - 1;
        tu4 b2 = this.J.b(size);
        long d2 = this.J.d(size);
        long T = et6.T(et6.E(this.N));
        long d3 = this.J.d(0);
        long j12 = b.b;
        List list = b.c;
        long T2 = et6.T(j12);
        boolean v = v(b);
        int i9 = 0;
        while (true) {
            tu4Var = b;
            if (i9 >= list.size()) {
                j = 0;
                break;
            }
            u6 u6Var = (u6) list.get(i9);
            j = 0;
            List list2 = u6Var.c;
            int i10 = u6Var.b;
            boolean z6 = (i10 == i8 || i10 == 2) ? false : true;
            if ((!v || !z6) && !list2.isEmpty()) {
                t71 c = ((xc5) list2.get(0)).c();
                if (c == null || c.I(d3, T) == 0) {
                    break;
                } else {
                    T2 = Math.max(T2, c.b(c.n(d3, T)) + T2);
                }
            }
            i9++;
            i8 = 1;
            b = tu4Var;
        }
        long j13 = b2.b;
        List list3 = b2.c;
        long T3 = et6.T(j13);
        boolean v2 = v(b2);
        long j14 = Long.MAX_VALUE;
        int i11 = 0;
        while (true) {
            if (i11 >= list3.size()) {
                j2 = T2;
                s71Var = this;
                j3 = j14;
                break;
            }
            u6 u6Var2 = (u6) list3.get(i11);
            long j15 = T3;
            List list4 = u6Var2.c;
            int i12 = u6Var2.b;
            boolean z7 = (i12 == 1 || i12 == 2) ? false : true;
            if ((v2 && z7) || list4.isEmpty()) {
                j10 = T2;
            } else {
                t71 c2 = ((xc5) list4.get(0)).c();
                if (c2 == null) {
                    j3 = j15 + d2;
                    s71Var = this;
                    j2 = T2;
                    break;
                }
                long I = c2.I(d2, T);
                if (I == j) {
                    s71Var = this;
                    j2 = T2;
                    j3 = j15;
                    break;
                } else {
                    j10 = T2;
                    long n = (c2.n(d2, T) + I) - 1;
                    j14 = Math.min(j14, c2.i(n, d2) + c2.b(n) + j15);
                }
            }
            i11++;
            T3 = j15;
            T2 = j10;
        }
        if (s71Var.J.d) {
            for (int i13 = 0; i13 < list3.size(); i13++) {
                t71 c3 = ((xc5) ((u6) list3.get(i13)).c.get(0)).c();
                if (c3 != null && !c3.D()) {
                }
            }
            z2 = true;
            if (z2) {
                long j16 = s71Var.J.f;
                if (j16 != -9223372036854775807L) {
                    j4 = Math.max(j2, j3 - et6.T(j16));
                    long j17 = j3 - j4;
                    j71Var = s71Var.J;
                    if (j71Var.d) {
                        wy8.p(j71Var.a != -9223372036854775807L);
                        long T4 = (T - et6.T(s71Var.J.a)) - j4;
                        td3 td3Var2 = s71Var.b().c;
                        long i0 = et6.i0(T4);
                        j5 = -9223372036854775807L;
                        long j18 = td3Var2.c;
                        if (j18 != -9223372036854775807L) {
                            j8 = Math.min(i0, j18);
                        } else {
                            sd3 sd3Var = s71Var.J.j;
                            if (sd3Var != null) {
                                long j19 = sd3Var.c;
                                if (j19 != -9223372036854775807L) {
                                    j8 = Math.min(i0, j19);
                                }
                            }
                            j8 = i0;
                        }
                        long i02 = et6.i0(T4 - j17);
                        if (i02 < j && j8 > j) {
                            i02 = j;
                        }
                        boolean z8 = z2;
                        long j20 = s71Var.J.c;
                        if (j20 != -9223372036854775807L) {
                            i02 = Math.min(i02 + j20, i0);
                        }
                        long j21 = i02;
                        long j22 = td3Var2.b;
                        if (j22 != -9223372036854775807L) {
                            j21 = et6.j(j22, j21, i0);
                        } else {
                            sd3 sd3Var2 = s71Var.J.j;
                            if (sd3Var2 != null) {
                                long j23 = sd3Var2.b;
                                if (j23 != -9223372036854775807L) {
                                    j21 = et6.j(j23, j21, i0);
                                }
                            }
                        }
                        long j24 = j21;
                        long j25 = j24 > j8 ? j24 : j8;
                        synchronized (this) {
                            td3Var = s71Var.S;
                        }
                        long j26 = td3Var.a;
                        if (j26 == -9223372036854775807L) {
                            j71 j71Var3 = s71Var.J;
                            sd3 sd3Var3 = j71Var3.j;
                            if (sd3Var3 != null) {
                                long j27 = sd3Var3.a;
                                if (j27 != -9223372036854775807L) {
                                    j26 = j27;
                                }
                            }
                            j26 = j71Var3.g;
                            if (j26 == -9223372036854775807L) {
                                j26 = s71Var.p;
                            }
                        }
                        if (j26 < j24) {
                            j26 = j24;
                        }
                        if (j26 > j25) {
                            j26 = et6.j(et6.i0(T4 - Math.min(j11, j17 / 2)), j24, j25);
                        }
                        long j28 = j25;
                        float f3 = td3Var2.d;
                        if (f3 == -3.4028235E38f) {
                            sd3 sd3Var4 = s71Var.J.j;
                            f3 = sd3Var4 != null ? sd3Var4.d : -3.4028235E38f;
                        }
                        float f4 = td3Var2.e;
                        if (f4 == -3.4028235E38f) {
                            sd3 sd3Var5 = s71Var.J.j;
                            f4 = sd3Var5 != null ? sd3Var5.e : -3.4028235E38f;
                        }
                        if (f3 == -3.4028235E38f && f4 == -3.4028235E38f) {
                            f = f4;
                            sd3 sd3Var6 = s71Var.J.j;
                            j9 = T4;
                            z3 = z8;
                            if (sd3Var6 == null || sd3Var6.a == -9223372036854775807L) {
                                f3 = 1.0f;
                                f2 = 1.0f;
                                sd3 sd3Var7 = new sd3();
                                sd3Var7.a = j26;
                                sd3Var7.b = j24;
                                sd3Var7.c = j28;
                                sd3Var7.d = f3;
                                sd3Var7.e = f2;
                                s71Var.C(new td3(sd3Var7));
                                long i03 = et6.i0(j4) + s71Var.J.a;
                                long T5 = j9 - et6.T(s71Var.u().a);
                                long min = Math.min(j11, j17 / 2);
                                j7 = T5 >= min ? min : T5;
                                j6 = i03;
                                tu4Var2 = tu4Var;
                            }
                        } else {
                            f = f4;
                            j9 = T4;
                            z3 = z8;
                        }
                        f2 = f;
                        sd3 sd3Var72 = new sd3();
                        sd3Var72.a = j26;
                        sd3Var72.b = j24;
                        sd3Var72.c = j28;
                        sd3Var72.d = f3;
                        sd3Var72.e = f2;
                        s71Var.C(new td3(sd3Var72));
                        long i032 = et6.i0(j4) + s71Var.J.a;
                        long T52 = j9 - et6.T(s71Var.u().a);
                        long min2 = Math.min(j11, j17 / 2);
                        if (T52 >= min2) {
                        }
                        j6 = i032;
                        tu4Var2 = tu4Var;
                    } else {
                        z3 = z2;
                        j5 = -9223372036854775807L;
                        j6 = -9223372036854775807L;
                        tu4Var2 = tu4Var;
                        j7 = j;
                    }
                    long T6 = j4 - et6.T(tu4Var2.b);
                    j71 j71Var4 = s71Var.J;
                    s71Var.p(new q71(j71Var4.a, j6, s71Var.N, s71Var.Q, T6, j17, j7, j71Var4, s71Var.b(), s71Var.J.d ? s71Var.u() : null));
                    if (s71Var.i) {
                        return;
                    }
                    s71Var.I.removeCallbacks(o71Var);
                    if (z3) {
                        Handler handler = s71Var.I;
                        j71 j71Var5 = s71Var.J;
                        long E = et6.E(s71Var.N);
                        int size2 = j71Var5.l.size() - 1;
                        tu4 b3 = j71Var5.b(size2);
                        long j29 = b3.b;
                        List list5 = b3.c;
                        long T7 = et6.T(j29);
                        long d4 = j71Var5.d(size2);
                        long T8 = et6.T(E);
                        long T9 = et6.T(j71Var5.a);
                        long T10 = et6.T(j71Var5.e);
                        if (T10 == j5 || T10 >= 5000000) {
                            T10 = 5000000;
                        }
                        int i14 = 0;
                        while (i14 < list5.size()) {
                            List list6 = ((u6) list5.get(i14)).c;
                            if (list6.isEmpty()) {
                                i = i14;
                            } else {
                                i = i14;
                                t71 c4 = ((xc5) list6.get(0)).c();
                                if (c4 != null) {
                                    long o = (c4.o(d4, T8) + (T9 + T7)) - T8;
                                    if (o > j && (o < T10 - 100000 || (o > T10 && o < T10 + 100000))) {
                                        T10 = o;
                                    }
                                }
                            }
                            i14 = i + 1;
                        }
                        handler.postDelayed(o71Var, zt8.b(T10, 1000L, RoundingMode.CEILING));
                    }
                    if (s71Var.K) {
                        s71Var.D();
                        return;
                    }
                    if (z) {
                        j71 j71Var6 = s71Var.J;
                        if (j71Var6.d) {
                            long j30 = j71Var6.e;
                            if (j30 != j5) {
                                if (j30 == j) {
                                    j30 = 5000;
                                }
                                s71Var.I.postDelayed(s71Var.w, Math.max(j, (s71Var.L + j30) - SystemClock.elapsedRealtime()));
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
            j4 = j2;
            long j172 = j3 - j4;
            j71Var = s71Var.J;
            if (j71Var.d) {
            }
            long T62 = j4 - et6.T(tu4Var2.b);
            j71 j71Var42 = s71Var.J;
            s71Var.p(new q71(j71Var42.a, j6, s71Var.N, s71Var.Q, T62, j172, j7, j71Var42, s71Var.b(), s71Var.J.d ? s71Var.u() : null));
            if (s71Var.i) {
            }
        }
        z2 = false;
        if (z2) {
        }
        j4 = j2;
        long j1722 = j3 - j4;
        j71Var = s71Var.J;
        if (j71Var.d) {
        }
        long T622 = j4 - et6.T(tu4Var2.b);
        j71 j71Var422 = s71Var.J;
        s71Var.p(new q71(j71Var422.a, j6, s71Var.N, s71Var.Q, T622, j1722, j7, j71Var422, s71Var.b(), s71Var.J.d ? s71Var.u() : null));
        if (s71Var.i) {
        }
    }
}
