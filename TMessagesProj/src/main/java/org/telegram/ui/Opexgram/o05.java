package org.telegram.ui.Opexgram;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */

public final class o05 {
    public static final o05 a;
    public static final o05 b;
    public static final o05 c;
    public static final /* synthetic */ o05[] d;

    static {
        o05 o05Var = new o05("DEFAULT", 0);
        a = o05Var;
        o05 o05Var2 = new o05("VERY_LOW", 1);
        b = o05Var2;
        o05 o05Var3 = new o05("HIGHEST", 2);
        c = o05Var3;
        d = new o05[]{o05Var, o05Var2, o05Var3};
    }

    public static o05 valueOf(String str) {
        return (o05) Enum.valueOf(o05.class, str);
    }

    public static o05[] values() {
        return (o05[]) d.clone();
    }
}
