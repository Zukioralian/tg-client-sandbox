package org.telegram.ui.Opexgram;
import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import org.telegram.tgnet.ConnectionsManager;

public final class oe1 extends d63 implements dc5 {
    public static final cq4 l = new kx0(new mm((byte) 24));
    public final Context d;
    public final wf8 e;
    public ie1 f;
    public ie1 g;
    public volatile Thread h;
    public lx5 i;
    public fm j;
    public Boolean k;

    public oe1(Context context, wf8 wf8Var) {
        ie1 ie1Var = ie1.F0;
        this.d = context != null ? context.getApplicationContext() : null;
        this.e = wf8Var;
        if (ie1Var == null) {
            ie1Var.getClass();
            he1 he1Var = new he1(ie1Var);
            he1Var.d(ie1Var);
            ie1Var = new ie1(he1Var);
        }
        this.f = ie1Var;
        this.g = ie1Var;
        this.j = fm.i;
        if (ie1Var.A0 && context == null) {
            ak7.f("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
    }

    public static void c(gf gfVar, ie1 ie1Var, hs1[] hs1VarArr) {
        int i = gfVar.a;
        for (int i2 = 0; i2 < i; i2++) {
            cm6 cm6Var = ((cm6[]) gfVar.c)[i2];
            Map map = (Map) ie1Var.D0.get(i2);
            if (map != null && map.containsKey(cm6Var)) {
                Map map2 = (Map) ie1Var.D0.get(i2);
                if (map2 != null && map2.get(cm6Var) != null) {
                    be4.c();
                    return;
                }
                hs1VarArr[i2] = null;
            }
        }
    }

    public static void d(gf gfVar, ie1 ie1Var, hs1[] hs1VarArr) {
        for (int i = 0; i < gfVar.a; i++) {
            int i2 = ((int[]) gfVar.b)[i];
            if (ie1Var.E0.get(i) || ie1Var.I.contains(Integer.valueOf(i2))) {
                hs1VarArr[i] = null;
            }
        }
    }

    public static void e(gf gfVar, ie1 ie1Var, hs1[] hs1VarArr) {
        int i = gfVar.a;
        cm6[] cm6VarArr = (cm6[]) gfVar.c;
        HashMap hashMap = new HashMap();
        for (int i2 = 0; i2 < i; i2++) {
            f(cm6VarArr[i2], ie1Var, hashMap);
        }
        f((cm6) gfVar.f, ie1Var, hashMap);
        for (int i3 = 0; i3 < i; i3++) {
            hm6 hm6Var = (hm6) hashMap.get(Integer.valueOf(((int[]) gfVar.b)[i3]));
            if (hm6Var != null) {
                bm6 bm6Var = hm6Var.a;
                sj2 sj2Var = hm6Var.b;
                hs1VarArr[i3] = (sj2Var.isEmpty() || cm6VarArr[i3].b(bm6Var) == -1) ? null : new hs1(bm6Var, wr8.e(sj2Var));
            }
        }
    }

    public static void f(cm6 cm6Var, ie1 ie1Var, HashMap hashMap) {
        for (int i = 0; i < cm6Var.a; i++) {
            hm6 hm6Var = (hm6) ie1Var.H.get(cm6Var.a(i));
            if (hm6Var != null) {
                bm6 bm6Var = hm6Var.a;
                hm6 hm6Var2 = (hm6) hashMap.get(Integer.valueOf(bm6Var.c));
                if (hm6Var2 == null || (hm6Var2.b.isEmpty() && !hm6Var.b.isEmpty())) {
                    hashMap.put(Integer.valueOf(bm6Var.c), hm6Var);
                }
            }
        }
    }

    public static Pair g(hs1[] hs1VarArr, int i) {
        for (int i2 = 0; i2 < hs1VarArr.length; i2++) {
            hs1 hs1Var = hs1VarArr[i2];
            if (hs1Var != null && hs1Var.a.c == i) {
                return Pair.create(hs1Var, Integer.valueOf(i2));
            }
        }
        return null;
    }

    public static int h(t02 t02Var, gb5 gb5Var) {
        for (int i = 0; i < gb5Var.d; i++) {
            for (int i2 = 0; i2 < t02Var.c.size(); i2++) {
                if (((cr2) t02Var.c.get(i2)).b.equals(gb5Var.get(i))) {
                    return i;
                }
            }
        }
        return ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    public static int i(t02 t02Var, String str, boolean z) {
        if (!TextUtils.isEmpty(str) && str.equals(t02Var.d)) {
            return 4;
        }
        String j = j(str);
        String j2 = j(t02Var.d);
        if (j2 == null || j == null) {
            return (z && j2 == null) ? 1 : 0;
        }
        if (j2.startsWith(j) || j.startsWith(j2)) {
            return 3;
        }
        String str2 = et6.a;
        return j2.split("-", 2)[0].equals(j.split("-", 2)[0]) ? 2 : 0;
    }

    public static String j(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "und")) {
            return null;
        }
        return str;
    }

    public static boolean k(ie1 ie1Var, int i, t02 t02Var) {
        if ((i & 3584) == 0) {
            return false;
        }
        im6 im6Var = ie1Var.w;
        if (im6Var.c && (i & ConnectionsManager.RequestFlagListenAfterCancel) == 0) {
            return false;
        }
        if (im6Var.b) {
            boolean z = (t02Var.R == 0 && t02Var.S == 0) ? false : true;
            boolean z2 = (i & ConnectionsManager.RequestFlagDoNotWaitFloodWait) != 0;
            if (z && !z2) {
                return false;
            }
        }
        return true;
    }

    public static hs1 l(cm6 cm6Var, int[][] iArr, ie1 ie1Var) {
        if (ie1Var.w.a != 2) {
            int i = 0;
            bm6 bm6Var = null;
            ge1 ge1Var = null;
            for (int i2 = 0; i2 < cm6Var.a; i2++) {
                bm6 a = cm6Var.a(i2);
                int[] iArr2 = iArr[i2];
                for (int i3 = 0; i3 < a.a; i3++) {
                    if (of4.b(iArr2[i3], ie1Var.B0)) {
                        ge1 ge1Var2 = new ge1(a.d[i3], iArr2[i3]);
                        if (ge1Var != null) {
                            if (nx0.a.c(ge1Var2.b, ge1Var.b).c(ge1Var2.a, ge1Var.a).e() <= 0) {
                            }
                        }
                        bm6Var = a;
                        i = i3;
                        ge1Var = ge1Var2;
                    }
                }
            }
            if (bm6Var != null) {
                return new hs1(bm6Var, i);
            }
        }
        return null;
    }

    public static Pair m(int i, gf gfVar, int[][][] iArr, ke1 ke1Var, Comparator comparator) {
        int i2;
        RandomAccess randomAccess;
        gf gfVar2 = gfVar;
        ArrayList arrayList = new ArrayList();
        int i3 = gfVar2.a;
        int i4 = 0;
        while (i4 < i3) {
            if (i == ((int[]) gfVar2.b)[i4]) {
                cm6 cm6Var = ((cm6[]) gfVar2.c)[i4];
                for (int i5 = 0; i5 < cm6Var.a; i5++) {
                    bm6 a = cm6Var.a(i5);
                    gb5 a2 = ke1Var.a(i4, a, iArr[i4][i5]);
                    int i6 = a.a;
                    boolean[] zArr = new boolean[i6];
                    int i7 = 0;
                    while (i7 < i6) {
                        le1 le1Var = (le1) a2.get(i7);
                        int a3 = le1Var.a();
                        if (zArr[i7] || a3 == 0) {
                            i2 = i3;
                        } else {
                            if (a3 == 1) {
                                randomAccess = sj2.u(le1Var);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(le1Var);
                                int i8 = i7 + 1;
                                while (i8 < i6) {
                                    le1 le1Var2 = (le1) a2.get(i8);
                                    int i9 = i3;
                                    if (le1Var2.a() == 2 && le1Var.b(le1Var2)) {
                                        arrayList2.add(le1Var2);
                                        zArr[i8] = true;
                                    }
                                    i8++;
                                    i3 = i9;
                                }
                                randomAccess = arrayList2;
                            }
                            i2 = i3;
                            arrayList.add(randomAccess);
                        }
                        i7++;
                        i3 = i2;
                    }
                }
            }
            i4++;
            gfVar2 = gfVar;
            i3 = i3;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i10 = 0; i10 < list.size(); i10++) {
            iArr2[i10] = ((le1) list.get(i10)).c;
        }
        le1 le1Var3 = (le1) list.get(0);
        return Pair.create(new hs1(le1Var3.b, iArr2), Integer.valueOf(le1Var3.a));
    }

    @Override // d63
    public final void a(km6 km6Var) {
        if (km6Var == null) {
            return;
        }
        if (km6Var instanceof ie1) {
            this.g = (ie1) km6Var;
            return;
        }
        he1 he1Var = new he1(this.g);
        he1Var.d(km6Var);
        this.g = new ie1(he1Var);
    }

    @Override // d63
    public final void b(km6 km6Var) {
        if (km6Var instanceof ie1) {
            n((ie1) km6Var);
        }
        he1 he1Var = new he1(this.f);
        he1Var.d(km6Var);
        n(new ie1(he1Var));
    }

    public final void n(ie1 ie1Var) {
        boolean equals = this.f.equals(ie1Var);
        this.f = ie1Var;
        if (equals) {
            return;
        }
        if (ie1Var.A0 && this.d == null) {
            ak7.f("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
        gs1 gs1Var = this.a;
        if (gs1Var != null) {
            gs1Var.h.c(10, ie1Var).b();
        }
    }
}
