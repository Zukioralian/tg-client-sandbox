package org.telegram.ui.Opexgram;
import androidx.car.app.navigation.model.Maneuver;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;

public final class fu {
    public int a;
    public int b;
    public int c;
    public Object d;

    public fu(byte b) {
        switch (b) {
            case 3:
                this.c = 0;
                this.d = new tc[100];
                break;
            default:
                this.c = 7;
                this.d = new int[8];
                break;
        }
    }

    public static void G(int i) {
        try {
        if ((i & 3) != 0) {
            throw new im2("Failed to parse the message.");
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public static void H(int i) {
        try {
        if ((i & 7) != 0) {
            throw new im2("Failed to parse the message.");
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public final synchronized void A(t30 t30Var) {
        while (t30Var != null) {
            tc[] tcVarArr = (tc[]) this.d;
            int i = this.c;
            this.c = i + 1;
            tc tcVar = (tc) t30Var.c;
            tcVar.getClass();
            tcVarArr[i] = tcVar;
            this.b--;
            t30Var = (t30) t30Var.d;
            if (t30Var == null || ((tc) t30Var.c) == null) {
                t30Var = null;
            }
        }
    }

    public final void B(int i) {
        try {
        if (((hv0) this.d).b() != i) {
            throw im2.e();
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public final void C(int i) {
        try {
        if ((this.a & 7) != i) {
            throw im2.b();
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public final synchronized void D(int i) {
        boolean z = i < this.a;
        this.a = i;
        if (z) {
            F();
        }
    }

    public final boolean E() {
        int i;
        hv0 hv0Var = (hv0) this.d;
        if (hv0Var.c() || (i = this.a) == this.b) {
            return false;
        }
        return hv0Var.x(i);
    }

    public final synchronized void F() {
        int max = Math.max(0, et6.g(this.a, ConnectionsManager.RequestFlagFailOnServerErrorsExceptFloodWait) - this.b);
        int i = this.c;
        if (max >= i) {
            return;
        }
        Arrays.fill((tc[]) this.d, max, i, (Object) null);
        this.c = max;
    }

    public final void a(int i) {
        int[] iArr = (int[]) this.d;
        int i2 = this.b;
        iArr[i2] = i;
        int i3 = (i2 + 1) & this.c;
        this.b = i3;
        int i4 = this.a;
        if (i3 == i4) {
            int length = iArr.length;
            int i5 = length - i4;
            int i6 = length << 1;
            int[] iArr2 = new int[i6];
            System.arraycopy(iArr, i4, iArr2, 0, i5);
            System.arraycopy((int[]) this.d, 0, iArr2, i5, this.a);
            this.d = iArr2;
            this.a = 0;
            this.b = length;
            this.c = i6 - 1;
        }
    }

    public final synchronized tc b() {
        tc tcVar;
        int i = this.b + 1;
        this.b = i;
        int i2 = this.c;
        if (i2 > 0) {
            tc[] tcVarArr = (tc[]) this.d;
            int i3 = i2 - 1;
            this.c = i3;
            tcVar = tcVarArr[i3];
            tcVar.getClass();
            ((tc[]) this.d)[this.c] = null;
        } else {
            tc tcVar2 = new tc(new byte[ConnectionsManager.RequestFlagFailOnServerErrorsExceptFloodWait], 0);
            tc[] tcVarArr2 = (tc[]) this.d;
            if (i > tcVarArr2.length) {
                this.d = (tc[]) Arrays.copyOf(tcVarArr2, tcVarArr2.length << 1);
            }
            tcVar = tcVar2;
        }
        return tcVar;
    }

    public final i8 c() {
        return ((i8[]) this.d)[this.a];
    }

    public final int d() {
        int i = this.c;
        if (i != 0) {
            this.a = i;
            this.c = 0;
        } else {
            i = ((hv0) this.d).u();
            this.a = i;
        }
        return (i == 0 || i == this.b) ? ConnectionsManager.DEFAULT_DATACENTER_ID : i >>> 3;
    }

    public final byte[][] e(int i, int i2) {
        int i3 = this.b * i2;
        byte[][] bArr = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, i3, this.c * i);
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = (i3 - i4) - 1;
            byte[] bArr2 = (byte[]) ((i8[]) this.d)[i4 / i2].c;
            int length = bArr2.length * i;
            byte[] bArr3 = new byte[length];
            for (int i6 = 0; i6 < length; i6++) {
                bArr3[i6] = bArr2[i6 / i];
            }
            bArr[i5] = bArr3;
        }
        return bArr;
    }

    public final void f(Object obj, ik5 ik5Var, ss1 ss1Var) {
        try {
        int i = this.b;
        this.b = ((this.a >>> 3) << 3) | 4;
        try {
            ik5Var.i(obj, this, ss1Var);
            if (this.a == this.b) {
            } else {
                throw new im2("Failed to parse the message.");
            }
        } finally {
            this.b = i;
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public final void g(Object obj, ik5 ik5Var, ss1 ss1Var) {
        try {
        hv0 hv0Var = (hv0) this.d;
        int v = hv0Var.v();
        if (hv0Var.a >= 100) {
            throw new im2("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int e = hv0Var.e(v);
        hv0Var.a++;
        ik5Var.i(obj, this, ss1Var);
        hv0Var.a(0);
        hv0Var.a--;
        hv0Var.d(e);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public final void h(yl2 yl2Var) {
        try {
        int u;
        hv0 hv0Var = (hv0) this.d;
        int i = this.a & 7;
        if (i == 0) {
            do {
                yl2Var.add(Boolean.valueOf(hv0Var.f()));
                if (hv0Var.c()) {
                    return;
                } else {
                    u = hv0Var.u();
                }
            } while (u == this.a);
            this.c = u;
            return;
        }
        if (i != 2) {
            throw im2.b();
        }
        int b = hv0Var.b() + hv0Var.v();
        do {
            yl2Var.add(Boolean.valueOf(hv0Var.f()));
        } while (hv0Var.b() < b);
        B(b);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public final t60 i() {
        C(2);
        return ((hv0) this.d).g();
    }

    public final void j(yl2 yl2Var) {
        try {
        int u;
        hv0 hv0Var = (hv0) this.d;
        if ((this.a & 7) != 2) {
            throw im2.b();
        }
        do {
            yl2Var.add(i());
            if (hv0Var.c()) {
                return;
            } else {
                u = hv0Var.u();
            }
        } while (u == this.a);
        this.c = u;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public final void k(yl2 yl2Var) {
        try {
        int u;
        hv0 hv0Var = (hv0) this.d;
        int i = this.a & 7;
        if (i == 1) {
            do {
                yl2Var.add(Double.valueOf(hv0Var.h()));
                if (hv0Var.c()) {
                    return;
                } else {
                    u = hv0Var.u();
                }
            } while (u == this.a);
            this.c = u;
            return;
        }
        if (i != 2) {
            throw im2.b();
        }
        int v = hv0Var.v();
        H(v);
        int b = hv0Var.b() + v;
        do {
            yl2Var.add(Double.valueOf(hv0Var.h()));
        } while (hv0Var.b() < b);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public final void l(yl2 yl2Var) {
        try {
        int u;
        hv0 hv0Var = (hv0) this.d;
        int i = this.a & 7;
        if (i == 0) {
            do {
                yl2Var.add(Integer.valueOf(hv0Var.i()));
                if (hv0Var.c()) {
                    return;
                } else {
                    u = hv0Var.u();
                }
            } while (u == this.a);
            this.c = u;
            return;
        }
        if (i != 2) {
            throw im2.b();
        }
        int b = hv0Var.b() + hv0Var.v();
        do {
            yl2Var.add(Integer.valueOf(hv0Var.i()));
        } while (hv0Var.b() < b);
        B(b);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public final Object m(w77 w77Var, Class cls, ss1 ss1Var) {
        hv0 hv0Var = (hv0) this.d;
        switch (w77Var.ordinal()) {
            case 0:
                C(1);
                return Double.valueOf(hv0Var.h());
            case 1:
                C(5);
                return Float.valueOf(hv0Var.l());
            case 2:
                C(0);
                return Long.valueOf(hv0Var.n());
            case 3:
                C(0);
                return Long.valueOf(hv0Var.w());
            case 4:
                C(0);
                return Integer.valueOf(hv0Var.m());
            case 5:
                C(1);
                return Long.valueOf(hv0Var.k());
            case 6:
                C(5);
                return Integer.valueOf(hv0Var.j());
            case 7:
                C(0);
                return Boolean.valueOf(hv0Var.f());
            case 8:
                C(2);
                return hv0Var.t();
            case 9:
            default:
                bq2.j("unsupported field type.");
                return null;
            case 10:
                C(2);
                ik5 a = u45.c.a(cls);
                w52 a2 = a.a();
                g(a2, a, ss1Var);
                a.c(a2);
                return a2;
            case 11:
                return i();
            case 12:
                C(0);
                return Integer.valueOf(hv0Var.v());
            case 13:
                C(0);
                return Integer.valueOf(hv0Var.i());
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                C(5);
                return Integer.valueOf(hv0Var.o());
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                C(1);
                return Long.valueOf(hv0Var.p());
            case 16:
                C(0);
                return Integer.valueOf(hv0Var.q());
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                C(0);
                return Long.valueOf(hv0Var.r());
        }
    }

    public final void n(yl2 yl2Var) {
        try {
        int u;
        hv0 hv0Var = (hv0) this.d;
        int i = this.a & 7;
        if (i == 2) {
            int v = hv0Var.v();
            G(v);
            int b = hv0Var.b() + v;
            do {
                yl2Var.add(Integer.valueOf(hv0Var.j()));
            } while (hv0Var.b() < b);
            return;
        }
        if (i != 5) {
            throw im2.b();
        }
        do {
            yl2Var.add(Integer.valueOf(hv0Var.j()));
            if (hv0Var.c()) {
                return;
            } else {
                u = hv0Var.u();
            }
        } while (u == this.a);
        this.c = u;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public final void o(yl2 yl2Var) {
        try {
        int u;
        hv0 hv0Var = (hv0) this.d;
        int i = this.a & 7;
        if (i == 1) {
            do {
                yl2Var.add(Long.valueOf(hv0Var.k()));
                if (hv0Var.c()) {
                    return;
                } else {
                    u = hv0Var.u();
                }
            } while (u == this.a);
            this.c = u;
            return;
        }
        if (i != 2) {
            throw im2.b();
        }
        int v = hv0Var.v();
        H(v);
        int b = hv0Var.b() + v;
        do {
            yl2Var.add(Long.valueOf(hv0Var.k()));
        } while (hv0Var.b() < b);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public final void p(yl2 yl2Var) {
        try {
        int u;
        hv0 hv0Var = (hv0) this.d;
        int i = this.a & 7;
        if (i == 2) {
            int v = hv0Var.v();
            G(v);
            int b = hv0Var.b() + v;
            do {
                yl2Var.add(Float.valueOf(hv0Var.l()));
            } while (hv0Var.b() < b);
            return;
        }
        if (i != 5) {
            throw im2.b();
        }
        do {
            yl2Var.add(Float.valueOf(hv0Var.l()));
            if (hv0Var.c()) {
                return;
            } else {
                u = hv0Var.u();
            }
        } while (u == this.a);
        this.c = u;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public final void q(yl2 yl2Var) {
        try {
        int u;
        hv0 hv0Var = (hv0) this.d;
        int i = this.a & 7;
        if (i == 0) {
            do {
                yl2Var.add(Integer.valueOf(hv0Var.m()));
                if (hv0Var.c()) {
                    return;
                } else {
                    u = hv0Var.u();
                }
            } while (u == this.a);
            this.c = u;
            return;
        }
        if (i != 2) {
            throw im2.b();
        }
        int b = hv0Var.b() + hv0Var.v();
        do {
            yl2Var.add(Integer.valueOf(hv0Var.m()));
        } while (hv0Var.b() < b);
        B(b);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public final void r(yl2 yl2Var) {
        try {
        int u;
        hv0 hv0Var = (hv0) this.d;
        int i = this.a & 7;
        if (i == 0) {
            do {
                yl2Var.add(Long.valueOf(hv0Var.n()));
                if (hv0Var.c()) {
                    return;
                } else {
                    u = hv0Var.u();
                }
            } while (u == this.a);
            this.c = u;
            return;
        }
        if (i != 2) {
            throw im2.b();
        }
        int b = hv0Var.b() + hv0Var.v();
        do {
            yl2Var.add(Long.valueOf(hv0Var.n()));
        } while (hv0Var.b() < b);
        B(b);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public final void s(yl2 yl2Var) {
        try {
        int u;
        hv0 hv0Var = (hv0) this.d;
        int i = this.a & 7;
        if (i == 2) {
            int v = hv0Var.v();
            G(v);
            int b = hv0Var.b() + v;
            do {
                yl2Var.add(Integer.valueOf(hv0Var.o()));
            } while (hv0Var.b() < b);
            return;
        }
        if (i != 5) {
            throw im2.b();
        }
        do {
            yl2Var.add(Integer.valueOf(hv0Var.o()));
            if (hv0Var.c()) {
                return;
            } else {
                u = hv0Var.u();
            }
        } while (u == this.a);
        this.c = u;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public final void t(yl2 yl2Var) {
        try {
        int u;
        hv0 hv0Var = (hv0) this.d;
        int i = this.a & 7;
        if (i == 1) {
            do {
                yl2Var.add(Long.valueOf(hv0Var.p()));
                if (hv0Var.c()) {
                    return;
                } else {
                    u = hv0Var.u();
                }
            } while (u == this.a);
            this.c = u;
            return;
        }
        if (i != 2) {
            throw im2.b();
        }
        int v = hv0Var.v();
        H(v);
        int b = hv0Var.b() + v;
        do {
            yl2Var.add(Long.valueOf(hv0Var.p()));
        } while (hv0Var.b() < b);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public final void u(yl2 yl2Var) {
        try {
        int u;
        hv0 hv0Var = (hv0) this.d;
        int i = this.a & 7;
        if (i == 0) {
            do {
                yl2Var.add(Integer.valueOf(hv0Var.q()));
                if (hv0Var.c()) {
                    return;
                } else {
                    u = hv0Var.u();
                }
            } while (u == this.a);
            this.c = u;
            return;
        }
        if (i != 2) {
            throw im2.b();
        }
        int b = hv0Var.b() + hv0Var.v();
        do {
            yl2Var.add(Integer.valueOf(hv0Var.q()));
        } while (hv0Var.b() < b);
        B(b);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public final void v(yl2 yl2Var) {
        try {
        int u;
        hv0 hv0Var = (hv0) this.d;
        int i = this.a & 7;
        if (i == 0) {
            do {
                yl2Var.add(Long.valueOf(hv0Var.r()));
                if (hv0Var.c()) {
                    return;
                } else {
                    u = hv0Var.u();
                }
            } while (u == this.a);
            this.c = u;
            return;
        }
        if (i != 2) {
            throw im2.b();
        }
        int b = hv0Var.b() + hv0Var.v();
        do {
            yl2Var.add(Long.valueOf(hv0Var.r()));
        } while (hv0Var.b() < b);
        B(b);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public final void w(yl2 yl2Var, boolean z) {
        try {
        String s;
        int u;
        hv0 hv0Var = (hv0) this.d;
        if ((this.a & 7) != 2) {
            throw im2.b();
        }
        do {
            if (z) {
                C(2);
                s = hv0Var.t();
            } else {
                C(2);
                s = hv0Var.s();
            }
            yl2Var.add(s);
            if (hv0Var.c()) {
                return;
            } else {
                u = hv0Var.u();
            }
        } while (u == this.a);
        this.c = u;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public final void x(yl2 yl2Var) {
        try {
        int u;
        hv0 hv0Var = (hv0) this.d;
        int i = this.a & 7;
        if (i == 0) {
            do {
                yl2Var.add(Integer.valueOf(hv0Var.v()));
                if (hv0Var.c()) {
                    return;
                } else {
                    u = hv0Var.u();
                }
            } while (u == this.a);
            this.c = u;
            return;
        }
        if (i != 2) {
            throw im2.b();
        }
        int b = hv0Var.b() + hv0Var.v();
        do {
            yl2Var.add(Integer.valueOf(hv0Var.v()));
        } while (hv0Var.b() < b);
        B(b);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public final void y(yl2 yl2Var) {
        try {
        int u;
        hv0 hv0Var = (hv0) this.d;
        int i = this.a & 7;
        if (i == 0) {
            do {
                yl2Var.add(Long.valueOf(hv0Var.w()));
                if (hv0Var.c()) {
                    return;
                } else {
                    u = hv0Var.u();
                }
            } while (u == this.a);
            this.c = u;
            return;
        }
        if (i != 2) {
            throw im2.b();
        }
        int b = hv0Var.b() + hv0Var.v();
        do {
            yl2Var.add(Long.valueOf(hv0Var.w()));
        } while (hv0Var.b() < b);
        B(b);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public final synchronized void z(tc tcVar) {
        tc[] tcVarArr = (tc[]) this.d;
        int i = this.c;
        this.c = i + 1;
        tcVarArr[i] = tcVar;
        this.b--;
    }

    public fu(hv0 hv0Var) {
        this.c = 0;
        Charset charset = zl2.a;
        this.d = hv0Var;
        hv0Var.b = this;
    }
}
