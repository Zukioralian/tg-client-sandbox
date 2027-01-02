package org.telegram.ui.Opexgram;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

public final class k40 implements e07 {
    public Object a = n40.p;
    public c90 b;
    public final /* synthetic */ l40 c;

    public k40(l40 l40Var) {
        this.c = l40Var;
    }

    @Override // e07
    public final void a(sm5 sm5Var, int i) {
        c90 c90Var = this.b;
        if (c90Var != null) {
            c90Var.a(sm5Var, i);
        }
    }

    public final Object b(dz1 dz1Var) {
        try {
        ud0 ud0Var;
        ud0 ud0Var2;
        Object obj = this.a;
        boolean z = true;
        if (obj == n40.p || obj == n40.l) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = l40.f;
            l40 l40Var = this.c;
            ud0 ud0Var3 = (ud0) atomicReferenceFieldUpdater.get(l40Var);
            while (true) {
                if (l40Var.s()) {
                    this.a = n40.l;
                    Throwable k = l40Var.k();
                    if (k != null) {
                        int i = uy5.a;
                        throw k;
                    }
                    z = false;
                } else {
                    long andIncrement = l40.c.getAndIncrement(l40Var);
                    long j = n40.b;
                    long j2 = andIncrement / j;
                    int i2 = (int) (andIncrement % j);
                    if (ud0Var3.d != j2) {
                        ud0 h = l40Var.h(j2, ud0Var3);
                        if (h != null) {
                            ud0Var = h;
                        } else {
                            continue;
                        }
                    } else {
                        ud0Var = ud0Var3;
                    }
                    Object C = l40Var.C(ud0Var, i2, andIncrement, null);
                    j01 j01Var = n40.m;
                    if (C == j01Var) {
                        le6.f("unreachable");
                        return null;
                    }
                    j01 j01Var2 = n40.o;
                    if (C == j01Var2) {
                        if (andIncrement < l40Var.o()) {
                            ud0Var.b();
                        }
                        ud0Var3 = ud0Var;
                    } else {
                        if (C == n40.n) {
                            c90 a = vx7.a(tr8.a(dz1Var));
                            try {
                                this.b = a;
                                Object C2 = l40Var.C(ud0Var, i2, andIncrement, this);
                                if (C2 == j01Var) {
                                    a(ud0Var, i2);
                                } else {
                                    if (C2 == j01Var2) {
                                        if (andIncrement < l40Var.o()) {
                                            ud0Var.b();
                                        }
                                        ud0 ud0Var4 = (ud0) l40.f.get(l40Var);
                                        while (true) {
                                            if (l40Var.s()) {
                                                c90 c90Var = this.b;
                                                c90Var.getClass();
                                                this.b = null;
                                                this.a = n40.l;
                                                Throwable k2 = l40Var.k();
                                                if (k2 == null) {
                                                    c90Var.resumeWith(Boolean.FALSE);
                                                } else {
                                                    c90Var.resumeWith(new me5(k2));
                                                }
                                            } else {
                                                long andIncrement2 = l40.c.getAndIncrement(l40Var);
                                                long j3 = n40.b;
                                                long j4 = andIncrement2 / j3;
                                                int i3 = (int) (andIncrement2 % j3);
                                                if (ud0Var4.d != j4) {
                                                    ud0 h2 = l40Var.h(j4, ud0Var4);
                                                    if (h2 != null) {
                                                        ud0Var2 = h2;
                                                    } else {
                                                        continue;
                                                    }
                                                } else {
                                                    ud0Var2 = ud0Var4;
                                                }
                                                C2 = l40Var.C(ud0Var2, i3, andIncrement2, this);
                                                ud0 ud0Var5 = ud0Var2;
                                                if (C2 == n40.m) {
                                                    a(ud0Var5, i3);
                                                    break;
                                                }
                                                if (C2 == n40.o) {
                                                    if (andIncrement2 < l40Var.o()) {
                                                        ud0Var5.b();
                                                    }
                                                    ud0Var4 = ud0Var5;
                                                } else {
                                                    if (C2 == n40.n) {
                                                        throw new IllegalStateException("unexpected");
                                                    }
                                                    ud0Var5.b();
                                                }
                                            }
                                        }
                                    } else {
                                        ud0Var.b();
                                    }
                                    this.a = C2;
                                    this.b = null;
                                    a.A(Boolean.TRUE, null);
                                }
                                return a.q();
                            } catch (Throwable th) {
                                a.z();
                                throw th;
                            }
                        }
                        ud0Var.b();
                        this.a = C;
                    }
                }
            }
        }
        return Boolean.valueOf(z);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}
}
