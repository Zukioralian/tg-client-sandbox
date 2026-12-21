package org.telegram.ui.Opexgram;

public final class zi9 extends vo9 {
    private static final zi9 zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;

    static {
        zi9 zi9Var = new zi9();
        zzb = zi9Var;
        vo9.e(zi9.class, zi9Var);
    }

    @Override // vo9
    public final Object h(int i, vo9 vo9Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new tq9(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002᠌\u0001\u0003င\u0002", new Object[]{"zzd", "zze", "zzf", wf8.p, "zzg"});
        }
        if (i2 == 3) {
            return new zi9();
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
