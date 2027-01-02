package org.telegram.ui.Opexgram;
import android.util.Pair;

public final class z63 extends f87 {
    public final boolean l;
    public final jg6 m;
    public final hg6 n;
    public x63 o;
    public w63 p;
    public boolean q;
    public boolean r;
    public boolean s;

    public z63(wk3 wk3Var, boolean z) {
        super(wk3Var);
        this.l = z && wk3Var.d();
        this.m = new jg6();
        this.n = new hg6();
        kg6 e = wk3Var.e();
        if (e == null) {
            this.o = new x63(new y63(wk3Var.b()), jg6.p, x63.h);
        } else {
            this.o = new x63(e, null, null);
            this.s = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00c9  */
    @Override // f87
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A(kg6 kg6Var) {
        long j;
        x63 x63Var = null;
        w63 w63Var;
        Object obj;
        uk3 a;
        x63 x63Var2;
        if (this.r) {
            x63 x63Var3 = this.o;
            this.o = new x63(kg6Var, x63Var3.f, x63Var3.g);
            w63 w63Var2 = this.p;
            if (w63Var2 != null) {
                D(w63Var2.h);
            }
        } else if (kg6Var.p()) {
            if (this.s) {
                x63 x63Var4 = this.o;
                x63Var2 = new x63(kg6Var, x63Var4.f, x63Var4.g);
            } else {
                x63Var2 = new x63(kg6Var, jg6.p, x63.h);
            }
            this.o = x63Var2;
        } else {
            jg6 jg6Var = this.m;
            kg6Var.n(0, jg6Var);
            long j2 = jg6Var.k;
            Object obj2 = jg6Var.a;
            w63 w63Var3 = this.p;
            hg6 hg6Var = this.n;
            if (w63Var3 != null) {
                long j3 = w63Var3.b;
                this.o.g(w63Var3.a.a, hg6Var);
                long j4 = hg6Var.e + j3;
                this.o.m(0, jg6Var, 0L);
                if (j4 != jg6Var.k) {
                    j = j4;
                    Pair i = kg6Var.i(jg6Var, hg6Var, 0, j);
                    Object obj3 = i.first;
                    long longValue = ((Long) i.second).longValue();
                    if (this.s) {
                        x63Var = new x63(kg6Var, obj2, obj3);
                    } else {
                        x63 x63Var5 = this.o;
                        x63Var = new x63(kg6Var, x63Var5.f, x63Var5.g);
                    }
                    this.o = x63Var;
                    w63Var = this.p;
                    if (w63Var != null && D(longValue)) {
                        uk3 uk3Var = w63Var.a;
                        obj = uk3Var.a;
                        if (this.o.g != null && obj.equals(x63.h)) {
                            obj = this.o.g;
                        }
                        a = uk3Var.a(obj);
                        this.s = true;
                        this.r = true;
                        p(this.o);
                        if (a != null) {
                            w63 w63Var4 = this.p;
                            w63Var4.getClass();
                            w63Var4.c(a);
                            return;
                        }
                        return;
                    }
                }
            }
            j = j2;
            Pair i2 = kg6Var.i(jg6Var, hg6Var, 0, j);
            Object obj32 = i2.first;
            long longValue2 = ((Long) i2.second).longValue();
            if (this.s) {
            }
            this.o = x63Var;
            w63Var = this.p;
            if (w63Var != null) {
                uk3 uk3Var2 = w63Var.a;
                obj = uk3Var2.a;
                if (this.o.g != null) {
                    obj = this.o.g;
                }
                a = uk3Var2.a(obj);
                this.s = true;
                this.r = true;
                p(this.o);
                if (a != null) {
                }
            }
        }
        a = null;
        this.s = true;
        this.r = true;
        p(this.o);
        if (a != null) {
        }
    }

    @Override // f87
    public final void B() {
        if (this.l) {
            return;
        }
        this.q = true;
        y(null, this.k);
    }

    @Override // wk3
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public final w63 g(uk3 uk3Var, di diVar, long j) {
        w63 w63Var = new w63(uk3Var, diVar, j);
        wy8.p(w63Var.d == null);
        wk3 wk3Var = this.k;
        w63Var.d = wk3Var;
        if (!this.r) {
            this.p = w63Var;
            if (!this.q) {
                this.q = true;
                y(null, wk3Var);
            }
            return w63Var;
        }
        Object obj = uk3Var.a;
        if (this.o.g != null && obj.equals(x63.h)) {
            obj = this.o.g;
        }
        w63Var.c(uk3Var.a(obj));
        return w63Var;
    }

    public final boolean D(long j) {
        w63 w63Var = this.p;
        int b = this.o.b(w63Var.a.a);
        if (b == -1) {
            return false;
        }
        x63 x63Var = this.o;
        hg6 hg6Var = this.n;
        x63Var.f(b, hg6Var, false);
        long j2 = hg6Var.d;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        w63Var.h = j;
        return true;
    }

    @Override // f87, wk3
    public final boolean a(zd3 zd3Var) {
        return this.k.a(zd3Var);
    }

    @Override // f87, wk3
    public final void f(zd3 zd3Var) {
        if (this.s) {
            x63 x63Var = this.o;
            kg6 kg6Var = x63Var.e;
            this.o = new x63(kg6Var instanceof ng6 ? new ng6(((ng6) kg6Var).e, zd3Var) : new ng6(kg6Var, zd3Var), x63Var.f, x63Var.g);
        } else {
            this.o = new x63(new y63(zd3Var), jg6.p, x63.h);
        }
        this.k.f(zd3Var);
    }

    @Override // wk3
    public final void h(re3 re3Var) {
        w63 w63Var = (w63) re3Var;
        if (w63Var.e != null) {
            wk3 wk3Var = w63Var.d;
            wk3Var.getClass();
            wk3Var.h(w63Var.e);
        }
        if (re3Var == this.p) {
            this.p = null;
        }
    }

    @Override // ry0, bv
    public final void r() {
        this.r = false;
        this.q = false;
        super.r();
    }

    @Override // f87
    public final uk3 z(uk3 uk3Var) {
        Object obj = uk3Var.a;
        Object obj2 = this.o.g;
        if (obj2 != null && obj2.equals(obj)) {
            obj = x63.h;
        }
        return uk3Var.a(obj);
    }
}
