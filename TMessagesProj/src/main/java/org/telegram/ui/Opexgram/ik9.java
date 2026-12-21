package org.telegram.ui.Opexgram;

public final class ik9 extends vo9 {
    private static final ik9 zzb;
    private int zzd;
    private String zze = "";

    static {
        ik9 ik9Var = new ik9();
        zzb = ik9Var;
        vo9.e(ik9.class, ik9Var);
    }

    @Override // vo9
    public final Object h(int i, vo9 vo9Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new tq9(zzb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new ik9();
        }
        if (i2 == 4) {
            return new ri9(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
