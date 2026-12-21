package org.telegram.ui.Opexgram;

public abstract class v08 {
    public static r21 a(r21 r21Var, s21 s21Var) {
        s21Var.getClass();
        if (em2.a(r21Var.getKey(), s21Var)) {
            return r21Var;
        }
        return null;
    }

    public static t21 b(r21 r21Var, s21 s21Var) {
        s21Var.getClass();
        return em2.a(r21Var.getKey(), s21Var) ? zo1.a : r21Var;
    }

    public static t21 c(r21 r21Var, t21 t21Var) {
        t21Var.getClass();
        return t21Var == zo1.a ? r21Var : (t21) t21Var.fold(r21Var, new dw0((byte) 1));
    }
}
