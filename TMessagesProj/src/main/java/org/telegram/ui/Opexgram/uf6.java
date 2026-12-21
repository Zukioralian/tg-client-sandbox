package org.telegram.ui.Opexgram;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */

public final class uf6 {
    public static final uf6 a;
    public static final uf6 b;
    public static final uf6 c;
    public static final uf6 d;
    public static final /* synthetic */ uf6[] e;

    static {
        uf6 uf6Var = new uf6("READING_THREAD", 0);
        a = uf6Var;
        uf6 uf6Var2 = new uf6("WRITING_THREAD", 1);
        b = uf6Var2;
        uf6 uf6Var3 = new uf6("CONNECT_THREAD", 2);
        c = uf6Var3;
        uf6 uf6Var4 = new uf6("FINISH_THREAD", 3);
        d = uf6Var4;
        e = new uf6[]{uf6Var, uf6Var2, uf6Var3, uf6Var4};
    }

    public static uf6 valueOf(String str) {
        return (uf6) Enum.valueOf(uf6.class, str);
    }

    public static uf6[] values() {
        return (uf6[]) e.clone();
    }
}
