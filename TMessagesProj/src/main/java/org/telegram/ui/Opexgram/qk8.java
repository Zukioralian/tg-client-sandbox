package org.telegram.ui.Opexgram;

public final class qk8 extends vo9 {
    private static final qk8 zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private qj8 zzi;
    private int zzj;

    static {
        qk8 qk8Var = new qk8();
        zzb = qk8Var;
        vo9.e(qk8.class, qk8Var);
    }

    @Override // vo9
    public final Object h(int i, vo9 vo9Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new tq9(zzb, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001င\u0000\u0002᠌\u0001\u0003င\u0002\u0004င\u0003\u0005ဉ\u0004\u0006᠌\u0005", new Object[]{"zzd", "zze", "zzf", do9.f, "zzg", "zzh", "zzi", "zzj", kf9.h});
        }
        if (i2 == 3) {
            return new qk8();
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
