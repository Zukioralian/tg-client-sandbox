package org.telegram.ui.Opexgram;

public final class ng9 extends vo9 {
    private static final ng9 zzb;
    private int zzd;
    private boolean zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private gi9 zzi;
    private int zzj;
    private boolean zzk;

    static {
        ng9 ng9Var = new ng9();
        zzb = ng9Var;
        vo9.e(ng9.class, ng9Var);
    }

    @Override // vo9
    public final Object h(int i, vo9 vo9Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new tq9(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဇ\u0000\u0002᠌\u0001\u0003᠌\u0002\u0004᠌\u0003\u0005ဉ\u0004\u0006᠌\u0005\u0007ဇ\u0006", new Object[]{"zzd", "zze", "zzf", kf9.n, "zzg", su0.n, "zzh", wf8.h, "zzi", "zzj", cp9.n, "zzk"});
        }
        if (i2 == 3) {
            return new ng9();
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
