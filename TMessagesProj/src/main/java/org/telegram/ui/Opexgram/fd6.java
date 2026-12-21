package org.telegram.ui.Opexgram;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */

public final class fd6 {
    public static final fd6 a;
    public static final fd6 b;
    public static final fd6 c;
    public static final /* synthetic */ fd6[] d;

    static {
        fd6 fd6Var = new fd6("LEFT", 0);
        a = fd6Var;
        fd6 fd6Var2 = new fd6("CENTER", 1);
        b = fd6Var2;
        fd6 fd6Var3 = new fd6("RIGHT", 2);
        c = fd6Var3;
        d = new fd6[]{fd6Var, fd6Var2, fd6Var3};
    }

    public static fd6 valueOf(String str) {
        return (fd6) Enum.valueOf(fd6.class, str);
    }

    public static fd6[] values() {
        return (fd6[]) d.clone();
    }
}
