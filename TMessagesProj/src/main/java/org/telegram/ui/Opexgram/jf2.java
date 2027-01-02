package org.telegram.ui.Opexgram;
import android.net.Uri;
import android.util.SparseArray;
import java.util.Objects;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;

public final class jf2 implements re3, bg2 {
    public cm6 E;
    public jg2[] F;
    public jg2[] G;
    public int H;
    public ty0 I;
    public final long J;
    public final hc1 a;
    public final lc1 b;
    public final vg5 c;
    public final um6 d;
    public final jl1 e;
    public final gl1 f;
    public final kf9 h;
    public final gg l;
    public final di n;
    public final IdentityHashMap p;
    public final j95 r;
    public final wf8 s;
    public final boolean t;
    public final int v;
    public final ey4 w;
    public final zd7 x = new zd7(this);
    public qe3 y;
    public int z;

    /* JADX WARN: Multi-variable type inference failed */
    public jf2(hc1 hc1Var, lc1 lc1Var, vg5 vg5Var, um6 um6Var, jl1 jl1Var, gl1 gl1Var, kf9 kf9Var, gg ggVar, di diVar, wf8 wf8Var, boolean z, int i, ey4 ey4Var) {
        this.a = hc1Var;
        this.b = lc1Var;
        this.c = vg5Var;
        this.d = um6Var;
        this.e = jl1Var;
        this.f = gl1Var;
        this.h = kf9Var;
        this.l = ggVar;
        this.n = diVar;
        this.s = wf8Var;
        this.t = z;
        this.v = i;
        this.w = ey4Var;
        wf8Var.getClass();
        qj2 qj2Var = sj2.b;
        gb5 gb5Var = gb5.e;
        this.I = new ty0(gb5Var, gb5Var);
        this.p = new IdentityHashMap();
        this.r = new j95((byte) 5);
        this.F = new jg2[0];
        this.G = new jg2[0];
        this.J = Long.MIN_VALUE;
    }

    public static t02 f(t02 t02Var, t02 t02Var2, boolean z) {
        tu3 tu3Var;
        int i;
        String str;
        String str2;
        sj2 sj2Var;
        int i2;
        int i3;
        String str3;
        int i4;
        qj2 qj2Var = sj2.b;
        gb5 gb5Var = gb5.e;
        int i5 = -1;
        if (t02Var2 != null) {
            str2 = t02Var2.l;
            tu3Var = t02Var2.m;
            i2 = t02Var2.N;
            i = t02Var2.e;
            i3 = t02Var2.f;
            str = t02Var2.d;
            str3 = t02Var2.b;
            sj2Var = t02Var2.c;
        } else {
            String w = et6.w(1, t02Var.l);
            tu3Var = t02Var.m;
            if (z) {
                i2 = t02Var.N;
                i = t02Var.e;
                i3 = t02Var.f;
                str = t02Var.d;
                str3 = t02Var.b;
                str2 = w;
                sj2Var = t02Var.c;
            } else {
                i = 0;
                str = null;
                str2 = w;
                sj2Var = gb5Var;
                i2 = -1;
                i3 = 0;
                str3 = null;
            }
        }
        String d = ev3.d(str2);
        if (z) {
            int i6 = t02Var.i;
            i5 = t02Var.j;
            i4 = i6;
        } else {
            i4 = -1;
        }
        s02 s02Var = new s02();
        s02Var.a = t02Var.a;
        s02Var.b = str3;
        s02Var.c = sj2.q(sj2Var);
        s02Var.r = ev3.n(t02Var.s);
        s02Var.s = ev3.n(d);
        s02Var.k = str2;
        s02Var.l = tu3Var;
        s02Var.i = i4;
        s02Var.j = i5;
        s02Var.M = i2;
        s02Var.e = i;
        s02Var.f = i3;
        s02Var.d = str;
        return new t02(s02Var);
    }

    @Override // bg2
    public final void a() {
        for (jg2 jg2Var : this.F) {
            di diVar = jg2Var.p;
            gf2 gf2Var = jg2Var.d;
            ArrayList arrayList = jg2Var.v;
            if (!arrayList.isEmpty()) {
                if2 if2Var = (if2) is8.b(arrayList);
                int c = gf2Var.c(if2Var);
                int i = if2Var.w;
                if (c == 1) {
                    if (!if2Var.f()) {
                        wy8.p(i != -1);
                        sf2 b = gf2Var.g.b(if2Var.t, false);
                        b.getClass();
                        sj2 sj2Var = b.r;
                        int i2 = (int) (if2Var.p - b.k);
                        if2Var.W = i2 < 0 ? 0L : ((nf2) (i2 < sj2Var.size() ? ((pf2) sj2Var.get(i2)).t : b.s).get(i)).c;
                    }
                } else if (c == 0) {
                    jg2Var.z.post(new py1(jg2Var, if2Var, (byte) 16));
                } else if (c == 2 && !jg2Var.f0 && diVar.L()) {
                    diVar.q();
                }
            }
        }
        this.y.b(this);
    }

    @Override // bg2
    public final boolean b(Uri uri, i8 i8Var, boolean z) {
        int i;
        boolean z2;
        boolean z3;
        ky2 ky2Var;
        int t;
        jg2[] jg2VarArr = this.F;
        int length = jg2VarArr.length;
        int i2 = 0;
        boolean z4 = false;
        while (i2 < length) {
            jg2 jg2Var = jg2VarArr[i2];
            gf2 gf2Var = jg2Var.d;
            eg2[] eg2VarArr = gf2Var.e;
            HashMap hashMap = gf2Var.g.d;
            int length2 = eg2VarArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length2) {
                    break;
                }
                eg2 eg2Var = eg2VarArr[i3];
                kc1 kc1Var = (kc1) hashMap.get(uri);
                if (eg2Var.equals(kc1Var != null ? kc1Var.a : null)) {
                    if (z) {
                        ky2Var = null;
                    } else {
                        jy2 a = gf2Var.a(uri);
                        jg2Var.n.getClass();
                        ky2Var = kf9.l(a, i8Var);
                    }
                    gf2Var.p = uri;
                    if (ky2Var != null) {
                        byte b = ky2Var.a;
                        hf2 hf2Var = gf2Var.h;
                        if (hf2Var == null || !hf2Var.k) {
                            hf2Var = null;
                        }
                        i = i2;
                        boolean z5 = false;
                        long j = ky2Var.b;
                        if (b == 1) {
                            z2 = false;
                            if (hf2Var != null) {
                                gf2Var.s.f();
                                z3 = hf2Var.a(j);
                            } else {
                                kc1 kc1Var2 = (kc1) hashMap.get(uri);
                                if (kc1Var2 != null) {
                                    z3 = kc1Var2.a(uri, j, null);
                                }
                            }
                        } else {
                            if (b != 2) {
                                le6.f(rq5.o(b, "Invalid fallback selection type: "));
                                return false;
                            }
                            int i4 = 0;
                            while (true) {
                                if (i4 >= eg2VarArr.length) {
                                    z2 = z5;
                                    i4 = -1;
                                    break;
                                }
                                eg2 eg2Var2 = eg2VarArr[i4];
                                z2 = z5;
                                kc1 kc1Var3 = (kc1) hashMap.get(uri);
                                if (eg2Var2.equals(kc1Var3 != null ? kc1Var3.a : null)) {
                                    break;
                                }
                                i4++;
                                z5 = z2;
                            }
                            if (i4 != -1 && (t = gf2Var.s.t(i4)) != -1 && gf2Var.s.o(t, j)) {
                                kc1 kc1Var4 = (kc1) hashMap.get(uri);
                                if (kc1Var4 != null ? kc1Var4.a(uri, j, null) : z2) {
                                    z3 = true;
                                }
                            }
                        }
                    }
                } else {
                    i3++;
                }
            }
            i = i2;
            z2 = false;
            z3 = z2;
            z4 |= z3;
            i2 = i + 1;
        }
        this.y.b(this);
        return z4;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final jg2 c(String str, int i, eg2[] eg2VarArr, t02[] t02VarArr, t02 t02Var, List list, Map map, long j) {
        boolean z;
        jg2 jg2Var = new jg2(str, i, this.x, new gf2(this.a, this.b, eg2VarArr, t02VarArr, this.c, this.d, this.r, list, this.w), map, this.n, j, t02Var, this.e, this.f, this.h, this.l, this.v, null);
        boolean z2 = jg2Var.f0;
        long j2 = this.J;
        if (z2) {
            long j3 = jg2Var.g0;
            if (j3 != Long.MIN_VALUE && (j2 == Long.MIN_VALUE || j2 > j3)) {
                z = true;
                jg2Var.g0 = j2;
                if (jg2Var.O) {
                    for (ig2 ig2Var : jg2Var.H) {
                        ig2Var.D(j2);
                    }
                }
                if (z) {
                    jg2Var.f0 = false;
                    jg2Var.c.b(jg2Var);
                }
                return jg2Var;
            }
        }
        z = false;
        jg2Var.g0 = j2;
        if (jg2Var.O) {
        }
        if (z) {
        }
        return jg2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:171:0x0272, code lost:

        if (r3.l() != r12.i.a(r6.d)) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x011a, code lost:

        if (r45 == r3.b0) goto L59;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x032d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x012b  */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r29v0 */
    /* JADX WARN: Type inference failed for: r30v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [int] */
    /* JADX WARN: Type inference failed for: r7v51 */
    /* JADX WARN: Type inference failed for: r7v52 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v41 */
    /* JADX WARN: Type inference failed for: r9v5 */
    @Override // re3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long d(is1[] is1VarArr, boolean[] zArr, ij5[] ij5VarArr, boolean[] zArr2, long j) {
        IdentityHashMap identityHashMap;
        ij5[] ij5VarArr2;
        int[] iArr = null;
        boolean z;
        int r9;
        gf2 gf2Var;
        int i;
        int i2 = 0;
        ij5[] ij5VarArr3 = null;
        int i3 = 0;
        int[] iArr2 = null;
        jg2[] jg2VarArr = null;
        jg2 jg2Var = null;
        boolean z2;
        boolean z3;
        int i4 = 0;
        int i5 = 0;
        int i6;
        boolean z4;
        ij5[] r10;
        int i7;
        is1[] is1VarArr2;
        int[] iArr3 = new int[is1VarArr.length];
        int[] iArr4 = new int[is1VarArr.length];
        int i8 = 0;
        while (true) {
            int length = is1VarArr.length;
            identityHashMap = this.p;
            if (i8 >= length) {
                break;
            }
            ij5 ij5Var = ij5VarArr[i8];
            iArr3[i8] = ij5Var == null ? -1 : ((Integer) identityHashMap.get(ij5Var)).intValue();
            iArr4[i8] = -1;
            is1 is1Var = is1VarArr[i8];
            if (is1Var != null) {
                bm6 c = is1Var.c();
                int i9 = 0;
                while (true) {
                    jg2[] jg2VarArr2 = this.F;
                    if (i9 < jg2VarArr2.length) {
                        jg2 jg2Var2 = jg2VarArr2[i9];
                        jg2Var2.b();
                        if (jg2Var2.U.b(c) != -1) {
                            iArr4[i8] = i9;
                            break;
                        }
                        i9++;
                    }
                }
            }
            i8++;
        }
        identityHashMap.clear();
        int length2 = is1VarArr.length;
        ij5[] ij5VarArr4 = new ij5[length2];
        int length3 = is1VarArr.length;
        ij5[] ij5VarArr5 = new ij5[length3];
        int length4 = is1VarArr.length;
        is1[] is1VarArr3 = new is1[length4];
        boolean z5 = false;
        jg2[] jg2VarArr3 = new jg2[this.F.length];
        int i10 = length3;
        int i11 = 0;
        int i12 = 0;
        boolean z6 = false;
        while (i11 < this.F.length) {
            int i13 = length2;
            int r7 = z5 ? 1 : 0;
            while (true) {
                ij5VarArr2 = ij5VarArr4;
                if (r7 >= is1VarArr.length) {
                    break;
                }
                ij5VarArr5[r7] = iArr3[r7] == i11 ? ij5VarArr[r7] : null;
                is1VarArr3[r7] = iArr4[r7] == i11 ? is1VarArr[r7] : null;
                ij5VarArr4 = ij5VarArr2;
                r7++;
            }
            jg2 jg2Var3 = this.F[i11];
            di diVar = jg2Var3.p;
            int i14 = i11;
            gf2 gf2Var2 = jg2Var3.d;
            eg2[] eg2VarArr = gf2Var2.e;
            lc1 lc1Var = gf2Var2.g;
            ArrayList arrayList = jg2Var3.v;
            jg2Var3.b();
            int i15 = jg2Var3.Q;
            ij5[] r29 = ij5VarArr5;
            int r72 = z5 ? 1 : 0;
            while (r72 < length4) {
                fg2 fg2Var = (fg2) r29[r72];
                if (fg2Var == null || (is1VarArr3[r72] != null && zArr[r72])) {
                    i7 = r72;
                    is1VarArr2 = is1VarArr3;
                } else {
                    i7 = r72;
                    jg2Var3.Q--;
                    is1VarArr2 = is1VarArr3;
                    if (fg2Var.c != -1) {
                        jg2 jg2Var4 = fg2Var.b;
                        int i16 = fg2Var.a;
                        jg2Var4.b();
                        jg2Var4.W.getClass();
                        int i17 = jg2Var4.W[i16];
                        if (i17 >= 0) {
                            wy8.p(jg2Var4.Z[i17]);
                            jg2Var4.Z[i17] = z5;
                        }
                        fg2Var.c = -1;
                    }
                    r29[i7] = null;
                }
                is1VarArr3 = is1VarArr2;
                r72 = i7 + 1;
            }
            is1[] is1VarArr4 = is1VarArr3;
            boolean z7 = true;
            if (!z6) {
                if (!jg2Var3.e0) {
                    iArr = iArr3;
                } else if (i15 != 0) {
                    iArr = iArr3;
                }
                z = z5;
                is1 is1Var2 = gf2Var2.s;
                boolean z8 = z;
                is1 is1Var3 = is1Var2;
                r9 = z5 ? 1 : 0;
                while (r9 < length4) {
                    int i18 = r9;
                    is1 is1Var4 = is1VarArr4[i18];
                    int i19 = length4;
                    if (is1Var4 != null) {
                        boolean z9 = z8;
                        int b = jg2Var3.U.b(is1Var4.c());
                        if (b == jg2Var3.X) {
                            Uri b2 = eg2VarArr[gf2Var2.s.l()].b();
                            kc1 kc1Var = (kc1) lc1Var.d.get(b2);
                            if (kc1Var != null) {
                                HashMap hashMap = kc1Var.b;
                                wy8.p(hashMap.containsKey(b2));
                                jc1 jc1Var = (jc1) hashMap.get(b2);
                                jc1Var.getClass();
                                jc1Var.s = z5;
                            }
                            gf2Var2.s = is1Var4;
                            is1Var3 = is1Var4;
                        }
                        if (r29[i18] == null) {
                            jg2Var3.Q++;
                            fg2 fg2Var2 = new fg2(jg2Var3, b);
                            r29[i18] = fg2Var2;
                            zArr2[i18] = z7;
                            if (jg2Var3.W != null) {
                                fg2Var2.c();
                                int i20 = jg2Var3.W[b];
                                if (!z9 && i20 >= 0) {
                                    ig2 ig2Var = jg2Var3.H[i20];
                                    z8 = (ig2Var.o() == 0 || ig2Var.C(j, z7)) ? false : true;
                                }
                            }
                        }
                        z8 = z9;
                    }
                    length4 = i19;
                    z5 = false;
                    z7 = true;
                    r9 = i18 + 1;
                }
                int i21 = length4;
                boolean z10 = z8;
                if (jg2Var3.Q != 0) {
                    Uri b3 = eg2VarArr[gf2Var2.s.l()].b();
                    kc1 kc1Var2 = (kc1) lc1Var.d.get(b3);
                    if (kc1Var2 != null) {
                        HashMap hashMap2 = kc1Var2.b;
                        wy8.p(hashMap2.containsKey(b3));
                        jc1 jc1Var2 = (jc1) hashMap2.get(b3);
                        jc1Var2.getClass();
                        jc1Var2.s = false;
                    }
                    gf2Var2.o = null;
                    jg2Var3.S = null;
                    jg2Var3.d0 = true;
                    arrayList.clear();
                    if (diVar.L()) {
                        if (jg2Var3.O) {
                            for (ig2 ig2Var2 : jg2Var3.H) {
                                ig2Var2.e();
                            }
                        }
                        diVar.q();
                    } else {
                        jg2Var3.F();
                    }
                    gf2Var = gf2Var2;
                    i4 = i10;
                    i2 = i13;
                    ij5VarArr3 = ij5VarArr2;
                    i3 = i14;
                    z2 = z10;
                    iArr2 = iArr4;
                    jg2VarArr = jg2VarArr3;
                    jg2Var = jg2Var3;
                } else {
                    boolean z11 = true;
                    if (arrayList.isEmpty() || Objects.equals(is1Var3, is1Var2)) {
                        gf2Var = gf2Var2;
                        i = i10;
                        i2 = i13;
                        ij5VarArr3 = ij5VarArr2;
                        i3 = i14;
                        iArr2 = iArr4;
                        jg2VarArr = jg2VarArr3;
                        jg2Var = jg2Var3;
                    } else {
                        if (jg2Var3.e0) {
                            gf2Var = gf2Var2;
                            i = i10;
                            i2 = i13;
                            ij5VarArr3 = ij5VarArr2;
                            i3 = i14;
                            iArr2 = iArr4;
                            jg2VarArr = jg2VarArr3;
                            jg2Var = jg2Var3;
                        } else {
                            long j2 = j < 0 ? -j : 0L;
                            if2 z12 = jg2Var3.z();
                            long j3 = j2;
                            k83[] b4 = gf2Var2.b(z12, j);
                            gf2Var = gf2Var2;
                            List list = jg2Var3.w;
                            i = i10;
                            i2 = i13;
                            ij5VarArr3 = ij5VarArr2;
                            i3 = i14;
                            iArr2 = iArr4;
                            jg2VarArr = jg2VarArr3;
                            jg2Var = jg2Var3;
                            is1 is1Var5 = is1Var3;
                            is1Var5.b(j, j3, -9223372036854775807L, list, b4);
                            z11 = true;
                        }
                        jg2Var.d0 = z11;
                        z3 = z11;
                        z2 = z3;
                        if (z2) {
                            i4 = i;
                        } else {
                            jg2Var.G(j, z3);
                            i4 = i;
                            int i22 = 0;
                            while (i22 < i4) {
                                if (r29[i22] != null) {
                                    zArr2[i22] = z11;
                                }
                                i22++;
                                z11 = true;
                            }
                        }
                    }
                    z3 = z6;
                    z2 = z10;
                    if (z2) {
                    }
                }
                ArrayList arrayList2 = jg2Var.E;
                arrayList2.clear();
                for (i5 = 0; i5 < i4; i5++) {
                    ij5 r8 = r29[i5];
                    if (r8 != null) {
                        arrayList2.add((fg2) r8);
                    }
                }
                jg2Var.e0 = true;
                i6 = 0;
                z4 = false;
                while (i6 < is1VarArr.length) {
                    ij5 r82 = r29[i6];
                    int i23 = i3;
                    if (iArr2[i6] == i23) {
                        r82.getClass();
                        r10 = ij5VarArr3;
                        r10[i6] = r82;
                        identityHashMap.put(r82, Integer.valueOf(i23));
                        z4 = true;
                    } else {
                        r10 = ij5VarArr3;
                        if (iArr[i6] == i23) {
                            wy8.p(r82 == null);
                        }
                    }
                    i6++;
                    ij5VarArr3 = r10;
                    i3 = i23;
                }
                ij5[] ij5VarArr6 = ij5VarArr3;
                int i24 = i3;
                if (!z4) {
                    int i25 = i12;
                    jg2VarArr[i25] = jg2Var;
                    i12 = i25 + 1;
                    if (i25 == 0) {
                        gf2Var.m = true;
                        if (!z2) {
                            jg2[] jg2VarArr4 = this.G;
                            if (jg2VarArr4.length != 0 && jg2Var == jg2VarArr4[0]) {
                            }
                        }
                        ((SparseArray) this.r.b).clear();
                        z6 = true;
                    } else {
                        gf2Var.m = i24 < this.H;
                    }
                }
                i11 = i24 + 1;
                iArr4 = iArr2;
                iArr3 = iArr;
                jg2VarArr3 = jg2VarArr;
                ij5VarArr5 = r29;
                is1VarArr3 = is1VarArr4;
                length2 = i2;
                z5 = false;
                i10 = i4;
                ij5VarArr4 = ij5VarArr6;
                length4 = i21;
            }
            iArr = iArr3;
            z = true;
            is1 is1Var22 = gf2Var2.s;
            boolean z82 = z;
            is1 is1Var32 = is1Var22;
            r9 = z5 ? 1 : 0;
            while (r9 < length4) {
            }
            int i212 = length4;
            boolean z102 = z82;
            if (jg2Var3.Q != 0) {
            }
            ArrayList arrayList22 = jg2Var.E;
            arrayList22.clear();
            while (i5 < i4) {
            }
            jg2Var.e0 = true;
            i6 = 0;
            z4 = false;
            while (i6 < is1VarArr.length) {
            }
            ij5[] ij5VarArr62 = ij5VarArr3;
            int i242 = i3;
            if (!z4) {
            }
            i11 = i242 + 1;
            iArr4 = iArr2;
            iArr3 = iArr;
            jg2VarArr3 = jg2VarArr;
            ij5VarArr5 = r29;
            is1VarArr3 = is1VarArr4;
            length2 = i2;
            z5 = false;
            i10 = i4;
            ij5VarArr4 = ij5VarArr62;
            length4 = i212;
        }
        boolean z13 = z5;
        System.arraycopy(ij5VarArr4, z13 ? 1 : 0, ij5VarArr, z13 ? 1 : 0, length2);
        jg2[] jg2VarArr5 = (jg2[]) et6.V(i12, jg2VarArr3);
        this.G = jg2VarArr5;
        gb5 r = sj2.r(jg2VarArr5);
        AbstractList b5 = ut8.b(r, new m50((byte) 8));
        this.s.getClass();
        this.I = new ty0(r, b5);
        return j;
    }

    @Override // re3
    public final void e() {
    }

    @Override // ar5
    public final long g() {
        return this.I.g();
    }

    @Override // re3
    public final long h(long j, mm5 mm5Var) {
        jg2[] jg2VarArr = this.G;
        int length = jg2VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            jg2 jg2Var = jg2VarArr[i];
            if (jg2Var.M == 2) {
                gf2 gf2Var = jg2Var.d;
                lc1 lc1Var = gf2Var.g;
                int d = gf2Var.s.d();
                eg2[] eg2VarArr = gf2Var.e;
                sf2 b = (d >= eg2VarArr.length || d == -1) ? null : lc1Var.b(eg2VarArr[gf2Var.s.l()].b(), true);
                if (b != null) {
                    sj2 sj2Var = b.r;
                    if (!sj2Var.isEmpty()) {
                        long j2 = b.h - lc1Var.H;
                        long j3 = j - j2;
                        int d2 = et6.d(sj2Var, Long.valueOf(j3), true);
                        long j4 = ((pf2) sj2Var.get(d2)).e;
                        return mm5Var.a(j3, j4, (!b.c || d2 == sj2Var.size() - 1) ? j4 : ((pf2) sj2Var.get(d2 + 1)).e) + j2;
                    }
                }
            } else {
                i++;
            }
        }
        return j;
    }

    @Override // re3
    public final void i() {
        try {
        for (jg2 jg2Var : this.F) {
            jg2Var.D();
            if (jg2Var.f0 && !jg2Var.P) {
                throw wr4.a("Loading finished before preparation is complete.", null);
            }
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // ar5
    public final boolean isLoading() {
        return this.I.isLoading();
    }

    @Override // re3
    public final long k(long j) {
        jg2[] jg2VarArr = this.G;
        if (jg2VarArr.length > 0) {
            boolean G = jg2VarArr[0].G(j, false);
            int i = 1;
            while (true) {
                jg2[] jg2VarArr2 = this.G;
                if (i >= jg2VarArr2.length) {
                    break;
                }
                jg2VarArr2[i].G(j, G);
                i++;
            }
            if (G) {
                ((SparseArray) this.r.b).clear();
            }
        }
        return j;
    }

    @Override // re3
    public final void l(long j) {
        for (jg2 jg2Var : this.G) {
            if (jg2Var.O && !jg2Var.B()) {
                int length = jg2Var.H.length;
                for (int i = 0; i < length; i++) {
                    jg2Var.H[i].d(j, jg2Var.Z[i]);
                }
            }
        }
    }

    @Override // re3
    public final long o() {
        return -9223372036854775807L;
    }

    @Override // re3
    public final void q(qe3 qe3Var, long j) {
        String str;
        hc1 hc1Var;
        boolean z;
        Map map;
        jg2[] jg2VarArr;
        int i;
        ArrayList arrayList;
        int i2;
        sj2 sj2Var;
        Map map2;
        ArrayList arrayList2;
        HashSet hashSet;
        boolean z2;
        boolean z3;
        int i3;
        List list;
        this.y = qe3Var;
        lc1 lc1Var = this.b;
        lc1Var.e.add(this);
        wf2 wf2Var = lc1Var.r;
        wf2Var.getClass();
        Map map3 = Collections.EMPTY_MAP;
        sj2 c = lc1Var.c(0);
        c.getClass();
        sj2 c2 = lc1Var.c(2);
        c2.getClass();
        sj2 c3 = lc1Var.c(3);
        c3.getClass();
        boolean isEmpty = c.isEmpty();
        this.z = 0;
        ArrayList arrayList3 = new ArrayList();
        hc1 hc1Var2 = this.a;
        boolean z4 = this.t;
        if (isEmpty) {
            str = "ID3";
            hc1Var = hc1Var2;
            z = z4;
            map = map3;
        } else {
            t02 t02Var = wf2Var.j;
            List list2 = wf2Var.k;
            int size = c.size();
            int[] iArr = new int[size];
            int i4 = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < c.size(); i6++) {
                t02 t02Var2 = ((eg2) c.get(i6)).a.a;
                int i7 = t02Var2.B;
                String str2 = t02Var2.l;
                if (i7 > 0 || et6.w(2, str2) != null) {
                    iArr[i6] = 2;
                    i4++;
                    i5 = i5;
                } else if (et6.w(1, str2) != null) {
                    iArr[i6] = 1;
                    i5++;
                } else {
                    iArr[i6] = -1;
                }
            }
            int i8 = i5;
            if (i4 > 0) {
                z3 = false;
                i3 = i4;
                z2 = true;
            } else if (i8 < size) {
                int i9 = size - i8;
                z2 = false;
                i3 = i9;
                z3 = true;
            } else {
                z2 = false;
                z3 = false;
                i3 = size;
            }
            eg2[] eg2VarArr = new eg2[i3];
            t02[] t02VarArr = new t02[i3];
            int i10 = 0;
            boolean z5 = z2;
            int i11 = 0;
            while (i11 < c.size()) {
                if (z5) {
                    list = list2;
                    if (iArr[i11] != 2) {
                        i11++;
                        list2 = list;
                    }
                } else {
                    list = list2;
                }
                if (!z3 || iArr[i11] != 1) {
                    eg2 eg2Var = (eg2) c.get(i11);
                    eg2VarArr[i10] = eg2Var;
                    t02VarArr[i10] = eg2Var.a.a;
                    i10++;
                }
                i11++;
                list2 = list;
            }
            List list3 = list2;
            String str3 = t02VarArr[0].l;
            int v = et6.v(2, str3);
            int v2 = et6.v(1, str3);
            boolean z6 = (v2 == 1 || (v2 == 0 && c2.isEmpty())) && v <= 1 && v2 + v > 0;
            z = z4;
            jg2 c4 = c("main", (z5 || v2 <= 0) ? 0 : 1, eg2VarArr, t02VarArr, t02Var, list3, map3, j);
            arrayList3.add(c4);
            if (z && z6) {
                ArrayList arrayList4 = new ArrayList();
                if (v > 0) {
                    t02[] t02VarArr2 = new t02[i3];
                    int i12 = 0;
                    while (i12 < i3) {
                        t02 t02Var3 = t02VarArr[i12];
                        t02[] t02VarArr3 = t02VarArr;
                        String w = et6.w(2, t02Var3.l);
                        String d = ev3.d(w);
                        s02 s02Var = new s02();
                        s02Var.a = t02Var3.a;
                        s02Var.b = t02Var3.b;
                        s02Var.c = sj2.q(t02Var3.c);
                        s02Var.r = ev3.n(t02Var3.s);
                        s02Var.s = ev3.n(d);
                        s02Var.k = w;
                        s02Var.l = t02Var3.m;
                        s02Var.i = t02Var3.i;
                        s02Var.j = t02Var3.j;
                        s02Var.z = t02Var3.A;
                        s02Var.A = t02Var3.B;
                        s02Var.a(t02Var3.F);
                        s02Var.e = t02Var3.e;
                        s02Var.f = t02Var3.f;
                        s02Var.K = t02Var3.L;
                        t02VarArr2[i12] = new t02(s02Var);
                        i12++;
                        t02VarArr = t02VarArr3;
                        map3 = map3;
                    }
                    t02[] t02VarArr4 = t02VarArr;
                    map = map3;
                    arrayList4.add(new bm6("main", t02VarArr2));
                    if (v2 > 0 && (t02Var != null || c2.isEmpty())) {
                        s02 a = f(t02VarArr4[0], t02Var, false).a();
                        a.m = "main";
                        arrayList4.add(new bm6("main:audio", new t02(a)));
                    }
                    if (list3 != null) {
                        for (int i13 = 0; i13 < list3.size(); i13++) {
                            String o = rq5.o(i13, "main:cc:");
                            s02 a2 = hc1Var2.d((t02) list3.get(i13)).a();
                            a2.m = "main";
                            arrayList4.add(new bm6(o, new t02(a2)));
                        }
                    }
                    hc1Var = hc1Var2;
                } else {
                    map = map3;
                    hc1Var = hc1Var2;
                    t02[] t02VarArr5 = new t02[i3];
                    for (int i14 = 0; i14 < i3; i14++) {
                        t02VarArr5[i14] = f(t02VarArr[i14], t02Var, true);
                    }
                    arrayList4.add(new bm6("main", t02VarArr5));
                }
                s02 s02Var2 = new s02();
                str = "ID3";
                s02Var2.a = str;
                s02Var2.s = ev3.n("application/id3");
                s02Var2.m = "main";
                bm6 bm6Var = new bm6("main:id3", new t02(s02Var2));
                arrayList4.add(bm6Var);
                c4.E((bm6[]) arrayList4.toArray(new bm6[0]), arrayList4.indexOf(bm6Var));
            } else {
                map = map3;
                str = "ID3";
                hc1Var = hc1Var2;
            }
        }
        ArrayList arrayList5 = new ArrayList(c2.size());
        ArrayList arrayList6 = new ArrayList(c2.size());
        HashSet hashSet2 = new HashSet();
        int i15 = 0;
        while (i15 < c2.size()) {
            String str4 = ((eg2) c2.get(i15)).a.c;
            str4.getClass();
            if (hashSet2.add(str4)) {
                arrayList5.clear();
                arrayList6.clear();
                boolean z7 = true;
                for (int i16 = 0; i16 < c2.size(); i16++) {
                    if (str4.equals(((eg2) c2.get(i16)).a.c)) {
                        eg2 eg2Var2 = (eg2) c2.get(i16);
                        t02 t02Var4 = eg2Var2.a.a;
                        arrayList5.add(eg2Var2);
                        arrayList6.add(t02Var4);
                        z7 &= et6.v(1, t02Var4.l) == 1;
                    }
                }
                String concat = "audio:".concat(str4);
                String str5 = et6.a;
                arrayList = arrayList5;
                i2 = i15;
                sj2Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
                jg2 c5 = c(concat, 1, (eg2[]) arrayList5.toArray(new eg2[0]), (t02[]) arrayList6.toArray(new t02[0]), null, Collections.EMPTY_LIST, map2, j);
                arrayList3.add(c5);
                if (z && z7) {
                    String concat2 = concat.concat(":id3");
                    s02 s02Var3 = new s02();
                    s02Var3.a = str;
                    s02Var3.s = ev3.n("application/id3");
                    s02Var3.m = concat;
                    c5.E(new bm6[]{new bm6(concat, (t02[]) arrayList2.toArray(new t02[0])), new bm6(concat2, new t02(s02Var3))}, 1);
                }
            } else {
                arrayList = arrayList5;
                i2 = i15;
                sj2Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
            }
            i15 = i2 + 1;
            arrayList6 = arrayList2;
            arrayList5 = arrayList;
            c2 = sj2Var;
            hashSet2 = hashSet;
            map = map2;
        }
        Map map4 = map;
        this.H = arrayList3.size();
        ArrayList arrayList7 = new ArrayList(c3.size());
        ArrayList arrayList8 = new ArrayList(c3.size());
        HashSet hashSet3 = new HashSet();
        int i17 = 0;
        while (i17 < c3.size()) {
            String str6 = ((eg2) c3.get(i17)).a.c;
            str6.getClass();
            if (hashSet3.add(str6)) {
                arrayList7.clear();
                arrayList8.clear();
                for (int i18 = 0; i18 < c3.size(); i18++) {
                    if (str6.equals(((eg2) c3.get(i18)).a.c)) {
                        eg2 eg2Var3 = (eg2) c3.get(i18);
                        arrayList7.add(eg2Var3);
                        arrayList8.add(eg2Var3.a.a);
                    }
                }
                String concat3 = "subtitle:".concat(str6);
                t02[] t02VarArr6 = (t02[]) arrayList8.toArray(new t02[0]);
                String str7 = et6.a;
                eg2[] eg2VarArr2 = (eg2[]) arrayList7.toArray(new eg2[0]);
                qj2 qj2Var = sj2.b;
                i = i17;
                jg2 c6 = c(concat3, 3, eg2VarArr2, t02VarArr6, null, gb5.e, map4, j);
                arrayList3.add(c6);
                int length = t02VarArr6.length;
                t02[] t02VarArr7 = new t02[length];
                for (int i19 = 0; i19 < length; i19++) {
                    t02VarArr7[i19] = hc1Var.d(t02VarArr6[i19]);
                }
                c6.E(new bm6[]{new bm6(concat3, t02VarArr7)}, new int[0]);
            } else {
                i = i17;
            }
            i17 = i + 1;
        }
        jg2[] jg2VarArr2 = (jg2[]) arrayList3.toArray(new jg2[0]);
        this.F = jg2VarArr2;
        this.z = jg2VarArr2.length;
        int i20 = 0;
        while (true) {
            int i21 = this.H;
            jg2VarArr = this.F;
            if (i20 >= i21) {
                break;
            }
            jg2VarArr[i20].d.m = true;
            i20++;
        }
        for (jg2 jg2Var : jg2VarArr) {
            if (!jg2Var.P) {
                yy2 yy2Var = new yy2();
                yy2Var.a = jg2Var.b0;
                jg2Var.s(new zy2(yy2Var));
            }
        }
        this.G = this.F;
    }

    @Override // re3
    public final cm6 r() {
        cm6 cm6Var = this.E;
        cm6Var.getClass();
        return cm6Var;
    }

    @Override // ar5
    public final boolean s(zy2 zy2Var) {
        if (this.E != null) {
            return this.I.s(zy2Var);
        }
        for (jg2 jg2Var : this.F) {
            if (!jg2Var.P) {
                yy2 yy2Var = new yy2();
                yy2Var.a = jg2Var.b0;
                jg2Var.s(new zy2(yy2Var));
            }
        }
        return false;
    }

    @Override // ar5
    public final long t() {
        return this.I.t();
    }

    @Override // ar5
    public final void u(long j) {
        this.I.u(j);
    }
}
