package org.telegram.ui.Opexgram;
import android.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;

public final class my4 extends kg6 {
    public static final /* synthetic */ int n = 0;
    public final int e;
    public final yu5 f;
    public final int g;
    public final int h;
    public final int[] i;
    public final int[] j;
    public final kg6[] k;
    public final Object[] l;
    public final HashMap m;

    public my4(kg6[] kg6VarArr, Object[] objArr, yu5 yu5Var) {
        this.f = yu5Var;
        this.e = yu5Var.c();
        int length = kg6VarArr.length;
        this.k = kg6VarArr;
        this.i = new int[length];
        this.j = new int[length];
        this.l = objArr;
        this.m = new HashMap();
        int length2 = kg6VarArr.length;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i < length2) {
            kg6 kg6Var = kg6VarArr[i];
            this.k[i4] = kg6Var;
            this.j[i4] = i2;
            this.i[i4] = i3;
            i2 += kg6Var.o();
            i3 += this.k[i4].h();
            this.m.put(objArr[i4], Integer.valueOf(i4));
            i++;
            i4++;
        }
        this.g = i2;
        this.h = i3;
    }

    @Override // kg6
    public final int a(boolean z) {
        if (this.e != 0) {
            int i = 0;
            if (z) {
                int[] iArr = this.f.b;
                i = iArr.length > 0 ? iArr[0] : -1;
            }
            while (x(i).p()) {
                i = w(i, z);
                if (i == -1) {
                }
            }
            return x(i).a(z) + v(i);
        }
        return -1;
    }

    @Override // kg6
    public final int b(Object obj) {
        int b;
        if (!(obj instanceof Pair)) {
            return -1;
        }
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        int q = q(obj2);
        if (q == -1 || (b = x(q).b(obj3)) == -1) {
            return -1;
        }
        return u(q) + b;
    }

    @Override // kg6
    public final int c(boolean z) {
        int i;
        int i2 = this.e;
        if (i2 != 0) {
            yu5 yu5Var = this.f;
            if (z) {
                int[] iArr = yu5Var.b;
                i = iArr.length > 0 ? iArr[iArr.length - 1] : -1;
            } else {
                i = i2 - 1;
            }
            while (x(i).p()) {
                i = z ? yu5Var.d(i) : i > 0 ? i - 1 : -1;
                if (i == -1) {
                }
            }
            return x(i).c(z) + v(i);
        }
        return -1;
    }

    @Override // kg6
    public final int e(int i, int i2, boolean z) {
        int s = s(i);
        int v = v(s);
        int e = x(s).e(i - v, i2 == 2 ? 0 : i2, z);
        if (e != -1) {
            return v + e;
        }
        int w = w(s, z);
        while (w != -1) {
            if (!x(w).p()) {
                return x(w).a(z) + v(w);
            }
            w = w(w, z);
        }
        if (i2 == 2) {
            return a(z);
        }
        return -1;
    }

    @Override // kg6
    public final hg6 f(int i, hg6 hg6Var, boolean z) {
        int r = r(i);
        int v = v(r);
        x(r).f(i - u(r), hg6Var, z);
        hg6Var.c += v;
        if (z) {
            Object t = t(r);
            Object obj = hg6Var.b;
            obj.getClass();
            hg6Var.b = Pair.create(t, obj);
        }
        return hg6Var;
    }

    @Override // kg6
    public final hg6 g(Object obj, hg6 hg6Var) {
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        int q = q(obj2);
        int v = v(q);
        x(q).g(obj3, hg6Var);
        hg6Var.c += v;
        hg6Var.b = obj;
        return hg6Var;
    }

    @Override // kg6
    public final int h() {
        return this.h;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0025, code lost:

        if (r0 > 0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0028, code lost:

        r0 = r0 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0028, code lost:

        r0 = -1;
     */
    @Override // kg6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int k(int i, int i2, boolean z) {
        int i3;
        int s = s(i);
        int v = v(s);
        int k = x(s).k(i - v, i2 == 2 ? 0 : i2, z);
        if (k != -1) {
            return v + k;
        }
        yu5 yu5Var = this.f;
        if (z) {
            i3 = yu5Var.d(s);
        }
        while (i3 != -1) {
            if (!x(i3).p()) {
                return x(i3).c(z) + v(i3);
            }
            i3 = z ? yu5Var.d(i3) : i3 > 0 ? i3 - 1 : -1;
        }
        if (i2 == 2) {
            return c(z);
        }
        return -1;
    }

    @Override // kg6
    public final Object l(int i) {
        int r = r(i);
        return Pair.create(t(r), x(r).l(i - u(r)));
    }

    @Override // kg6
    public final jg6 m(int i, jg6 jg6Var, long j) {
        int s = s(i);
        int v = v(s);
        int u = u(s);
        x(s).m(i - v, jg6Var, j);
        Object t = t(s);
        Object obj = jg6.p;
        Object obj2 = jg6Var.a;
        if (obj != obj2) {
            t = Pair.create(t, obj2);
        }
        jg6Var.a = t;
        jg6Var.m += u;
        jg6Var.n += u;
        return jg6Var;
    }

    @Override // kg6
    public final int o() {
        return this.g;
    }

    public final int q(Object obj) {
        Integer num = (Integer) this.m.get(obj);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    public final int r(int i) {
        return et6.e(this.i, i + 1, false, false);
    }

    public final int s(int i) {
        return et6.e(this.j, i + 1, false, false);
    }

    public final Object t(int i) {
        return this.l[i];
    }

    public final int u(int i) {
        return this.i[i];
    }

    public final int v(int i) {
        return this.j[i];
    }

    public final int w(int i, boolean z) {
        if (!z) {
            if (i < this.e - 1) {
                return i + 1;
            }
            return -1;
        }
        yu5 yu5Var = this.f;
        int i2 = yu5Var.c[i] + 1;
        int[] iArr = yu5Var.b;
        if (i2 < iArr.length) {
            return iArr[i2];
        }
        return -1;
    }

    public final kg6 x(int i) {
        return this.k[i];
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public my4(ArrayList arrayList, yu5 yu5Var) {
        this(r0, r1, yu5Var);
        kg6[] kg6VarArr = new kg6[arrayList.size()];
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            kg6VarArr[i2] = ((al3) obj).b();
            i2++;
        }
        Object[] objArr = new Object[arrayList.size()];
        int size2 = arrayList.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList.get(i4);
            i4++;
            objArr[i] = ((al3) obj2).a();
            i++;
        }
    }
}
