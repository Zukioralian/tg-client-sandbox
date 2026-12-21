package org.telegram.ui.Opexgram;

public abstract class jy7 {
    public static final Object a(t21 t21Var, Object obj, Object obj2, j42 j42Var, j21 j21Var) {
        Object c = qm7.c(t21Var, obj2);
        try {
            ty5 ty5Var = new ty5(j21Var, t21Var);
            jq6.a(2, j42Var);
            Object invoke = j42Var.invoke(obj, ty5Var);
            qm7.a(t21Var, c);
            if (invoke == c31.a) {
                j21Var.getClass();
            }
            return invoke;
        } catch (Throwable th) {
            qm7.a(t21Var, c);
            throw th;
        }
    }
}
