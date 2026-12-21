package org.telegram.ui.Opexgram;

public abstract class vi8 {
    public static final Object a(long j, k21 k21Var) {
        if (j > 0) {
            c90 c90Var = new c90(1, tr8.a(k21Var));
            c90Var.s();
            if (j < Long.MAX_VALUE) {
                b(c90Var.e).b(j, c90Var);
            }
            Object q = c90Var.q();
            if (q == c31.a) {
                return q;
            }
        }
        return kr6.a;
    }

    public static final xe1 b(t21 t21Var) {
        r21 r21Var = t21Var.get(su0.b);
        xe1 xe1Var = r21Var instanceof xe1 ? (xe1) r21Var : null;
        return xe1Var == null ? ac1.a : xe1Var;
    }
}
