package org.telegram.ui.Opexgram;

public abstract class x89 {
    public static q89 a;

    public static synchronized m79 a(a69 a69Var) {
        m79 m79Var;
        synchronized (x89.class) {
            q89 q89Var = a;
            if (q89Var == null) {
                q89Var = new q89((byte) 0);
                a = q89Var;
            }
            m79Var = (m79) q89Var.b(a69Var);
        }
        return m79Var;
    }

    public static int b(int i) {
        return (i >>> 1) ^ (-(i & 1));
    }
}
