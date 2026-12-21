package org.telegram.ui.Opexgram;

public final class rh9 extends vo9 {
    private static final rh9 zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private ah9 zzg;

    static {
        rh9 rh9Var = new rh9();
        zzb = rh9Var;
        vo9.e(rh9.class, rh9Var);
    }

    @Override // vo9
    public final Object h(int i, vo9 vo9Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new tq9(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003ဉ\u0002", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new rh9();
        }
        if (i2 == 4) {
            return new oi8(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
