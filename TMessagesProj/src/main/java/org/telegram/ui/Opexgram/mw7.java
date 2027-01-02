package org.telegram.ui.Opexgram;
import java.util.concurrent.locks.LockSupport;

public abstract class mw7 {
    public static Object a(j42 j42Var) {
        try {
        Thread currentThread = Thread.currentThread();
        su0 su0Var = su0.b;
        dq1 a = rf6.a();
        t21 a2 = w08.a(zo1.a, a, true);
        pd1 pd1Var = bk1.a;
        if (a2 != pd1Var && a2.get(su0Var) == null) {
            a2 = a2.plus(pd1Var);
        }
        gy gyVar = new gy(a2, currentThread, a);
        gyVar.R(e31.a, gyVar, j42Var);
        dq1 dq1Var = gyVar.f;
        if (dq1Var != null) {
            int i = dq1.f;
            dq1Var.g(false);
        }
        while (!Thread.interrupted()) {
            try {
                long h = dq1Var != null ? dq1Var.h() : Long.MAX_VALUE;
                if (!(gyVar.v() instanceof hk2)) {
                    Object a3 = zj7.a(gyVar.v());
                    ux0 ux0Var = a3 instanceof ux0 ? (ux0) a3 : null;
                    if (ux0Var == null) {
                        return a3;
                    }
                    throw ux0Var.a;
                }
                LockSupport.parkNanos(gyVar, h);
            } finally {
                if (dq1Var != null) {
                    int i2 = dq1.f;
                    dq1Var.f(false);
                }
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        gyVar.i(interruptedException);
        throw interruptedException;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}
}
