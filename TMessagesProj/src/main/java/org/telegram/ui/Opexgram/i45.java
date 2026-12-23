package org.telegram.ui.Opexgram;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import java.util.Collections;
import java.util.Objects;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public final class i45 implements re3, zs1, ny2, ry2, fj5 {
    public static final Map g0;
    public static final t02 h0;
    public qe3 E;
    public hi2 F;
    public e45[] G;
    public gj5[] H;
    public h45[] I;
    public boolean J;
    public boolean K;
    public boolean L;
    public boolean M;
    public ir5 N;
    public lm5 O;
    public long P;
    public boolean Q;
    public byte R;
    public final long S = Long.MIN_VALUE;
    public boolean T;
    public boolean U;
    public boolean V;
    public boolean W;
    public int X;
    public final ArrayList Y;
    public boolean Z;
    public final Uri a;
    public long a0;
    public final s81 b;
    public long b0;
    public final jl1 c;
    public boolean c0;
    public final kf9 d;
    public int d0;
    public final gg e;
    public boolean e0;
    public final gl1 f;
    public boolean f0;
    public final k45 h;
    public final di l;
    public final String n;
    public final long p;
    public final t02 r;
    public final long s;
    public final di t;
    public final di v;
    public final az0 w;
    public final c45 x;
    public final c45 y;
    public final Handler z;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("Icy-MetaData", "1");
        g0 = Collections.unmodifiableMap(hashMap);
        s02 s02Var = new s02();
        s02Var.a = "icy";
        s02Var.s = ev3.n("application/x-icy");
        h0 = new t02(s02Var);
    }

    public i45(Uri uri, s81 s81Var, di diVar, jl1 jl1Var, gl1 gl1Var, kf9 kf9Var, gg ggVar, k45 k45Var, di diVar2, String str, int i, t02 t02Var, long j, ob5 ob5Var) {
        this.a = uri;
        this.b = s81Var;
        this.c = jl1Var;
        this.f = gl1Var;
        this.d = kf9Var;
        this.e = ggVar;
        this.h = k45Var;
        this.l = diVar2;
        this.n = str;
        this.p = i;
        this.r = t02Var;
        this.t = ob5Var != null ? new di((Object) ob5Var, (byte) 2) : new di("ProgressiveMediaPeriod");
        this.v = diVar;
        this.s = j;
        this.w = new az0();
        this.x = new c45(this, (byte) 1);
        this.y = new c45(this, (byte) 2);
        this.z = et6.q(null);
        this.I = new h45[0];
        this.H = new gj5[0];
        this.G = new e45[0];
        this.Y = new ArrayList();
        this.b0 = -9223372036854775807L;
        this.R = (byte) 1;
    }

    public final fm6 A(h45 h45Var) {
        int length = this.H.length;
        for (int i = 0; i < length; i++) {
            if (h45Var.equals(this.I[i])) {
                return this.H[i];
            }
        }
        if (this.J) {
            ak7.f("ProgressiveMediaPeriod", "Extractor added new track (id=" + h45Var.a + ") after finishing tracks.");
            return new wj1();
        }
        gj5 gj5Var = new gj5(this.l, this.c, this.f);
        e45 e45Var = new e45(gj5Var);
        gj5Var.f = this;
        int i2 = length + 1;
        h45[] h45VarArr = (h45[]) Arrays.copyOf(this.I, i2);
        h45VarArr[length] = h45Var;
        String str = et6.a;
        this.I = h45VarArr;
        gj5[] gj5VarArr = (gj5[]) Arrays.copyOf(this.H, i2);
        gj5VarArr[length] = gj5Var;
        this.H = gj5VarArr;
        e45[] e45VarArr = (e45[]) Arrays.copyOf(this.G, i2);
        e45VarArr[length] = e45Var;
        this.G = e45VarArr;
        return e45Var;
    }

    public final void B(lm5 lm5Var) {
        this.O = this.F == null ? lm5Var : new ks(-9223372036854775807L);
        this.P = lm5Var.h();
        boolean z = !this.Z && lm5Var.h() == -9223372036854775807L;
        this.Q = z;
        this.R = z ? (byte) 7 : (byte) 1;
        if (this.K) {
            this.h.v(this.P, lm5Var, z);
        } else {
            x();
        }
    }

    public final void C() {
        f45 f45Var = new f45(this, this.a, this.b, this.v, this, this.w);
        if (this.K) {
            wy8.p(v());
            long j = this.S;
            if (j == Long.MIN_VALUE) {
                j = this.P;
            }
            if (j != -9223372036854775807L && this.b0 > j) {
                this.e0 = true;
                this.b0 = -9223372036854775807L;
                return;
            }
            lm5 lm5Var = this.O;
            lm5Var.getClass();
            long j2 = lm5Var.f(this.b0).a.b;
            long j3 = this.b0;
            f45Var.h.a = j2;
            f45Var.p = j3;
            f45Var.n = true;
            f45Var.t = false;
            for (gj5 gj5Var : this.H) {
                gj5Var.t = this.b0;
            }
            this.b0 = -9223372036854775807L;
        }
        this.d0 = m();
        this.t.W(f45Var, this, this.d.m(this.R));
    }

    public final boolean D() {
        return this.U || v();
    }

    @Override // fj5
    public final void a() {
        this.z.post(this.x);
    }

    public final void b() {
        wy8.p(this.K);
        this.N.getClass();
        this.O.getClass();
    }

    @Override // ry2
    public final void c() {
        for (gj5 gj5Var : this.H) {
            gj5Var.z(true);
            dl1 dl1Var = gj5Var.h;
            if (dl1Var != null) {
                dl1Var.c(gj5Var.e);
                gj5Var.h = null;
                gj5Var.g = null;
            }
        }
        di diVar = this.v;
        xs1 xs1Var = (xs1) diVar.c;
        if (xs1Var != null) {
            xs1Var.release();
            diVar.c = null;
        }
        diVar.d = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r6v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v18, types: [dn3, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v5 */
    @Override // re3
    public final long d(is1[] is1VarArr, boolean[] zArr, ij5[] ij5VarArr, boolean[] zArr2, long j) {
        int i;
        boolean r9;
        ArrayList arrayList;
        boolean[] zArr3;
        cm6 cm6Var;
        is1 is1Var;
        is1[] is1VarArr2 = is1VarArr;
        long j2 = j;
        b();
        ir5 ir5Var = this.N;
        cm6 cm6Var2 = (cm6) ir5Var.b;
        boolean[] zArr4 = (boolean[]) ir5Var.d;
        int i2 = this.X;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            i = 1;
            if (i4 >= is1VarArr2.length) {
                r9 = false;
                break;
            }
            is1 is1Var2 = is1VarArr2[i4];
            if (is1Var2 != null && Objects.equals(cm6Var2.a(cm6Var2.b(is1Var2.c())).d[0].t, "application/x-itut-t35")) {
                r9 = true;
                break;
            }
            i4++;
        }
        int i5 = 0;
        while (true) {
            int length = is1VarArr2.length;
            arrayList = this.Y;
            if (i5 >= length) {
                break;
            }
            ij5 ij5Var = ij5VarArr[i5];
            if (ij5Var != null && (is1VarArr2[i5] == null || !zArr[i5] || (r9 != false && (ij5Var instanceof dn3)))) {
                if (ij5Var instanceof dn3) {
                    dn3 dn3Var = (dn3) ij5Var;
                    arrayList.remove(dn3Var);
                    int i6 = dn3Var.a.a;
                    wy8.p(zArr4[i6]);
                    this.X--;
                    zArr4[i6] = false;
                    int i7 = dn3Var.b.a;
                    wy8.p(zArr4[i7]);
                    this.X--;
                    zArr4[i7] = false;
                } else {
                    int i8 = ((g45) ij5Var).a;
                    wy8.p(zArr4[i8]);
                    this.X--;
                    zArr4[i8] = false;
                }
                ij5VarArr[i5] = null;
            }
            i5++;
        }
        boolean z = !this.T ? j2 == 0 || this.M : i2 != 0;
        int i9 = 0;
        boolean z2 = false;
        while (i9 < is1VarArr2.length) {
            if (ij5VarArr[i9] != null || (is1Var = is1VarArr2[i9]) == null) {
                zArr3 = zArr4;
                cm6Var = cm6Var2;
            } else {
                wy8.p(is1Var.length() == i);
wy8.p(is1Var.j(i3) == 0);
                int b = cm6Var2.b(is1Var.c());
                wy8.p(!zArr4[b]);
                boolean z3 = i != 0;
                this.X++;
                zArr4[b] = z3;
                z2 |= is1Var.m().z;
                int i10 = i3;
                g45 g45Var = new g45(this, b, is1Var.m().z);
                ij5 ij5Result = g45Var;
                if (Build.VERSION.SDK_INT >= 37 && r9 == false && ev3.m(is1Var.m().t)) {
                    int i11 = i10;
                    while (i11 < cm6Var2.a) {
                        if (dv0.e(cm6Var2.a(i11).d[i10])) {
                            wy8.p(!zArr4[i11]);
                            this.X++;
                            zArr4[i11] = z3;
                            zArr3 = zArr4;
                            cm6Var = cm6Var2;
                            ij5 dn3Var2 = new dn3(g45Var, new g45(this, i11, i10 != 0), is1Var.m());
                            arrayList.add(dn3Var2);
                            ij5Result = dn3Var2;
                            break;
                        }
                        i11++;
                        i10 = 0;
                    }
                }
                zArr3 = zArr4;
                cm6Var = cm6Var2;
                ij5VarArr[i9] = ij5Result;
                zArr2[i9] = z3;
                if (!z) {
                    gj5 gj5Var = this.H[b];
                    z = (gj5Var.o() == 0 || gj5Var.C(j2, z3)) ? false : true;
                }
            }
            i9++;
            is1VarArr2 = is1VarArr;
            zArr4 = zArr3;
            cm6Var2 = cm6Var;
            i3 = 0;
            i = 1;
        }
        if (this.V || !this.T) {
            this.V = z2;
        }
        if (this.X == 0) {
            this.c0 = false;
            this.U = false;
            this.V = false;
            di diVar = this.t;
            if (diVar.L()) {
                for (gj5 gj5Var2 : this.H) {
                    gj5Var2.e();
                }
                diVar.q();
            } else {
                boolean z4 = false;
                this.e0 = false;
                gj5[] gj5VarArr = this.H;
                int length2 = gj5VarArr.length;
                int i12 = 0;
                while (i12 < length2) {
                    gj5VarArr[i12].z(z4);
                    i12++;
                    z4 = false;
                }
            }
        } else if (z) {
            j2 = k(j2);
            for (int i13 = 0; i13 < ij5VarArr.length; i13++) {
                ij5 ij5Var2 = ij5VarArr[i13];
                if (ij5Var2 != null) {
                    zArr2[i13] = true;
                    if (ij5Var2 instanceof dn3) {
                        dn3 dn3Var3 = (dn3) ij5Var2;
                        dn3Var3.e.clear();
                        dn3Var3.h = null;
                        dn3Var3.l = -9223372036854775807L;
                        dn3Var3.n = false;
                        dn3Var3.p = false;
                        dn3Var3.d.clear();
                    }
                }
            }
        }
        this.T = true;
        return j2;
    }

    @Override // re3
    public final void e() {
        this.W = true;
    }

    @Override // zs1
    public final void endTracks() {
        this.J = true;
        this.z.post(this.x);
    }

    @Override // ny2
    public final void f(qy2 qy2Var, long j, long j2, boolean z) {
        f45 f45Var = (f45) qy2Var;
        y56 y56Var = f45Var.c;
        ly2 ly2Var = new ly2(f45Var.a, f45Var.r, j);
        ly2Var.d = y56Var.c;
        ly2Var.e = y56Var.d;
        ly2Var.f = j2;
        ly2Var.g = y56Var.b;
        my2 my2Var = new my2(ly2Var);
        this.d.getClass();
        this.e.l(my2Var, 1, -1, null, 0, null, f45Var.p, this.P);
        if (z) {
            return;
        }
        for (gj5 gj5Var : this.H) {
            gj5Var.z(false);
        }
        if (this.X > 0) {
            qe3 qe3Var = this.E;
            qe3Var.getClass();
            qe3Var.b(this);
        }
    }

    @Override // ar5
    public final long g() {
        return t();
    }

    @Override // re3
    public final long h(long j, mm5 mm5Var) {
        b();
        if (!this.O.d()) {
            return 0L;
        }
        km5 f = this.O.f(j);
        return mm5Var.a(j, f.a.a, f.b.a);
    }

    private static <T extends Throwable> void throwUnchecked(Throwable throwable) throws T {
        throw (T) throwable;
    }

    @Override // re3
    public final void i() {
        int m = this.d.m(this.R);
        di diVar = this.t;
        IOException iOException = (IOException) diVar.d;
        if (iOException != null) {
            i45.<RuntimeException>throwUnchecked(iOException);
            return;
        }
        py2 py2Var = (py2) diVar.c;
        if (py2Var != null) {
            if (m == Integer.MIN_VALUE) {
                m = py2Var.a;
            }
            IOException iOException2 = py2Var.e;
            if (iOException2 != null && py2Var.f > m) {
                i45.<RuntimeException>throwUnchecked(iOException2);
                return;
            }
        }
        if (this.e0 && !this.K) {
            i45.<RuntimeException>throwUnchecked(wr4.a("Loading finished before preparation is complete.", null));
        }
    }

    @Override // ar5
    public final boolean isLoading() {
        boolean z;
        if (this.e0 || !this.t.L()) {
            return false;
        }
        az0 az0Var = this.w;
        synchronized (az0Var) {
            z = az0Var.b;
        }
        return z;
    }

    @Override // ny2
    public final void j(qy2 qy2Var, long j, long j2) {
        f45 f45Var = (f45) qy2Var;
        if (this.P == -9223372036854775807L && this.O != null) {
            long n = n(true);
            long j3 = n == Long.MIN_VALUE ? 0L : n + 10000;
            this.P = j3;
            this.h.v(j3, this.O, this.Q);
        }
        y56 y56Var = f45Var.c;
        ly2 ly2Var = new ly2(f45Var.a, f45Var.r, j);
        ly2Var.d = y56Var.c;
        ly2Var.e = y56Var.d;
        ly2Var.f = j2;
        ly2Var.g = y56Var.b;
        my2 my2Var = new my2(ly2Var);
        this.d.getClass();
        this.e.o(my2Var, 1, -1, null, 0, null, f45Var.p, this.P);
        this.e0 = true;
        qe3 qe3Var = this.E;
        qe3Var.getClass();
        qe3Var.b(this);
    }

    @Override // re3
    public final long k(long j) {
        int i;
        ArrayList arrayList = this.Y;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            dn3 dn3Var = (dn3) obj;
            dn3Var.e.clear();
            dn3Var.h = null;
            dn3Var.l = -9223372036854775807L;
            dn3Var.n = false;
            dn3Var.p = false;
            dn3Var.d.clear();
        }
        b();
        boolean[] zArr = (boolean[]) this.N.c;
        if (!this.O.d()) {
            j = 0;
        }
        this.U = false;
        boolean z = this.a0 == j;
        this.a0 = j;
        if (v()) {
            this.b0 = j;
            return j;
        }
        byte b = this.R;
        di diVar = this.t;
        if (b != 7 && (this.e0 || diVar.L())) {
            int length = this.H.length;
            for (int i3 = 0; i3 < length; i3++) {
                gj5 gj5Var = this.H[i3];
                if (!this.G[i3].c.get()) {
                    if (this.M) {
                        gj5Var.B(gj5Var.q);
                    } else {
                        long k = gj5Var.k();
                        if (k != Long.MIN_VALUE && j <= k && (i = gj5Var.q) == 0 && z) {
                            gj5Var.B(i);
                        } else if (gj5Var.C(j, this.e0)) {
                            continue;
                        } else if (!zArr[i3] && this.L) {
                        }
                    }
                }
            }
            return j;
        }
        this.c0 = false;
        this.b0 = j;
        this.e0 = false;
        this.V = false;
        if (diVar.L()) {
            for (gj5 gj5Var2 : this.H) {
                gj5Var2.e();
            }
            diVar.q();
            return j;
        }
        diVar.d = null;
        for (gj5 gj5Var3 : this.H) {
            gj5Var3.z(false);
        }
        return j;
    }

    @Override // re3
    public final void l(long j) {
        if (this.M) {
            return;
        }
        b();
        if (v()) {
            return;
        }
        boolean[] zArr = (boolean[]) this.N.d;
        int length = this.H.length;
        for (int i = 0; i < length; i++) {
            this.H[i].d(j, zArr[i]);
        }
    }

    public final int m() {
        int i = 0;
        for (gj5 gj5Var : this.H) {
            i += gj5Var.s();
        }
        return i;
    }

    public final long n(boolean z) {
        long j = Long.MIN_VALUE;
        int i = 0;
        while (i < this.H.length) {
            if (z || ((boolean[]) this.N.d)[i]) {
                j = Math.max(j, this.H[i].l());
            }
            i++;
        }
        return j;
    }

    @Override // re3
    public final long o() {
        if (!this.W && this.V) {
            this.V = false;
            return this.a0;
        }
        if (!this.U) {
            return -9223372036854775807L;
        }
        if (!this.e0 && m() <= this.d0) {
            return -9223372036854775807L;
        }
        this.U = false;
        return this.a0;
    }

    @Override // ny2
    public final void p(qy2 qy2Var, long j, long j2, int i) {
        f45 f45Var = (f45) qy2Var;
        y56 y56Var = f45Var.c;
        ly2 ly2Var = new ly2(f45Var.a, f45Var.r, j);
        if (i != 0) {
            ly2Var.d = y56Var.c;
            ly2Var.e = y56Var.d;
            ly2Var.f = j2;
            ly2Var.g = y56Var.b;
        }
        this.e.s(new my2(ly2Var), 1, -1, null, 0, null, f45Var.p, this.P, i);
    }

    @Override // re3
    public final void q(qe3 qe3Var, long j) {
        this.E = qe3Var;
        t02 t02Var = this.r;
        if (t02Var == null) {
            this.w.e();
            C();
        } else {
            track(0, 3).format(t02Var);
            B(new lk2(-9223372036854775807L, new long[]{0}, new long[]{0}));
            endTracks();
            this.b0 = j;
        }
    }

    @Override // re3
    public final cm6 r() {
        b();
        return (cm6) this.N.b;
    }

    @Override // ar5
    public final boolean s(zy2 zy2Var) {
        if (this.e0) {
            return false;
        }
        di diVar = this.t;
        if (diVar.H() || this.c0) {
            return false;
        }
        if ((this.K || this.r != null) && this.X == 0) {
            return false;
        }
        boolean e = this.w.e();
        if (diVar.L()) {
            return e;
        }
        C();
        return true;
    }

    @Override // zs1
    public final void seekMap(lm5 lm5Var) {
        this.z.post(new y15(this, lm5Var, (byte) 14));
    }

    @Override // ar5
    public final long t() {
        long j;
        boolean z;
        b();
        if (this.e0 || this.X == 0) {
            return Long.MIN_VALUE;
        }
        if (v()) {
            return this.b0;
        }
        if (this.L) {
            int length = this.H.length;
            j = Long.MAX_VALUE;
            for (int i = 0; i < length; i++) {
                ir5 ir5Var = this.N;
                if (((boolean[]) ir5Var.c)[i] && ((boolean[]) ir5Var.d)[i]) {
                    gj5 gj5Var = this.H[i];
                    synchronized (gj5Var) {
                        z = gj5Var.z;
                    }
                    if (!z) {
                        j = Math.min(j, this.H[i].l());
                    }
                }
            }
        } else {
            j = Long.MAX_VALUE;
        }
        if (j == Long.MAX_VALUE) {
            j = n(false);
        }
        return j == Long.MIN_VALUE ? this.a0 : j;
    }

    @Override // zs1
    public final fm6 track(int i, int i2) {
        return A(new h45(i, false));
    }

    @Override // ar5
    public final void u(long j) {
        boolean z;
        if (this.X <= 0 || v()) {
            return;
        }
        boolean z2 = false;
        if (this.S != Long.MIN_VALUE) {
            b();
            boolean z3 = true;
            int i = 0;
            while (true) {
                gj5[] gj5VarArr = this.H;
                if (i >= gj5VarArr.length) {
                    break;
                }
                ir5 ir5Var = this.N;
                if (((boolean[]) ir5Var.d)[i] && (((boolean[]) ir5Var.c)[i] || !this.L)) {
                    gj5 gj5Var = gj5VarArr[i];
                    synchronized (gj5Var) {
                        z = gj5Var.x != -1;
                    }
                    z3 &= z;
                }
                i++;
            }
            z2 = z3;
        }
        if (z2) {
            this.e0 = true;
        }
    }

    public final boolean v() {
        return this.b0 != -9223372036854775807L;
    }

    @Override // ny2
    public final oy2 w(qy2 qy2Var, long j, long j2, IOException iOException, int i) {
        long min;
        oy2 oy2Var;
        lm5 lm5Var;
        f45 f45Var = (f45) qy2Var;
        y56 y56Var = f45Var.c;
        ly2 ly2Var = new ly2(f45Var.a, f45Var.r, j);
        ly2Var.d = y56Var.c;
        ly2Var.e = y56Var.d;
        ly2Var.f = j2;
        ly2Var.g = y56Var.b;
        my2 my2Var = new my2(ly2Var);
        String str = et6.a;
        this.d.getClass();
        for (Throwable th = iOException; th != null; th = th.getCause()) {
            if ((th instanceof wr4) || (th instanceof FileNotFoundException) || (th instanceof ah2) || (th instanceof sy2) || ((th instanceof v81) && ((v81) th).a == 2008)) {
                min = -9223372036854775807L;
                break;
            }
        }
        min = Math.min((i - 1) * 1000, 5000);
        if (min == -9223372036854775807L) {
            oy2Var = di.p;
        } else {
            int m = m();
            int i2 = m > this.d0 ? 1 : 0;
            if (this.Z || !((lm5Var = this.O) == null || lm5Var.h() == -9223372036854775807L)) {
                this.d0 = m;
            } else if (!this.K || D()) {
                this.U = this.K;
                this.a0 = 0L;
                this.d0 = 0;
                for (gj5 gj5Var : this.H) {
                    gj5Var.z(false);
                }
                f45Var.h.a = 0L;
                f45Var.p = 0L;
                f45Var.n = true;
                f45Var.t = false;
            } else {
                this.c0 = true;
                oy2Var = di.n;
            }
            oy2Var = new oy2(i2, min);
        }
        this.e.p(my2Var, 1, -1, null, 0, null, f45Var.p, this.P, iOException, !oy2Var.a());
        return oy2Var;
    }

    public final void x() {
        tu3 a;
        long j = this.s;
        if (this.f0 || this.K || !this.J || this.O == null) {
            return;
        }
        boolean z = false;
        for (gj5 gj5Var : this.H) {
            if (gj5Var.r() == null) {
                return;
            }
        }
        az0 az0Var = this.w;
        synchronized (az0Var) {
            az0Var.b = false;
        }
        int length = this.H.length;
        int i = -1;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            char c = 1;
            if (i2 >= length) {
                break;
            }
            t02 r = this.H[i2].r();
            r.getClass();
            int h = ev3.h(r.t);
            char c2 = h != 1 ? h != 2 ? h != 3 ? h != 4 ? (char) 0 : (char) 2 : (char) 1 : (char) 4 : (char) 3;
            if (i == 1) {
                c = 3;
            } else if (i == 2) {
                c = 4;
            } else if (i != 3) {
                c = i != 4 ? (char) 0 : (char) 2;
            }
            if (c2 > c) {
                i3 = i2;
                i = h;
            }
            i2++;
        }
        bm6[] bm6VarArr = new bm6[length];
        boolean[] zArr = new boolean[length];
        int i4 = 0;
        while (i4 < length) {
            t02 r2 = this.H[i4].r();
            r2.getClass();
            String str = r2.t;
            boolean i5 = ev3.i(str);
            boolean z2 = (i5 || ev3.m(str)) ? true : z;
            zArr[i4] = z2;
            boolean z3 = z;
            this.L |= z2;
            this.M = (j != -9223372036854775807L && length == 1 && ev3.k(str)) || z3;
            hi2 hi2Var = this.F;
            if (hi2Var != null) {
                int i6 = hi2Var.a;
                if (i5 || this.I[i4].b) {
                    tu3 tu3Var = r2.m;
                    if (tu3Var == null) {
                        su3[] su3VarArr = new su3[1];
                        su3VarArr[z3 ? 1 : 0] = hi2Var;
                        a = new tu3(su3VarArr);
                    } else {
                        su3[] su3VarArr2 = new su3[1];
                        su3VarArr2[z3 ? 1 : 0] = hi2Var;
                        a = tu3Var.a(su3VarArr2);
                    }
                    s02 a2 = r2.a();
                    a2.l = a;
                    r2 = new t02(a2);
                }
                if (i5 && r2.i == -1 && r2.j == -1 && i6 != -1) {
                    s02 a3 = r2.a();
                    a3.i = i6;
                    r2 = new t02(a3);
                }
            }
            int h2 = this.c.h(r2);
            s02 a4 = r2.a();
            a4.W = h2;
            t02 t02Var = new t02(a4);
            if (i4 != i3) {
                s02 a5 = t02Var.a();
                a5.m = Integer.toString(i3);
                t02Var = new t02(a5);
            }
            String num = Integer.toString(i4);
            t02[] t02VarArr = new t02[1];
            t02VarArr[z3 ? 1 : 0] = t02Var;
            bm6VarArr[i4] = new bm6(num, t02VarArr);
            this.H[i4].D(this.S);
            i4++;
            z = z3;
        }
        this.N = new ir5(new cm6(bm6VarArr), zArr);
        if (this.M && this.P == -9223372036854775807L) {
            this.P = j;
            this.O = new d45(this, this.O);
        }
        this.h.v(this.P, this.O, this.Q);
        this.K = true;
        qe3 qe3Var = this.E;
        qe3Var.getClass();
        qe3Var.a(this);
    }

    public final void y(int i) {
        b();
        ir5 ir5Var = this.N;
        boolean[] zArr = (boolean[]) ir5Var.e;
        if (zArr[i]) {
            return;
        }
        t02 t02Var = ((cm6) ir5Var.b).a(i).d[0];
        this.e.g(ev3.h(t02Var.t), t02Var, 0, null, this.a0);
        zArr[i] = true;
    }

    public final void z(int i) {
        b();
        if (this.c0) {
            if ((!this.L || ((boolean[]) this.N.c)[i]) && !this.H[i].t(false)) {
                this.b0 = 0L;
                this.c0 = false;
                this.U = true;
                this.a0 = 0L;
                this.d0 = 0;
                for (gj5 gj5Var : this.H) {
                    gj5Var.z(false);
                }
                qe3 qe3Var = this.E;
                qe3Var.getClass();
                qe3Var.b(this);
            }
        }
    }
}
