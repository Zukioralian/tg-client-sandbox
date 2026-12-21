package org.telegram.ui.Opexgram;

public abstract class ap9 {
    public static q89 a;

    public static synchronized so9 a(fo9 fo9Var) {
        so9 so9Var;
        synchronized (ap9.class) {
            q89 q89Var = a;
            if (q89Var == null) {
                q89Var = new q89((byte) 4);
                a = q89Var;
            }
            so9Var = (so9) q89Var.b(fo9Var);
        }
        return so9Var;
    }

    public static synchronized so9 b() {
        so9 a2;
        synchronized (ap9.class) {
            a2 = a(new fo9());
        }
        return a2;
    }
}
