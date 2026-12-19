package org.telegram.ui.Opexgram;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */

public final class gu2 {
    private static final /* synthetic */ gu2[] $VALUES;
    public static final eu2 Companion;
    public static final gu2 ON_ANY;
    public static final gu2 ON_CREATE;
    public static final gu2 ON_DESTROY;
    public static final gu2 ON_PAUSE;
    public static final gu2 ON_RESUME;
    public static final gu2 ON_START;
    public static final gu2 ON_STOP;

    static {
        gu2 gu2Var = new gu2("ON_CREATE", 0);
        ON_CREATE = gu2Var;
        gu2 gu2Var2 = new gu2("ON_START", 1);
        ON_START = gu2Var2;
        gu2 gu2Var3 = new gu2("ON_RESUME", 2);
        ON_RESUME = gu2Var3;
        gu2 gu2Var4 = new gu2("ON_PAUSE", 3);
        ON_PAUSE = gu2Var4;
        gu2 gu2Var5 = new gu2("ON_STOP", 4);
        ON_STOP = gu2Var5;
        gu2 gu2Var6 = new gu2("ON_DESTROY", 5);
        ON_DESTROY = gu2Var6;
        gu2 gu2Var7 = new gu2("ON_ANY", 6);
        ON_ANY = gu2Var7;
        $VALUES = new gu2[]{gu2Var, gu2Var2, gu2Var3, gu2Var4, gu2Var5, gu2Var6, gu2Var7};
        Companion = new eu2();
    }

    public static gu2 valueOf(String str) {
        return (gu2) Enum.valueOf(gu2.class, str);
    }

    public static gu2[] values() {
        return (gu2[]) $VALUES.clone();
    }

    public final hu2 a() {
        switch (fu2.a[ordinal()]) {
            case 1:
            case 2:
                return hu2.c;
            case 3:
            case 4:
                return hu2.d;
            case 5:
                return hu2.e;
            case 6:
                return hu2.a;
            default:
                throw new IllegalArgumentException(this + " has no target state");
        }
    }
}
