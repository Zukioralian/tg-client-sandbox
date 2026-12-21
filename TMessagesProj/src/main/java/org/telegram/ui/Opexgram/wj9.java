package org.telegram.ui.Opexgram;

public final class wj9 extends vo9 {
    private static final wj9 zzb;
    private int zzd;
    private long zze;
    private long zzf;
    private dp9 zzg = sq9.d;

    static {
        wj9 wj9Var = new wj9();
        zzb = wj9Var;
        vo9.e(wj9.class, wj9Var);
    }

    @Override // vo9
    public final Object h(int i, vo9 vo9Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new tq9(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဂ\u0000\u0002ဂ\u0001\u0003\u001b", new Object[]{"zzd", "zze", "zzf", "zzg", zj9.class});
        }
        if (i2 == 3) {
            return new wj9();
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
