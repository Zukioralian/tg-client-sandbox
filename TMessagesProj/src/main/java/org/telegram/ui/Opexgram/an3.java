package org.telegram.ui.Opexgram;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;

public final class an3 implements re3, qe3 {
    public final re3[] a;
    public final boolean[] b;
    public final IdentityHashMap c;
    public final ArrayList d = new ArrayList();
    public final HashMap e = new HashMap();
    public qe3 f;
    public cm6 h;
    public re3[] l;
    public ty0 n;

    public an3(wf8 wf8Var, long[] jArr, re3... re3VarArr) {
        this.a = re3VarArr;
        qj2 qj2Var = sj2.b;
        gb5 gb5Var = gb5.e;
        this.n = new ty0(gb5Var, gb5Var);
        this.c = new IdentityHashMap();
        this.l = new re3[0];
        this.b = new boolean[re3VarArr.length];
        for (int i = 0; i < re3VarArr.length; i++) {
            long j = jArr[i];
            if (j != 0) {
                this.b[i] = true;
                this.a[i] = new cg6(re3VarArr[i], j);
            }
        }
    }

    @Override // qe3
    public final void a(re3 re3Var) {
        ArrayList arrayList = this.d;
        arrayList.remove(re3Var);
        if (arrayList.isEmpty()) {
            re3[] re3VarArr = this.a;
            int i = 0;
            for (re3 re3Var2 : re3VarArr) {
                i += re3Var2.r().a;
            }
            bm6[] bm6VarArr = new bm6[i];
            int i2 = 0;
            for (int i3 = 0; i3 < re3VarArr.length; i3++) {
                cm6 r = re3VarArr[i3].r();
                int i4 = r.a;
                int i5 = 0;
                while (i5 < i4) {
                    bm6 a = r.a(i5);
                    int i6 = a.a;
                    t02[] t02VarArr = new t02[i6];
                    int i7 = 0;
                    while (i7 < i6) {
                        t02 t02Var = a.d[i7];
                        s02 a2 = t02Var.a();
                        String str = t02Var.n;
                        re3[] re3VarArr2 = re3VarArr;
                        StringBuilder sb = new StringBuilder();
                        sb.append(i3);
                        sb.append(":");
                        String str2 = t02Var.a;
                        if (str2 == null) {
                            str2 = "";
                        }
                        sb.append(str2);
                        a2.a = sb.toString();
                        if (str != null) {
                            a2.m = i3 + ":" + str;
                        }
                        t02VarArr[i7] = new t02(a2);
                        i7++;
                        re3VarArr = re3VarArr2;
                    }
                    re3[] re3VarArr3 = re3VarArr;
                    bm6 bm6Var = new bm6(i3 + ":" + a.b, t02VarArr);
                    this.e.put(bm6Var, a);
                    bm6VarArr[i2] = bm6Var;
                    i5++;
                    i2++;
                    re3VarArr = re3VarArr3;
                }
            }
            this.h = new cm6(bm6VarArr);
            qe3 qe3Var = this.f;
            qe3Var.getClass();
            qe3Var.a(this);
        }
    }

    @Override // zq5
    public final void b(ar5 ar5Var) {
        qe3 qe3Var = this.f;
        qe3Var.getClass();
        qe3Var.b(this);
    }

    @Override // re3
    public final long d(is1[] is1VarArr, boolean[] zArr, ij5[] ij5VarArr, boolean[] zArr2, long j) {
        IdentityHashMap identityHashMap;
        int[] iArr;
        int[] iArr2 = new int[is1VarArr.length];
        int[] iArr3 = new int[is1VarArr.length];
        int i = 0;
        int i2 = 0;
        while (true) {
            int length = is1VarArr.length;
            identityHashMap = this.c;
            if (i2 >= length) {
                break;
            }
            ij5 ij5Var = ij5VarArr[i2];
            Integer num = ij5Var == null ? null : (Integer) identityHashMap.get(ij5Var);
            iArr2[i2] = num == null ? -1 : num.intValue();
            is1 is1Var = is1VarArr[i2];
            if (is1Var != null) {
                String str = is1Var.c().b;
                iArr3[i2] = Integer.parseInt(str.substring(0, str.indexOf(":")));
            } else {
                iArr3[i2] = -1;
            }
            i2++;
        }
        identityHashMap.clear();
        int length2 = is1VarArr.length;
        ij5[] ij5VarArr2 = new ij5[length2];
        ij5[] ij5VarArr3 = new ij5[is1VarArr.length];
        is1[] is1VarArr2 = new is1[is1VarArr.length];
        re3[] re3VarArr = this.a;
        ArrayList arrayList = new ArrayList(re3VarArr.length);
        long j2 = j;
        int i3 = 0;
        while (i3 < re3VarArr.length) {
            int i4 = i;
            while (i4 < is1VarArr.length) {
                ij5VarArr3[i4] = iArr2[i4] == i3 ? ij5VarArr[i4] : null;
                if (iArr3[i4] == i3) {
                    is1 is1Var2 = is1VarArr[i4];
                    is1Var2.getClass();
                    iArr = iArr2;
                    bm6 bm6Var = (bm6) this.e.get(is1Var2.c());
                    bm6Var.getClass();
                    is1VarArr2[i4] = new zm3(is1Var2, bm6Var);
                } else {
                    iArr = iArr2;
                    is1VarArr2[i4] = null;
                }
                i4++;
                iArr2 = iArr;
            }
            int[] iArr4 = iArr2;
            re3[] re3VarArr2 = re3VarArr;
            int i5 = i3;
            long d = re3VarArr2[i3].d(is1VarArr2, zArr, ij5VarArr3, zArr2, j2);
            if (i5 == 0) {
                j2 = d;
            } else if (d != j2) {
                le6.f("Children enabled at different positions.");
                return 0L;
            }
            boolean z = false;
            for (int i6 = 0; i6 < is1VarArr.length; i6++) {
                if (iArr3[i6] == i5) {
                    ij5 ij5Var2 = ij5VarArr3[i6];
                    ij5Var2.getClass();
                    ij5VarArr2[i6] = ij5VarArr3[i6];
                    identityHashMap.put(ij5Var2, Integer.valueOf(i5));
                    z = true;
                } else if (iArr4[i6] == i5) {
                    wy8.p(ij5VarArr3[i6] == null);
                }
            }
            if (z) {
                arrayList.add(re3VarArr2[i5]);
            }
            i3 = i5 + 1;
            re3VarArr = re3VarArr2;
            iArr2 = iArr4;
            i = 0;
        }
        int i7 = i;
        System.arraycopy(ij5VarArr2, i7, ij5VarArr, i7, length2);
        this.l = (re3[]) arrayList.toArray(new re3[i7]);
        this.n = new ty0(arrayList, ut8.b(arrayList, new m50((byte) 16)));
        return j2;
    }

    @Override // re3
    public final void e() {
        for (re3 re3Var : this.a) {
            re3Var.e();
        }
    }

    @Override // ar5
    public final long g() {
        return this.n.g();
    }

    @Override // re3
    public final long h(long j, mm5 mm5Var) {
        re3[] re3VarArr = this.l;
        return (re3VarArr.length > 0 ? re3VarArr[0] : this.a[0]).h(j, mm5Var);
    }

    @Override // re3
    public final void i() {
        try {
        for (re3 re3Var : this.a) {
            re3Var.i();
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // ar5
    public final boolean isLoading() {
        return this.n.isLoading();
    }

    @Override // re3
    public final long k(long j) {
        long k = this.l[0].k(j);
        int i = 1;
        while (true) {
            re3[] re3VarArr = this.l;
            if (i >= re3VarArr.length) {
                return k;
            }
            if (re3VarArr[i].k(k) != k) {
                le6.f("Unexpected child seekToUs result.");
                return 0L;
            }
            i++;
        }
    }

    @Override // re3
    public final void l(long j) {
        for (re3 re3Var : this.l) {
            re3Var.l(j);
        }
    }

    @Override // re3
    public final long o() {
        long j;
        re3 re3Var;
        re3[] re3VarArr = this.l;
        int length = re3VarArr.length;
        long j2 = -9223372036854775807L;
        long j3 = -9223372036854775807L;
        int i = 0;
        while (i < length) {
            re3 re3Var2 = re3VarArr[i];
            long o = re3Var2.o();
            if (o == j2) {
                j = j2;
                if (j3 != j && re3Var2.k(j3) != j3) {
                    le6.f("Unexpected child seekToUs result.");
                    return 0L;
                }
            } else if (j3 == j2) {
                re3[] re3VarArr2 = this.l;
                int length2 = re3VarArr2.length;
                int i2 = 0;
                while (true) {
                    j = j2;
                    if (i2 >= length2 || (re3Var = re3VarArr2[i2]) == re3Var2) {
                        break;
                    }
                    if (re3Var.k(o) != o) {
                        le6.f("Unexpected child seekToUs result.");
                        return 0L;
                    }
                    i2++;
                    j2 = j;
                }
                j3 = o;
            } else {
                j = j2;
                if (o != j3) {
                    le6.f("Conflicting discontinuities.");
                    return 0L;
                }
            }
            i++;
            j2 = j;
        }
        return j3;
    }

    @Override // re3
    public final void q(qe3 qe3Var, long j) {
        this.f = qe3Var;
        ArrayList arrayList = this.d;
        re3[] re3VarArr = this.a;
        Collections.addAll(arrayList, re3VarArr);
        for (re3 re3Var : re3VarArr) {
            re3Var.q(this, j);
        }
    }

    @Override // re3
    public final cm6 r() {
        cm6 cm6Var = this.h;
        cm6Var.getClass();
        return cm6Var;
    }

    @Override // ar5
    public final boolean s(zy2 zy2Var) {
        ArrayList arrayList = this.d;
        if (arrayList.isEmpty()) {
            return this.n.s(zy2Var);
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((re3) arrayList.get(i)).s(zy2Var);
        }
        return false;
    }

    @Override // ar5
    public final long t() {
        return this.n.t();
    }

    @Override // ar5
    public final void u(long j) {
        this.n.u(j);
    }
}
