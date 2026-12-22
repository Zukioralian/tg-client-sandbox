package org.telegram.ui.Opexgram;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */

public final class z21 {
    public static final z21 a;
    public static final z21 b;
    public static final z21 c;
    public static final z21 d;
    public static final z21 e;
    public static final /* synthetic */ z21[] f;

    static {
        z21 z21Var = new z21("CPU_ACQUIRED", 0);
        a = z21Var;
        z21 z21Var2 = new z21("BLOCKING", 1);
        b = z21Var2;
        z21 z21Var3 = new z21("PARKING", 2);
        c = z21Var3;
        z21 z21Var4 = new z21("DORMANT", 3);
        d = z21Var4;
        z21 z21Var5 = new z21("TERMINATED", 4);
        e = z21Var5;
        f = new z21[]{z21Var, z21Var2, z21Var3, z21Var4, z21Var5};
    }

    public static z21 valueOf(String str) {
        return (z21) Enum.valueOf(z21.class, str);
    }

    public static z21[] values() {
        return (z21[]) f.clone();
    }
}
