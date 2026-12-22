package org.telegram.ui.Opexgram;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */

public final class st7 {
    public static final st7 a;
    public static final /* synthetic */ st7[] b;

    static {
        st7 st7Var = new st7("DEFAULT", 0);
        a = st7Var;
        b = new st7[]{st7Var, new st7("SIGNED", 1), new st7("FIXED", 2)};
    }

    public static st7[] values() {
        return (st7[]) b.clone();
    }
}
