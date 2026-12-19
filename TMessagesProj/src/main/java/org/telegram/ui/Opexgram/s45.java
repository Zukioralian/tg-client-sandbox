package org.telegram.ui.Opexgram;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */

public final class s45 {
    public static final s45 a;
    public static final /* synthetic */ s45[] b;

    static {
        s45 s45Var = new s45("DEFAULT", 0);
        a = s45Var;
        b = new s45[]{s45Var, new s45("SIGNED", 1), new s45("FIXED", 2)};
    }

    public static s45 valueOf(String str) {
        return (s45) Enum.valueOf(s45.class, str);
    }

    public static s45[] values() {
        return (s45[]) b.clone();
    }
}
