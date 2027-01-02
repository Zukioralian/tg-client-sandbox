package org.telegram.ui.Opexgram;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class cn3 extends ry0 {
    public static final zd3 s;
    public final wk3[] k;
    public final ArrayList l;
    public final kg6[] m;
    public final ArrayList n;
    public final wf8 o;
    public int p;
    public long[][] q;
    public iv0 r;

    static {
        md3 md3Var = new md3();
        md3Var.a = "MergingMediaSource";
        s = md3Var.a();
    }

    public cn3(wk3... wk3VarArr) {
        wf8 wf8Var = new wf8((byte) 16);
        this.k = wk3VarArr;
        this.o = wf8Var;
        this.n = new ArrayList(Arrays.asList(wk3VarArr));
        this.p = -1;
        this.l = new ArrayList(wk3VarArr.length);
        for (int i = 0; i < wk3VarArr.length; i++) {
            this.l.add(new ArrayList());
        }
        this.m = new kg6[wk3VarArr.length];
        this.q = new long[0][];
        uz7.b(8, "expectedKeys");
        uz7.b(2, "expectedValuesPerKey");
        jx0 b = jx0.b(8);
        rx3 rx3Var = new rx3();
        uz7.b(2, "expectedValuesPerKey");
        new sx3(b).h = rx3Var;
    }

    @Override // wk3
    public final boolean a(zd3 zd3Var) {
        wk3[] wk3VarArr = this.k;
        return wk3VarArr.length > 0 && wk3VarArr[0].a(zd3Var);
    }

    @Override // wk3
    public final zd3 b() {
        wk3[] wk3VarArr = this.k;
        return wk3VarArr.length > 0 ? wk3VarArr[0].b() : s;
    }

    @Override // ry0, wk3
    public final void c() {
        try {
        iv0 iv0Var = this.r;
        if (iv0Var != null) {
            throw iv0Var;
        }
        super.c();

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // wk3
    public final void f(zd3 zd3Var) {
        this.k[0].f(zd3Var);
    }

    @Override // wk3
    public final re3 g(uk3 uk3Var, di diVar, long j) {
        wk3[] wk3VarArr = this.k;
        int length = wk3VarArr.length;
        re3[] re3VarArr = new re3[length];
        kg6[] kg6VarArr = this.m;
        int b = kg6VarArr[0].b(uk3Var.a);
        for (int i = 0; i < length; i++) {
            uk3 a = uk3Var.a(kg6VarArr[i].l(b));
            re3VarArr[i] = wk3VarArr[i].g(a, diVar, j - this.q[b][i]);
            ((List) this.l.get(i)).add(new bn3(a, re3VarArr[i]));
        }
        return new an3(this.o, this.q[b], re3VarArr);
    }

    @Override // wk3
    public final void h(re3 re3Var) {
        an3 an3Var = (an3) re3Var;
        int i = 0;
        while (true) {
            wk3[] wk3VarArr = this.k;
            if (i >= wk3VarArr.length) {
                return;
            }
            List list = (List) this.l.get(i);
            boolean[] zArr = an3Var.b;
            re3[] re3VarArr = an3Var.a;
            re3 re3Var2 = zArr[i] ? ((cg6) re3VarArr[i]).a : re3VarArr[i];
            int i2 = 0;
            while (true) {
                if (i2 >= list.size()) {
                    break;
                }
                if (((bn3) list.get(i2)).b.equals(re3Var2)) {
                    list.remove(i2);
                    break;
                }
                i2++;
            }
            wk3VarArr[i].h(an3Var.b[i] ? ((cg6) re3VarArr[i]).a : re3VarArr[i]);
            i++;
        }
    }

    @Override // bv
    public final void o(um6 um6Var) {
        this.j = et6.q(null);
        int i = 0;
        while (true) {
            wk3[] wk3VarArr = this.k;
            if (i >= wk3VarArr.length) {
                return;
            }
            y(Integer.valueOf(i), wk3VarArr[i]);
            i++;
        }
    }

    @Override // ry0, bv
    public final void r() {
        super.r();
        Arrays.fill(this.m, (Object) null);
        this.p = -1;
        this.r = null;
        ArrayList arrayList = this.n;
        arrayList.clear();
        Collections.addAll(arrayList, this.k);
    }

    @Override // ry0
    public final uk3 u(Integer num, uk3 uk3Var) {
        int intValue = num.intValue();
        ArrayList arrayList = this.l;
        List list = (List) arrayList.get(intValue);
        for (int i = 0; i < list.size(); i++) {
            if (((bn3) list.get(i)).a.equals(uk3Var)) {
                return ((bn3) ((List) arrayList.get(0)).get(i)).a;
            }
        }
        return null;
    }

    @Override // ry0
    public final void x(Integer num, bv bvVar, kg6 kg6Var) {
        int i;
        if (this.r == null) {
            if (this.p == -1) {
                i = kg6Var.h();
                this.p = i;
            } else {
                int h = kg6Var.h();
                int i2 = this.p;
                if (h != i2) {
                    this.r = new iv0();
                    return;
                }
                i = i2;
            }
            int length = this.q.length;
            kg6[] kg6VarArr = this.m;
            if (length == 0) {
                this.q = (long[][]) Array.newInstance((Class<?>) Long.TYPE, i, kg6VarArr.length);
            }
            ArrayList arrayList = this.n;
            arrayList.remove(bvVar);
            kg6VarArr[num.intValue()] = kg6Var;
            if (arrayList.isEmpty()) {
                p(kg6VarArr[0]);
            }
        }
    }
}
