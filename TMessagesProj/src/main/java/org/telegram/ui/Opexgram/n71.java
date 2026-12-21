package org.telegram.ui.Opexgram;
import android.util.Pair;
import android.util.SparseArray;
import java.util.Objects;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class n71 implements re3, zq5 {
    public static final Pattern O = Pattern.compile("CC([1-4])=(.+)");
    public static final Pattern P = Pattern.compile("([1-4])=lang:(\\w+)(,.+)?");
    public ty0 F;
    public j71 G;
    public int H;
    public List I;
    public boolean K;
    public long L;
    public final long M;
    public boolean N;
    public final int a;
    public final ni3 b;
    public final um6 c;
    public final jl1 d;
    public final kf9 e;
    public final ir5 f;
    public final long h;
    public final ty2 l;
    public final di n;
    public final cm6 p;
    public final m71[] r;
    public final wf8 s;
    public final cy4 t;
    public final gg w;
    public final gl1 x;
    public qe3 y;
    public boolean J = true;
    public ht0[] z = new ht0[0];
    public kq1[] E = new kq1[0];
    public final IdentityHashMap v = new IdentityHashMap();

    /* JADX WARN: Multi-variable type inference failed */
    public n71(int i, j71 j71Var, ir5 ir5Var, int i2, ni3 ni3Var, um6 um6Var, jl1 jl1Var, gl1 gl1Var, kf9 kf9Var, gg ggVar, long j, ty2 ty2Var, di diVar, wf8 wf8Var, j53 j53Var, ey4 ey4Var) {
        int i3;
        int[][] iArr;
        boolean[] zArr;
        t02[][] t02VarArr;
        t02[] t02VarArr2;
        qf1 f;
        Integer num;
        ni3 ni3Var2 = ni3Var;
        jl1 jl1Var2 = jl1Var;
        this.a = i;
        this.G = j71Var;
        this.f = ir5Var;
        this.H = i2;
        this.b = ni3Var2;
        this.c = um6Var;
        this.d = jl1Var2;
        this.x = gl1Var;
        this.e = kf9Var;
        this.w = ggVar;
        this.h = j;
        this.l = ty2Var;
        this.n = diVar;
        this.s = wf8Var;
        boolean z = true;
        this.t = new cy4(j71Var, j53Var, diVar);
        int i4 = 0;
        wf8Var.getClass();
        qj2 qj2Var = sj2.b;
        gb5 gb5Var = gb5.e;
        this.F = new ty0(gb5Var, gb5Var);
        tu4 b = j71Var.b(i2);
        List list = b.d;
        this.I = list;
        List list2 = b.c;
        int size = list2.size();
        HashMap hashMap = new HashMap(xu8.a(size));
        ArrayList arrayList = new ArrayList(size);
        SparseArray sparseArray = new SparseArray(size);
        for (int i5 = 0; i5 < size; i5++) {
            hashMap.put(Long.valueOf(((u6) list2.get(i5)).a), Integer.valueOf(i5));
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(i5));
            arrayList.add(arrayList2);
            sparseArray.put(i5, arrayList2);
        }
        int i6 = 0;
        while (i6 < size) {
            u6 u6Var = (u6) list2.get(i6);
            List list3 = u6Var.e;
            List list4 = u6Var.f;
            boolean z2 = z;
            qf1 f2 = f("http://dashif.org/guidelines/trickmode", list3);
            f2 = f2 == null ? f("http://dashif.org/guidelines/trickmode", list4) : f2;
            int intValue = (f2 == null || (num = (Integer) hashMap.get(Long.valueOf(Long.parseLong(f2.b)))) == null || !c(u6Var, (u6) list2.get(num.intValue()))) ? i6 : num.intValue();
            if (intValue == i6 && (f = f("urn:mpeg:dash:adaptation-set-switching:2016", list4)) != null) {
                String str = f.b;
                String str2 = et6.a;
                String[] split = str.split(",", -1);
                int length = split.length;
                for (int i7 = i4; i7 < length; i7++) {
                    Integer num2 = (Integer) hashMap.get(Long.valueOf(Long.parseLong(split[i7])));
                    if (num2 != null && c(u6Var, (u6) list2.get(num2.intValue()))) {
                        intValue = Math.min(intValue, num2.intValue());
                    }
                }
            }
            if (intValue != i6) {
                List list5 = (List) sparseArray.get(i6);
                List list6 = (List) sparseArray.get(intValue);
                list6.addAll(list5);
                sparseArray.put(i6, list6);
                arrayList.remove(list5);
            }
            i6++;
            z = z2;
            i4 = 0;
        }
        boolean z3 = z;
        int size2 = arrayList.size();
        int[][] iArr2 = new int[size2][];
        for (int i8 = 0; i8 < size2; i8++) {
            int[] e = wr8.e((Collection) arrayList.get(i8));
            iArr2[i8] = e;
            Arrays.sort(e);
        }
        boolean[] zArr2 = new boolean[size2];
        t02[][] t02VarArr3 = new t02[size2][];
        int i9 = 0;
        int i10 = 0;
        while (i9 < size2) {
            int[] iArr3 = iArr2[i9];
            int length2 = iArr3.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length2) {
                    iArr = iArr2;
                    break;
                }
                List list7 = ((u6) list2.get(iArr3[i11])).c;
                iArr = iArr2;
                for (int i12 = 0; i12 < list7.size(); i12++) {
                    if (!((xc5) list7.get(i12)).d.isEmpty()) {
                        zArr2[i9] = z3;
                        i10++;
                        break;
                    }
                }
                i11++;
                iArr2 = iArr;
            }
            int[] iArr4 = iArr[i9];
            int length3 = iArr4.length;
            int i13 = 0;
            while (true) {
                if (i13 >= length3) {
                    zArr = zArr2;
                    t02VarArr = t02VarArr3;
                    t02VarArr2 = new t02[0];
                    break;
                }
                int i14 = iArr4[i13];
                u6 u6Var2 = (u6) list2.get(i14);
                List list8 = ((u6) list2.get(i14)).d;
                int[] iArr5 = iArr4;
                int i15 = 0;
                while (i15 < list8.size()) {
                    qf1 qf1Var = (qf1) list8.get(i15);
                    zArr = zArr2;
                    t02VarArr = t02VarArr3;
                    if ("urn:scte:dash:cc:cea-608:2015".equals(qf1Var.a)) {
                        s02 s02Var = new s02();
                        s02Var.s = ev3.n("application/cea-608");
                        s02Var.a = x93.i(u6Var2.a, ":cea608", new StringBuilder());
                        t02VarArr2 = n(qf1Var, O, new t02(s02Var));
                        break;
                    }
                    if ("urn:scte:dash:cc:cea-708:2015".equals(qf1Var.a)) {
                        s02 s02Var2 = new s02();
                        s02Var2.s = ev3.n("application/cea-708");
                        s02Var2.a = x93.i(u6Var2.a, ":cea708", new StringBuilder());
                        t02VarArr2 = n(qf1Var, P, new t02(s02Var2));
                        break;
                    }
                    i15++;
                    t02VarArr3 = t02VarArr;
                    zArr2 = zArr;
                }
                i13++;
                iArr4 = iArr5;
            }
            t02VarArr[i9] = t02VarArr2;
            i10 += t02VarArr2.length;
            i9++;
            t02VarArr3 = t02VarArr;
            iArr2 = iArr;
            zArr2 = zArr;
        }
        int[][] iArr6 = iArr2;
        boolean[] zArr3 = zArr2;
        t02[][] t02VarArr4 = t02VarArr3;
        int size3 = list.size() + i10 + size2;
        bm6[] bm6VarArr = new bm6[size3];
        m71[] m71VarArr = new m71[size3];
        int i16 = 0;
        int i17 = 0;
        while (i17 < size2) {
            int[] iArr7 = iArr6[i17];
            ArrayList arrayList3 = new ArrayList();
            for (int i18 : iArr7) {
                arrayList3.addAll(((u6) list2.get(i18)).c);
            }
            int size4 = arrayList3.size();
            t02[] t02VarArr5 = new t02[size4];
            int i19 = 0;
            while (i19 < size4) {
                int i20 = size2;
                t02 t02Var = ((xc5) arrayList3.get(i19)).a;
                int i21 = i16;
                s02 a = t02Var.a();
                a.W = jl1Var2.h(t02Var);
                t02VarArr5[i19] = new t02(a);
                i19++;
                size2 = i20;
                i16 = i21;
            }
            int i22 = size2;
            int i23 = i16;
            u6 u6Var3 = (u6) list2.get(iArr7[0]);
            long j2 = u6Var3.a;
            String l = j2 != -1 ? Long.toString(j2) : rq5.o(i17, "unset:");
            int i24 = i23 + 1;
            if (zArr3[i17]) {
                i3 = i23 + 2;
            } else {
                i3 = i24;
                i24 = -1;
            }
            int i25 = t02VarArr4[i17].length != 0 ? i3 : -1;
            m(ni3Var2, t02VarArr5);
            List list9 = list2;
            bm6VarArr[i23] = new bm6(l, t02VarArr5);
            int i26 = i23;
            m71VarArr[i26] = new m71(u6Var3.b, 0, iArr7, i23, i24, i25, t02VarArr4[i17].length, -1, null);
            int i27 = -1;
            if (i24 != -1) {
                String k = nv1.k(l, ":emsg");
                s02 s02Var3 = new s02();
                s02Var3.a = k;
                s02Var3.s = ev3.n("application/x-emsg");
                s02Var3.m = l;
                t02[] t02VarArr6 = new t02[z3];
                t02VarArr6[0] = new t02(s02Var3);
                bm6VarArr[i24] = new bm6(k, t02VarArr6);
                m71 m71Var = new m71(5, 1, iArr7, i26, -1, -1, -1, -1, null);
                i26 = i26;
                m71VarArr[i24] = m71Var;
                i27 = -1;
            }
            if (i25 != i27) {
                t02[] t02VarArr7 = t02VarArr4[i17];
                m(ni3Var2, t02VarArr7);
                int i28 = 0;
                while (i28 < t02VarArr7.length) {
                    t02 t02Var2 = t02VarArr7[i28];
                    t02[] t02VarArr8 = t02VarArr4[i17];
                    s02 a2 = t02Var2.a();
                    a2.m = l;
                    int i29 = i26;
                    t02VarArr8[i28] = new t02(a2);
                    m71VarArr[i25] = new m71(3, 1, iArr7, i29, -1, -1, -1, -1, t02Var2);
                    bm6VarArr[i25] = new bm6(l + ":cc:" + i28, t02VarArr4[i17][i28]);
                    i25++;
                    i28++;
                    i26 = i29;
                }
                i3 += t02VarArr7.length;
            }
            i16 = i3;
            i17++;
            size2 = i22;
            ni3Var2 = ni3Var;
            jl1Var2 = jl1Var;
            list2 = list9;
            z3 = true;
        }
        int i30 = 0;
        while (i30 < list.size()) {
            lq1 lq1Var = (lq1) list.get(i30);
            s02 s02Var4 = new s02();
            s02Var4.a = lq1Var.a();
            s02Var4.s = ev3.n("application/x-emsg");
            bm6VarArr[i16] = new bm6(xu0.r(i30, ":", new StringBuilder(lq1Var.a())), new t02(s02Var4));
            m71VarArr[i16] = new m71(5, 2, new int[0], -1, -1, -1, -1, i30, null);
            i30++;
            i16++;
        }
        Pair create = Pair.create(new cm6(bm6VarArr), m71VarArr);
        this.p = (cm6) create.first;
        this.r = (m71[]) create.second;
        this.M = Long.MIN_VALUE;
    }

    public static boolean c(u6 u6Var, u6 u6Var2) {
        int i = u6Var.b;
        List list = u6Var.c;
        int i2 = u6Var2.b;
        List list2 = u6Var2.c;
        if (i == i2) {
            if (list.isEmpty() || list2.isEmpty()) {
                return true;
            }
            t02 t02Var = ((xc5) list.get(0)).a;
            t02 t02Var2 = ((xc5) list2.get(0)).a;
            int i3 = t02Var.f & (-16385);
            int i4 = t02Var2.f & (-16385);
            if (Objects.equals(t02Var.d, t02Var2.d) && i3 == i4) {
                return true;
            }
        }
        return false;
    }

    public static qf1 f(String str, List list) {
        for (int i = 0; i < list.size(); i++) {
            qf1 qf1Var = (qf1) list.get(i);
            if (str.equals(qf1Var.a)) {
                return qf1Var;
            }
        }
        return null;
    }

    public static void m(ni3 ni3Var, t02[] t02VarArr) {
        for (int i = 0; i < t02VarArr.length; i++) {
            t02 t02Var = t02VarArr[i];
            k50 k50Var = (k50) ni3Var.c;
            if (k50Var.b && ((do9) k50Var.c).supportsFormat(t02Var)) {
                s02 a = t02Var.a();
                String str = t02Var.l;
                a.s = ev3.n("application/x-media3-cues");
                a.T = ((do9) k50Var.c).g(t02Var);
                StringBuilder sb = new StringBuilder();
                sb.append(t02Var.t);
                sb.append(str != null ? " ".concat(str) : "");
                a.k = sb.toString();
                a.x = Long.MAX_VALUE;
                t02Var = new t02(a);
            }
            t02VarArr[i] = t02Var;
        }
    }

    public static t02[] n(qf1 qf1Var, Pattern pattern, t02 t02Var) {
        String str = qf1Var.b;
        if (str == null) {
            return new t02[]{t02Var};
        }
        String str2 = et6.a;
        String[] split = str.split(";", -1);
        t02[] t02VarArr = new t02[split.length];
        for (int i = 0; i < split.length; i++) {
            Matcher matcher = pattern.matcher(split[i]);
            if (!matcher.matches()) {
                return new t02[]{t02Var};
            }
            int parseInt = Integer.parseInt(matcher.group(1));
            s02 a = t02Var.a();
            a.a = t02Var.a + ":" + parseInt;
            a.S = parseInt;
            a.d = matcher.group(2);
            t02VarArr[i] = new t02(a);
        }
        return t02VarArr;
    }

    @Override // zq5
    public final void b(ar5 ar5Var) {
        this.y.b(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0278 A[LOOP:10: B:137:0x0276->B:138:0x0278, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x028b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r1v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r29v0 */
    /* JADX WARN: Type inference failed for: r29v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r29v2 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v35 */
    /* JADX WARN: Type inference failed for: r9v8 */
    @Override // re3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long d(is1[] is1VarArr, boolean[] zArr, ij5[] ij5VarArr, boolean[] zArr2, long j) {
        int i;
        boolean z;
        int[] iArr;
        int[] iArr2;
        int i2;
        int i3;
        int i4;
        bm6 bm6Var;
        int i5;
        by4 by4Var;
        int[] iArr3;
        long j2;
        boolean z2;
        boolean z3;
        is1[] is1VarArr2 = is1VarArr;
        int[] iArr4 = new int[is1VarArr2.length];
        int i6 = 0;
        int i7 = 0;
        while (true) {
            i = -1;
            if (i7 >= is1VarArr2.length) {
                break;
            }
            is1 is1Var = is1VarArr2[i7];
            if (is1Var != null) {
                iArr4[i7] = this.p.b(is1Var.c());
            } else {
                iArr4[i7] = -1;
            }
            i7++;
        }
        for (int i8 = 0; i8 < is1VarArr2.length; i8++) {
            if (is1VarArr2[i8] == null || !zArr[i8]) {
                ij5 r4 = ij5VarArr[i8];
                if (r4 instanceof ht0) {
                    ((ht0) r4).D(this);
                } else if (r4 instanceof gt0) {
                    gt0 gt0Var = (gt0) r4;
                    boolean[] zArr3 = gt0Var.e.d;
                    int i9 = gt0Var.c;
                    wy8.p(zArr3[i9]);
                    zArr3[i9] = false;
                }
                ij5VarArr[i8] = null;
            }
        }
        int i10 = 0;
        while (true) {
            z = true;
            if (i10 >= is1VarArr2.length) {
                break;
            }
            ij5 r42 = ij5VarArr[i10];
            if ((r42 instanceof ep1) || (r42 instanceof gt0)) {
                int j3 = j(i10, iArr4);
                if (j3 == -1) {
                    z3 = ij5VarArr[i10] instanceof ep1;
                } else {
                    ij5 r10 = ij5VarArr[i10];
                    z3 = (r10 instanceof gt0) && ((gt0) r10).a == ij5VarArr[j3];
                }
                if (!z3) {
                    ij5 r43 = ij5VarArr[i10];
                    if (r43 instanceof gt0) {
                        gt0 gt0Var2 = (gt0) r43;
                        boolean[] zArr4 = gt0Var2.e.d;
                        int i11 = gt0Var2.c;
                        wy8.p(zArr4[i11]);
                        zArr4[i11] = false;
                    }
                    ij5VarArr[i10] = null;
                }
            }
            i10++;
        }
        int i12 = 0;
        while (i12 < is1VarArr2.length) {
            is1 is1Var2 = is1VarArr2[i12];
            if (is1Var2 == null) {
                iArr2 = iArr4;
                i2 = i6;
                i3 = i12;
            } else {
                ij5 r12 = ij5VarArr[i12];
                if (r12 == null) {
                    zArr2[i12] = z;
                    m71 m71Var = this.r[iArr4[i12]];
                    byte b = m71Var.c;
                    if (b == 0) {
                        int i13 = m71Var.f;
                        int r29 = i13 != i ? z ? 1 : 0 : i6;
                        if (r29 != 0) {
                            bm6Var = this.p.a(i13);
                            i4 = z ? 1 : 0;
                        } else {
                            i4 = i6;
                            bm6Var = null;
                        }
                        pj2 p = sj2.p();
                        int i14 = i6;
                        if (m71Var.g != i) {
                            int i15 = i14;
                            z = z;
                            while (i15 < m71Var.h) {
                                m71[] m71VarArr = this.r;
                                boolean z4 = z == true ? 1 : 0;
                                t02 t02Var = m71VarArr[m71Var.g + i15].i;
                                if (t02Var != null) {
                                    p.c(t02Var);
                                }
                                i15++;
                                z = z4 ? 1 : 0;
                            }
                        }
                        int i16 = z;
                        gb5 f = p.f();
                        int i17 = i4 + f.d;
                        int i18 = i12;
                        t02[] t02VarArr = new t02[i17];
                        int[] iArr5 = new int[i17];
                        if (r29 != 0) {
                            t02VarArr[i14] = bm6Var.d[i14];
                            iArr5[i14] = 5;
                            i5 = i16;
                        } else {
                            i5 = i14;
                        }
                        pj2 p2 = sj2.p();
                        for (int i19 = i14; i19 < f.d; i19++) {
                            t02 t02Var2 = (t02) f.get(i19);
                            t02VarArr[i5] = t02Var2;
                            iArr5[i5] = 3;
                            p2.c(t02Var2);
                            i5++;
                        }
                        gb5 f2 = p2.f();
                        if (!this.G.d || r29 == 0) {
                            by4Var = null;
                        } else {
                            cy4 cy4Var = this.t;
                            by4Var = new by4(cy4Var, cy4Var.a);
                        }
                        j71 j71Var = this.G;
                        int i20 = this.H;
                        int[] iArr6 = m71Var.a;
                        long d = j71Var.d(i20);
                        List list = j71Var.b(i20).c;
                        int i21 = i14;
                        while (true) {
                            if (i21 >= iArr6.length) {
                                iArr3 = iArr4;
                                j2 = -9223372036854775807L;
                                break;
                            }
                            List list2 = ((u6) list.get(iArr6[i21])).c;
                            iArr3 = iArr4;
                            for (int i22 = i14; i22 < list2.size(); i22++) {
                                t71 c = ((xc5) list2.get(i22)).c();
                                if (c != null && c.H(d) != 0) {
                                    j2 = c.b(c.x(j, d));
                                    break;
                                }
                            }
                            i21++;
                            iArr4 = iArr3;
                        }
                        long j4 = j2;
                        if (this.J) {
                            j71 j71Var2 = this.G;
                            int i23 = this.H;
                            int[] iArr7 = m71Var.a;
                            List list3 = j71Var2.b(i23).c;
                            pj2 p3 = sj2.p();
                            int length = iArr7.length;
                            for (int i24 = i14; i24 < length; i24++) {
                                p3.d(((u6) list3.get(iArr7[i24])).c);
                            }
                            gb5 f3 = p3.f();
                            for (int i25 = i14; i25 < is1Var2.length(); i25++) {
                                t02 t02Var3 = ((xc5) f3.get(is1Var2.j(i25))).a;
                                if (!ev3.a(t02Var3.t, t02Var3.l)) {
                                    r13 = i16;
                                    break;
                                }
                            }
                        }
                        r13 = i14;
                        ni3 ni3Var = this.b;
                        ty2 ty2Var = this.l;
                        j71 j71Var3 = this.G;
                        ir5 ir5Var = this.f;
                        int i26 = this.H;
                        int[] iArr8 = m71Var.a;
                        int i27 = m71Var.b;
                        long j5 = this.h;
                        um6 um6Var = this.c;
                        s81 createDataSource = ((q81) ni3Var.b).createDataSource();
                        if (um6Var != null) {
                            createDataSource.addTransferListener(um6Var);
                        }
                        i3 = i18;
                        by4 by4Var2 = by4Var;
                        iArr2 = iArr3;
                        ht0 ht0Var = new ht0(m71Var.b, iArr5, t02VarArr, new kb1((k50) ni3Var.c, ty2Var, j71Var3, ir5Var, i26, iArr8, is1Var2, i27, createDataSource, j5, r29, f2, by4Var), this, this.n, j, this.d, this.x, this.e, this.w, r13, j4, null);
                        long j6 = this.M;
                        if (ht0Var.N) {
                            long j7 = ht0Var.M;
                            if (j7 != Long.MIN_VALUE && (j6 == Long.MIN_VALUE || j6 > j7)) {
                                z2 = true;
                                ht0Var.M = j6;
                                ht0Var.t.D(j6);
                                for (gj5 gj5Var : ht0Var.v) {
                                    gj5Var.D(j6);
                                }
                                i2 = 0;
                                if (z2) {
                                    ht0Var.N = false;
                                    ht0Var.f.b(ht0Var);
                                }
                                synchronized (this) {
                                    this.v.put(ht0Var, by4Var2);
                                }
                                ij5VarArr[i3] = ht0Var;
                            }
                        }
                        z2 = false;
                        ht0Var.M = j6;
                        ht0Var.t.D(j6);
                        while (r9 < r6) {
                        }
                        i2 = 0;
                        if (z2) {
                        }
                        synchronized (this) {
                        }
                    } else {
                        iArr2 = iArr4;
                        i2 = i6;
                        i3 = i12;
                        if (b == 2) {
                            ij5VarArr[i3] = new kq1((lq1) this.I.get(m71Var.d), is1Var2.c().d[i2], this.G.d);
                        }
                    }
                } else {
                    iArr2 = iArr4;
                    i2 = i6;
                    i3 = i12;
                    if (r12 instanceof ht0) {
                        ((ht0) r12).e.i = is1Var2;
                    }
                }
            }
            i12 = i3 + 1;
            is1VarArr2 = is1VarArr;
            i6 = i2;
            iArr4 = iArr2;
            i = -1;
            z = true;
        }
        int[] iArr9 = iArr4;
        int r1 = i6;
        int i28 = r1;
        while (i28 < is1VarArr.length) {
            if (ij5VarArr[i28] != null || is1VarArr[i28] == null) {
                iArr = iArr9;
            } else {
                iArr = iArr9;
                m71 m71Var2 = this.r[iArr[i28]];
                if (m71Var2.c != 1) {
                    continue;
                } else {
                    int j8 = j(i28, iArr);
                    if (j8 != -1) {
                        ht0 ht0Var2 = (ht0) ij5VarArr[j8];
                        int i29 = m71Var2.b;
                        boolean[] zArr5 = ht0Var2.d;
                        gj5[] gj5VarArr = ht0Var2.v;
                        for (int i30 = r1; i30 < gj5VarArr.length; i30++) {
                            if (ht0Var2.b[i30] == i29) {
                                wy8.p(!zArr5[i30]);
                                zArr5[i30] = true;
                                gj5VarArr[i30].C(j, true);
                                ij5VarArr[i28] = new gt0(ht0Var2, ht0Var2, gj5VarArr[i30], i30);
                            }
                        }
                        le6.d();
                        return 0L;
                    }
                    ij5VarArr[i28] = new ep1();
                }
            }
            i28++;
            iArr9 = iArr;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int length2 = ij5VarArr.length;
        for (int i31 = r1; i31 < length2; i31++) {
            ij5 r9 = ij5VarArr[i31];
            if (r9 instanceof ht0) {
                ht0 ht0Var3 = (ht0) r9;
                if (this.K) {
                    ht0Var3.K = true;
                }
                arrayList.add(ht0Var3);
            } else if (r9 instanceof kq1) {
                arrayList2.add((kq1) r9);
            }
        }
        ht0[] ht0VarArr = new ht0[arrayList.size()];
        this.z = ht0VarArr;
        arrayList.toArray(ht0VarArr);
        kq1[] kq1VarArr = new kq1[arrayList2.size()];
        this.E = kq1VarArr;
        arrayList2.toArray(kq1VarArr);
        wf8 wf8Var = this.s;
        AbstractList b2 = ut8.b(arrayList, new m50((byte) 4));
        wf8Var.getClass();
        this.F = new ty0(arrayList, b2);
        if (this.J) {
            this.J = r1;
            this.L = j;
            if (!this.K) {
                ht0[] ht0VarArr2 = this.z;
                int length3 = ht0VarArr2.length;
                int i32 = r1;
                while (true) {
                    if (i32 >= length3) {
                        break;
                    }
                    if (ht0VarArr2[i32].A()) {
                        this.N = true;
                        ht0[] ht0VarArr3 = this.z;
                        int length4 = ht0VarArr3.length;
                        for (int i33 = r1; i33 < length4; i33++) {
                            ht0VarArr3[i33].L = true;
                        }
                    } else {
                        i32++;
                    }
                }
            }
        }
        return j;
    }

    @Override // re3
    public final void e() {
        this.K = true;
    }

    @Override // ar5
    public final long g() {
        return this.F.g();
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0057, code lost:

        if (r3 < (((r9.E() + r7) + r10) - 1)) goto L18;
     */
    @Override // re3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long h(long j, mm5 mm5Var) {
        long j2;
        long j3 = j;
        ht0[] ht0VarArr = this.z;
        int length = ht0VarArr.length;
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                break;
            }
            ht0 ht0Var = ht0VarArr[i2];
            if (ht0Var.a == 2) {
                ib1[] ib1VarArr = ht0Var.e.h;
                int length2 = ib1VarArr.length;
                while (i < length2) {
                    ib1 ib1Var = ib1VarArr[i];
                    t71 t71Var = ib1Var.d;
                    long j4 = ib1Var.f;
                    t71 t71Var2 = ib1Var.d;
                    if (t71Var != null) {
                        long c = ib1Var.c();
                        if (c != 0) {
                            t71Var2.getClass();
                            long x = t71Var2.x(j3, ib1Var.e) + j4;
                            long e = ib1Var.e(x);
                            if (e < j3) {
                                if (c != -1) {
                                    t71Var2.getClass();
                                }
                                j2 = ib1Var.e(x + 1);
                                return mm5Var.a(j3, e, j2);
                            }
                            j2 = e;
                            return mm5Var.a(j3, e, j2);
                        }
                    }
                    i++;
                    j3 = j;
                }
            } else {
                i2++;
                j3 = j;
            }
        }
        return j;
    }

    @Override // re3
    public final void i() {
        this.l.b();
    }

    @Override // ar5
    public final boolean isLoading() {
        return this.F.isLoading();
    }

    public final int j(int i, int[] iArr) {
        int i2 = iArr[i];
        if (i2 != -1) {
            m71[] m71VarArr = this.r;
            int i3 = m71VarArr[i2].e;
            for (int i4 = 0; i4 < iArr.length; i4++) {
                int i5 = iArr[i4];
                if (i5 == i3 && m71VarArr[i5].c == 0) {
                    return i4;
                }
            }
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [int] */
    /* JADX WARN: Type inference failed for: r15v3, types: [int] */
    /* JADX WARN: Type inference failed for: r5v2, types: [int] */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26 */
    @Override // re3
    public final long k(long j) {
        int i;
        zu zuVar;
        boolean C;
        int i2;
        boolean z;
        zu zuVar2;
        ht0[] ht0VarArr = this.z;
        int length = ht0VarArr.length;
        boolean z2 = false;
        int i3 = 0;
        while (i3 < length) {
            ht0 ht0Var = ht0VarArr[i3];
            gj5[] gj5VarArr = ht0Var.v;
            gj5 gj5Var = ht0Var.t;
            di diVar = ht0Var.n;
            ArrayList r14 = ht0Var.r;
            ht0Var.F = j;
            ht0Var.I = z2;
            ht0Var.J = z2;
            if (ht0Var.z()) {
                ht0Var.E = j;
                z = z2;
                i = i3;
            } else {
                int r15 = 0;
                while (true) {
                    if (r15 >= r14.size()) {
                        i = i3;
                        break;
                    }
                    zuVar = (zu) r14.get(r15);
                    long j2 = zuVar.h;
                    i = i3;
                    if (j2 == j && zuVar.r == -9223372036854775807L) {
                        break;
                    }
                    if (j2 > j) {
                        break;
                    }
                    r15++;
                    i3 = i;
                }
                zuVar = null;
                if (zuVar != null) {
                    C = gj5Var.B(zuVar.c(0));
                } else {
                    long g = ht0Var.g();
                    C = gj5Var.C(j, g == Long.MIN_VALUE || j < g);
                }
                if (!C || (zuVar2 = ht0Var.H) == null) {
                    i2 = 0;
                } else {
                    i2 = 0;
                    if (zuVar2.c(0) <= gj5Var.o()) {
                        C = false;
                    }
                }
                if (C) {
                    ht0Var.G = ht0Var.C(gj5Var.o(), i2);
                    for (gj5 gj5Var2 : gj5VarArr) {
                        gj5Var2.C(j, true);
                    }
                } else {
                    ht0Var.E = j;
                    ht0Var.N = false;
                    r14.clear();
                    ht0Var.G = 0;
                    if (diVar.L()) {
                        gj5Var.e();
                        for (gj5 gj5Var3 : gj5VarArr) {
                            gj5Var3.e();
                        }
                        diVar.q();
                    } else {
                        diVar.d = null;
                        z = false;
                        gj5Var.z(false);
                        for (gj5 gj5Var4 : ht0Var.v) {
                            gj5Var4.z(false);
                        }
                    }
                }
                z = false;
            }
            i3 = i + 1;
            z2 = z;
        }
        kq1[] kq1VarArr = this.E;
        int length2 = kq1VarArr.length;
        for (int r5 = 0; r5 < length2; r5++) {
            kq1 kq1Var = kq1VarArr[r5];
            int b = et6.b(kq1Var.c, j, true);
            kq1Var.h = b;
            kq1Var.l = (kq1Var.d && b == kq1Var.c.length) ? j : -9223372036854775807L;
        }
        return j;
    }

    @Override // re3
    public final void l(long j) {
        for (ht0 ht0Var : this.z) {
            gj5 gj5Var = ht0Var.t;
            if (!ht0Var.z()) {
                int i = gj5Var.q;
                gj5Var.d(j, true);
                int i2 = gj5Var.q;
                if (i2 > i) {
                    long k = gj5Var.k();
                    int i3 = 0;
                    while (true) {
                        gj5[] gj5VarArr = ht0Var.v;
                        if (i3 >= gj5VarArr.length) {
                            break;
                        }
                        gj5VarArr[i3].d(k, ht0Var.d[i3]);
                        i3++;
                    }
                }
                int min = Math.min(ht0Var.C(i2, 0), ht0Var.G);
                if (min > 0) {
                    et6.Y(0, min, ht0Var.r);
                    ht0Var.G -= min;
                }
            }
        }
    }

    @Override // re3
    public final long o() {
        if (!this.N) {
            return -9223372036854775807L;
        }
        boolean z = false;
        for (ht0 ht0Var : this.z) {
            ht0Var.getClass();
            try {
                boolean z2 = ht0Var.J;
                ht0Var.J = false;
                z |= z2;
            } catch (Throwable th) {
                ht0Var.J = false;
                throw th;
            }
        }
        ht0[] ht0VarArr = this.z;
        int length = ht0VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                this.N = false;
                for (ht0 ht0Var2 : this.z) {
                    ht0Var2.L = false;
                }
            } else {
                if (ht0VarArr[i].A()) {
                    break;
                }
                i++;
            }
        }
        if (z) {
            return this.L;
        }
        return -9223372036854775807L;
    }

    @Override // re3
    public final void q(qe3 qe3Var, long j) {
        this.y = qe3Var;
        qe3Var.a(this);
    }

    @Override // re3
    public final cm6 r() {
        return this.p;
    }

    @Override // ar5
    public final boolean s(zy2 zy2Var) {
        return this.F.s(zy2Var);
    }

    @Override // ar5
    public final long t() {
        return this.F.t();
    }

    @Override // ar5
    public final void u(long j) {
        int i;
        ht0[] ht0VarArr = this.z;
        int length = ht0VarArr.length;
        int i2 = 0;
        while (i2 < length) {
            ht0 ht0Var = ht0VarArr[i2];
            if (!ht0Var.n.L()) {
                long d = this.G.d(this.H);
                gj5 gj5Var = ht0Var.t;
                wy8.p(!ht0Var.n.L());
                if (!ht0Var.z() && d != -9223372036854775807L && !ht0Var.r.isEmpty()) {
                    zu x = ht0Var.x();
                    long j2 = x.s;
                    if (j2 == -9223372036854775807L) {
                        j2 = x.l;
                    }
                    if (j2 > d) {
                        long l = gj5Var.l();
                        if (l > d) {
                            gj5Var.f(Math.max(d, gj5Var.m() + 1));
                            gj5[] gj5VarArr = ht0Var.v;
                            int length2 = gj5VarArr.length;
                            int i3 = 0;
                            while (i3 < length2) {
                                gj5 gj5Var2 = gj5VarArr[i3];
                                gj5Var2.f(Math.max(d, gj5Var2.m() + 1));
                                i3++;
                                i2 = i2;
                            }
                            i = i2;
                            ht0Var.h.w(ht0Var.a, d, l);
                            i2 = i + 1;
                        }
                    }
                }
            }
            i = i2;
            i2 = i + 1;
        }
        this.F.u(j);
    }
}
