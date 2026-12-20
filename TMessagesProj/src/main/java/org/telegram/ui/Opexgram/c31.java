package org.telegram.ui.Opexgram;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */

public final class c31 {
    public static final c31 a;
    public static final /* synthetic */ c31[] b;

    static {
        c31 c31Var = new c31("COROUTINE_SUSPENDED", 0);
        a = c31Var;
        b = new c31[]{c31Var, new c31("UNDECIDED", 1), new c31("RESUMED", 2)};
    }

    public static c31 valueOf(String str) {
        return (c31) Enum.valueOf(c31.class, str);
    }

    public static c31[] values() {
        return (c31[]) b.clone();
    }
}
