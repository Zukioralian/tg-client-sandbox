package org.telegram.ui.Opexgram;
import sun.misc.Unsafe;

public abstract class nw7 {
    public static ue1 a(b31 b31Var, j42 j42Var) {
        ue1 ue1Var = new ue1(w08.b(b31Var, zo1.a), true);
        ue1Var.R(e31.a, ue1Var, j42Var);
        return ue1Var;
    }

    public static zy5 b(b31 b31Var, j42 j42Var) {
        zy5 zy5Var = new zy5(w08.b(b31Var, zo1.a), true);
        zy5Var.R(e31.a, zy5Var, j42Var);
        return zy5Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object c(t21 t21Var, j42 j42Var, j21 j21Var) {
        try {
        Unsafe unsafe;
        long j;
        t21 context = j21Var.getContext();
        t21 plus = !((Boolean) t21Var.fold(Boolean.FALSE, new dw0((byte) 2))).booleanValue() ? context.plus(t21Var) : w08.a(context, t21Var, false);
        ns8.a(plus);
        if (plus == context) {
            mk5 mk5Var = new mk5(j21Var, plus);
            return g39.a(mk5Var, mk5Var, j42Var);
        }
        su0 su0Var = su0.b;
        if (em2.a(plus.get(su0Var), context.get(su0Var))) {
            er6 er6Var = new er6(j21Var, plus);
            t21 t21Var2 = er6Var.d;
            Object c = qm7.c(t21Var2, null);
            try {
                return g39.a(er6Var, er6Var, j42Var);
            } finally {
                qm7.a(t21Var2, c);
            }
        }
        zj1 zj1Var = new zj1(j21Var, plus);
        try {
            wi7.a(tr8.a(((ju) j42Var).create(zj1Var, zj1Var)), kr6.a);
            do {
                unsafe = ak.a;
                j = zj1.f;
                int intVolatile = unsafe.getIntVolatile(zj1Var, j);
                if (intVolatile != 0) {
                    if (intVolatile != 2) {
                        le6.f("Already suspended");
                        return null;
                    }
                    Object a = zj7.a(zj1Var.v());
                    if (a instanceof ux0) {
                        throw ((ux0) a).a;
                    }
                    return a;
                }
            } while (!unsafe.compareAndSwapInt(zj1Var, j, 0, 1));
            return c31.a;
        } catch (Throwable th) {
            zj1Var.resumeWith(new me5(th));
            throw th;
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}
}
