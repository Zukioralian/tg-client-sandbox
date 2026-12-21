package org.telegram.ui.Opexgram;

public abstract class hf9 {
    public static q89 a;

    public static synchronized vd9 a(cd9 cd9Var) {
        vd9 vd9Var;
        synchronized (hf9.class) {
            q89 q89Var = a;
            if (q89Var == null) {
                q89Var = new q89((byte) 2);
                a = q89Var;
            }
            vd9Var = (vd9) q89Var.b(cd9Var);
        }
        return vd9Var;
    }

    public static synchronized vd9 b() {
        vd9 a2;
        synchronized (hf9.class) {
            a2 = a(new cd9());
        }
        return a2;
    }
}
