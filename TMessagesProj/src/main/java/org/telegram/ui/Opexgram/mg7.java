package org.telegram.ui.Opexgram;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */

public final class mg7 {
    public static final mg7 a;
    public static final /* synthetic */ mg7[] b;

    static {
        mg7 mg7Var = new mg7("DEFAULT", 0);
        a = mg7Var;
        b = new mg7[]{mg7Var, new mg7("SIGNED", 1), new mg7("FIXED", 2)};
    }

    public static mg7[] values() {
        return (mg7[]) b.clone();
    }
}
