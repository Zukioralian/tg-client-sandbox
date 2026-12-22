package org.telegram.ui.Opexgram;

public final class qj9 extends vo9 {
    private static final qj9 zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        qj9 qj9Var = new qj9();
        zzb = qj9Var;
        vo9.e(qj9.class, qj9Var);
    }

    @Override // vo9
    public final Object h(int i, vo9 vo9Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            do9 do9Var = do9.p;
            return new tq9(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zzd", "zze", do9Var, "zzf", do9Var});
        }
        if (i2 == 3) {
            return new qj9();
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
