package org.telegram.ui.Opexgram;

public abstract class g39 {
    public static final Object a(mk5 mk5Var, mk5 mk5Var2, j42 j42Var) {
        try {
        Object ux0Var;
        Object C;
        try {
            jq6.a(2, j42Var);
            ux0Var = j42Var.invoke(mk5Var2, mk5Var);
        } catch (Throwable th) {
            ux0Var = new ux0(th, false);
        }
        c31 c31Var = c31.a;
        if (ux0Var == c31Var || (C = mk5Var.C(ux0Var)) == zj7.b) {
            return c31Var;
        }
        if (C instanceof ux0) {
            throw ((ux0) C).a;
        }
        return zj7.a(C);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}
}
