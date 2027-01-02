package org.telegram.ui.Opexgram;
import android.view.Surface;
import java.util.ArrayDeque;
import java.util.List;
import java.util.concurrent.Executor;

public final class se1 implements tv6 {
    public final vu6 a;
    public final wu6 b;
    public final bv6 c;
    public final ArrayDeque d;
    public final cy1 e;
    public Surface f;
    public t02 g;
    public long h;
    public Object i;
    public Executor j;
    public su6 k;

    public se1(vu6 vu6Var, wu6 wu6Var, qu0 qu0Var) {
        this.a = vu6Var;
        this.b = wu6Var;
        vu6Var.l = qu0Var;
        cy1 cy1Var = new cy1(new rs0(vu6Var, (byte) 18));
        this.e = cy1Var;
        this.c = new bv6(new ni3(this), vu6Var, wu6Var, cy1Var);
        this.d = new ArrayDeque();
        this.g = new t02(new s02());
        this.h = -9223372036854775807L;
        this.i = rv6.C;
        this.j = new p7((byte) 2);
        this.k = new qe1();
    }

    @Override // tv6
    public final Surface a() {
        Surface surface = this.f;
        surface.getClass();
        return surface;
    }

    @Override // tv6
    public final void b(float f) {
        this.a.g(f);
    }

    @Override // tv6
    public final void c(Surface surface, ew5 ew5Var) {
        this.f = surface;
        this.a.f(surface);
    }

    @Override // tv6
    public final void d() {
        this.b.b();
        vu6 vu6Var = this.a;
        vu6Var.e = false;
        vu6Var.i = -9223372036854775807L;
        av6 av6Var = vu6Var.c;
        av6Var.d = false;
        xu6 xu6Var = av6Var.c;
        if (xu6Var != null) {
            xu6Var.b();
        }
        av6Var.a();
    }

    @Override // tv6
    public final void e() {
        this.b.b();
        this.a.d();
    }

    @Override // tv6
    public final void f(long j) {
        throw new UnsupportedOperationException();
    }

    @Override // tv6
    public final void g() {
        bv6 bv6Var = this.c;
        long j = bv6Var.i;
        if (j == -9223372036854775807L) {
            j = Long.MIN_VALUE;
            bv6Var.i = Long.MIN_VALUE;
            bv6Var.j = Long.MIN_VALUE;
        }
        bv6Var.k = j;
    }

    @Override // tv6
    public final void h(int i) {
        av6 av6Var = this.a.c;
        if (av6Var.i == i) {
            return;
        }
        av6Var.i = i;
        av6Var.c(true);
    }

    @Override // tv6
    public final void i() {
        this.f = null;
        this.a.f(null);
    }

    @Override // tv6
    public final boolean isEnded() {
        bv6 bv6Var = this.c;
        long j = bv6Var.k;
        return j != -9223372036854775807L && bv6Var.j == j;
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [java.io.Serializable, java.lang.Object, long[]] */
    @Override // tv6
    public final boolean j(long j, d93 d93Var) {
        this.d.add(d93Var);
        bv6 bv6Var = this.c;
        j33 j33Var = bv6Var.f;
        int i = j33Var.c;
        long[] jArr = (long[]) j33Var.e;
        if (i == jArr.length) {
            int length = jArr.length << 1;
            if (length < 0) {
                le6.d();
                return false;
            }
            long[] r5 = new long[length];
            int length2 = jArr.length;
            int i2 = j33Var.a;
            int i3 = length2 - i2;
            System.arraycopy(jArr, i2, r5, 0, i3);
            System.arraycopy((long[]) j33Var.e, 0, r5, i3, i2);
            j33Var.a = 0;
            int i4 = j33Var.c;
            j33Var.b = i4 - 1;
            j33Var.e = r5;
            j33Var.d = length - 1;
            i = i4;
            jArr = r5;
        }
        int i5 = (j33Var.b + 1) & j33Var.d;
        j33Var.b = i5;
        jArr[i5] = j;
        j33Var.c = i + 1;
        bv6Var.i = j;
        bv6Var.k = -9223372036854775807L;
        this.j.execute(new i31(this, (byte) 10));
        return true;
    }

    @Override // tv6
    public final boolean k(t02 t02Var) {
        return true;
    }

    @Override // tv6
    public final void l(boolean z) {
        if (z) {
            vu6 vu6Var = this.a;
            vu6Var.c.b();
            vu6Var.g = -9223372036854775807L;
            vu6Var.f = Math.min(vu6Var.f, 1);
            vu6Var.i = -9223372036854775807L;
            vu6Var.n = false;
        }
        this.b.b();
        bv6 bv6Var = this.c;
        eh ehVar = bv6Var.d;
        j33 j33Var = bv6Var.f;
        j33Var.a = 0;
        j33Var.b = -1;
        j33Var.c = 0;
        bv6Var.i = -9223372036854775807L;
        bv6Var.j = -9223372036854775807L;
        bv6Var.k = -9223372036854775807L;
        eh ehVar2 = bv6Var.e;
        if (ehVar2.l() > 0) {
            wy8.g(ehVar2.l() > 0);
            while (ehVar2.l() > 1) {
                ehVar2.g();
            }
            Object g = ehVar2.g();
            g.getClass();
            bv6Var.m = ((Long) g).longValue();
        }
        if (ehVar.l() > 0) {
            wy8.g(ehVar.l() > 0);
            while (ehVar.l() > 1) {
                ehVar.g();
            }
            Object g2 = ehVar.g();
            g2.getClass();
            ehVar.a(0L, (uv6) g2);
        }
        this.d.clear();
    }

    @Override // tv6
    public final void m(List list) {
        throw new UnsupportedOperationException();
    }

    @Override // tv6
    public final void n(j53 j53Var) {
        this.i = j53Var;
        this.j = uj1.a;
    }

    @Override // tv6
    public final void o(boolean z) {
        this.a.c(z);
    }

    @Override // tv6
    public final boolean p(boolean z) {
        return this.a.b(z);
    }

    @Override // tv6
    public final void q(int i, t02 t02Var, long j, int i2, List list) {
        wy8.p(list.isEmpty());
        int i3 = t02Var.A;
        int i4 = t02Var.B;
        t02 t02Var2 = this.g;
        int i5 = t02Var2.A;
        bv6 bv6Var = this.c;
        if (i3 != i5 || i4 != t02Var2.B) {
            eh ehVar = bv6Var.d;
            long j2 = bv6Var.i;
            ehVar.a(j2 == -9223372036854775807L ? 0L : j2 + 1, new uv6(i3, i4));
        }
        float f = t02Var.F;
        if (f != this.g.F) {
            cy1 cy1Var = this.e;
            cy1Var.f = f;
            cy1Var.a.c();
            cy1Var.b.c();
            cy1Var.c = false;
            cy1Var.d = -9223372036854775807L;
            cy1Var.e = 0;
            cy1Var.c();
        }
        this.g = t02Var;
        if (j != this.h) {
            if (bv6Var.f.c == 0) {
                bv6Var.b.e(i2);
                bv6Var.m = j;
            } else {
                eh ehVar2 = bv6Var.e;
                long j3 = bv6Var.i;
                ehVar2.a(j3 == -9223372036854775807L ? -4611686018427387904L : j3 + 1, Long.valueOf(j));
            }
            this.h = j;
        }
    }

    @Override // tv6
    public final void r(su6 su6Var) {
        this.k = su6Var;
    }

    @Override // tv6
    public final void render(long j, long j2) {
        try {
        try { if (false) OpexgramThrow.declare(gr1.class);
            this.c.a(j, j2);
        } catch (gr1 e) {
            throw new sv6(e, this.g);
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    @Override // tv6
    public final void s() {
        throw new UnsupportedOperationException();
    }

    @Override // tv6
    public final boolean t() {
        return true;
    }

    @Override // tv6
    public final void u() {
        vu6 vu6Var = this.a;
        if (vu6Var.f == 0) {
            vu6Var.f = 1;
        }
    }

    @Override // tv6
    public final void release() {
    }
}
