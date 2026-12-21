package org.telegram.ui.Opexgram;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

public final class lv5 extends fr2 implements v32 {
    public final /* synthetic */ w91 b;
    public final /* synthetic */ ir5 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lv5(w91 w91Var, ir5 ir5Var) {
        super(1);
        this.b = w91Var;
        this.c = ir5Var;
    }

    @Override // v32
    public final Object invoke(Object obj) {
        kr6 kr6Var;
        Object sd0Var;
        ud0 ud0Var;
        kr6 kr6Var2;
        Throwable th = (Throwable) obj;
        this.b.invoke(th);
        l40 l40Var = (l40) this.c.d;
        l40Var.c(th, false);
        do {
            l40Var.getClass();
            Unsafe unsafe = ak.a;
            long longVolatile = unsafe.getLongVolatile(l40Var, l40.t);
            long longVolatile2 = unsafe.getLongVolatile(l40Var, l40.w);
            kr6Var = null;
            if (l40Var.r(longVolatile2, true)) {
                sd0Var = new sd0(l40Var.k());
            } else {
                long j = longVolatile2 & 1152921504606846975L;
                td0 td0Var = em2.a;
                if (longVolatile < j) {
                    Object obj2 = n40.k;
                    ud0 ud0Var2 = (ud0) unsafe.getObjectVolatile(l40Var, l40.s);
                    while (true) {
                        if (l40Var.s()) {
                            sd0Var = new sd0(l40Var.k());
                            break;
                        }
                        long andIncrement = l40.c.getAndIncrement(l40Var);
                        long j2 = n40.b;
                        long j3 = andIncrement / j2;
                        int i = (int) (andIncrement % j2);
                        if (ud0Var2.d != j3) {
                            ud0Var = l40Var.h(j3, ud0Var2);
                            if (ud0Var == null) {
                                continue;
                            }
                        } else {
                            ud0Var = ud0Var2;
                        }
                        Object C = l40Var.C(ud0Var, i, andIncrement, obj2);
                        if (C == n40.m) {
                            e07 e07Var = obj2 instanceof e07 ? (e07) obj2 : null;
                            if (e07Var != null) {
                                e07Var.a(ud0Var, i);
                            }
                            l40Var.F(andIncrement);
                            ud0Var.i();
                        } else if (C == n40.o) {
                            if (andIncrement < l40Var.o()) {
                                ud0Var.b();
                            }
                            ud0Var2 = ud0Var;
                        } else if (C != n40.n) {
                            ud0Var.b();
                            sd0Var = C;
                        } else {
                            le6.f("unexpected");
                            sd0Var = null;
                        }
                    }
                }
                sd0Var = td0Var;
            }
            if (sd0Var instanceof td0) {
                sd0Var = null;
            }
            kr6Var2 = kr6.a;
            if (sd0Var != null) {
                ((en3) sd0Var).b.P(th == null ? new CancellationException("DataStore scope was cancelled before updateData could complete") : th);
                kr6Var = kr6Var2;
            }
        } while (kr6Var != null);
        return kr6Var2;
    }
}
