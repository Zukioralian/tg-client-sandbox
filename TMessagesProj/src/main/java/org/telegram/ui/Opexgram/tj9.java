package org.telegram.ui.Opexgram;

public final class tj9 extends vo9 {
    private static final tj9 zzb;
    private int zzd;
    private dg9 zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private long zzj;
    private dp9 zzk = sq9.d;

    static {
        tj9 tj9Var = new tj9();
        zzb = tj9Var;
        vo9.e(tj9.class, tj9Var);
    }

    @Override // vo9
    public final Object h(int i, vo9 vo9Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new tq9(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0001\u0000\u0001ဉ\u0000\u0002᠌\u0001\u0003᠌\u0002\u0004᠌\u0003\u0005᠌\u0004\u0006ဂ\u0005\u0007\u001b", new Object[]{"zzd", "zze", "zzf", su0.r, "zzg", cp9.r, "zzh", kf9.n, "zzi", b99.h, "zzj", "zzk", dg9.class});
        }
        if (i2 == 3) {
            return new tj9();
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
