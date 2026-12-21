package org.telegram.ui.Opexgram;
import android.util.SparseArray;
import java.util.Objects;
import java.io.EOFException;

public class gj5 implements fm6 {
    public boolean C;
    public t02 D;
    public t02 E;
    public long F;
    public boolean H;
    public long I;
    public boolean J;
    public final cj5 a;
    public final jl1 d;
    public final gl1 e;
    public fj5 f;
    public t02 g;
    public dl1 h;
    public int p;
    public int q;
    public int r;
    public int s;
    public boolean z;
    public final va0 b = new va0();
    public int i = 1000;
    public long[] j = new long[1000];
    public long[] k = new long[1000];
    public long[] n = new long[1000];
    public int[] m = new int[1000];
    public int[] l = new int[1000];
    public em6[] o = new em6[1000];
    public final gg c = new gg(new fi5((byte) 11));
    public long t = Long.MIN_VALUE;
    public long v = Long.MIN_VALUE;
    public long w = Long.MIN_VALUE;
    public boolean B = true;
    public boolean A = true;
    public boolean G = true;
    public long u = Long.MIN_VALUE;
    public int x = -1;
    public int y = -1;

    public gj5(di diVar, jl1 jl1Var, gl1 gl1Var) {
        this.d = jl1Var;
        this.e = gl1Var;
        this.a = new cj5(diVar);
    }

    public final synchronized void A() {
        this.s = 0;
        cj5 cj5Var = this.a;
        cj5Var.e = cj5Var.d;
    }

    public final synchronized boolean B(int i) {
        A();
        int i2 = this.q;
        if (i < i2 || i > this.p + i2) {
            return false;
        }
        int i3 = this.x;
        if (i3 != -1 && i >= i3) {
            return false;
        }
        int i4 = this.y;
        if (i4 != -1 && i >= i4) {
            return false;
        }
        this.t = Long.MIN_VALUE;
        this.s = i - i2;
        return true;
    }

    public final synchronized boolean C(long j, boolean z) {
        gj5 gj5Var;
        Throwable th;
        int p;
        long j2;
        gj5 gj5Var2;
        long j3;
        int i;
        try {
            try {
                A();
                p = p(this.s);
                long j4 = this.u;
                j2 = this.w;
                if (j4 != Long.MIN_VALUE) {
                    try {
                        j2 = Math.min(j2, j4);
                    } catch (Throwable th2) {
                        th = th2;
                        gj5Var = this;
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                th = th;
                throw th;
            }
            try {
                int i2 = this.s;
                int i3 = this.p;
                if ((i2 != i3) && j >= this.n[p] && (j <= j2 || z)) {
                    if (this.G) {
                        int i4 = i3 - i2;
                        int i5 = 0;
                        while (true) {
                            if (i5 < i4) {
                                if (this.n[p] >= j) {
                                    i4 = i5;
                                    break;
                                }
                                p++;
                                if (p == this.i) {
                                    p = 0;
                                }
                                i5++;
                            } else if (!z) {
                                i4 = -1;
                            }
                        }
                        int i6 = i4;
                        gj5Var2 = this;
                        i = i6;
                        j3 = j;
                    } else {
                        int i7 = i3 - i2;
                        gj5Var2 = this;
                        j3 = j;
                        i = gj5Var2.i(j3, p, i7, true);
                    }
                    if (i == -1) {
                        return false;
                    }
                    gj5Var2.t = j3;
                    gj5Var2.s += i;
                    return true;
                }
            } catch (Throwable th4) {
                gj5Var = this;
                th = th4;
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            gj5Var = this;
            th = th;
            throw th;
        }
        return false;
    }

    public final synchronized void D(long j) {
        if (j == this.u) {
            return;
        }
        this.u = j;
        this.x = -1;
        this.y = -1;
        if (j != Long.MIN_VALUE && j <= this.w) {
            for (int i = 0; i < this.p; i++) {
                int p = p(i);
                F(this.q + i, this.m[p], this.n[p]);
                if (this.x != -1) {
                    break;
                }
            }
        }
    }

    public final synchronized void E(int i) {
        boolean z;
        if (i >= 0) {
            if (this.s + i <= this.p) {
                z = true;
                wy8.g(z);
                this.s += i;
            }
        }
        z = false;
        wy8.g(z);
        this.s += i;
    }

    public final void F(int i, int i2, long j) {
        int i3;
        long j2 = this.u;
        if (j2 == Long.MIN_VALUE || this.x != -1) {
            return;
        }
        if (j < j2) {
            this.y = -1;
            return;
        }
        int i4 = this.y;
        if (i4 == -1) {
            this.y = i;
            i4 = i;
        }
        int i5 = (i - i4) + 1;
        boolean z = (i2 & 1) != 0;
        boolean z2 = (i2 & 536870912) != 0;
        t02 t02Var = this.E;
        if (t02Var == null || (i3 = t02Var.v) == -1) {
            i3 = 16;
        }
        if (i5 >= i3 + 1 || z || z2) {
            this.x = i4;
            this.y = -1;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0083, code lost:

        if (((ej5) r9.valueAt(r9.size() - 1)).a.equals(r8.E) == false) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void a(long j, int i, long j2, int i2, em6 em6Var) {
        int i3 = this.p;
        if (i3 > 0) {
            int p = p(i3 - 1);
            wy8.g(this.k[p] + ((long) this.l[p]) <= j2);
        }
        this.z = (536870912 & i) != 0;
        this.w = Math.max(this.w, j);
        F(s(), i, j);
        int p2 = p(this.p);
        this.n[p2] = j;
        this.k[p2] = j2;
        this.l[p2] = i2;
        this.m[p2] = i;
        this.o[p2] = em6Var;
        this.j[p2] = this.F;
        if (!(((SparseArray) this.c.c).size() == 0)) {
            SparseArray sparseArray = (SparseArray) this.c.c;
        }
        t02 t02Var = this.E;
        t02Var.getClass();
        jl1 jl1Var = this.d;
        il1 e = jl1Var != null ? jl1Var.e(this.e, t02Var) : il1.k;
        gg ggVar = this.c;
        int s = s();
        ej5 ej5Var = new ej5(t02Var, e);
        SparseArray sparseArray2 = (SparseArray) ggVar.c;
        if (ggVar.b == -1) {
            wy8.p(sparseArray2.size() == 0);
            ggVar.b = 0;
        }
        if (sparseArray2.size() > 0) {
            int keyAt = sparseArray2.keyAt(sparseArray2.size() - 1);
            wy8.g(s >= keyAt);
            if (keyAt == s) {
                ((fi5) ggVar.d).accept(sparseArray2.valueAt(sparseArray2.size() - 1));
            }
        }
        sparseArray2.append(s, ej5Var);
        int i4 = this.p + 1;
        this.p = i4;
        int i5 = this.i;
        if (i4 == i5) {
            int i6 = i5 + 1000;
            long[] jArr = new long[i6];
            long[] jArr2 = new long[i6];
            long[] jArr3 = new long[i6];
            int[] iArr = new int[i6];
            int[] iArr2 = new int[i6];
            em6[] em6VarArr = new em6[i6];
            int i7 = this.r;
            int i8 = i5 - i7;
            System.arraycopy(this.k, i7, jArr2, 0, i8);
            System.arraycopy(this.n, this.r, jArr3, 0, i8);
            System.arraycopy(this.m, this.r, iArr, 0, i8);
            System.arraycopy(this.l, this.r, iArr2, 0, i8);
            System.arraycopy(this.o, this.r, em6VarArr, 0, i8);
            System.arraycopy(this.j, this.r, jArr, 0, i8);
            int i9 = this.r;
            System.arraycopy(this.k, 0, jArr2, i8, i9);
            System.arraycopy(this.n, 0, jArr3, i8, i9);
            System.arraycopy(this.m, 0, iArr, i8, i9);
            System.arraycopy(this.l, 0, iArr2, i8, i9);
            System.arraycopy(this.o, 0, em6VarArr, i8, i9);
            System.arraycopy(this.j, 0, jArr, i8, i9);
            this.k = jArr2;
            this.n = jArr3;
            this.m = iArr;
            this.l = iArr2;
            this.o = em6VarArr;
            this.j = jArr;
            this.r = 0;
            this.i = i6;
        }
    }

    public final int b(long j) {
        int i = this.p;
        int p = p(i - 1);
        while (i > this.s && this.n[p] >= j) {
            i--;
            p--;
            if (p == -1) {
                p = this.i - 1;
            }
        }
        return i;
    }

    public final long c(int i) {
        this.v = Math.max(this.v, n(i));
        this.p -= i;
        int i2 = this.q + i;
        this.q = i2;
        int i3 = this.r + i;
        this.r = i3;
        int i4 = this.i;
        if (i3 >= i4) {
            this.r = i3 - i4;
        }
        int i5 = this.s - i;
        this.s = i5;
        int i6 = 0;
        if (i5 < 0) {
            this.s = 0;
        }
        gg ggVar = this.c;
        SparseArray sparseArray = (SparseArray) ggVar.c;
        while (i6 < sparseArray.size() - 1) {
            int i7 = i6 + 1;
            if (i2 < sparseArray.keyAt(i7)) {
                break;
            }
            ((fi5) ggVar.d).accept(sparseArray.valueAt(i6));
            sparseArray.removeAt(i6);
            int i8 = ggVar.b;
            if (i8 > 0) {
                ggVar.b = i8 - 1;
            }
            i6 = i7;
        }
        if (this.p != 0) {
            return this.k[this.r];
        }
        int i9 = this.r;
        if (i9 == 0) {
            i9 = this.i;
        }
        return this.k[i9 - 1] + this.l[r7];
    }

    public final void d(long j, boolean z) {
        Throwable th;
        gj5 gj5Var;
        long j2;
        cj5 cj5Var = this.a;
        synchronized (this) {
            try {
                try {
                    int i = this.p;
                    j2 = -1;
                    if (i != 0) {
                        long[] jArr = this.n;
                        int i2 = this.r;
                        if (j >= jArr[i2]) {
                            if (z) {
                                try {
                                    int i3 = this.s;
                                    if (i3 != i) {
                                        i = i3 + 1;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    gj5Var = this;
                                    throw th;
                                }
                            }
                            int i4 = i(j, i2, i, false);
                            if (i4 != -1) {
                                j2 = c(i4);
                            }
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    gj5Var = this;
                    th = th;
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
        cj5Var.b(j2);
    }

    @Override // fm6
    public final void durationUs(long j) {
    }

    public final void e() {
        long c;
        cj5 cj5Var = this.a;
        synchronized (this) {
            int i = this.p;
            c = i == 0 ? -1L : c(i);
        }
        cj5Var.b(c);
    }

    public final void f(long j) {
        if (this.p == 0) {
            return;
        }
        wy8.g(j > m());
        h(this.q + b(j));
    }

    @Override // fm6
    public final void format(t02 t02Var) {
        t02 j = j(t02Var);
        boolean z = false;
        this.C = false;
        this.D = t02Var;
        synchronized (this) {
            this.B = false;
            if (!Objects.equals(j, this.E)) {
                if (!(((SparseArray) this.c.c).size() == 0)) {
                    SparseArray sparseArray = (SparseArray) this.c.c;
                    if (((ej5) sparseArray.valueAt(sparseArray.size() - 1)).a.equals(j)) {
                        SparseArray sparseArray2 = (SparseArray) this.c.c;
                        j = ((ej5) sparseArray2.valueAt(sparseArray2.size() - 1)).a;
                        this.E = j;
                        boolean z2 = this.G;
                        String str = j.t;
                        this.G = z2 & (ev3.h(str) != 1 && ev3.a(str, j.l));
                        this.H = false;
                        z = true;
                    }
                }
                this.E = j;
                boolean z22 = this.G;
                String str2 = j.t;
                this.G = z22 & (ev3.h(str2) != 1 && ev3.a(str2, j.l));
                this.H = false;
                z = true;
            }
        }
        fj5 fj5Var = this.f;
        if (fj5Var == null || !z) {
            return;
        }
        fj5Var.a();
    }

    public final long g(int i) {
        int s = s() - i;
        boolean z = false;
        wy8.g(s >= 0 && s <= this.p - this.s);
        int i2 = this.p - s;
        this.p = i2;
        this.w = Math.max(this.v, n(i2));
        if (s == 0 && this.z) {
            z = true;
        }
        this.z = z;
        int i3 = this.x;
        if (i3 != -1 && i < i3) {
            this.x = -1;
        }
        int i4 = this.y;
        if (i4 != -1 && i < i4) {
            this.y = -1;
        }
        gg ggVar = this.c;
        SparseArray sparseArray = (SparseArray) ggVar.c;
        for (int size = sparseArray.size() - 1; size >= 0 && i < sparseArray.keyAt(size); size--) {
            ((fi5) ggVar.d).accept(sparseArray.valueAt(size));
            sparseArray.removeAt(size);
        }
        ggVar.b = sparseArray.size() > 0 ? Math.min(ggVar.b, sparseArray.size() - 1) : -1;
        int i5 = this.p;
        if (i5 == 0) {
            return 0L;
        }
        return this.k[p(i5 - 1)] + this.l[r9];
    }

    public final void h(int i) {
        t30 t30Var;
        cj5 cj5Var = this.a;
        long g = g(i);
        int i2 = cj5Var.b;
        wy8.g(g <= cj5Var.g);
        cj5Var.g = g;
        if (g != 0) {
            t30 t30Var2 = cj5Var.d;
            if (g != t30Var2.a) {
                while (true) {
                    long j = cj5Var.g;
                    long j2 = t30Var2.b;
                    t30Var = (t30) t30Var2.d;
                    if (j <= j2) {
                        break;
                    } else {
                        t30Var2 = t30Var;
                    }
                }
                t30Var.getClass();
                if (((tc) t30Var.c) != null) {
                    di diVar = cj5Var.a;
                    synchronized (diVar) {
                        ((dd1) diVar.d).c.A(t30Var);
                        t30 t30Var3 = t30Var;
                        while (t30Var3 != null) {
                            tc tcVar = (tc) t30Var3.c;
                            tcVar.getClass();
                            diVar.R(tcVar);
                            t30Var3 = (t30) t30Var3.d;
                            if (t30Var3 == null || ((tc) t30Var3.c) == null) {
                                t30Var3 = null;
                            }
                        }
                    }
                    t30Var.c = null;
                    t30Var.d = null;
                }
                t30 t30Var4 = new t30(t30Var2.b, i2);
                t30Var2.d = t30Var4;
                if (cj5Var.g == t30Var2.b) {
                    t30Var2 = t30Var4;
                }
                cj5Var.f = t30Var2;
                if (cj5Var.e == t30Var) {
                    cj5Var.e = t30Var4;
                    return;
                }
                return;
            }
        }
        cj5Var.a(cj5Var.d);
        t30 t30Var5 = new t30(cj5Var.g, i2);
        cj5Var.d = t30Var5;
        cj5Var.e = t30Var5;
        cj5Var.f = t30Var5;
    }

    public final int i(long j, int i, int i2, boolean z) {
        int i3 = -1;
        for (int i4 = 0; i4 < i2; i4++) {
            long j2 = this.n[i];
            if (j2 > j) {
                break;
            }
            if (!z || (this.m[i] & 1) != 0) {
                if (j2 == j) {
                    return i4;
                }
                i3 = i4;
            }
            i++;
            if (i == this.i) {
                i = 0;
            }
        }
        return i3;
    }

    public t02 j(t02 t02Var) {
        if (this.I == 0 || t02Var.y == Long.MAX_VALUE) {
            return t02Var;
        }
        s02 a = t02Var.a();
        a.x = t02Var.y + this.I;
        return new t02(a);
    }

    public final synchronized long k() {
        return this.p == 0 ? Long.MIN_VALUE : this.n[this.r];
    }

    public final synchronized long l() {
        return this.w;
    }

    public final synchronized long m() {
        return Math.max(this.v, n(this.s));
    }

    public final long n(int i) {
        long j = Long.MIN_VALUE;
        if (i == 0) {
            return Long.MIN_VALUE;
        }
        int p = p(i - 1);
        for (int i2 = 0; i2 < i; i2++) {
            j = Math.max(j, this.n[p]);
            if ((this.m[p] & 1) != 0) {
                return j;
            }
            p--;
            if (p == -1) {
                p = this.i - 1;
            }
        }
        return j;
    }

    public final int o() {
        return this.q + this.s;
    }

    public final int p(int i) {
        int i2 = this.r + i;
        int i3 = this.i;
        return i2 < i3 ? i2 : i2 - i3;
    }

    public final synchronized int q(long j, boolean z) {
        try {
            try {
                int p = p(this.s);
                int i = this.s;
                int i2 = this.p;
                if (!(i != i2) || j < this.n[p]) {
                    return 0;
                }
                if (j > this.w && z) {
                    return i2 - i;
                }
                int i3 = i(j, p, i2 - i, true);
                if (i3 == -1) {
                    return 0;
                }
                return i3;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final synchronized t02 r() {
        return this.B ? null : this.E;
    }

    public final int s() {
        return this.q + this.p;
    }

    @Override // fm6
    public final int sampleData(j81 j81Var, int i, boolean z, int i2) {
        cj5 cj5Var = this.a;
        int c = cj5Var.c(i);
        t30 t30Var = cj5Var.f;
        tc tcVar = (tc) t30Var.c;
        int read = j81Var.read(tcVar.a, ((int) (cj5Var.g - t30Var.a)) + tcVar.b, c);
        if (read == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        long j = cj5Var.g + read;
        cj5Var.g = j;
        t30 t30Var2 = cj5Var.f;
        if (j == t30Var2.b) {
            cj5Var.f = (t30) t30Var2.d;
        }
        return read;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004f  */
    @Override // fm6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void sampleMetadata(long j, int i, int i2, int i3, em6 em6Var) {
        int i4;
        if (this.C) {
            t02 t02Var = this.D;
            t02Var.getClass();
            format(t02Var);
        }
        int i5 = i & 1;
        boolean z = i5 != 0;
        if (this.A) {
            if (!z) {
                return;
            } else {
                this.A = false;
            }
        }
        long j2 = this.I + j;
        if (this.G) {
            if (j2 < this.t) {
                return;
            }
            if (i5 == 0) {
                if (!this.H) {
                    ak7.f("SampleQueue", "Overriding unexpected non-sync sample for format: " + this.E);
                    this.H = true;
                }
                i4 = i | 1;
                if (this.J) {
                    if (!z) {
                        return;
                    }
                    synchronized (this) {
                        if (this.p == 0) {
                            r3 = j2 > this.v;
                        } else if (m() >= j2) {
                            r3 = false;
                        } else {
                            g(this.q + b(j2));
                        }
                    }
                    if (!r3) {
                        return;
                    } else {
                        this.J = false;
                    }
                }
                a(j2, i4, (this.a.g - i2) - i3, i2, em6Var);
            }
        }
        i4 = i;
        if (this.J) {
        }
        a(j2, i4, (this.a.g - i2) - i3, i2, em6Var);
    }

    public final synchronized boolean t(boolean z) {
        t02 t02Var;
        int o = o();
        int i = this.x;
        boolean z2 = true;
        if (i != -1 && o >= i) {
            return true;
        }
        if (this.s != this.p) {
            if (!(i == -1 && this.y != -1 && o() >= this.y)) {
                if (((ej5) this.c.i(o)).a != this.g) {
                    return true;
                }
                return u(p(this.s));
            }
        }
        if (!z && !this.z && ((t02Var = this.E) == null || t02Var == this.g)) {
            z2 = false;
        }
        return z2;
    }

    public final boolean u(int i) {
        dl1 dl1Var = this.h;
        if (dl1Var == null || dl1Var.getState() == 4) {
            return true;
        }
        return (this.m[i] & 1073741824) == 0 && this.h.b();
    }

    public final void v() {
        dl1 dl1Var = this.h;
        if (dl1Var == null || dl1Var.getState() != 1) {
            return;
        }
        cl1 f = this.h.f();
        f.getClass();
        throw f;
    }

    public final void w(t02 t02Var, v02 v02Var) {
        bl1 bl1Var;
        boolean z;
        t02 t02Var2;
        t02 t02Var3 = this.g;
        if (t02Var3 == null) {
            z = true;
            bl1Var = null;
        } else {
            bl1Var = t02Var3.x;
            z = false;
        }
        this.g = t02Var;
        bl1 bl1Var2 = t02Var.x;
        jl1 jl1Var = this.d;
        if (jl1Var != null) {
            int h = jl1Var.h(t02Var);
            s02 a = t02Var.a();
            a.W = h;
            t02Var2 = new t02(a);
        } else {
            t02Var2 = t02Var;
        }
        v02Var.b = t02Var2;
        v02Var.a = this.h;
        if (jl1Var != null) {
            if (z || !Objects.equals(bl1Var, bl1Var2)) {
                dl1 dl1Var = this.h;
                gl1 gl1Var = this.e;
                dl1 d = jl1Var.d(gl1Var, t02Var);
                this.h = d;
                v02Var.a = d;
                if (dl1Var != null) {
                    dl1Var.c(gl1Var);
                }
            }
        }
    }

    public final synchronized long x() {
        return this.s != this.p ? this.j[p(this.s)] : this.F;
    }

    public final int y(v02 v02Var, la1 la1Var, int i, boolean z) {
        int i2;
        boolean z2 = (i & 2) != 0;
        va0 va0Var = this.b;
        synchronized (this) {
            la1Var.d = false;
            int o = o();
            int i3 = this.x;
            boolean z3 = i3 != -1 && o >= i3;
            i2 = -5;
            if (this.s != this.p) {
                if (!(i3 == -1 && this.y != -1 && o() >= this.y) && !z3) {
                    t02 t02Var = ((ej5) this.c.i(o)).a;
                    if (z2 || t02Var != this.g) {
                        w(t02Var, v02Var);
                    } else {
                        int p = p(this.s);
                        if (u(p)) {
                            la1Var.setFlags(this.m[p]);
                            if (this.s == this.p - 1 && (z || this.z)) {
                                la1Var.addFlag(536870912);
                            }
                            la1Var.e = this.n[p];
                            va0Var.a = this.l[p];
                            va0Var.b = this.k[p];
                            va0Var.c = this.o[p];
                            i2 = -4;
                        } else {
                            la1Var.d = true;
                            i2 = -3;
                        }
                    }
                }
            }
            if (z || this.z || z3) {
                la1Var.setFlags(4);
                la1Var.e = Long.MIN_VALUE;
                i2 = -4;
            } else {
                t02 t02Var2 = this.E;
                if (t02Var2 == null || (!z2 && t02Var2 == this.g)) {
                    i2 = -3;
                } else {
                    w(t02Var2, v02Var);
                }
            }
        }
        if (i2 == -4 && !la1Var.isEndOfStream()) {
            boolean z4 = (i & 1) != 0;
            if ((i & 4) == 0) {
                cj5 cj5Var = this.a;
                va0 va0Var2 = this.b;
                if (z4) {
                    cj5.f(cj5Var.e, la1Var, va0Var2, cj5Var.c);
                } else {
                    cj5Var.e = cj5.f(cj5Var.e, la1Var, va0Var2, cj5Var.c);
                }
            }
            if (!z4) {
                this.s++;
            }
        }
        return i2;
    }

    public final void z(boolean z) {
        cj5 cj5Var = this.a;
        t30 t30Var = cj5Var.d;
        if (((tc) t30Var.c) != null) {
            di diVar = cj5Var.a;
            synchronized (diVar) {
                ((dd1) diVar.d).c.A(t30Var);
                t30 t30Var2 = t30Var;
                while (t30Var2 != null) {
                    tc tcVar = (tc) t30Var2.c;
                    tcVar.getClass();
                    diVar.R(tcVar);
                    t30Var2 = (t30) t30Var2.d;
                    if (t30Var2 == null || ((tc) t30Var2.c) == null) {
                        t30Var2 = null;
                    }
                }
            }
            t30Var.c = null;
            t30Var.d = null;
        }
        t30 t30Var3 = cj5Var.d;
        int i = cj5Var.b;
        wy8.p(((tc) t30Var3.c) == null);
        t30Var3.a = 0L;
        t30Var3.b = i;
        t30 t30Var4 = cj5Var.d;
        cj5Var.e = t30Var4;
        cj5Var.f = t30Var4;
        cj5Var.g = 0L;
        cj5Var.a.Y();
        this.p = 0;
        this.q = 0;
        this.r = 0;
        this.s = 0;
        this.x = -1;
        this.y = -1;
        this.A = true;
        this.t = Long.MIN_VALUE;
        this.v = Long.MIN_VALUE;
        this.w = Long.MIN_VALUE;
        this.z = false;
        gg ggVar = this.c;
        SparseArray sparseArray = (SparseArray) ggVar.c;
        for (int i2 = 0; i2 < sparseArray.size(); i2++) {
            ((fi5) ggVar.d).accept(sparseArray.valueAt(i2));
        }
        ggVar.b = -1;
        sparseArray.clear();
        if (z) {
            this.D = null;
            this.E = null;
            this.B = true;
            this.G = true;
        }
    }

    @Override // fm6
    public final /* synthetic */ void sampleData(sr4 sr4Var, int i) {
        rq5.g(this, sr4Var, i);
    }

    @Override // fm6
    public final /* synthetic */ int sampleData(j81 j81Var, int i, boolean z) {
        return rq5.f(this, j81Var, i, z);
    }

    @Override // fm6
    public final void sampleData(sr4 sr4Var, int i, int i2) {
        while (i > 0) {
            cj5 cj5Var = this.a;
            int c = cj5Var.c(i);
            t30 t30Var = cj5Var.f;
            tc tcVar = (tc) t30Var.c;
            sr4Var.k(((int) (cj5Var.g - t30Var.a)) + tcVar.b, c, tcVar.a);
            i -= c;
            long j = cj5Var.g + c;
            cj5Var.g = j;
            t30 t30Var2 = cj5Var.f;
            if (j == t30Var2.b) {
                cj5Var.f = (t30) t30Var2.d;
            }
        }
    }
}
