package org.telegram.ui.Opexgram;

public abstract class ub9 {
    public static q89 a;

    public static synchronized za9 a(da9 da9Var) {
        za9 za9Var;
        synchronized (ub9.class) {
            q89 q89Var = a;
            if (q89Var == null) {
                q89Var = new q89((byte) 1);
                a = q89Var;
            }
            za9Var = (za9) q89Var.b(da9Var);
        }
        return za9Var;
    }
}
