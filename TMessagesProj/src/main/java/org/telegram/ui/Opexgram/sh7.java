package org.telegram.ui.Opexgram;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */

public final class sh7 {
    public static final sh7 a;
    public static final /* synthetic */ sh7[] b;

    static {
        sh7 sh7Var = new sh7("DEFAULT", 0);
        a = sh7Var;
        b = new sh7[]{sh7Var, new sh7("SIGNED", 1), new sh7("FIXED", 2)};
    }

    public static sh7[] values() {
        return (sh7[]) b.clone();
    }
}
