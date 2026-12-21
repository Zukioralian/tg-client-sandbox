package org.telegram.ui.Opexgram;

public final class ug9 extends vo9 {
    private static final ug9 zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private yo9 zzg;
    private yo9 zzh;
    private dp9 zzi;
    private dp9 zzj;
    private int zzk;

    static {
        ug9 ug9Var = new ug9();
        zzb = ug9Var;
        vo9.e(ug9.class, ug9Var);
    }

    public ug9() {
        wo9 wo9Var = wo9.d;
        this.zzg = wo9Var;
        this.zzh = wo9Var;
        sq9 sq9Var = sq9.d;
        this.zzi = sq9Var;
        this.zzj = sq9Var;
    }

    @Override // vo9
    public final Object h(int i, vo9 vo9Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new tq9(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0004\u0000\u0001င\u0000\u0002᠌\u0001\u0003\u0016\u0004\u0016\u0005\u001a\u0006\u001a\u0007᠌\u0002", new Object[]{"zzd", "zze", "zzf", wv3.n, "zzg", "zzh", "zzi", "zzj", "zzk", kf9.n});
        }
        if (i2 == 3) {
            return new ug9();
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
