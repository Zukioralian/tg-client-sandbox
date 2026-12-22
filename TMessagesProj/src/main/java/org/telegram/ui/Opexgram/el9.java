package org.telegram.ui.Opexgram;

public final class el9 extends vo9 {
    private static final zo9 zzb = new do9();
    private static final el9 zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzi;
    private long zzk;
    private yo9 zzh = wo9.d;
    private dp9 zzj = sq9.d;

    static {
        el9 el9Var = new el9();
        zzd = el9Var;
        vo9.e(el9.class, el9Var);
    }

    @Override // vo9
    public final Object h(int i, vo9 vo9Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new tq9(zzd, "\u0001\u0006\u0000\u0001\u0001\u0007\u0006\u0000\u0002\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003ࠞ\u0005᠌\u0002\u0006\u001b\u0007ဂ\u0003", new Object[]{"zze", "zzf", su0.t, "zzg", kf9.n, "zzh", cp9.t, "zzi", cp9.l, "zzj", tk9.class, "zzk"});
        }
        if (i2 == 3) {
            return new el9();
        }
        if (i2 == 4) {
            return new ri9(zzd);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }
}
