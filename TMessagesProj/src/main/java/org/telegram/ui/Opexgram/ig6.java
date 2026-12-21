package org.telegram.ui.Opexgram;
import java.util.Objects;
import java.util.HashMap;

public final class ig6 extends kg6 {
    public final gb5 e;
    public final gb5 f;
    public final int[] g;
    public final int[] h;
    public final wj2 i;

    public ig6(gb5 gb5Var, gb5 gb5Var2, int[] iArr) {
        int i;
        int i2;
        gb5 gb5Var3 = gb5Var;
        int i3 = gb5Var3.d;
        int i4 = gb5Var3.d;
        int i5 = 1;
        wy8.g(i3 == iArr.length);
        this.g = iArr;
        this.h = new int[iArr.length];
        for (int i6 = 0; i6 < iArr.length; i6++) {
            this.h[iArr[i6]] = i6;
        }
        pj2 p = sj2.p();
        int i7 = 0;
        while (i7 < i4) {
            jg6 jg6Var = (jg6) gb5Var3.get(i7);
            if (i4 <= i5 || !Objects.equals(jg6Var.a, jg6.p)) {
                i = i7;
                i2 = i4;
            } else {
                jg6 jg6Var2 = new jg6();
                i = i7;
                i2 = i4;
                jg6Var2.b(new Object(), jg6Var.b, jg6Var.c, jg6Var.d, jg6Var.e, jg6Var.f, jg6Var.g, jg6Var.h, jg6Var.i, jg6Var.k, jg6Var.l, jg6Var.m, jg6Var.n, jg6Var.o);
                jg6Var2.j = jg6Var.j;
                jg6Var = jg6Var2;
            }
            p.c(jg6Var);
            i7 = i + 1;
            gb5Var3 = gb5Var;
            i4 = i2;
            i5 = 1;
        }
        this.e = p.f();
        pj2 p2 = sj2.p();
        HashMap hashMap = new HashMap(xu8.a(gb5Var2.d));
        for (int i8 = 0; i8 < gb5Var2.d; i8++) {
            hg6 hg6Var = (hg6) gb5Var2.get(i8);
            if (hg6Var.b == null) {
                hg6 hg6Var2 = new hg6();
                Object obj = hg6Var.a;
                Object obj2 = new Object();
                int i9 = hg6Var.c;
                long j = hg6Var.d;
                long j2 = hg6Var.e;
                t6 t6Var = t6.c;
                hg6Var2.h(obj, obj2, i9, j, j2, hg6Var.f);
                hg6Var = hg6Var2;
            }
            p2.c(hg6Var);
            Object obj3 = hg6Var.b;
            obj3.getClass();
            if (!hashMap.containsKey(obj3)) {
                hashMap.put(obj3, Integer.valueOf(i8));
            }
        }
        this.f = p2.f();
        this.i = wj2.a(hashMap);
    }

    @Override // kg6
    public final int a(boolean z) {
        if (p()) {
            return -1;
        }
        if (z) {
            return this.g[0];
        }
        return 0;
    }

    @Override // kg6
    public final int b(Object obj) {
        Integer num = (Integer) this.i.get(obj);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    @Override // kg6
    public final int c(boolean z) {
        if (p()) {
            return -1;
        }
        gb5 gb5Var = this.e;
        if (!z) {
            return gb5Var.d - 1;
        }
        return this.g[gb5Var.d - 1];
    }

    @Override // kg6
    public final int e(int i, int i2, boolean z) {
        if (i2 == 1) {
            return i;
        }
        if (i == c(z)) {
            if (i2 == 2) {
                return a(z);
            }
            return -1;
        }
        if (!z) {
            return i + 1;
        }
        return this.g[this.h[i] + 1];
    }

    @Override // kg6
    public final hg6 f(int i, hg6 hg6Var, boolean z) {
        hg6 hg6Var2 = (hg6) this.f.get(i);
        Object obj = hg6Var2.a;
        Object obj2 = hg6Var2.b;
        int i2 = hg6Var2.c;
        long j = hg6Var2.d;
        long j2 = hg6Var2.e;
        t6 t6Var = t6.c;
        hg6Var.h(obj, obj2, i2, j, j2, hg6Var2.f);
        return hg6Var;
    }

    @Override // kg6
    public final int h() {
        return this.f.d;
    }

    @Override // kg6
    public final int k(int i, int i2, boolean z) {
        if (i2 == 1) {
            return i;
        }
        if (i == a(z)) {
            if (i2 == 2) {
                return c(z);
            }
            return -1;
        }
        if (!z) {
            return i - 1;
        }
        return this.g[this.h[i] - 1];
    }

    @Override // kg6
    public final Object l(int i) {
        Object obj = ((hg6) this.f.get(i)).b;
        obj.getClass();
        return obj;
    }

    @Override // kg6
    public final jg6 m(int i, jg6 jg6Var, long j) {
        jg6 jg6Var2 = (jg6) this.e.get(i);
        jg6Var.b(jg6Var2.a, jg6Var2.b, jg6Var2.c, jg6Var2.d, jg6Var2.e, jg6Var2.f, jg6Var2.g, jg6Var2.h, jg6Var2.i, jg6Var2.k, jg6Var2.l, jg6Var2.m, jg6Var2.n, jg6Var2.o);
        jg6Var.j = jg6Var2.j;
        return jg6Var;
    }

    @Override // kg6
    public final int o() {
        return this.e.d;
    }
}
