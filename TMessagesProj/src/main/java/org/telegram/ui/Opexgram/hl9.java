package org.telegram.ui.Opexgram;

public final class hl9 extends vo9 {
    private static final hl9 zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private long zzg;

    static {
        hl9 hl9Var = new hl9();
        zzb = hl9Var;
        vo9.e(hl9.class, hl9Var);
    }

    @Override // vo9
    public final Object h(int i, vo9 vo9Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new tq9(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003ဂ\u0002", new Object[]{"zzd", "zze", wf8.t, "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new hl9();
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
