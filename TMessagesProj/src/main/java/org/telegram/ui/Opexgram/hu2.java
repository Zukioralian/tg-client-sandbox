package org.telegram.ui.Opexgram;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */

public final class hu2 {
    public static final hu2 a;
    public static final hu2 b;
    public static final hu2 c;
    public static final hu2 d;
    public static final hu2 e;
    public static final /* synthetic */ hu2[] f;

    static {
        hu2 hu2Var = new hu2("DESTROYED", 0);
        a = hu2Var;
        hu2 hu2Var2 = new hu2("INITIALIZED", 1);
        b = hu2Var2;
        hu2 hu2Var3 = new hu2("CREATED", 2);
        c = hu2Var3;
        hu2 hu2Var4 = new hu2("STARTED", 3);
        d = hu2Var4;
        hu2 hu2Var5 = new hu2("RESUMED", 4);
        e = hu2Var5;
        f = new hu2[]{hu2Var, hu2Var2, hu2Var3, hu2Var4, hu2Var5};
    }

    public static hu2 valueOf(String str) {
        return (hu2) Enum.valueOf(hu2.class, str);
    }

    public static hu2[] values() {
        return (hu2[]) f.clone();
    }
}
