package org.telegram.ui.Opexgram;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */

public final class e31 {
    public static final e31 a;
    public static final e31 b;
    public static final /* synthetic */ e31[] c;

    static {
        e31 e31Var = new e31("DEFAULT", 0);
        a = e31Var;
        e31 e31Var2 = new e31("LAZY", 1);
        e31 e31Var3 = new e31("ATOMIC", 2);
        b = e31Var3;
        c = new e31[]{e31Var, e31Var2, e31Var3, new e31("UNDISPATCHED", 3)};
    }

    public static e31 valueOf(String str) {
        return (e31) Enum.valueOf(e31.class, str);
    }

    public static e31[] values() {
        return (e31[]) c.clone();
    }
}
