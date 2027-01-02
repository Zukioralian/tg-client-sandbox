package org.telegram.ui.Opexgram;
import android.content.Context;
import android.os.Build;
import android.util.Pair;
import android.view.accessibility.CaptioningManager;
import java.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;

public final class se3 {
    public final w63 a;
    public final Object b;
    public final ij5[] c;
    public boolean d;
    public boolean e;
    public boolean f;
    public te3 g;
    public final boolean[] h;
    public final boolean[] i;
    public final ec5[] j;
    public final d63 k;
    public final il3 l;
    public se3 m;
    public cm6 n;
    public lm6 o;
    public long p;

    public se3(ec5[] ec5VarArr, long j, d63 d63Var, di diVar, il3 il3Var, te3 te3Var, lm6 lm6Var) {
        this.j = ec5VarArr;
        this.p = j;
        this.k = d63Var;
        this.l = il3Var;
        uk3 uk3Var = te3Var.a;
        Object obj = uk3Var.a;
        this.b = obj;
        this.g = te3Var;
        this.n = cm6.d;
        this.o = lm6Var;
        this.c = new ij5[ec5VarArr.length];
        this.h = new boolean[ec5VarArr.length];
        this.i = new boolean[ec5VarArr.length];
        long j2 = te3Var.b;
        il3Var.getClass();
        int i = my4.n;
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        uk3 a = uk3Var.a(pair.second);
        hl3 hl3Var = (hl3) il3Var.e.get(obj2);
        hl3Var.getClass();
        il3Var.h.add(hl3Var);
        gl3 gl3Var = (gl3) il3Var.g.get(hl3Var);
        if (gl3Var != null) {
            ((bv) gl3Var.a).l(gl3Var.b);
        }
        hl3Var.c.add(a);
        w63 g = hl3Var.a.g(a, diVar, j2);
        il3Var.d.put(g, hl3Var);
        il3Var.c();
        this.a = g;
    }

    public final long a(lm6 lm6Var, long j, boolean z, boolean[] zArr) {
        boolean[] zArr2;
        ec5[] ec5VarArr;
        boolean[] zArr3;
        ij5[] ij5VarArr;
        is1[] is1VarArr = (is1[]) lm6Var.d;
        int i = 0;
        while (true) {
            int i2 = lm6Var.b;
            zArr2 = this.i;
            boolean z2 = true;
            if (i >= i2) {
                break;
            }
            if (z || !lm6Var.c(this.o, i)) {
                z2 = false;
            }
            zArr2[i] = z2;
            i++;
        }
        int i3 = 0;
        while (true) {
            ec5VarArr = this.j;
            int length = ec5VarArr.length;
            zArr3 = zArr2;
            ij5VarArr = this.c;
            if (i3 >= length) {
                break;
            }
            if (ec5VarArr[i3].getTrackType() == -2) {
                ij5VarArr[i3] = null;
            }
            i3++;
            zArr2 = zArr3;
        }
        b();
        this.o = lm6Var;
        c();
        long d = this.a.d(is1VarArr, zArr3, ij5VarArr, zArr, j);
        for (int i4 = 0; i4 < ec5VarArr.length; i4++) {
            if (ec5VarArr[i4].getTrackType() == -2 && this.o.d(i4)) {
                ij5VarArr[i4] = new ep1();
            }
        }
        this.f = false;
        for (int i5 = 0; i5 < ij5VarArr.length; i5++) {
            if (ij5VarArr[i5] != null) {
                wy8.p(lm6Var.d(i5));
                if (ec5VarArr[i5].getTrackType() != -2) {
                    this.f = true;
                }
            } else {
                wy8.p(is1VarArr[i5] == null);
            }
        }
        return d;
    }

    public final void b() {
        if (this.m != null) {
            return;
        }
        int i = 0;
        while (true) {
            lm6 lm6Var = this.o;
            if (i >= lm6Var.b) {
                return;
            }
            boolean d = lm6Var.d(i);
            is1 is1Var = ((is1[]) this.o.d)[i];
            if (d && is1Var != null) {
                is1Var.disable();
            }
            i++;
        }
    }

    public final void c() {
        if (this.m != null) {
            return;
        }
        int i = 0;
        while (true) {
            lm6 lm6Var = this.o;
            if (i >= lm6Var.b) {
                return;
            }
            boolean d = lm6Var.d(i);
            is1 is1Var = ((is1[]) this.o.d)[i];
            if (d && is1Var != null) {
                is1Var.enable();
            }
            i++;
        }
    }

    public final long d() {
        if (!this.e) {
            return this.g.b;
        }
        long t = this.f ? this.a.t() : Long.MIN_VALUE;
        return t == Long.MIN_VALUE ? this.g.e : t;
    }

    public final long e() {
        return this.g.b + this.p;
    }

    public final void f(float f, kg6 kg6Var, boolean z) {
        this.e = true;
        this.n = this.a.r();
        lm6 j = j(f, kg6Var, z);
        te3 te3Var = this.g;
        long j2 = te3Var.b;
        long j3 = te3Var.e;
        if (j3 != -9223372036854775807L && j2 >= j3) {
            j2 = Math.max(0L, j3 - 1);
        }
        long a = a(j, j2, false, new boolean[this.j.length]);
        long j4 = this.p;
        te3 te3Var2 = this.g;
        this.p = (te3Var2.b - a) + j4;
        this.g = te3Var2.b(a, te3Var2.c);
    }

    public final boolean g() {
        if (this.e) {
            return !this.f || this.a.t() == Long.MIN_VALUE;
        }
        return false;
    }

    public final boolean h() {
        if (this.e) {
            return g() || d() - this.g.b >= -9223372036854775807L;
        }
        return false;
    }

    public final void i() {
        b();
        il3 il3Var = this.l;
        w63 w63Var = this.a;
        try {
            IdentityHashMap identityHashMap = il3Var.d;
            hl3 hl3Var = (hl3) identityHashMap.remove(w63Var);
            hl3Var.getClass();
            hl3Var.a.h(w63Var);
            hl3Var.c.remove(w63Var.a);
            if (!identityHashMap.isEmpty()) {
                il3Var.c();
            }
            il3Var.d(hl3Var);
        } catch (RuntimeException e) {
            ak7.d("MediaPeriodHolder", "Period release failed.", e);
        }
    }

    public final lm6 j(float f, kg6 kg6Var, boolean z) {
        ie1 ie1Var;
        oe1 oe1Var;
        String str;
        String str2;
        int[] iArr;
        cm6[] cm6VarArr;
        int[][][] iArr2;
        int i;
        int i2;
        int[] iArr3;
        gb5 f2;
        gb5 gb5Var;
        int i3;
        int[] iArr4;
        long[][] jArr;
        String str3;
        Pair m;
        CaptioningManager captioningManager;
        Locale locale;
        Pair m2;
        boolean z2;
        Context context;
        int[] iArr5;
        d63 d63Var = this.k;
        ec5[] ec5VarArr = this.j;
        cm6 cm6Var = this.n;
        d63Var.getClass();
        int i4 = 1;
        int[] iArr6 = new int[ec5VarArr.length + 1];
        int length = ec5VarArr.length + 1;
        bm6[][] bm6VarArr = new bm6[length][];
        int[][][] iArr7 = new int[ec5VarArr.length + 1][][];
        for (int i5 = 0; i5 < length; i5++) {
            int i6 = cm6Var.a;
            bm6VarArr[i5] = new bm6[i6];
            iArr7[i5] = new int[i6][];
        }
        int length2 = ec5VarArr.length;
        int[] iArr8 = new int[length2];
        for (int i7 = 0; i7 < length2; i7++) {
            iArr8[i7] = ec5VarArr[i7].supportsMixedMimeTypeAdaptation();
        }
        int i8 = 0;
        while (i8 < cm6Var.a) {
            bm6 a = cm6Var.a(i8);
            int i9 = a.c == 5 ? i4 : 0;
            int length3 = ec5VarArr.length;
            int i10 = i4;
            int i11 = 0;
            int i12 = 0;
            while (i11 < ec5VarArr.length) {
                ec5 ec5Var = ec5VarArr[i11];
                d63 d63Var2 = d63Var;
                cm6 cm6Var2 = cm6Var;
                int i13 = i4;
                int i14 = 0;
                for (int i15 = 0; i15 < a.a; i15++) {
                    i14 = Math.max(i14, ec5Var.supportsFormat(a.d[i15]) & 7);
                }
                int i16 = iArr6[i11] == 0 ? i13 : 0;
                if (i14 > i12 || (i14 == i12 && i9 != 0 && i10 == 0 && i16 != 0)) {
                    i12 = i14;
                    i10 = i16;
                    length3 = i11;
                }
                i11++;
                d63Var = d63Var2;
                cm6Var = cm6Var2;
                i4 = i13;
            }
            d63 d63Var3 = d63Var;
            cm6 cm6Var3 = cm6Var;
            int i17 = i4;
            if (length3 == ec5VarArr.length) {
                iArr5 = new int[a.a];
            } else {
                ec5 ec5Var2 = ec5VarArr[length3];
                int[] iArr9 = new int[a.a];
                for (int i18 = 0; i18 < a.a; i18++) {
                    iArr9[i18] = ec5Var2.supportsFormat(a.d[i18]);
                }
                iArr5 = iArr9;
            }
            int i19 = iArr6[length3];
            bm6VarArr[length3][i19] = a;
            iArr7[length3][i19] = iArr5;
            iArr6[length3] = i19 + 1;
            i8++;
            d63Var = d63Var3;
            cm6Var = cm6Var3;
            i4 = i17;
        }
        d63 d63Var4 = d63Var;
        int i20 = i4;
        cm6[] cm6VarArr2 = new cm6[ec5VarArr.length];
        String[] strArr = new String[ec5VarArr.length];
        int[] iArr10 = new int[ec5VarArr.length];
        for (int i21 = 0; i21 < ec5VarArr.length; i21++) {
            int i22 = iArr6[i21];
            cm6VarArr2[i21] = new cm6((bm6[]) et6.V(i22, bm6VarArr[i21]));
            iArr7[i21] = (int[][]) et6.V(i22, iArr7[i21]);
            strArr[i21] = ec5VarArr[i21].getName();
            iArr10[i21] = ec5VarArr[i21].getTrackType();
        }
        gf gfVar = new gf(iArr10, cm6VarArr2, iArr8, iArr7, new cm6((bm6[]) et6.V(iArr6[ec5VarArr.length], bm6VarArr[ec5VarArr.length])));
        oe1 oe1Var2 = (oe1) d63Var4;
        oe1Var2.h = Thread.currentThread();
        Boolean bool = oe1Var2.k;
        if (bool == null && (context = oe1Var2.d) != null) {
            bool = Boolean.valueOf(et6.Q(context));
            oe1Var2.k = bool;
        }
        if (oe1Var2.g.A0 && Build.VERSION.SDK_INT >= 32 && oe1Var2.i == null) {
            oe1Var2.i = new lx5(oe1Var2.d, new i31(oe1Var2, (byte) 9), bool);
        }
        int i23 = gfVar.a;
        hs1[] hs1VarArr = new hs1[i23];
        oe1.e(gfVar, oe1Var2.g, hs1VarArr);
        oe1.c(gfVar, oe1Var2.g, hs1VarArr);
        oe1.d(gfVar, oe1Var2.g, hs1VarArr);
        ie1 ie1Var2 = oe1Var2.g;
        Context context2 = oe1Var2.d;
        int i24 = gfVar.a;
        Pair g = oe1.g(hs1VarArr, i20);
        if (g == null) {
            int i25 = 0;
            while (true) {
                if (i25 >= i24) {
                    z2 = false;
                    break;
                }
                if (2 == iArr10[i25] && cm6VarArr2[i25].a > 0) {
                    z2 = true;
                    break;
                }
                i25++;
            }
            ya yaVar = new ya((Object) oe1Var2, (Object) ie1Var2, z2, (Object) iArr8, (byte) 3);
            oe1Var = oe1Var2;
            ie1Var = ie1Var2;
            g = oe1.m(1, gfVar, iArr7, yaVar, new mm((byte) 27));
            if (g != null) {
                hs1VarArr[((Integer) g.second).intValue()] = (hs1) g.first;
            }
        } else {
            ie1Var = ie1Var2;
            oe1Var = oe1Var2;
        }
        if (g == null) {
            str = null;
        } else {
            hs1 hs1Var = (hs1) g.first;
            str = hs1Var.a.d[hs1Var.b[0]].d;
        }
        Pair g2 = oe1.g(hs1VarArr, 2);
        Pair g3 = oe1.g(hs1VarArr, 4);
        if (g2 == null && g3 == null) {
            if (ie1Var.w.a == 2) {
                str2 = str;
                m2 = null;
            } else {
                rj rjVar = new rj((Object) ie1Var, (Object) str, (Object) iArr8, (Object) ((!ie1Var.k || context2 == null) ? null : et6.y(context2)), (byte) 7);
                str2 = str;
                m2 = oe1.m(2, gfVar, iArr7, rjVar, new mm((byte) 26));
            }
            Pair m3 = ((ie1Var.E || m2 == null) && ie1Var.w.a != 2) ? oe1.m(4, gfVar, iArr7, new rs0(ie1Var, (byte) 17), new mm((byte) 25)) : null;
            if (m3 != null) {
                hs1VarArr[((Integer) m3.second).intValue()] = (hs1) m3.first;
            } else if (m2 != null) {
                hs1VarArr[((Integer) m2.second).intValue()] = (hs1) m2.first;
            }
        } else {
            str2 = str;
        }
        if (oe1.g(hs1VarArr, 3) == null) {
            if (ie1Var.w.a == 2) {
                m = null;
            } else {
                if (!ie1Var.B || context2 == null || (captioningManager = (CaptioningManager) context2.getSystemService("captioning")) == null || !captioningManager.isEnabled() || (locale = captioningManager.getLocale()) == null) {
                    str3 = null;
                } else {
                    String str4 = et6.a;
                    str3 = locale.toLanguageTag();
                }
                m = oe1.m(3, gfVar, iArr7, new d9((Object) ie1Var, (Object) str2, (Object) str3, (byte) 28), new mm((byte) 28));
            }
            if (m != null) {
                hs1VarArr[((Integer) m.second).intValue()] = (hs1) m.first;
            }
        }
        int a2 = of4.a(0, 0, 0, 0);
        if (ie1Var.w.a == 2) {
            iArr = iArr10;
            cm6VarArr = cm6VarArr2;
            iArr2 = iArr7;
        } else {
            int i26 = ek2.c;
            dk2 dk2Var = new dk2(4);
            int i27 = 0;
            while (i27 < i23) {
                hs1 hs1Var2 = hs1VarArr[i27];
                if (hs1Var2 != null) {
                    bm6 bm6Var = hs1Var2.a;
                    if (!ie1Var.E0.get(i27)) {
                        i2 = i27;
                        if (!ie1Var.I.contains(Integer.valueOf(bm6Var.c))) {
                            dk2Var.f(bm6Var.b);
                            int i28 = 0;
                            while (true) {
                                int[] iArr11 = hs1Var2.b;
                                iArr3 = iArr10;
                                if (i28 < iArr11.length) {
                                    String str5 = bm6Var.d[iArr11[i28]].n;
                                    if (str5 != null) {
                                        dk2Var.c(str5);
                                    }
                                    i28++;
                                    iArr10 = iArr3;
                                } else {
                                    break;
                                }
                            }
                            i27 = i2 + 1;
                            iArr10 = iArr3;
                        }
                        iArr3 = iArr10;
                        i27 = i2 + 1;
                        iArr10 = iArr3;
                    }
                }
                i2 = i27;
                iArr3 = iArr10;
                i27 = i2 + 1;
                iArr10 = iArr3;
            }
            iArr = iArr10;
            ek2 g4 = dk2Var.g();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int i29 = 0;
            while (i29 < i24) {
                if (iArr[i29] != 5) {
                    i = i29;
                } else {
                    cm6 cm6Var4 = cm6VarArr2[i29];
                    i = i29;
                    int i30 = 0;
                    while (i30 < cm6Var4.a) {
                        bm6 a3 = cm6Var4.a(i30);
                        arrayList.add(a3);
                        cm6[] cm6VarArr3 = cm6VarArr2;
                        int[] iArr12 = (int[]) iArr7[i][i30].clone();
                        cm6 cm6Var5 = cm6Var4;
                        int[][][] iArr13 = iArr7;
                        for (int i31 = 0; i31 < iArr12.length; i31++) {
                            String str6 = a3.d[i31].n;
                            if (str6 != null && !g4.contains(str6)) {
                                iArr12[i31] = a2;
                            }
                        }
                        arrayList2.add(iArr12);
                        i30++;
                        cm6Var4 = cm6Var5;
                        cm6VarArr2 = cm6VarArr3;
                        iArr7 = iArr13;
                    }
                }
                i29 = i + 1;
                cm6VarArr2 = cm6VarArr2;
                iArr7 = iArr7;
            }
            cm6VarArr = cm6VarArr2;
            iArr2 = iArr7;
            int size = arrayList.size();
            bm6[] bm6VarArr2 = new bm6[size];
            wy8.p(arrayList.size() == size);
            arrayList.toArray(bm6VarArr2);
            cm6 cm6Var6 = new cm6(bm6VarArr2);
            int size2 = arrayList2.size();
            int[][] iArr14 = new int[size2][];
            wy8.p(arrayList2.size() == size2);
            arrayList2.toArray(iArr14);
            for (int i32 = 0; i32 < i24; i32++) {
                if (iArr[i32] == 5) {
                    hs1 l = oe1.l(cm6Var6, iArr14, ie1Var);
                    hs1VarArr[i32] = l;
                    if (l == null) {
                        break;
                    }
                    Arrays.fill(iArr14[cm6Var6.b(l.a)], a2);
                }
            }
        }
        for (int i33 = 0; i33 < i24; i33++) {
            int i34 = iArr[i33];
            if (i34 != 2 && i34 != 1 && i34 != 3 && i34 != 4 && i34 != 5 && hs1VarArr[i33] == null) {
                hs1VarArr[i33] = oe1.l(cm6VarArr[i33], iArr2[i33], ie1Var);
            }
        }
        oe1.e(gfVar, oe1Var.g, hs1VarArr);
        oe1.c(gfVar, oe1Var.g, hs1VarArr);
        oe1.d(gfVar, oe1Var.g, hs1VarArr);
        wf8 wf8Var = oe1Var.e;
        gb1 gb1Var = oe1Var.b;
        gb1Var.getClass();
        ArrayList arrayList3 = new ArrayList();
        for (hs1 hs1Var3 : hs1VarArr) {
            if (hs1Var3 == null || hs1Var3.b.length <= 1) {
                arrayList3.add(null);
            } else {
                pj2 p = sj2.p();
                p.c(new w6(0L, 0L));
                arrayList3.add(p);
            }
        }
        int length4 = hs1VarArr.length;
        long[][] jArr2 = new long[length4][];
        for (int i35 = 0; i35 < hs1VarArr.length; i35++) {
            hs1 hs1Var4 = hs1VarArr[i35];
            if (hs1Var4 == null) {
                jArr2[i35] = new long[0];
            } else {
                int[] iArr15 = hs1Var4.b;
                jArr2[i35] = new long[iArr15.length];
                for (int i36 = 0; i36 < iArr15.length; i36++) {
                    long j = hs1Var4.a.d[iArr15[i36]].k;
                    long[] jArr3 = jArr2[i35];
                    if (j == -1) {
                        j = 0;
                    }
                    jArr3[i36] = j;
                }
                Arrays.sort(jArr2[i35]);
            }
        }
        int[] iArr16 = new int[length4];
        long[] jArr4 = new long[length4];
        for (int i37 = 0; i37 < length4; i37++) {
            long[] jArr5 = jArr2[i37];
            jArr4[i37] = jArr5.length == 0 ? 0L : jArr5[0];
        }
        x6.u(arrayList3, jArr4);
        uz7.b(2, "expectedValuesPerKey");
        TreeMap treeMap = new TreeMap(gz3.b);
        rx3 rx3Var = new rx3();
        uz7.b(2, "expectedValuesPerKey");
        sx3 sx3Var = new sx3(treeMap);
        sx3Var.h = rx3Var;
        int i38 = 0;
        loop13: while (true) {
            if (i38 < length4) {
                long[] jArr6 = jArr2[i38];
                if (jArr6.length <= 1) {
                    i3 = length4;
                    iArr4 = iArr16;
                    jArr = jArr2;
                } else {
                    int length5 = jArr6.length;
                    double[] dArr = new double[length5];
                    i3 = length4;
                    int i39 = 0;
                    while (true) {
                        long[] jArr7 = jArr2[i38];
                        iArr4 = iArr16;
                        double d = 0.0d;
                        jArr = jArr2;
                        if (i39 >= jArr7.length) {
                            break;
                        }
                        long j2 = jArr7[i39];
                        if (j2 != -1) {
                            d = Math.log(j2);
                        }
                        dArr[i39] = d;
                        i39++;
                        iArr16 = iArr4;
                        jArr2 = jArr;
                    }
                    int i40 = length5 - 1;
                    double d2 = dArr[i40] - dArr[0];
                    int i41 = 0;
                    while (i41 < i40) {
                        double d3 = dArr[i41];
                        int i42 = i41 + 1;
                        Double valueOf = Double.valueOf(d2 == 0.0d ? 1.0d : (((d3 + dArr[i42]) * 0.5d) - dArr[0]) / d2);
                        double d4 = d2;
                        Integer valueOf2 = Integer.valueOf(i38);
                        Map map = sx3Var.e;
                        Collection collection = (Collection) map.get(valueOf);
                        if (collection == null) {
                            Collection m4 = sx3Var.m();
                            if (!m4.add(valueOf2)) {
                                gk3.d("New Collection violated the Collection spec");
                                f2 = null;
                                break loop13;
                            }
                            sx3Var.f++;
                            map.put(valueOf, m4);
                        } else if (collection.add(valueOf2)) {
                            sx3Var.f++;
                        }
                        d2 = d4;
                        i41 = i42;
                    }
                }
                i38++;
                length4 = i3;
                iArr16 = iArr4;
                jArr2 = jArr;
            } else {
                int[] iArr17 = iArr16;
                long[][] jArr8 = jArr2;
                Collection collection2 = sx3Var.c;
                if (collection2 == null) {
                    collection2 = new m2(sx3Var, (byte) 1);
                    sx3Var.c = collection2;
                }
                sj2 q = sj2.q(collection2);
                for (int i43 = 0; i43 < q.size(); i43++) {
                    int intValue = ((Integer) q.get(i43)).intValue();
                    int i44 = iArr17[intValue] + 1;
                    iArr17[intValue] = i44;
                    jArr4[intValue] = jArr8[intValue][i44];
                    x6.u(arrayList3, jArr4);
                }
                for (int i45 = 0; i45 < hs1VarArr.length; i45++) {
                    if (arrayList3.get(i45) != null) {
                        jArr4[i45] = jArr4[i45] << 1;
                    }
                }
                x6.u(arrayList3, jArr4);
                pj2 p2 = sj2.p();
                for (int i46 = 0; i46 < arrayList3.size(); i46++) {
                    pj2 pj2Var = (pj2) arrayList3.get(i46);
                    p2.c(pj2Var == null ? gb5.e : pj2Var.f());
                }
                f2 = p2.f();
            }
        }
        is1[] is1VarArr = new is1[hs1VarArr.length];
        for (int i47 = 0; i47 < hs1VarArr.length; i47++) {
            hs1 hs1Var5 = hs1VarArr[i47];
            if (hs1Var5 != null) {
                int[] iArr18 = hs1Var5.b;
                if (iArr18.length != 0) {
                    int length6 = iArr18.length;
                    bm6 bm6Var2 = hs1Var5.a;
                    is1VarArr[i47] = length6 == 1 ? new ey1(0, bm6Var2, new int[]{iArr18[0]}) : new x6(bm6Var2, iArr18, gb1Var, (sj2) f2.get(i47));
                }
            }
        }
        fc5[] fc5VarArr = new fc5[i23];
        for (int i48 = 0; i48 < i23; i48++) {
            fc5VarArr[i48] = (oe1Var.g.E0.get(i48) || oe1Var.g.I.contains(Integer.valueOf(((int[]) gfVar.b)[i48])) || (((int[]) gfVar.b)[i48] != -2 && is1VarArr[i48] == null)) ? null : fc5.c;
        }
        oe1Var.g.getClass();
        ie1 ie1Var3 = oe1Var.g;
        if (ie1Var3.w.a != 0) {
            int i49 = 0;
            int i50 = 0;
            int i51 = -1;
            while (true) {
                if (i49 < gfVar.a) {
                    int i52 = ((int[]) gfVar.b)[i49];
                    is1 is1Var = is1VarArr[i49];
                    if (i52 != 1) {
                        if (is1Var != null) {
                            break;
                        }
                    } else if (is1Var != null && is1Var.length() == 1) {
                        if (oe1.k(ie1Var3, iArr2[i49][((cm6[]) gfVar.c)[i49].b(is1Var.c())][is1Var.j(0)], is1Var.m())) {
                            i50++;
                            i51 = i49;
                        }
                    }
                    i49++;
                } else if (i50 == 1) {
                    int i53 = ie1Var3.w.b ? 1 : 2;
                    fc5 fc5Var = fc5VarArr[i51];
                    fc5VarArr[i51] = new fc5(i53, fc5Var != null && fc5Var.b);
                }
            }
        }
        Pair create = Pair.create(fc5VarArr, is1VarArr);
        is1[] is1VarArr2 = (is1[]) create.second;
        int length7 = is1VarArr2.length;
        List[] listArr = new List[length7];
        for (int i54 = 0; i54 < is1VarArr2.length; i54++) {
            is1 is1Var2 = is1VarArr2[i54];
            if (is1Var2 != null) {
                gb5Var = sj2.u(is1Var2);
            } else {
                qj2 qj2Var = sj2.b;
                gb5Var = gb5.e;
            }
            listArr[i54] = gb5Var;
        }
        pj2 pj2Var2 = new pj2(4);
        int i55 = 0;
        while (true) {
            int i56 = gfVar.a;
            cm6[] cm6VarArr4 = (cm6[]) gfVar.c;
            if (i55 >= i56) {
                break;
            }
            cm6 cm6Var7 = cm6VarArr4[i55];
            int i57 = 0;
            while (i57 < cm6Var7.a) {
                bm6 a4 = cm6Var7.a(i57);
                int i58 = cm6VarArr4[i55].a(i57).a;
                int[] iArr19 = new int[i58];
                int i59 = 0;
                int i60 = 0;
                while (i60 < i58) {
                    List[] listArr2 = listArr;
                    if ((((int[][][]) gfVar.e)[i55][i57][i60] & 7) == 4) {
                        iArr19[i59] = i60;
                        i59++;
                    }
                    i60++;
                    listArr = listArr2;
                }
                List[] listArr3 = listArr;
                int[] copyOf = Arrays.copyOf(iArr19, i59);
                int i61 = 16;
                int i62 = i55;
                int i63 = 0;
                String str7 = null;
                boolean z3 = false;
                int i64 = 0;
                while (i63 < copyOf.length) {
                    int[] iArr20 = copyOf;
                    String str8 = cm6VarArr4[i62].a(i57).d[copyOf[i63]].t;
                    int i65 = i64 + 1;
                    if (i64 == 0) {
                        str7 = str8;
                    } else {
                        z3 |= !Objects.equals(str7, str8);
                    }
                    i61 = Math.min(i61, ((int[][][]) gfVar.e)[i62][i57][i63] & 24);
                    i63++;
                    i64 = i65;
                    copyOf = iArr20;
                }
                if (z3) {
                    i61 = Math.min(i61, ((int[]) gfVar.d)[i62]);
                }
                boolean z4 = i61 != 0;
                int i66 = a4.a;
                int[] iArr21 = new int[i66];
                boolean[] zArr = new boolean[i66];
                int i67 = 0;
                while (i67 < a4.a) {
                    iArr21[i67] = ((int[][][]) gfVar.e)[i62][i57][i67] & 7;
                    int i68 = 0;
                    boolean z5 = false;
                    while (i68 < length7) {
                        List list = listArr3[i68];
                        int i69 = length7;
                        cm6 cm6Var8 = cm6Var7;
                        int i70 = 0;
                        while (true) {
                            if (i70 < list.size()) {
                                is1 is1Var3 = (is1) list.get(i70);
                                int i71 = i70;
                                if (is1Var3.c().equals(a4) && is1Var3.t(i67) != -1) {
                                    z5 = true;
                                    break;
                                }
                                i70 = i71 + 1;
                            }
                        }
                        i68++;
                        length7 = i69;
                        cm6Var7 = cm6Var8;
                    }
                    zArr[i67] = z5;
                    i67++;
                    cm6Var7 = cm6Var7;
                }
                pj2Var2.c(new mm6(a4, z4, iArr21, zArr));
                i57++;
                listArr = listArr3;
                i55 = i62;
                length7 = length7;
                cm6Var7 = cm6Var7;
            }
            i55++;
        }
        cm6 cm6Var9 = (cm6) gfVar.f;
        for (int i72 = 0; i72 < cm6Var9.a; i72++) {
            bm6 a5 = cm6Var9.a(i72);
            int[] iArr22 = new int[a5.a];
            Arrays.fill(iArr22, 0);
            pj2Var2.c(new mm6(a5, false, iArr22, new boolean[a5.a]));
        }
        lm6 lm6Var = new lm6((fc5[]) create.first, (is1[]) create.second, new nm6(pj2Var2.f()), gfVar);
        for (int i73 = 0; i73 < lm6Var.b; i73++) {
            boolean d5 = lm6Var.d(i73);
            is1[] is1VarArr3 = (is1[]) lm6Var.d;
            if (d5) {
                wy8.p(is1VarArr3[i73] != null || this.j[i73].getTrackType() == -2);
            } else {
                wy8.p(is1VarArr3[i73] == null);
            }
        }
        for (is1 is1Var4 : (is1[]) lm6Var.d) {
            if (is1Var4 != null) {
                is1Var4.p(f);
                is1Var4.h(z);
            }
        }
        return lm6Var;
    }
}
