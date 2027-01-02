package org.telegram.ui.Opexgram;
import java.util.ArrayList;

public final class ou0 extends f87 {
    public final ArrayList l;
    public final jg6 m;
    public final od3 n;
    public mu0 o;
    public nu0 p;
    public long q;
    public long r;

    public ou0(zk zkVar) {
        super((wk3) zkVar.c);
        this.n = new od3((nd3) zkVar.d);
        this.l = new ArrayList();
        this.m = new jg6();
    }

    @Override // f87
    public final void A(kg6 kg6Var) {
        if (this.p != null) {
            return;
        }
        C(kg6Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0056 A[LOOP:1: B:33:0x0054->B:34:0x0056, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C(kg6 kg6Var) {
        long j;
        long j2;
        long j3;
        int size;
        int i = 0;
        jg6 jg6Var = this.m;
        kg6Var.n(0, jg6Var);
        long j4 = jg6Var.o;
        ArrayList arrayList = this.l;
        boolean isEmpty = arrayList.isEmpty();
        od3 od3Var = this.n;
        long j5 = Long.MIN_VALUE;
        if (isEmpty || this.o == null || od3Var.e) {
            j = od3Var.b;
            long j6 = od3Var.d;
            if (od3Var.f) {
                long j7 = jg6Var.k;
                j += j7;
                if (j6 != Long.MIN_VALUE) {
                    j3 = j7 + j6;
                    j2 = Long.MIN_VALUE;
                    this.q = j4 + j;
                    this.r = j6 != j2 ? j2 : j4 + j3;
                    size = arrayList.size();
                    for (i = 0; i < size; i++) {
                        lu0 lu0Var = (lu0) arrayList.get(i);
                        long j8 = this.q;
                        long j9 = this.r;
                        lu0Var.l = j8;
                        lu0Var.n = j9;
                    }
                    j5 = j3;
                }
            }
            j2 = Long.MIN_VALUE;
            j3 = j6;
            this.q = j4 + j;
            this.r = j6 != j2 ? j2 : j4 + j3;
            size = arrayList.size();
            while (i < size) {
            }
            j5 = j3;
        } else {
            j = this.q - j4;
            long j10 = this.r;
            if (j10 != Long.MIN_VALUE) {
                j5 = j10 - j4;
            }
        }
        try { if (false) OpexgramThrow.declare(nu0.class);
            mu0 mu0Var = new mu0(kg6Var, j, j5, od3Var.h);
            this.o = mu0Var;
            p(mu0Var);
        } catch (nu0 e) {
            this.p = e;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((lu0) arrayList.get(i2)).p = this.p;
            }
        }
    }

    @Override // f87, wk3
    public final boolean a(zd3 zd3Var) {
        wk3 wk3Var = this.k;
        return wk3Var.a(zd3Var) && wk3Var.b().e.equals(zd3Var.e);
    }

    @Override // ry0, wk3
    public final void c() {
        try {
        nu0 nu0Var = this.p;
        if (nu0Var != null) {
            throw nu0Var;
        }
        super.c();

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // wk3
    public final re3 g(uk3 uk3Var, di diVar, long j) {
        lu0 lu0Var = new lu0(this.k.g(uk3Var, diVar, j), !this.n.g, this.q, this.r, 0);
        this.l.add(lu0Var);
        return lu0Var;
    }

    @Override // wk3
    public final void h(re3 re3Var) {
        ArrayList arrayList = this.l;
        wy8.p(arrayList.remove(re3Var));
        this.k.h(((lu0) re3Var).a);
        if (!arrayList.isEmpty() || this.n.e) {
            return;
        }
        mu0 mu0Var = this.o;
        mu0Var.getClass();
        C(mu0Var.e);
    }

    @Override // ry0, bv
    public final void r() {
        super.r();
        this.p = null;
        this.o = null;
    }
}
