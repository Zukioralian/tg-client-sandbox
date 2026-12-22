package org.telegram.ui.Opexgram;

public final class y53 {
    public static x53 a(Object obj, Object obj2) {
        x53 x53Var = (x53) obj;
        x53 x53Var2 = (x53) obj2;
        if (!x53Var2.isEmpty()) {
            if (!x53Var.a) {
                x53Var = x53Var.b();
            }
            x53Var.a();
            if (!x53Var2.isEmpty()) {
                x53Var.putAll(x53Var2);
            }
        }
        return x53Var;
    }
}
