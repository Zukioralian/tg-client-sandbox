package org.telegram.ui.Opexgram;
import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseIntArray;
import java.util.Collections;
import java.util.Objects;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

public final class jg2 implements ny2, ry2, ar5, zs1, fj5 {
    public static final Set l0 = Collections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));
    public final ArrayList E;
    public final Map F;
    public bt0 G;
    public ig2[] H;
    public int[] I;
    public final HashSet J;
    public final SparseIntArray K;
    public hg2 L;
    public int M;
    public int N;
    public boolean O;
    public boolean P;
    public int Q;
    public t02 R;
    public t02 S;
    public boolean T;
    public cm6 U;
    public Set V;
    public int[] W;
    public int X;
    public boolean Y;
    public boolean[] Z;
    public final String a;
    public boolean[] a0;
    public final byte b;
    public long b0;
    public final zd7 c;
    public long c0;
    public final gf2 d;
    public boolean d0;
    public final di e;
    public boolean e0;
    public final t02 f;
    public boolean f0;
    public long g0;
    public final jl1 h;
    public boolean h0;
    public long i0;
    public bl1 j0;
    public if2 k0;
    public final gl1 l;
    public final kf9 n;
    public final di p;
    public final gg r;
    public final boolean s;
    public final zk t;
    public final ArrayList v;
    public final List w;
    public final gg2 x;
    public final gg2 y;
    public final Handler z;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13, types: [gg2] */
    /* JADX WARN: Type inference failed for: r2v14, types: [gg2] */
    public jg2(String str, int i, zd7 zd7Var, gf2 gf2Var, Map map, di diVar, long j, t02 t02Var, jl1 jl1Var, gl1 gl1Var, kf9 kf9Var, gg ggVar, int i2, ob5 ob5Var) {
        this.a = str;
        this.b = i;
        this.c = zd7Var;
        this.d = gf2Var;
        this.F = map;
        this.e = diVar;
        this.f = t02Var;
        this.h = jl1Var;
        this.l = gl1Var;
        this.n = kf9Var;
        this.r = ggVar;
        this.s = i2;
        this.p = ob5Var != null ? new di((Object) ob5Var, (byte) 2) : new di("Loader:HlsSampleStreamWrapper");
        zk zkVar = new zk();
        zkVar.c = null;
        final byte b = 0;
        zkVar.b = false;
        zkVar.d = null;
        this.t = zkVar;
        this.I = new int[0];
        Set set = l0;
        this.J = new HashSet(set.size());
        this.K = new SparseIntArray(set.size());
        this.H = new ig2[0];
        this.a0 = new boolean[0];
        this.Z = new boolean[0];
        ArrayList arrayList = new ArrayList();
        this.v = arrayList;
        this.w = Collections.unmodifiableList(arrayList);
        this.E = new ArrayList();
        this.x = new Runnable(this) { // from class: gg2
            public final /* synthetic */ jg2 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                jg2 jg2Var = this.b;
                switch (b2) {
                    case 0:
                        jg2Var.C();
                        break;
                    default:
                        for (ig2 ig2Var : jg2Var.H) {
                            ig2Var.D(jg2Var.g0);
                        }
                        jg2Var.O = true;
                        jg2Var.C();
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.y = new Runnable(this) { // from class: gg2
            public final /* synthetic */ jg2 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                jg2 jg2Var = this.b;
                switch (b22) {
                    case 0:
                        jg2Var.C();
                        break;
                    default:
                        for (ig2 ig2Var : jg2Var.H) {
                            ig2Var.D(jg2Var.g0);
                        }
                        jg2Var.O = true;
                        jg2Var.C();
                        break;
                }
            }
        };
        this.z = et6.q(null);
        this.b0 = j;
        this.c0 = j;
        this.g0 = Long.MIN_VALUE;
    }

    public static int A(int i) {
        if (i == 1) {
            return 2;
        }
        if (i != 2) {
            return i != 3 ? 0 : 1;
        }
        return 3;
    }

    public static wj1 n(int i, int i2) {
        ak7.f("HlsSampleStreamWrapper", "Unmapped track with id " + i + " of type " + i2);
        return new wj1();
    }

    public static t02 x(t02 t02Var, t02 t02Var2, boolean z) {
        String b;
        if (t02Var == null) {
            return t02Var2;
        }
        String str = t02Var.l;
        String str2 = t02Var2.t;
        int h = ev3.h(str2);
        if (et6.v(h, str) == 1) {
            b = et6.w(h, str);
            str2 = ev3.d(b);
        } else {
            b = ev3.b(str, str2);
        }
        t02Var2.o = t02Var.o;
        t02Var2.p = t02Var.p;
        t02Var2.q = t02Var.q;
        t02Var2.r = t02Var.r;
        s02 a = t02Var2.a();
        a.a = t02Var.a;
        a.b = t02Var.b;
        a.c = sj2.q(t02Var.c);
        a.d = t02Var.d;
        a.e = t02Var.e;
        a.f = t02Var.f;
        a.i = z ? t02Var.i : -1;
        a.j = z ? t02Var.j : -1;
        a.k = b;
        a.q = t02Var.q;
        a.o = t02Var.p;
        a.n = t02Var.o;
        a.p = t02Var.r;
        if (h == 2) {
            a.z = t02Var.A;
            a.A = t02Var.B;
            a.a(t02Var.F);
        }
        if (str2 != null) {
            a.s = ev3.n(str2);
        }
        int i = t02Var.N;
        if (i != -1 && h == 1) {
            a.M = i;
        }
        tu3 tu3Var = t02Var.m;
        if (tu3Var != null) {
            tu3 tu3Var2 = t02Var2.m;
            if (tu3Var2 != null) {
                tu3Var = tu3Var2.b(tu3Var);
            }
            a.l = tu3Var;
        }
        return new t02(a);
    }

    public final boolean B() {
        return this.c0 != -9223372036854775807L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void C() {
        int i;
        if (!this.T && this.W == null && this.O) {
            int i2 = 0;
            for (ig2 ig2Var : this.H) {
                if (ig2Var.r() == null) {
                    return;
                }
            }
            cm6 cm6Var = this.U;
            if (cm6Var != null) {
                int i3 = cm6Var.a;
                int[] iArr = new int[i3];
                this.W = iArr;
                Arrays.fill(iArr, -1);
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = 0;
                    while (true) {
                        ig2[] ig2VarArr = this.H;
                        if (i5 < ig2VarArr.length) {
                            t02 r = ig2VarArr[i5].r();
                            r.getClass();
                            t02 t02Var = this.U.a(i4).d[0];
                            String str = r.t;
                            String str2 = t02Var.t;
                            int h = ev3.h(str);
                            if (h == 3) {
                                if (Objects.equals(str, str2)) {
                                    if ((!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) || r.T == t02Var.T) {
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                                i5++;
                            } else if (h == ev3.h(str2)) {
                                break;
                            } else {
                                i5++;
                            }
                        }
                    }
                    this.W[i4] = i5;
                }
                ArrayList arrayList = this.E;
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    ((fg2) obj).c();
                }
                return;
            }
            int length = this.H.length;
            int i6 = 0;
            int i7 = -1;
            int i8 = -2;
            while (true) {
                int i9 = 1;
                if (i6 >= length) {
                    break;
                }
                t02 r2 = this.H[i6].r();
                r2.getClass();
                String str3 = r2.t;
                if (ev3.m(str3)) {
                    i9 = 2;
                } else if (!ev3.i(str3)) {
                    i9 = ev3.l(str3) ? 3 : -2;
                }
                if (A(i9) > A(i8)) {
                    i7 = i6;
                    i8 = i9;
                } else if (i9 == i8 && i7 != -1) {
                    i7 = -1;
                }
                i6++;
            }
            bm6 bm6Var = this.d.i;
            int i10 = bm6Var.a;
            this.X = -1;
            this.W = new int[length];
            for (int i11 = 0; i11 < length; i11++) {
                this.W[i11] = i11;
            }
            bm6[] bm6VarArr = new bm6[length];
            int i12 = 0;
            while (i12 < length) {
                t02 r3 = this.H[i12].r();
                r3.getClass();
                t02 t02Var2 = this.f;
                String str4 = this.a;
                if (i12 == i7) {
                    t02[] t02VarArr = new t02[i10];
                    for (int i13 = i2; i13 < i10; i13++) {
                        t02 t02Var3 = bm6Var.d[i13];
                        if (i8 == 1 && t02Var2 != null) {
                            t02Var3 = t02Var3.d(t02Var2);
                        }
                        t02VarArr[i13] = i10 == 1 ? r3.d(t02Var3) : x(t02Var3, r3, true);
                    }
                    bm6VarArr[i12] = new bm6(str4, t02VarArr);
                    this.X = i12;
                    i = 0;
                } else {
                    if (i8 != 2 || !ev3.i(r3.t)) {
                        t02Var2 = null;
                    }
                    StringBuilder l = yz4.l(str4, ":muxed:");
                    l.append(i12 < i7 ? i12 : i12 - 1);
                    String sb = l.toString();
                    i = 0;
                    s02 a = x(t02Var2, r3, false).a();
                    a.m = str4;
                    bm6VarArr[i12] = new bm6(sb, new t02(a));
                }
                i12++;
                i2 = i;
            }
            int i14 = i2;
            this.U = v(bm6VarArr);
            wy8.p(this.V == null ? 1 : i14);
            this.V = Collections.EMPTY_SET;
            this.P = true;
            this.c.t();
        }
    }

    public final void D() {
        this.p.b();
        gf2 gf2Var = this.d;
        rv rvVar = gf2Var.o;
        if (rvVar != null) {
            throw rvVar;
        }
        Uri uri = gf2Var.p;
        if (uri == null || !uri.equals(gf2Var.q)) {
            return;
        }
        gf2Var.g.k(gf2Var.p);
    }

    public final void E(bm6[] bm6VarArr, int... iArr) {
        this.U = v(bm6VarArr);
        this.V = new HashSet();
        for (int i : iArr) {
            this.V.add(this.U.a(i));
        }
        this.X = 0;
        this.z.post(new m72(this.c, (byte) 15));
        this.P = true;
    }

    public final void F() {
        for (ig2 ig2Var : this.H) {
            ig2Var.z(this.d0);
        }
        this.d0 = false;
    }

    public final boolean G(long j, boolean z) {
        if2 if2Var;
        int i;
        boolean C;
        this.b0 = j;
        if (B()) {
            this.c0 = j;
            return true;
        }
        boolean z2 = this.d.r;
        ArrayList arrayList = this.v;
        if (z2) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if2Var = (if2) arrayList.get(i2);
                if (if2Var.h == j) {
                    break;
                }
            }
        }
        if2Var = null;
        if (this.O && !z && !arrayList.isEmpty()) {
            int length = this.H.length;
            for (i = 0; i < length; i++) {
                ig2 ig2Var = this.H[i];
                if (if2Var != null) {
                    C = ig2Var.B(if2Var.e(i));
                } else {
                    long g = g();
                    C = ig2Var.C(j, g == Long.MIN_VALUE || j < g);
                }
                i = (C || (!this.a0[i] && this.Y)) ? i + 1 : 0;
            }
            return false;
        }
        this.c0 = j;
        this.f0 = false;
        arrayList.clear();
        di diVar = this.p;
        if (!diVar.L()) {
            diVar.d = null;
            F();
            return true;
        }
        if (this.O) {
            for (ig2 ig2Var2 : this.H) {
                ig2Var2.e();
            }
        }
        diVar.q();
        return true;
    }

    @Override // fj5
    public final void a() {
        this.z.post(this.x);
    }

    public final void b() {
        wy8.p(this.P);
        this.U.getClass();
        this.V.getClass();
    }

    @Override // ry2
    public final void c() {
        for (ig2 ig2Var : this.H) {
            ig2Var.z(true);
            dl1 dl1Var = ig2Var.h;
            if (dl1Var != null) {
                dl1Var.c(ig2Var.e);
                ig2Var.h = null;
                ig2Var.g = null;
            }
        }
    }

    @Override // zs1
    public final void endTracks() {
        this.h0 = true;
        this.z.post(this.y);
    }

    @Override // ny2
    public final void f(qy2 qy2Var, long j, long j2, boolean z) {
        bt0 bt0Var = (bt0) qy2Var;
        this.G = null;
        ly2 ly2Var = new ly2(bt0Var.a, bt0Var.b, j);
        y56 y56Var = bt0Var.n;
        ly2Var.d = y56Var.c;
        ly2Var.e = y56Var.d;
        ly2Var.f = j2;
        ly2Var.g = y56Var.b;
        my2 my2Var = new my2(ly2Var);
        this.n.getClass();
        this.r.l(my2Var, bt0Var.c, this.b, bt0Var.d, bt0Var.e, bt0Var.f, bt0Var.h, bt0Var.l);
        if (z) {
            return;
        }
        if (B() || this.Q == 0) {
            F();
        }
        if (this.Q > 0) {
            this.c.b(this);
        }
    }

    @Override // ar5
    public final long g() {
        if (B()) {
            return this.c0;
        }
        if (this.f0) {
            return Long.MIN_VALUE;
        }
        return z().l;
    }

    @Override // ar5
    public final boolean isLoading() {
        return this.p.L();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ny2
    public final void j(qy2 qy2Var, long j, long j2) {
        bt0 bt0Var = (bt0) qy2Var;
        this.G = null;
        if (bt0Var instanceof cf2) {
            cf2 cf2Var = (cf2) bt0Var;
            byte[] bArr = cf2Var.p;
            gf2 gf2Var = this.d;
            gf2Var.n = bArr;
            w72 w72Var = gf2Var.k;
            Uri uri = cf2Var.b.a;
            byte[] bArr2 = cf2Var.s;
            bArr2.getClass();
            s32 s32Var = (s32) w72Var.b;
            uri.getClass();
        }
        ly2 ly2Var = new ly2(bt0Var.a, bt0Var.b, j);
        y56 y56Var = bt0Var.n;
        ly2Var.d = y56Var.c;
        ly2Var.e = y56Var.d;
        ly2Var.f = j2;
        ly2Var.g = y56Var.b;
        my2 my2Var = new my2(ly2Var);
        this.n.getClass();
        this.r.o(my2Var, bt0Var.c, this.b, bt0Var.d, bt0Var.e, bt0Var.f, bt0Var.h, bt0Var.l);
        if (this.P) {
            this.c.b(this);
            return;
        }
        yy2 yy2Var = new yy2();
        yy2Var.a = this.b0;
        s(new zy2(yy2Var));
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0031, code lost:

        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m(int i) {
        int i2 = i;
        while (true) {
            ArrayList arrayList = this.v;
            if (i2 >= arrayList.size()) {
                if2 if2Var = (if2) arrayList.get(i);
                for (int i3 = 0; i3 < this.H.length; i3++) {
                    if (this.H[i3].o() <= if2Var.e(i3)) {
                    }
                }
                return true;
            }
            if (((if2) arrayList.get(i2)).X) {
                break;
            }
            i2++;
        }
    }

    @Override // ny2
    public final void p(qy2 qy2Var, long j, long j2, int i) {
        bt0 bt0Var = (bt0) qy2Var;
        ly2 ly2Var = new ly2(bt0Var.a, bt0Var.b, j);
        if (i != 0) {
            y56 y56Var = bt0Var.n;
            ly2Var.d = y56Var.c;
            ly2Var.e = y56Var.d;
            ly2Var.f = j2;
            ly2Var.g = y56Var.b;
        }
        this.r.s(new my2(ly2Var), bt0Var.c, this.b, bt0Var.d, bt0Var.e, bt0Var.f, bt0Var.h, bt0Var.l, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0574  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0454  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x048a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x049d  */
    @Override // ar5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean s(zy2 zy2Var) {
        long max;
        long j;
        List list;
        long j2;
        int a;
        zy2 zy2Var2;
        s32 s32Var;
        long j3;
        gf2 gf2Var;
        boolean z;
        Uri b;
        long j4;
        gf2 gf2Var2;
        if2 if2Var;
        long j5;
        zk zkVar;
        boolean z2;
        byte[] bArr;
        di diVar;
        boolean z3;
        byte[] bArr2;
        s81 s81Var;
        pf2 pf2Var;
        ey4 ey4Var;
        y81 y81Var;
        s81 s81Var2;
        boolean z4;
        li2 li2Var;
        sr4 sr4Var;
        n50 n50Var;
        qg6 qg6Var;
        byte[] bArr3;
        s81 s81Var3;
        String str;
        kc1 kc1Var;
        ff2 f;
        boolean z5;
        bt0 bt0Var;
        boolean z6;
        long j6;
        kc1 kc1Var2;
        if (!this.f0) {
            di diVar2 = this.p;
            if (!diVar2.L() && !diVar2.H()) {
                if (B()) {
                    List list2 = Collections.EMPTY_LIST;
                    max = this.c0;
                    for (ig2 ig2Var : this.H) {
                        ig2Var.t = this.c0;
                    }
                    list = list2;
                    j = max;
                } else {
                    if2 z7 = z();
                    boolean z8 = z7.T;
                    long j7 = z7.h;
                    if (z8 && z7.f()) {
                        long j8 = z7.W;
                        max = j8 != -9223372036854775807L ? j7 + j8 : -9223372036854775807L;
                    } else {
                        max = Math.max(this.b0, j7);
                    }
                    long j9 = this.b0;
                    boolean z9 = this.O;
                    List list3 = this.w;
                    if (z9) {
                        for (ig2 ig2Var2 : this.H) {
                            j9 = Math.max(j9, ig2Var2.m());
                        }
                    }
                    j = j9;
                    list = list3;
                }
                zk zkVar2 = this.t;
                zkVar2.c = null;
                zkVar2.b = false;
                zkVar2.d = null;
                boolean z10 = this.P || !list.isEmpty();
                gf2 gf2Var3 = this.d;
                s32 s32Var2 = (s32) gf2Var3.k.b;
                eg2[] eg2VarArr = gf2Var3.e;
                lc1 lc1Var = gf2Var3.g;
                if2 if2Var2 = list.isEmpty() ? null : (if2) is8.b(list);
                if (if2Var2 == null) {
                    j2 = -9223372036854775807L;
                    a = -1;
                    s32Var = s32Var2;
                    zy2Var2 = zy2Var;
                } else {
                    j2 = -9223372036854775807L;
                    a = gf2Var3.i.a(if2Var2.d);
                    zy2Var2 = zy2Var;
                    s32Var = s32Var2;
                }
                long j10 = zy2Var2.a;
                long j11 = max - j10;
                long j12 = gf2Var3.t;
                long j13 = j12 != j2 ? j12 - j10 : j2;
                if (if2Var2 == null || gf2Var3.r) {
                    j3 = j13;
                    gf2Var = gf2Var3;
                } else {
                    gf2Var = gf2Var3;
                    j3 = j13;
                    long j14 = if2Var2.l - if2Var2.h;
                    j11 = Math.max(0L, j11 - j14);
                    if (j3 != j2) {
                        j3 = Math.max(0L, j3 - j14);
                    }
                }
                k83[] b2 = gf2Var.b(if2Var2, max);
                if (a != -1) {
                    is1 is1Var = gf2Var.s;
                    if (is1Var.a(is1Var.t(a), SystemClock.elapsedRealtime())) {
                        z = true;
                        long j15 = max;
                        if2 if2Var3 = if2Var2;
                        gf2Var.s.b(j10, j11, j3, list, b2);
                        int l = gf2Var.s.l();
                        boolean z11 = a == l;
                        b = eg2VarArr[l].b();
                        hf2 hf2Var = gf2Var.h;
                        String str2 = (hf2Var == null && hf2Var.k) ? eg2VarArr[l].d : null;
                        if (lc1Var.h(b)) {
                            zkVar2.d = b;
                            gf2Var.q = b;
                            diVar = diVar2;
                            zkVar = zkVar2;
                        } else {
                            sf2 b3 = lc1Var.b(b, true);
                            b3.getClass();
                            long j16 = b3.h;
                            gf2Var.r = b3.c;
                            gf2Var.t = b3.o ? j2 : (j16 + b3.u) - lc1Var.H;
                            long j17 = j16 - lc1Var.H;
                            s32 s32Var3 = s32Var;
                            gf2 gf2Var4 = gf2Var;
                            Pair e = gf2Var4.e(if2Var3, z11, b3, j17, j15);
                            boolean z12 = z;
                            long longValue = ((Long) e.first).longValue();
                            int intValue = ((Integer) e.second).intValue();
                            if (!z11 || z12 || if2Var3 == null) {
                                j4 = j17;
                            } else {
                                j4 = j17;
                                if (longValue < b3.k || ((f = gf2.f(b3, longValue, intValue)) != null && j4 + f.a.e < j)) {
                                    b = eg2VarArr[a].b();
                                    b3 = lc1Var.b(b, true);
                                    b3.getClass();
                                    long j18 = b3.h - lc1Var.H;
                                    Pair e2 = gf2Var4.e(if2Var3, false, b3, j18, j15);
                                    if2Var = if2Var3;
                                    long longValue2 = ((Long) e2.first).longValue();
                                    intValue = ((Integer) e2.second).intValue();
                                    l = a;
                                    j4 = j18;
                                    gf2Var2 = gf2Var4;
                                    longValue = longValue2;
                                    String str3 = b3.a;
                                    boolean z13 = b3.c;
                                    j5 = b3.k;
                                    sj2 sj2Var = b3.r;
                                    if (l != a && a != -1) {
                                        Uri b4 = eg2VarArr[a].b();
                                        kc1Var = (kc1) lc1Var.d.get(b4);
                                        if (kc1Var != null) {
                                            HashMap hashMap = kc1Var.b;
                                            wy8.p(hashMap.containsKey(b4));
                                            jc1 jc1Var = (jc1) hashMap.get(b4);
                                            jc1Var.getClass();
                                            jc1Var.s = false;
                                        }
                                    }
                                    if (longValue >= j5) {
                                        gf2Var2.o = new rv();
                                        diVar = diVar2;
                                        zkVar = zkVar2;
                                    } else {
                                        ff2 f2 = gf2.f(b3, longValue, intValue);
                                        if (f2 == null) {
                                            zkVar = zkVar2;
                                            if (!b3.o) {
                                                zkVar.d = b;
                                                gf2Var2.q = b;
                                            } else if (z10 || sj2Var.isEmpty()) {
                                                zkVar.b = true;
                                            } else {
                                                f2 = new ff2((qf2) is8.b(sj2Var), (j5 + sj2Var.size()) - 1, -1);
                                            }
                                            diVar = diVar2;
                                        } else {
                                            zkVar = zkVar2;
                                        }
                                        boolean z14 = f2.d;
                                        qf2 qf2Var = f2.a;
                                        gf2Var2.q = null;
                                        SystemClock.elapsedRealtime();
                                        pf2 pf2Var2 = qf2Var.b;
                                        long j19 = qf2Var.e;
                                        Uri d = (pf2Var2 == null || (str = pf2Var2.h) == null) ? null : k39.d(str3, str);
                                        cf2 g = gf2Var2.g(d, true, l);
                                        zkVar.c = g;
                                        if (g == null) {
                                            String str4 = qf2Var.h;
                                            Uri d2 = str4 == null ? null : k39.d(str3, str4);
                                            cf2 g2 = gf2Var2.g(d2, false, l);
                                            zkVar.c = g2;
                                            if (g2 == null) {
                                                boolean z15 = qf2Var instanceof nf2 ? ((nf2) qf2Var).s || (f2.c == 0 && z13) : z13;
                                                if (if2Var == null) {
                                                    AtomicInteger atomicInteger = if2.Y;
                                                } else if (!b.equals(if2Var.t) || !if2Var.T) {
                                                    long j20 = j4 + j19;
                                                    if (!z15 || j20 < j15) {
                                                        z2 = true;
                                                        if (z2 || !z14) {
                                                            hc1 hc1Var = gf2Var2.a;
                                                            s81 s81Var4 = gf2Var2.b;
                                                            t02 t02Var = gf2Var2.f[l];
                                                            List list4 = gf2Var2.j;
                                                            int n = gf2Var2.s.n();
                                                            Object q = gf2Var2.s.q();
                                                            boolean z16 = gf2Var2.m;
                                                            j95 j95Var = gf2Var2.d;
                                                            bArr = d2 != null ? null : (byte[]) s32Var3.get(d2);
                                                            byte[] bArr4 = d != null ? null : (byte[]) s32Var3.get(d);
                                                            ey4 ey4Var2 = gf2Var2.l;
                                                            AtomicInteger atomicInteger2 = if2.Y;
                                                            Map map = Collections.EMPTY_MAP;
                                                            Uri d3 = k39.d(str3, qf2Var.a);
                                                            diVar = diVar2;
                                                            long j21 = qf2Var.n;
                                                            long j22 = qf2Var.p;
                                                            int i = !z14 ? 8 : 0;
                                                            wy8.l(d3, "The uri must be set.");
                                                            y81 y81Var2 = new y81(d3, 1, null, map, j21, j22, null, i);
                                                            z3 = bArr == null;
                                                            if (z3) {
                                                                bArr2 = null;
                                                            } else {
                                                                String str5 = qf2Var.l;
                                                                str5.getClass();
                                                                bArr2 = if2.d(str5);
                                                            }
                                                            if (bArr == null) {
                                                                bArr2.getClass();
                                                                s81Var = new h7(s81Var4, bArr, bArr2);
                                                            } else {
                                                                s81Var = s81Var4;
                                                            }
                                                            pf2Var = qf2Var.b;
                                                            if (pf2Var == null) {
                                                                boolean z17 = bArr4 != null;
                                                                if (z17) {
                                                                    String str6 = pf2Var.l;
                                                                    str6.getClass();
                                                                    bArr3 = if2.d(str6);
                                                                } else {
                                                                    bArr3 = null;
                                                                }
                                                                boolean z18 = z17;
                                                                Uri d4 = k39.d(str3, pf2Var.a);
                                                                ey4Var = ey4Var2;
                                                                long j23 = pf2Var.n;
                                                                long j24 = pf2Var.p;
                                                                wy8.l(d4, "The uri must be set.");
                                                                y81 y81Var3 = new y81(d4, 1, null, map, j23, j24, null, 0);
                                                                if (bArr4 != null) {
                                                                    bArr3.getClass();
                                                                    s81Var3 = new h7(s81Var4, bArr4, bArr3);
                                                                } else {
                                                                    s81Var3 = s81Var4;
                                                                }
                                                                s81Var2 = s81Var3;
                                                                z4 = z18;
                                                                y81Var = y81Var3;
                                                            } else {
                                                                ey4Var = ey4Var2;
                                                                y81Var = null;
                                                                s81Var2 = null;
                                                                z4 = false;
                                                            }
                                                            long j25 = j4 + j19;
                                                            long j26 = j25 + qf2Var.c;
                                                            int i2 = b3.j + qf2Var.d;
                                                            if (if2Var == null) {
                                                                y81 y81Var4 = if2Var.y;
                                                                boolean z19 = y81Var == y81Var4 || (y81Var != null && y81Var4 != null && y81Var.a.equals(y81Var4.a) && y81Var.e == y81Var4.e);
                                                                boolean z20 = b.equals(if2Var.t) && if2Var.T;
                                                                li2Var = if2Var.K;
                                                                sr4Var = if2Var.L;
                                                                n50Var = (z19 && z20 && !if2Var.V && if2Var.s == i2) ? if2Var.O : null;
                                                            } else {
                                                                li2Var = new li2(null);
                                                                sr4Var = new sr4(10);
                                                                n50Var = null;
                                                            }
                                                            li2 li2Var2 = li2Var;
                                                            sr4 sr4Var2 = sr4Var;
                                                            long j27 = f2.b;
                                                            int i3 = f2.c;
                                                            boolean z21 = !z14;
                                                            boolean z22 = qf2Var.r;
                                                            SparseArray sparseArray = (SparseArray) j95Var.b;
                                                            qg6Var = (qg6) sparseArray.get(i2);
                                                            if (qg6Var == null) {
                                                                qg6Var = new qg6(9223372036854775806L);
                                                                sparseArray.put(i2, qg6Var);
                                                            }
                                                            zkVar.c = new if2(hc1Var, s81Var, y81Var2, t02Var, z3, s81Var2, y81Var, z4, b, list4, n, q, j25, j26, j27, i3, z21, i2, z22, z16, qg6Var, qf2Var.f, n50Var, li2Var2, sr4Var2, z2, z15, ey4Var, str2);
                                                        }
                                                    }
                                                }
                                                z2 = false;
                                                if (z2) {
                                                }
                                                hc1 hc1Var2 = gf2Var2.a;
                                                s81 s81Var42 = gf2Var2.b;
                                                t02 t02Var2 = gf2Var2.f[l];
                                                List list42 = gf2Var2.j;
                                                int n2 = gf2Var2.s.n();
                                                Object q2 = gf2Var2.s.q();
                                                boolean z162 = gf2Var2.m;
                                                j95 j95Var2 = gf2Var2.d;
                                                if (d2 != null) {
                                                }
                                                if (d != null) {
                                                }
                                                ey4 ey4Var22 = gf2Var2.l;
                                                AtomicInteger atomicInteger22 = if2.Y;
                                                Map map2 = Collections.EMPTY_MAP;
                                                Uri d32 = k39.d(str3, qf2Var.a);
                                                diVar = diVar2;
                                                long j212 = qf2Var.n;
                                                long j222 = qf2Var.p;
                                                if (!z14) {
                                                }
                                                wy8.l(d32, "The uri must be set.");
                                                y81 y81Var22 = new y81(d32, 1, null, map2, j212, j222, null, i);
                                                if (bArr == null) {
                                                }
                                                if (z3) {
                                                }
                                                if (bArr == null) {
                                                }
                                                pf2Var = qf2Var.b;
                                                if (pf2Var == null) {
                                                }
                                                long j252 = j4 + j19;
                                                long j262 = j252 + qf2Var.c;
                                                int i22 = b3.j + qf2Var.d;
                                                if (if2Var == null) {
                                                }
                                                li2 li2Var22 = li2Var;
                                                sr4 sr4Var22 = sr4Var;
                                                long j272 = f2.b;
                                                int i32 = f2.c;
                                                boolean z212 = !z14;
                                                boolean z222 = qf2Var.r;
                                                SparseArray sparseArray2 = (SparseArray) j95Var2.b;
                                                qg6Var = (qg6) sparseArray2.get(i22);
                                                if (qg6Var == null) {
                                                }
                                                zkVar.c = new if2(hc1Var2, s81Var, y81Var22, t02Var2, z3, s81Var2, y81Var, z4, b, list42, n2, q2, j252, j262, j272, i32, z212, i22, z222, z162, qg6Var, qf2Var.f, n50Var, li2Var22, sr4Var22, z2, z15, ey4Var, str2);
                                            }
                                        }
                                        diVar = diVar2;
                                    }
                                }
                            }
                            if2Var = if2Var3;
                            gf2Var2 = gf2Var4;
                            String str32 = b3.a;
                            boolean z132 = b3.c;
                            j5 = b3.k;
                            sj2 sj2Var2 = b3.r;
                            if (l != a) {
                                Uri b42 = eg2VarArr[a].b();
                                kc1Var = (kc1) lc1Var.d.get(b42);
                                if (kc1Var != null) {
                                }
                            }
                            if (longValue >= j5) {
                            }
                        }
                        z5 = zkVar.b;
                        bt0Var = (bt0) zkVar.c;
                        Uri uri = (Uri) zkVar.d;
                        if (bt0Var != null) {
                            long j28 = this.g0;
                            if (j28 != Long.MIN_VALUE && bt0Var.h >= j28) {
                                z6 = true;
                                if (z5) {
                                    j6 = -9223372036854775807L;
                                } else {
                                    if (!z6) {
                                        if (bt0Var == null) {
                                            if (uri == null || (kc1Var2 = (kc1) ((jf2) this.c.a).b.d.get(uri)) == null) {
                                                return false;
                                            }
                                            kc1Var2.e(uri, true);
                                            return false;
                                        }
                                        if (bt0Var instanceof if2) {
                                            if2 if2Var4 = (if2) bt0Var;
                                            ArrayList arrayList = this.v;
                                            if (!arrayList.isEmpty()) {
                                                if (!z().f()) {
                                                    y(arrayList.size() - 1);
                                                }
                                                if (if2Var4.v && if2Var4.X) {
                                                    int size = arrayList.size() - 1;
                                                    while (true) {
                                                        if (size < 0) {
                                                            break;
                                                        }
                                                        long j29 = ((if2) arrayList.get(size)).h;
                                                        long j30 = if2Var4.h;
                                                        if (j29 < j30) {
                                                            break;
                                                        }
                                                        if (j29 == j30 && m(size)) {
                                                            y(size);
                                                            if2Var4.X = false;
                                                            break;
                                                        }
                                                        size--;
                                                    }
                                                }
                                            }
                                            this.k0 = if2Var4;
                                            this.R = if2Var4.d;
                                            this.c0 = j2;
                                            arrayList.add(if2Var4);
                                            pj2 p = sj2.p();
                                            for (ig2 ig2Var3 : this.H) {
                                                p.c(Integer.valueOf(ig2Var3.s()));
                                            }
                                            gb5 f3 = p.f();
                                            if2Var4.P = this;
                                            if2Var4.U = f3;
                                            for (ig2 ig2Var4 : this.H) {
                                                ig2Var4.getClass();
                                                ig2Var4.F = if2Var4.r;
                                                if (if2Var4.X) {
                                                    ig2Var4.J = true;
                                                }
                                            }
                                        }
                                        this.G = bt0Var;
                                        diVar.W(bt0Var, this, this.n.m(bt0Var.c));
                                        return true;
                                    }
                                    j6 = j2;
                                }
                                this.c0 = j6;
                                this.f0 = true;
                                return true;
                            }
                        }
                        z6 = false;
                        if (z5) {
                        }
                        this.c0 = j6;
                        this.f0 = true;
                        return true;
                    }
                }
                z = false;
                long j152 = max;
                if2 if2Var32 = if2Var2;
                gf2Var.s.b(j10, j11, j3, list, b2);
                int l2 = gf2Var.s.l();
                if (a == l2) {
                }
                b = eg2VarArr[l2].b();
                hf2 hf2Var2 = gf2Var.h;
                if (hf2Var2 == null) {
                }
                if (lc1Var.h(b)) {
                }
                z5 = zkVar.b;
                bt0Var = (bt0) zkVar.c;
                Uri uri2 = (Uri) zkVar.d;
                if (bt0Var != null) {
                }
                z6 = false;
                if (z5) {
                }
                this.c0 = j6;
                this.f0 = true;
                return true;
            }
        }
        return false;
    }

    @Override // ar5
    public final long t() {
        if (this.f0) {
            return Long.MIN_VALUE;
        }
        if (B()) {
            return this.c0;
        }
        long j = this.b0;
        if2 z = z();
        if (!z.T) {
            ArrayList arrayList = this.v;
            z = arrayList.size() > 1 ? (if2) w80.i(2, arrayList) : null;
        }
        if (z != null) {
            j = Math.max(j, z.l);
        }
        if (this.O) {
            for (ig2 ig2Var : this.H) {
                j = Math.max(j, ig2Var.l());
            }
        }
        return j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [ig2[]] */
    /* JADX WARN: Type inference failed for: r1v1, types: [ig2[]] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [fm6] */
    /* JADX WARN: Type inference failed for: r5v4, types: [gj5, ig2] */
    /* JADX WARN: Type inference failed for: r5v6, types: [wj1] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    @Override // zs1
    public final fm6 track(int i, int i2) {
        Integer valueOf = Integer.valueOf(i2);
        Set set = l0;
        boolean contains = set.contains(valueOf);
        HashSet hashSet = this.J;
        SparseIntArray sparseIntArray = this.K;
        ig2 r5 = null;
        r5 = 0;
        if (contains) {
            wy8.g(set.contains(Integer.valueOf(i2)));
            int i3 = sparseIntArray.get(i2, -1);
            if (i3 != -1) {
                if (hashSet.add(Integer.valueOf(i2))) {
                    this.I[i3] = i;
                }
                r5 = this.I[i3] == i ? this.H[i3] : n(i, i2);
            }
        } else {
            int i4 = 0;
            while (true) {
                ig2[] r1 = this.H;
                if (i4 >= r1.length) {
                    break;
                }
                if (this.I[i4] == i) {
                    r5 = r1[i4];
                    break;
                }
                i4++;
            }
        }
        if (r5 == 0) {
            if (this.h0) {
                return n(i, i2);
            }
            int length = this.H.length;
            boolean z = i2 == 1 || i2 == 2;
            r5 = new ig2(this.e, this.h, this.l, this.F);
            r5.t = this.b0;
            if (z) {
                r5.L = this.j0;
                r5.C = true;
            }
            long j = this.i0;
            if (r5.I != j) {
                r5.I = j;
                r5.C = true;
            }
            if (this.k0 != null) {
                r5.F = r6.r;
            }
            r5.f = this;
            int i5 = length + 1;
            int[] copyOf = Arrays.copyOf(this.I, i5);
            this.I = copyOf;
            copyOf[length] = i;
            ig2[] ig2VarArr = this.H;
            String str = et6.a;
            ig2[] copyOf2 = Arrays.copyOf(ig2VarArr, ig2VarArr.length + 1);
            copyOf2[ig2VarArr.length] = r5;
            this.H = (ig2[]) copyOf2;
            boolean[] copyOf3 = Arrays.copyOf(this.a0, i5);
            this.a0 = copyOf3;
            copyOf3[length] = z;
            this.Y |= z;
            hashSet.add(Integer.valueOf(i2));
            sparseIntArray.append(i2, length);
            if (A(i2) > A(this.M)) {
                this.N = length;
                this.M = i2;
            }
            this.Z = Arrays.copyOf(this.Z, i5);
        }
        if (i2 != 5) {
            return r5;
        }
        hg2 hg2Var = this.L;
        if (hg2Var != null) {
            return hg2Var;
        }
        hg2 hg2Var2 = new hg2(r5, this.s ? 1 : 0);
        this.L = hg2Var2;
        return hg2Var2;
    }

    @Override // ar5
    public final void u(long j) {
        di diVar = this.p;
        if (diVar.H() || B()) {
            return;
        }
        boolean L = diVar.L();
        gf2 gf2Var = this.d;
        ArrayList arrayList = this.v;
        List list = this.w;
        if (L) {
            bt0 bt0Var = this.G;
            bt0Var.getClass();
            if (!(bt0Var instanceof if2) || m(arrayList.size() - 1)) {
                long j2 = this.g0;
                if (j2 == Long.MIN_VALUE || bt0Var.h < j2) {
                    if (!(gf2Var.o == null ? gf2Var.s.g(j, bt0Var, list) : false)) {
                        return;
                    }
                }
                diVar.q();
                return;
            }
            return;
        }
        int size = list.size();
        while (size > 0 && gf2Var.c((if2) list.get(size - 1)) == 2) {
            size--;
        }
        if (size < list.size()) {
            y(size);
        }
        int min = Math.min(arrayList.size(), (gf2Var.o != null || gf2Var.s.length() < 2) ? list.size() : gf2Var.s.k(j, list));
        if (this.g0 != Long.MIN_VALUE) {
            while (min > 0 && ((if2) arrayList.get(min - 1)).h >= this.g0) {
                min--;
                r2 = true;
            }
        }
        if (min < arrayList.size()) {
            y(min);
        }
        if (r2) {
            this.c0 = -9223372036854775807L;
            this.f0 = true;
        }
    }

    public final cm6 v(bm6[] bm6VarArr) {
        for (int i = 0; i < bm6VarArr.length; i++) {
            bm6 bm6Var = bm6VarArr[i];
            t02[] t02VarArr = new t02[bm6Var.a];
            for (int i2 = 0; i2 < bm6Var.a; i2++) {
                t02 t02Var = bm6Var.d[i2];
                int h = this.h.h(t02Var);
                s02 a = t02Var.a();
                a.W = h;
                t02VarArr[i2] = new t02(a);
            }
            bm6VarArr[i] = new bm6(bm6Var.b, t02VarArr);
        }
        return new cm6(bm6VarArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x013a  */
    @Override // ny2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final oy2 w(qy2 qy2Var, long j, long j2, IOException iOException, int i) {
        jy2 jy2Var;
        boolean z;
        long j3;
        boolean a;
        boolean z2;
        int t;
        oy2 oy2Var;
        boolean a2;
        int i2;
        bt0 bt0Var = (bt0) qy2Var;
        gf2 gf2Var = this.d;
        hf2 hf2Var = gf2Var.h;
        boolean z3 = bt0Var instanceof if2;
        if (z3 && !((if2) bt0Var).f() && (iOException instanceof dh2) && ((i2 = ((dh2) iOException).c) == 410 || i2 == 404)) {
            return di.l;
        }
        long j4 = bt0Var.n.b;
        ly2 ly2Var = new ly2(bt0Var.a, bt0Var.b, j);
        y56 y56Var = bt0Var.n;
        ly2Var.d = y56Var.c;
        ly2Var.e = y56Var.d;
        ly2Var.f = j2;
        ly2Var.g = j4;
        my2 my2Var = new my2(ly2Var);
        et6.i0(bt0Var.h);
        et6.i0(bt0Var.l);
        i8 i8Var = new i8(iOException, i, (byte) 7);
        boolean z4 = bt0Var instanceof if2;
        if (z4) {
            jy2Var = gf2Var.a(((if2) bt0Var).t);
        } else {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            int length = gf2Var.s.length();
            boolean z5 = hf2Var != null && hf2Var.k;
            jy2Var = new jy2(1, 0, length, gf2Var.d(elapsedRealtime, z5), z5);
        }
        this.n.getClass();
        ky2 l = kf9.l(jy2Var, i8Var);
        if (l != null) {
            byte b = l.a;
            if (hf2Var == null || !hf2Var.k) {
                hf2Var = null;
            }
            int i3 = l.b;
            z = z3;
            j3 = j4;
            long j5 = i3;
            if (b == 1) {
                if (hf2Var != null) {
                    gf2Var.s.f();
                    a = hf2Var.a(j5);
                } else if (z4) {
                    lc1 lc1Var = gf2Var.g;
                    Uri uri = ((if2) bt0Var).t;
                    kc1 kc1Var = (kc1) lc1Var.d.get(uri);
                    a = kc1Var != null ? kc1Var.a(uri, j5, null) : false;
                }
                z2 = a;
            } else {
                if (b != 2) {
                    le6.f(rq5.o(b, "Invalid fallback selection type: "));
                    return null;
                }
                int a3 = gf2Var.i.a(bt0Var.d);
                if (a3 != -1 && (t = gf2Var.s.t(a3)) != -1) {
                    a = gf2Var.s.o(t, j5);
                    z2 = a;
                }
            }
            if (z2) {
                long n = kf9.n(i8Var);
                oy2Var = n != -9223372036854775807L ? new oy2(0, n) : di.p;
            } else {
                if (z && j3 == 0) {
                    ArrayList arrayList = this.v;
                    wy8.p(((if2) nv1.h(1, arrayList)) == bt0Var);
                    if (arrayList.isEmpty()) {
                        this.c0 = this.b0;
                    } else {
                        ((if2) is8.b(arrayList)).V = true;
                    }
                }
                oy2Var = di.n;
            }
            oy2 oy2Var2 = oy2Var;
            a2 = oy2Var2.a();
            this.r.p(my2Var, bt0Var.c, this.b, bt0Var.d, bt0Var.e, bt0Var.f, bt0Var.h, bt0Var.l, iOException, !a2);
            if (!a2) {
                this.G = null;
            }
            if (z2) {
                if (!this.P) {
                    yy2 yy2Var = new yy2();
                    yy2Var.a = this.b0;
                    s(new zy2(yy2Var));
                    return oy2Var2;
                }
                this.c.b(this);
            }
            return oy2Var2;
        }
        z = z3;
        j3 = j4;
        z2 = false;
        if (z2) {
        }
        oy2 oy2Var22 = oy2Var;
        a2 = oy2Var22.a();
        this.r.p(my2Var, bt0Var.c, this.b, bt0Var.d, bt0Var.e, bt0Var.f, bt0Var.h, bt0Var.l, iOException, !a2);
        if (!a2) {
        }
        if (z2) {
        }
        return oy2Var22;
    }

    public final void y(int i) {
        ArrayList arrayList;
        wy8.p(!this.p.L());
        while (true) {
            arrayList = this.v;
            if (i >= arrayList.size()) {
                i = -1;
                break;
            } else if (m(i)) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            return;
        }
        long j = z().l;
        if2 if2Var = (if2) arrayList.get(i);
        et6.Y(i, arrayList.size(), arrayList);
        for (int i2 = 0; i2 < this.H.length; i2++) {
            this.H[i2].h(if2Var.e(i2));
        }
        if (arrayList.isEmpty()) {
            this.c0 = Math.max(this.b0, if2Var.h);
        } else {
            ((if2) is8.b(arrayList)).V = true;
        }
        this.f0 = false;
        this.r.w(this.M, if2Var.h, j);
    }

    public final if2 z() {
        return (if2) w80.i(1, this.v);
    }

    @Override // zs1
    public final void seekMap(lm5 lm5Var) {
    }
}
