package org.telegram.ui.Opexgram;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */

public final class j40 {
    public static final j40 a;
    public static final j40 b;
    public static final j40 c;
    public static final /* synthetic */ j40[] d;

    static {
        j40 j40Var = new j40("SUSPEND", 0);
        a = j40Var;
        j40 j40Var2 = new j40("DROP_OLDEST", 1);
        b = j40Var2;
        j40 j40Var3 = new j40("DROP_LATEST", 2);
        c = j40Var3;
        d = new j40[]{j40Var, j40Var2, j40Var3};
    }

    public static j40 valueOf(String str) {
        return (j40) Enum.valueOf(j40.class, str);
    }

    public static j40[] values() {
        return (j40[]) d.clone();
    }
}
