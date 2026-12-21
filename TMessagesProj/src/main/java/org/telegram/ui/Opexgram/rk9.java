package org.telegram.ui.Opexgram;

public final class rk9 extends vo9 {
    private static final rk9 zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private dp9 zzg;
    private dp9 zzh;
    private int zzi;

    static {
        rk9 rk9Var = new rk9();
        zzb = rk9Var;
        vo9.e(rk9.class, rk9Var);
    }

    public rk9() {
        sq9 sq9Var = sq9.d;
        this.zzg = sq9Var;
        this.zzh = sq9Var;
    }

    @Override // vo9
    public final Object h(int i, vo9 vo9Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new tq9(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003\u001b\u0004\u001b\u0005᠌\u0002", new Object[]{"zzd", "zze", kf9.t, "zzf", do9.s, "zzg", dg9.class, "zzh", dg9.class, "zzi", kf9.n});
        }
        if (i2 == 3) {
            return new rk9();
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
