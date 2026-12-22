package org.telegram.ui.Opexgram;

public final class tk9 extends vo9 {
    private static final tk9 zzb;
    private int zzd;
    private int zze;
    private long zzf;
    private long zzg;

    static {
        tk9 tk9Var = new tk9();
        zzb = tk9Var;
        vo9.e(tk9.class, tk9Var);
    }

    @Override // vo9
    public final Object h(int i, vo9 vo9Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new tq9(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ဂ\u0001\u0003ဂ\u0002", new Object[]{"zzd", "zze", su0.t, "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new tk9();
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
