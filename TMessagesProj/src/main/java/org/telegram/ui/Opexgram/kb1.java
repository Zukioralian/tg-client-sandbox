package org.telegram.ui.Opexgram;
import java.util.Objects;
import java.util.ArrayList;
import java.util.List;

public final class kb1 {
    public final ty2 a;
    public final ir5 b;
    public final int[] c;
    public final int d;
    public final s81 e;
    public final long f;
    public final by4 g;
    public final ib1[] h;
    public is1 i;
    public j71 j;
    public int k;
    public rv l;
    public boolean m;

    public kb1(k50 k50Var, ty2 ty2Var, j71 j71Var, ir5 ir5Var, int i, int[] iArr, is1 is1Var, int i2, s81 s81Var, long j, boolean z, gb5 gb5Var, by4 by4Var) {
        xc5 xc5Var = null;
        ib1[] ib1VarArr = null;
        xs1 k32Var = null;
        t02 t02Var = null;
        l50 l50Var;
        this.a = ty2Var;
        this.j = j71Var;
        this.b = ir5Var;
        this.c = iArr;
        this.i = is1Var;
        this.d = i2;
        this.e = s81Var;
        this.k = i;
        this.f = j;
        by4 by4Var2 = by4Var;
        this.g = by4Var2;
        long d = j71Var.d(i);
        ArrayList a = a();
        this.h = new ib1[is1Var.length()];
        int i3 = 0;
        int i4 = 0;
        while (i4 < this.h.length) {
            xc5 xc5Var2 = (xc5) a.get(is1Var.j(i4));
            fv E = ir5Var.E(xc5Var2.b);
            ib1[] ib1VarArr2 = this.h;
            fv fvVar = E == null ? (fv) xc5Var2.b.get(i3) : E;
            t02 t02Var2 = xc5Var2.a;
            String str = t02Var2.s;
            if (!ev3.l(str)) {
                if (str != null && (str.startsWith("video/webm") || str.startsWith("audio/webm") || str.startsWith("application/webm") || str.startsWith("video/x-matroska") || str.startsWith("audio/x-matroska") || str.startsWith("application/x-matroska"))) {
                    xc5Var = xc5Var2;
                    t02Var = t02Var2;
                    ib1VarArr = ib1VarArr2;
                    k32Var = new f73((do9) k50Var.c, !k50Var.b ? 3 : 1);
                } else if (Objects.equals(str, "image/jpeg")) {
                    k32Var = new re2(1, (byte) 1);
                } else if (Objects.equals(str, "image/png")) {
                    k32Var = new ny((byte) 1);
                } else {
                    int i5 = z ? 4 : 0;
                    xc5Var = xc5Var2;
                    ib1VarArr = ib1VarArr2;
                    k32Var = new k32((do9) k50Var.c, (k50Var.b ? i5 : i5 | 32) | k32.a(3), null, gb5Var, by4Var2);
                    t02Var = t02Var2;
                }
                l50Var = new l50(k32Var, i2, t02Var);
                l50 l50Var2 = l50Var;
                long j2 = d;
                int i6 = i4;
                ib1VarArr[i6] = new ib1(j2, xc5Var, fvVar, l50Var2, 0L, xc5Var.c());
                i4 = i6 + 1;
                by4Var2 = by4Var;
                d = j2;
                i3 = 0;
            } else if (k50Var.b) {
                k32Var = new ra6(((do9) k50Var.c).e(t02Var2), t02Var2);
            } else {
                l50Var = null;
                xc5Var = xc5Var2;
                ib1VarArr = ib1VarArr2;
                l50 l50Var22 = l50Var;
                long j22 = d;
                int i62 = i4;
                ib1VarArr[i62] = new ib1(j22, xc5Var, fvVar, l50Var22, 0L, xc5Var.c());
                i4 = i62 + 1;
                by4Var2 = by4Var;
                d = j22;
                i3 = 0;
            }
            xc5Var = xc5Var2;
            t02Var = t02Var2;
            ib1VarArr = ib1VarArr2;
            l50Var = new l50(k32Var, i2, t02Var);
            l50 l50Var222 = l50Var;
            long j222 = d;
            int i622 = i4;
            ib1VarArr[i622] = new ib1(j222, xc5Var, fvVar, l50Var222, 0L, xc5Var.c());
            i4 = i622 + 1;
            by4Var2 = by4Var;
            d = j222;
            i3 = 0;
        }
    }

    public final ArrayList a() {
        List list = this.j.b(this.k).c;
        ArrayList arrayList = new ArrayList();
        for (int i : this.c) {
            arrayList.addAll(((u6) list.get(i)).c);
        }
        return arrayList;
    }

    public final ib1 b(int i) {
        ib1[] ib1VarArr = this.h;
        ib1 ib1Var = ib1VarArr[i];
        fv E = this.b.E(ib1Var.b.b);
        if (E == null || E.equals(ib1Var.c)) {
            return ib1Var;
        }
        ib1 ib1Var2 = new ib1(ib1Var.e, ib1Var.b, E, ib1Var.a, ib1Var.f, ib1Var.d);
        ib1VarArr[i] = ib1Var2;
        return ib1Var2;
    }
}
