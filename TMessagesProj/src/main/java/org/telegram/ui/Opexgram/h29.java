package org.telegram.ui.Opexgram;

public abstract class h29 {
    public static final Object a(long j, j42 j42Var, j21 j21Var) {
        try {
        Object ux0Var;
        Object C;
        if (j <= 0) {
            throw new og6("Timed out immediately", null);
        }
        pg6 pg6Var = new pg6(j, j21Var);
        ns8.b(pg6Var, true, new fk1(vi8.b(pg6Var.e.getContext()).a(pg6Var.f, pg6Var, pg6Var.d)));
        try {
            jq6.a(2, j42Var);
            ux0Var = j42Var.invoke(pg6Var, pg6Var);
        } catch (Throwable th) {
            ux0Var = new ux0(th, false);
        }
        Object obj = c31.a;
        if (ux0Var == obj || (C = pg6Var.C(ux0Var)) == zj7.b) {
            return obj;
        }
        if (C instanceof ux0) {
            Throwable th2 = ((ux0) C).a;
            if (!(th2 instanceof og6)) {
                throw th2;
            }
            if (((og6) th2).a != pg6Var) {
                throw th2;
            }
            if (ux0Var instanceof ux0) {
                throw ((ux0) ux0Var).a;
            }
        } else {
            ux0Var = zj7.a(C);
        }
        return ux0Var;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}
}
