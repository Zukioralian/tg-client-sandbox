package org.telegram.ui.Opexgram;
import android.net.Uri;
import android.os.SystemClock;
import android.util.Pair;
import java.util.Collections;
import java.util.Objects;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class gf2 {
    public final hc1 a;
    public final s81 b;
    public final s81 c;
    public final j95 d;
    public final eg2[] e;
    public final t02[] f;
    public final lc1 g;
    public final hf2 h;
    public final bm6 i;
    public final List j;
    public final ey4 l;
    public boolean m;
    public rv o;
    public Uri p;
    public Uri q;
    public boolean r;
    public is1 s;
    public final w72 k = new w72((byte) 16);
    public byte[] n = et6.b;
    public long t = -9223372036854775807L;

    public gf2(hc1 hc1Var, lc1 lc1Var, eg2[] eg2VarArr, t02[] t02VarArr, vg5 vg5Var, um6 um6Var, j95 j95Var, List list, ey4 ey4Var) {
        this.a = hc1Var;
        this.g = lc1Var;
        this.h = lc1Var.t;
        this.e = eg2VarArr;
        this.f = t02VarArr;
        this.d = j95Var;
        this.j = list;
        this.l = ey4Var;
        q81 q81Var = (q81) vg5Var.b;
        s81 createDataSource = q81Var.createDataSource();
        this.b = createDataSource;
        if (um6Var != null) {
            createDataSource.addTransferListener(um6Var);
        }
        this.c = q81Var.createDataSource();
        this.i = new bm6("", t02VarArr);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < eg2VarArr.length; i++) {
            if ((t02VarArr[i].f & 16384) == 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        bm6 bm6Var = this.i;
        int[] e = wr8.e(arrayList);
        ef2 ef2Var = new ef2(0, bm6Var, e);
        ef2Var.h = ef2Var.e(bm6Var.d[e[0]]);
        this.s = ef2Var;
    }

    public static ff2 f(sf2 sf2Var, long j, int i) {
        long j2 = sf2Var.k;
        sj2 sj2Var = sf2Var.s;
        int i2 = (int) (j - j2);
        sj2 sj2Var2 = sf2Var.r;
        if (i2 == sj2Var2.size()) {
            if (i == -1) {
                i = 0;
            }
            if (i < sj2Var.size()) {
                return new ff2((qf2) sj2Var.get(i), j, i);
            }
            return null;
        }
        pf2 pf2Var = (pf2) sj2Var2.get(i2);
        if (i == -1) {
            return new ff2(pf2Var, j, -1);
        }
        if (i < pf2Var.t.size()) {
            return new ff2((qf2) pf2Var.t.get(i), j, i);
        }
        int i3 = i2 + 1;
        if (i3 < sj2Var2.size()) {
            return new ff2((qf2) sj2Var2.get(i3), j + 1, -1);
        }
        if (sj2Var.isEmpty()) {
            return null;
        }
        return new ff2((qf2) sj2Var.get(0), j + 1, 0);
    }

    public final jy2 a(Uri uri) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        lc1 lc1Var = this.g;
        kc1 kc1Var = (kc1) lc1Var.d.get(uri);
        eg2 eg2Var = kc1Var != null ? kc1Var.a : null;
        eg2Var.getClass();
        HashMap hashMap = eg2Var.b;
        int size = hashMap.size();
        tr6 it = ek2.q(hashMap.values()).iterator();
        boolean z = false;
        int i = 0;
        while (it.hasNext()) {
            if (lc1Var.g((Uri) it.next(), elapsedRealtime)) {
                i++;
            }
        }
        int length = this.s.length();
        hf2 hf2Var = this.h;
        if (hf2Var != null && hf2Var.k) {
            z = true;
        }
        boolean z2 = z;
        return new jy2(size, i, length, d(elapsedRealtime, z2), z2);
    }

    public final k83[] b(if2 if2Var, long j) {
        List list;
        gf2 gf2Var = this;
        if2 if2Var2 = if2Var;
        int a = if2Var2 == null ? -1 : gf2Var.i.a(if2Var2.d);
        int length = gf2Var.s.length();
        k83[] k83VarArr = new k83[length];
        boolean z = false;
        int i = 0;
        while (i < length) {
            int j2 = gf2Var.s.j(i);
            Uri b = gf2Var.e[j2].b();
            lc1 lc1Var = gf2Var.g;
            if (lc1Var.h(b)) {
                sf2 b2 = lc1Var.b(b, z);
                b2.getClass();
                long j3 = b2.h - lc1Var.H;
                Pair e = gf2Var.e(if2Var2, j2 != a ? true : z, b2, j3, j);
                long longValue = ((Long) e.first).longValue();
                int intValue = ((Integer) e.second).intValue();
                long j4 = b2.k;
                sj2 sj2Var = b2.s;
                sj2 sj2Var2 = b2.r;
                int i2 = (int) (longValue - j4);
                if (i2 < 0 || sj2Var2.size() < i2) {
                    qj2 qj2Var = sj2.b;
                    list = gb5.e;
                } else {
                    ArrayList arrayList = new ArrayList();
                    if (i2 < sj2Var2.size()) {
                        if (intValue != -1) {
                            pf2 pf2Var = (pf2) sj2Var2.get(i2);
                            if (intValue == 0) {
                                arrayList.add(pf2Var);
                            } else if (intValue < pf2Var.t.size()) {
                                sj2 sj2Var3 = pf2Var.t;
                                arrayList.addAll(sj2Var3.subList(intValue, sj2Var3.size()));
                            }
                            i2++;
                        }
                        arrayList.addAll(sj2Var2.subList(i2, sj2Var2.size()));
                        intValue = 0;
                    }
                    if (b2.n != -9223372036854775807L) {
                        if (intValue == -1) {
                            intValue = 0;
                        }
                        if (intValue < sj2Var.size()) {
                            arrayList.addAll(sj2Var.subList(intValue, sj2Var.size()));
                        }
                    }
                    list = Collections.unmodifiableList(arrayList);
                }
                k83VarArr[i] = new df2(j3, list);
            } else {
                k83VarArr[i] = k83.q;
            }
            i++;
            gf2Var = this;
            if2Var2 = if2Var;
            z = false;
        }
        return k83VarArr;
    }

    public final int c(if2 if2Var) {
        int i = if2Var.w;
        if (i == -1) {
            return 1;
        }
        sf2 b = this.g.b(if2Var.t, false);
        b.getClass();
        sj2 sj2Var = b.r;
        int i2 = (int) (if2Var.p - b.k);
        if (i2 < 0) {
            return 1;
        }
        sj2 sj2Var2 = i2 < sj2Var.size() ? ((pf2) sj2Var.get(i2)).t : b.s;
        if (i >= sj2Var2.size()) {
            return 2;
        }
        nf2 nf2Var = (nf2) sj2Var2.get(i);
        if (nf2Var.t) {
            return 0;
        }
        return Objects.equals(Uri.parse(k39.c(b.a, nf2Var.a)), if2Var.b.a) ? 1 : 2;
    }

    public final int d(long j, boolean z) {
        is1 is1Var = this.s;
        int length = is1Var.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int j2 = is1Var.j(i2);
            eg2[] eg2VarArr = this.e;
            lc1 lc1Var = this.g;
            if (z) {
                if (!is1Var.a(i2, j) && !lc1Var.g(eg2VarArr[j2].b(), j)) {
                }
                i++;
            } else {
                if (!is1Var.a(i2, j) && !lc1Var.e(eg2VarArr[j2], j)) {
                }
                i++;
            }
        }
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00d6 A[EDGE_INSN: B:58:0x00d6->B:60:0x00d6 BREAK  A[LOOP:0: B:44:0x00aa->B:48:0x00d3], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Pair e(if2 if2Var, boolean z, sf2 sf2Var, long j, long j2) {
        sj2 sj2Var;
        boolean z2 = true;
        if (if2Var != null) {
            long j3 = if2Var.p;
            int i = if2Var.w;
            if (!z) {
                if (!if2Var.T) {
                    return new Pair(Long.valueOf(j3), Integer.valueOf(i));
                }
                if (i == -1) {
                    j3 = if2Var.a();
                }
                return new Pair(Long.valueOf(j3), Integer.valueOf(i != -1 ? i + 1 : -1));
            }
        }
        long j4 = sf2Var.u;
        long j5 = sf2Var.k;
        sj2 sj2Var2 = sf2Var.s;
        sj2 sj2Var3 = sf2Var.r;
        long j6 = j + j4;
        long j7 = (if2Var == null || this.r) ? j2 : if2Var.h;
        if (!sf2Var.o && j7 >= j6) {
            return new Pair(Long.valueOf(j5 + sj2Var3.size()), -1);
        }
        long j8 = j7 - j;
        Long valueOf = Long.valueOf(j8);
        lc1 lc1Var = this.g;
        int i2 = 0;
        if (lc1Var.G && if2Var != null) {
            z2 = false;
        }
        int d = et6.d(sj2Var3, valueOf, z2);
        long j9 = d + j5;
        if (!lc1Var.G) {
            return new Pair(Long.valueOf(j9), -1);
        }
        if (d >= 0) {
            if (!sj2Var3.isEmpty()) {
                pf2 pf2Var = (pf2) sj2Var3.get(d);
                if (j8 < pf2Var.e + pf2Var.c) {
                    sj2Var = pf2Var.t;
                    while (true) {
                        if (i2 < sj2Var.size()) {
                            break;
                        }
                        nf2 nf2Var = (nf2) sj2Var.get(i2);
                        if (j8 >= nf2Var.e + nf2Var.c) {
                            i2++;
                        } else if (nf2Var.s) {
                            j9 += (sj2Var != sj2Var2 || sj2Var3.isEmpty()) ? 0L : 1L;
                            r3 = i2;
                        }
                    }
                }
            }
            sj2Var = sj2Var2;
            while (true) {
                if (i2 < sj2Var.size()) {
                }
                i2++;
            }
        }
        return new Pair(Long.valueOf(j9), Integer.valueOf(r3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final cf2 g(Uri uri, boolean z, int i) {
        s32 s32Var = (s32) this.k.b;
        if (uri == null) {
            return null;
        }
        byte[] bArr = (byte[]) s32Var.remove(uri);
        if (bArr != null) {
            return null;
        }
        y81 y81Var = new y81(uri, 1, null, Collections.EMPTY_MAP, 0L, -1L, null, 1);
        t02 t02Var = this.f[i];
        int n = this.s.n();
        Object q = this.s.q();
        byte[] bArr2 = this.n;
        cf2 cf2Var = new cf2(this.c, y81Var, 3, t02Var, n, q, -9223372036854775807L, -9223372036854775807L, null);
        if (bArr2 == null) {
            bArr2 = et6.b;
        }
        cf2Var.p = bArr2;
        return cf2Var;
    }
}
