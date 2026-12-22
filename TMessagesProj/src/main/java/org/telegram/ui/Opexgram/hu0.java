package org.telegram.ui.Opexgram;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */

public final class hu0 {
    public static final hu0 a;
    public static final /* synthetic */ hu0[] b;

    /* JADX INFO: Fake field, exist only in values array */
    hu0 EF0;

    static {
        hu0 hu0Var = new hu0("UNKNOWN", 0);
        hu0 hu0Var2 = new hu0("ANDROID_FIREBASE", 1);
        a = hu0Var2;
        b = new hu0[]{hu0Var, hu0Var2};
    }

    public static hu0 valueOf(String str) {
        return (hu0) Enum.valueOf(hu0.class, str);
    }

    public static hu0[] values() {
        return (hu0[]) b.clone();
    }
}
