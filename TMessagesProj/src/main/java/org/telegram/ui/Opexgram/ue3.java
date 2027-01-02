package org.telegram.ui.Opexgram;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Arrays;

public final class ue3 {
    public final xa1 c;
    public final cc6 d;
    public final rr1 e;
    public long f;
    public int g;
    public boolean h;
    public se3 i;
    public final se3[] j;
    public final se3[] k;
    public se3 l;
    public se3 m;
    public int n;
    public Object o;
    public long p;
    public final hg6 a = new hg6();
    public final jg6 b = new jg6();
    public ArrayList q = new ArrayList();

    public ue3(xa1 xa1Var, cc6 cc6Var, rr1 rr1Var, int i) {
        this.c = xa1Var;
        this.d = cc6Var;
        this.e = rr1Var;
        this.j = new se3[i];
        this.k = new se3[i];
    }

    public static boolean m(se3[] se3VarArr, long[] jArr, se3 se3Var, long j) {
        for (int i = 0; i < se3VarArr.length; i++) {
            se3 se3Var2 = se3VarArr[i];
            if (se3Var2 != null) {
                se3 se3Var3 = se3Var;
                do {
                    se3Var3 = se3Var3.m;
                    if (se3Var3 == null) {
                        if (se3Var2 == se3Var) {
                            long j2 = jArr[i];
                            if (j2 == Long.MIN_VALUE || j2 >= j) {
                                return true;
                            }
                        } else {
                            continue;
                        }
                    }
                } while (se3Var3 != se3Var2);
                return true;
            }
        }
        return false;
    }

    public static uk3 t(kg6 kg6Var, Object obj, long j, long j2, jg6 jg6Var, hg6 hg6Var) {
        kg6Var.g(obj, hg6Var);
        kg6Var.n(hg6Var.c, jg6Var);
        kg6Var.b(obj);
        int i = t6.c.a;
        if (i != 0) {
            if (i == 1) {
                hg6Var.f(0);
            }
            hg6Var.g(0);
        }
        kg6Var.g(obj, hg6Var);
        int c = hg6Var.c(j);
        return c == -1 ? new uk3(obj, j2, hg6Var.b(j)) : new uk3(obj, c, hg6Var.e(c), j2, -1);
    }

    public final se3 a() {
        se3 se3Var;
        if (this.i == null) {
            return null;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            se3[] se3VarArr = this.j;
            if (i2 >= se3VarArr.length) {
                break;
            }
            if (this.i.equals(se3VarArr[i2])) {
                se3VarArr[i2] = this.i.m;
            }
            i2++;
        }
        this.i.getClass();
        while (true) {
            se3[] se3VarArr2 = this.k;
            int length = se3VarArr2.length;
            se3Var = this.i;
            if (i >= length) {
                break;
            }
            if (se3Var.equals(se3VarArr2[i])) {
                se3VarArr2[i] = this.i.m;
            }
            i++;
        }
        se3Var.getClass();
        this.i.i();
        int i3 = this.n - 1;
        this.n = i3;
        if (i3 == 0) {
            this.l = null;
            se3 se3Var2 = this.i;
            this.o = se3Var2.b;
            this.p = se3Var2.g.a.d;
        }
        this.i = this.i.m;
        q();
        return this.i;
    }

    public final void b() {
        if (this.n == 0) {
            return;
        }
        se3 se3Var = this.i;
        se3Var.getClass();
        this.o = se3Var.b;
        this.p = se3Var.g.a.d;
        while (se3Var != null) {
            se3Var.i();
            se3Var = se3Var.m;
        }
        this.i = null;
        this.l = null;
        Arrays.fill(this.j, (Object) null);
        Arrays.fill(this.k, (Object) null);
        this.n = 0;
        q();
    }

    public final se3 c() {
        se3 se3Var = this.i;
        while (se3Var != null) {
            for (se3 se3Var2 : this.k) {
                if (se3Var == se3Var2) {
                    return se3Var;
                }
            }
            se3Var = se3Var.m;
        }
        return se3Var;
    }

    public final se3 d() {
        se3 se3Var = this.i;
        while (se3Var != null) {
            for (se3 se3Var2 : this.j) {
                if (se3Var == se3Var2) {
                    return se3Var;
                }
            }
            se3Var = se3Var.m;
        }
        return se3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final te3 e(kg6 kg6Var, se3 se3Var, long j) {
        kg6 kg6Var2;
        t6 t6Var;
        te3 te3Var;
        uk3 uk3Var;
        kg6 kg6Var3 = null;
        Object obj = null;
        hg6 hg6Var = null;
        long j2 = 0L;
        long j3 = 0L;
        jg6 jg6Var = null;
        long j4 = 0L;
        long j5;
        Pair j6;
        long v;
        te3 te3Var2 = se3Var.g;
        long j7 = (se3Var.p + te3Var2.e) - j;
        long j8 = 0;
        long j9 = -9223372036854775807L;
        if (!te3Var2.g) {
            uk3 uk3Var2 = te3Var2.a;
            Object obj2 = uk3Var2.a;
            int i = uk3Var2.e;
            hg6 hg6Var2 = this.a;
            kg6Var.g(obj2, hg6Var2);
            if (!uk3Var2.c()) {
                if (i != -1) {
                    hg6Var2.f(i);
                }
                int e = hg6Var2.e(i);
                hg6Var2.g(i);
                t6 t6Var2 = t6.c;
                if (e != t6Var2.a(i).a) {
                    return i(kg6Var, uk3Var2.a, uk3Var2.e, e, te3Var2.e, uk3Var2.d);
                }
                kg6Var.g(obj2, hg6Var2);
                hg6Var2.d(i);
                t6Var2.a(i).getClass();
                return j(kg6Var, uk3Var2.a, 0L, -9223372036854775807L, te3Var2.e, uk3Var2.d);
            }
            int i2 = uk3Var2.b;
            t6 t6Var3 = t6.c;
            int i3 = t6Var3.a(i2).a;
            if (i3 != -1) {
                int a = t6Var3.a(i2).a(uk3Var2.c);
                if (a < i3) {
                    return i(kg6Var, uk3Var2.a, i2, a, te3Var2.d, uk3Var2.d);
                }
                long j10 = te3Var2.d;
                if (j10 == -9223372036854775807L) {
                    int i4 = hg6Var2.c;
                    long j11 = hg6Var2.d;
                    jg6 jg6Var2 = this.b;
                    if (j11 == -9223372036854775807L) {
                        kg6Var.n(i4, jg6Var2);
                        if (jg6Var2.h && !jg6Var2.j) {
                            j9 = Math.max(0L, j7);
                        }
                    }
                    kg6Var2 = kg6Var;
                    t6Var = t6Var3;
                    long j12 = j9;
                    Pair j13 = kg6Var2.j(jg6Var2, hg6Var2, hg6Var2.c, -9223372036854775807L, j12);
                    if (j13 != null) {
                        j9 = j12;
                        j10 = ((Long) j13.second).longValue();
                    }
                } else {
                    kg6Var2 = kg6Var;
                    t6Var = t6Var3;
                }
                int i5 = uk3Var2.b;
                kg6Var2.g(obj2, hg6Var2);
                hg6Var2.d(i5);
                t6Var.a(i5).getClass();
                return j(kg6Var2, uk3Var2.a, Math.max(0L, j10), j9, te3Var2.d, uk3Var2.d);
            }
            return null;
        }
        te3 te3Var3 = se3Var.g;
        uk3 uk3Var3 = te3Var3.a;
        long j14 = te3Var3.d;
        int b = kg6Var.b(uk3Var3.a);
        int i6 = this.g;
        boolean z = this.h;
        hg6 hg6Var3 = this.a;
        jg6 jg6Var3 = this.b;
        int d = kg6Var.d(b, hg6Var3, jg6Var3, i6, z);
        if (d != -1) {
            int i7 = kg6Var.f(d, hg6Var3, true).c;
            Object obj3 = hg6Var3.b;
            obj3.getClass();
            long j15 = uk3Var3.d;
            te3Var = null;
            if (kg6Var.m(i7, jg6Var3, 0L).m == d) {
                int i8 = hg6Var3.c;
                if (hg6Var3.d == -9223372036854775807L) {
                    kg6Var.n(i8, jg6Var3);
                    if (jg6Var3.h && !jg6Var3.j) {
                        j5 = Math.max(0L, j7);
                        uk3Var = uk3Var3;
                        long j16 = j5;
                        j6 = kg6Var.j(jg6Var3, hg6Var3, i7, -9223372036854775807L, j16);
                        if (j6 != null) {
                            Object obj4 = j6.first;
                            long longValue = ((Long) j6.second).longValue();
                            se3 se3Var2 = se3Var.m;
                            if (se3Var2 == null || !se3Var2.b.equals(obj4)) {
                                v = v(obj4);
                                if (v == -1) {
                                    v = this.f;
                                    this.f = 1 + v;
                                }
                            } else {
                                v = se3Var2.g.a.d;
                            }
                            kg6Var3 = kg6Var;
                            j3 = j16;
                            jg6Var = jg6Var3;
                            hg6Var = hg6Var3;
                            obj = obj4;
                            j2 = v;
                            j4 = longValue;
                            j8 = -9223372036854775807L;
                        }
                    }
                }
                j5 = -9223372036854775807L;
                uk3Var = uk3Var3;
                long j162 = j5;
                j6 = kg6Var.j(jg6Var3, hg6Var3, i7, -9223372036854775807L, j162);
                if (j6 != null) {
                }
            } else {
                uk3Var = uk3Var3;
                kg6Var3 = kg6Var;
                obj = obj3;
                hg6Var = hg6Var3;
                j2 = j15;
                j3 = -9223372036854775807L;
                jg6Var = jg6Var3;
                j4 = 0;
            }
            uk3 t = t(kg6Var3, obj, j4, j2, jg6Var, hg6Var);
            long j17 = j4;
            hg6 hg6Var4 = hg6Var;
            if (j8 != -9223372036854775807L && j14 != -9223372036854775807L) {
                kg6Var3.g(uk3Var.a, hg6Var4).getClass();
                if (t6.c.a > 0) {
                    hg6Var4.g(0);
                }
            }
            return h(kg6Var3, t, j8, j17, j3);
        }
        te3Var = null;
        return te3Var;
    }

    public final se3 f() {
        se3[] se3VarArr = this.j;
        if (se3VarArr.length == 0) {
            return null;
        }
        se3 se3Var = se3VarArr[0];
        for (se3 se3Var2 = this.i; se3Var2 != null; se3Var2 = se3Var2.m) {
            int length = se3VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (se3Var2 == se3VarArr[i]) {
                    se3Var = se3Var2;
                    break;
                }
                i++;
            }
        }
        return se3Var;
    }

    public final long g(kg6 kg6Var, uk3 uk3Var) {
        Object obj = uk3Var.a;
        hg6 hg6Var = this.a;
        kg6Var.g(obj, hg6Var);
        if (uk3Var.c()) {
            return hg6Var.a(uk3Var.b, uk3Var.c);
        }
        int i = uk3Var.e;
        if (i == -1) {
            return hg6Var.d;
        }
        hg6Var.d(i);
        return 0L;
    }

    public final te3 h(kg6 kg6Var, uk3 uk3Var, long j, long j2, long j3) {
        kg6Var.g(uk3Var.a, this.a);
        boolean c = uk3Var.c();
        Object obj = uk3Var.a;
        return c ? i(kg6Var, obj, uk3Var.b, uk3Var.c, j, uk3Var.d) : j(kg6Var, obj, j2, j3, j, uk3Var.d);
    }

    public final te3 i(kg6 kg6Var, Object obj, int i, int i2, long j, long j2) {
        uk3 uk3Var = new uk3(obj, i, i2, j2, -1);
        hg6 hg6Var = this.a;
        long a = kg6Var.g(obj, hg6Var).a(i, i2);
        if (i2 == hg6Var.e(i)) {
            t6 t6Var = t6.c;
        }
        hg6Var.g(i);
        long j3 = 0;
        if (a != -9223372036854775807L && 0 >= a) {
            j3 = Math.max(0L, a - 1);
        }
        return new te3(uk3Var, j3, -9223372036854775807L, j, a, false, false, false, false);
    }

    public final te3 j(kg6 kg6Var, Object obj, long j, long j2, long j3, long j4) {
        hg6 hg6Var = this.a;
        kg6Var.g(obj, hg6Var);
        int b = hg6Var.b(j);
        if (b != -1) {
            hg6Var.g(b);
            hg6Var.g(b);
        }
        uk3 uk3Var = new uk3(obj, j4, b);
        boolean z = !uk3Var.c() && b == -1;
        boolean o = o(kg6Var, uk3Var);
        boolean n = n(kg6Var, uk3Var, z);
        long g = g(kg6Var, uk3Var);
        return new te3(uk3Var, (g == -9223372036854775807L || j < g) ? j : Math.max(0L, g - 1), j2, j3, g, false, z, o, n);
    }

    public final se3 k(int i) {
        return this.k[i];
    }

    public final te3 l(kg6 kg6Var, te3 te3Var) {
        uk3 uk3Var = te3Var.a;
        int i = uk3Var.e;
        boolean z = !uk3Var.c() && i == -1;
        boolean o = o(kg6Var, uk3Var);
        boolean n = n(kg6Var, uk3Var, z);
        long g = g(kg6Var, uk3Var);
        Object obj = uk3Var.a;
        hg6 hg6Var = this.a;
        kg6Var.g(obj, hg6Var);
        if (uk3Var.c()) {
            hg6Var.g(uk3Var.b);
        } else if (i != -1) {
            hg6Var.g(i);
        }
        return new te3(uk3Var, te3Var.b, te3Var.c, te3Var.d, g, false, z, o, n);
    }

    public final boolean n(kg6 kg6Var, uk3 uk3Var, boolean z) {
        int b = kg6Var.b(uk3Var.a);
        hg6 hg6Var = this.a;
        int i = kg6Var.f(b, hg6Var, false).c;
        jg6 jg6Var = this.b;
        return !kg6Var.m(i, jg6Var, 0L).h && kg6Var.d(b, hg6Var, jg6Var, this.g, this.h) == -1 && z;
    }

    public final boolean o(kg6 kg6Var, uk3 uk3Var) {
        boolean z = !uk3Var.c() && uk3Var.e == -1;
        Object obj = uk3Var.a;
        if (z) {
            if (kg6Var.m(kg6Var.g(obj, this.a).c, this.b, 0L).n == kg6Var.b(obj)) {
                return true;
            }
        }
        return false;
    }

    public final void p() {
        se3 se3Var = this.m;
        if (se3Var == null || se3Var.h()) {
            this.m = null;
            for (int i = 0; i < this.q.size(); i++) {
                se3 se3Var2 = (se3) this.q.get(i);
                if (!se3Var2.h()) {
                    this.m = se3Var2;
                    return;
                }
            }
        }
    }

    public final void q() {
        se3 se3Var;
        pj2 p = sj2.p();
        for (se3 se3Var2 = this.i; se3Var2 != null; se3Var2 = se3Var2.m) {
            p.c(se3Var2.g.a);
        }
        se3[] se3VarArr = this.j;
        this.d.e(new mc3(this, p, (se3VarArr.length == 0 || (se3Var = se3VarArr[0]) == null) ? null : se3Var.g.a, (byte) 2));
    }

    public final void r(long j) {
        se3 se3Var = this.l;
        if (se3Var != null) {
            wy8.p(se3Var.m == null);
            if (se3Var.e) {
                se3Var.a.u(j - se3Var.p);
            }
        }
    }

    public final int s(se3 se3Var) {
        se3[] se3VarArr;
        se3[] se3VarArr2;
        se3Var.getClass();
        if (se3Var == this.l) {
            return 0;
        }
        this.l = se3Var;
        int i = 0;
        while (true) {
            se3Var = se3Var.m;
            if (se3Var == null) {
                break;
            }
            int i2 = 0;
            while (true) {
                se3VarArr = this.j;
                int length = se3VarArr.length;
                se3VarArr2 = this.k;
                if (i2 >= length) {
                    break;
                }
                if (se3Var == se3VarArr[i2]) {
                    se3 se3Var2 = this.i;
                    se3VarArr[i2] = se3Var2;
                    se3VarArr2[i2] = se3Var2;
                    i = 3;
                }
                i2++;
            }
            for (int i3 = 0; i3 < se3VarArr2.length; i3++) {
                if (se3Var == se3VarArr2[i3]) {
                    se3VarArr2[i3] = se3VarArr[i3];
                    i |= 2;
                }
            }
            se3Var.i();
            this.n--;
        }
        se3 se3Var3 = this.l;
        se3Var3.getClass();
        if (se3Var3.m != null) {
            se3Var3.b();
            se3Var3.m = null;
            se3Var3.c();
        }
        q();
        return i;
    }

    public final uk3 u(ix4 ix4Var, kg6 kg6Var, Object obj, long j, boolean z, boolean z2) {
        long v;
        int b;
        hg6 hg6Var = this.a;
        int i = kg6Var.g(obj, hg6Var).c;
        Object obj2 = this.o;
        boolean z3 = false;
        if (obj2 == null || (b = kg6Var.b(obj2)) == -1 || kg6Var.f(b, hg6Var, false).c != i) {
            se3 se3Var = this.i;
            while (true) {
                if (se3Var == null) {
                    se3 se3Var2 = this.i;
                    while (true) {
                        if (se3Var2 != null) {
                            int b2 = kg6Var.b(se3Var2.b);
                            if (b2 != -1 && kg6Var.f(b2, hg6Var, false).c == i) {
                                v = se3Var2.g.a.d;
                                break;
                            }
                            se3Var2 = se3Var2.m;
                        } else {
                            v = v(obj);
                            if (v == -1) {
                                v = this.f;
                                this.f = 1 + v;
                                if (this.i == null) {
                                    this.o = obj;
                                    this.p = v;
                                }
                            }
                        }
                    }
                } else {
                    if (se3Var.b.equals(obj)) {
                        v = se3Var.g.a.d;
                        break;
                    }
                    se3Var = se3Var.m;
                }
            }
        } else {
            v = this.p;
        }
        jg6 jg6Var = this.b;
        if (!z && !z2) {
            uk3 uk3Var = ix4Var.b;
            long j2 = v;
            uk3 t = t(kg6Var, obj, j, j2, jg6Var, hg6Var);
            if (uk3Var.c() && uk3Var.equals(t)) {
                return uk3Var;
            }
            kg6Var.g(obj, hg6Var);
            return new uk3(obj, j2, hg6Var.b(j));
        }
        Object obj3 = obj;
        long j3 = v;
        kg6Var.g(obj3, hg6Var);
        kg6Var.n(hg6Var.c, jg6Var);
        int b3 = kg6Var.b(obj);
        boolean z4 = false;
        while (b3 >= jg6Var.m) {
            kg6Var.f(b3, hg6Var, true);
            boolean z5 = t6.c.a <= 0 ? z3 : true;
            z4 |= z5;
            jg6 jg6Var2 = jg6Var;
            if (hg6Var.c(hg6Var.d) != -1) {
                obj3 = hg6Var.b;
                obj3.getClass();
            }
            if (z4 && (!z5 || hg6Var.d != 0)) {
                jg6Var = jg6Var2;
                break;
            }
            b3--;
            z3 = false;
            jg6Var = jg6Var2;
        }
        uk3 t2 = t(kg6Var, obj3, j, j3, jg6Var, hg6Var);
        Object obj4 = t2.a;
        int i2 = t2.b;
        if (i2 != -1 && !z) {
            kg6Var.g(obj4, hg6Var);
            t6.c.a(i2).getClass();
            if (0 != j) {
                return new uk3(obj4, t2.d, hg6Var.b(j));
            }
        }
        return t2;
    }

    public final long v(Object obj) {
        for (int i = 0; i < this.q.size(); i++) {
            se3 se3Var = (se3) this.q.get(i);
            if (se3Var.b.equals(obj)) {
                return se3Var.g.a.d;
            }
        }
        return -1L;
    }

    public final int w(kg6 kg6Var) {
        kg6 kg6Var2;
        se3 se3Var;
        se3 se3Var2 = this.i;
        if (se3Var2 == null) {
            return 0;
        }
        int b = kg6Var.b(se3Var2.b);
        while (true) {
            kg6Var2 = kg6Var;
            b = kg6Var2.d(b, this.a, this.b, this.g, this.h);
            while (true) {
                se3Var = se3Var2.m;
                if (se3Var == null || se3Var2.g.g) {
                    break;
                }
                se3Var2 = se3Var;
            }
            if (b == -1 || se3Var == null || kg6Var2.b(se3Var.b) != b) {
                break;
            }
            se3Var2 = se3Var;
            kg6Var = kg6Var2;
        }
        int s = s(se3Var2);
        se3Var2.g = l(kg6Var2, se3Var2.g);
        return s;
    }

    public final int x(kg6 kg6Var, long j, long[] jArr, long[] jArr2) {
        long j2;
        int i;
        te3 b;
        se3 se3Var = null;
        for (se3 se3Var2 = this.i; se3Var2 != null; se3Var2 = se3Var2.m) {
            te3 te3Var = se3Var2.g;
            uk3 uk3Var = te3Var.a;
            if (se3Var != null) {
                te3 e = e(kg6Var, se3Var, j);
                if (e != null) {
                    long j3 = e.b;
                    long j4 = te3Var.c;
                    j2 = -9223372036854775807L;
                    long j5 = te3Var.b;
                    i = 0;
                    if (uk3Var.equals(e.a)) {
                        if (j5 == j3) {
                            b = e;
                        } else if (j4 != -9223372036854775807L) {
                            long j6 = e.c;
                            if (j6 != -9223372036854775807L) {
                                if (Math.abs((j3 - j6) - (j5 - j4)) < 5000000) {
                                    b = e.b(j5, j4);
                                }
                            }
                        }
                    }
                }
                return s(se3Var);
            }
            b = l(kg6Var, te3Var);
            j2 = -9223372036854775807L;
            i = 0;
            long j7 = te3Var.d;
            long j8 = te3Var.e;
            te3 a = b.a(j7);
            se3Var2.g = a;
            long j9 = b.e;
            if (j8 != j9) {
                long j10 = j9 == j2 ? Long.MAX_VALUE : j9 + se3Var2.p;
                int i2 = (a.f || !m(this.j, jArr, se3Var2, j10)) ? i : 1;
                boolean m = m(this.k, jArr2, se3Var2, j10);
                int s = s(se3Var2);
                if (s != 0) {
                    return s;
                }
                int i3 = (i2 == 0 || (j8 == j2 && uk3Var.e == -1)) ? i : 1;
                return m ? i3 | 2 : i3;
            }
            se3Var = se3Var2;
        }
        return 0;
    }
}
