package org.telegram.ui.Opexgram;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */

public final class hk5 {
    public static final hk5 a;
    public static final hk5 b;
    public static final hk5 c;
    public static final /* synthetic */ hk5[] d;

    static {
        hk5 hk5Var = new hk5("NETWORK_UNMETERED", 0);
        a = hk5Var;
        hk5 hk5Var2 = new hk5("DEVICE_IDLE", 1);
        b = hk5Var2;
        hk5 hk5Var3 = new hk5("DEVICE_CHARGING", 2);
        c = hk5Var3;
        d = new hk5[]{hk5Var, hk5Var2, hk5Var3};
    }

    public static hk5 valueOf(String str) {
        return (hk5) Enum.valueOf(hk5.class, str);
    }

    public static hk5[] values() {
        return (hk5[]) d.clone();
    }
}
