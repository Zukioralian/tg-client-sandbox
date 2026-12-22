package org.telegram.ui.Opexgram;

public final class lk9 extends vo9 {
    private static final lk9 zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private wc9 zzg;

    static {
        lk9 lk9Var = new lk9();
        zzb = lk9Var;
        vo9.e(lk9.class, lk9Var);
    }

    @Override // vo9
    public final Object h(int i, vo9 vo9Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new tq9(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ဋ\u0001\u0003ဉ\u0002", new Object[]{"zzd", "zze", b99.r, "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new lk9();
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
