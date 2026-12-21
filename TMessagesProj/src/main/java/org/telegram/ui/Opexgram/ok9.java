package org.telegram.ui.Opexgram;

public final class ok9 extends vo9 {
    private static final ok9 zzb;
    private int zzd;
    private int zze;
    private dp9 zzf;
    private dp9 zzg;
    private int zzh;

    static {
        ok9 ok9Var = new ok9();
        zzb = ok9Var;
        vo9.e(ok9.class, ok9Var);
    }

    public ok9() {
        sq9 sq9Var = sq9.d;
        this.zzf = sq9Var;
        this.zzg = sq9Var;
    }

    @Override // vo9
    public final Object h(int i, vo9 vo9Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new tq9(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001᠌\u0000\u0002\u001b\u0003\u001b\u0004င\u0001", new Object[]{"zzd", "zze", b99.s, "zzf", ti9.class, "zzg", ti9.class, "zzh"});
        }
        if (i2 == 3) {
            return new ok9();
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
