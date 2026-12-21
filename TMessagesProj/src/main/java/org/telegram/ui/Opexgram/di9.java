package org.telegram.ui.Opexgram;

public final class di9 extends vo9 {
    private static final di9 zzb;
    private int zzd;
    private int zze;
    private long zzf;
    private int zzg;

    static {
        di9 di9Var = new di9();
        zzb = di9Var;
        vo9.e(di9.class, di9Var);
    }

    @Override // vo9
    public final Object h(int i, vo9 vo9Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new tq9(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ဂ\u0001\u0003᠌\u0002", new Object[]{"zzd", "zze", cp9.p, "zzf", "zzg", b99.h});
        }
        if (i2 == 3) {
            return new di9();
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
