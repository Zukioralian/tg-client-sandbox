package org.telegram.ui.Opexgram;

public final class kg9 extends vo9 {
    private static final kg9 zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private dp9 zzh = sq9.d;

    static {
        kg9 kg9Var = new kg9();
        zzb = kg9Var;
        vo9.e(kg9.class, kg9Var);
    }

    @Override // vo9
    public final Object h(int i, vo9 vo9Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new tq9(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002\u0004\u001b", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", ig9.class});
        }
        if (i2 == 3) {
            return new kg9();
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
