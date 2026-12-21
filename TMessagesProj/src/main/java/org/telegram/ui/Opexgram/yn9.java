package org.telegram.ui.Opexgram;

public abstract class yn9 {
    public static q89 a;

    public static synchronized gn9 a(gm9 gm9Var) {
        gn9 gn9Var;
        synchronized (yn9.class) {
            q89 q89Var = a;
            if (q89Var == null) {
                q89Var = new q89((byte) 3);
                a = q89Var;
            }
            gn9Var = (gn9) q89Var.b(gm9Var);
        }
        return gn9Var;
    }
}
