package org.telegram.ui.Opexgram;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */

public final class z47 {
    public static final z47 a;
    public static final z47 b;
    public static final z47 c;
    public static final z47 d;
    public static final z47 e;
    public static final /* synthetic */ z47[] f;

    static {
        z47 z47Var = new z47("CREATED", 0);
        a = z47Var;
        z47 z47Var2 = new z47("CONNECTING", 1);
        b = z47Var2;
        z47 z47Var3 = new z47("OPEN", 2);
        c = z47Var3;
        z47 z47Var4 = new z47("CLOSING", 3);
        d = z47Var4;
        z47 z47Var5 = new z47("CLOSED", 4);
        e = z47Var5;
        f = new z47[]{z47Var, z47Var2, z47Var3, z47Var4, z47Var5};
    }

    public static z47 valueOf(String str) {
        return (z47) Enum.valueOf(z47.class, str);
    }

    public static z47[] values() {
        return (z47[]) f.clone();
    }
}
