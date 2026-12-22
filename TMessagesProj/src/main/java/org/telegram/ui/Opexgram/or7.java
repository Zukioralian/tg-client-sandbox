package org.telegram.ui.Opexgram;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */

public final class or7 {
    public static final or7 a;
    public static final /* synthetic */ or7[] b;

    static {
        or7 or7Var = new or7("DEFAULT", 0);
        a = or7Var;
        b = new or7[]{or7Var, new or7("SIGNED", 1), new or7("FIXED", 2)};
    }

    public static or7[] values() {
        return (or7[]) b.clone();
    }
}
