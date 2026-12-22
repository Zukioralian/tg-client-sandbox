package org.telegram.ui.Opexgram;

public final class ck9 extends vo9 {
    private static final ck9 zzb;
    private int zzd;
    private wc9 zze;

    static {
        ck9 ck9Var = new ck9();
        zzb = ck9Var;
        vo9.e(ck9.class, ck9Var);
    }

    @Override // vo9
    public final Object h(int i, vo9 vo9Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new tq9(zzb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new ck9();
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
