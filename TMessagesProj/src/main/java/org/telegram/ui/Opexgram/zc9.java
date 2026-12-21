package org.telegram.ui.Opexgram;

public final class zc9 extends vo9 {
    private static final zc9 zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private int zzg;
    private boolean zzh;
    private dp9 zzi;
    private dp9 zzj;
    private String zzk;

    static {
        zc9 zc9Var = new zc9();
        zzb = zc9Var;
        vo9.e(zc9.class, zc9Var);
    }

    public zc9() {
        sq9 sq9Var = sq9.d;
        this.zzi = sq9Var;
        this.zzj = sq9Var;
        this.zzk = "";
    }

    @Override // vo9
    public final Object h(int i, vo9 vo9Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new tq9(zzb, "\u0001\u0007\u0000\u0001\u0001\t\u0007\u0000\u0002\u0000\u0001᠌\u0000\u0002ဇ\u0001\u0003᠌\u0002\u0004ဇ\u0003\u0007\u001b\b\u001b\tဈ\u0004", new Object[]{"zzd", "zze", cp9.h, "zzf", "zzg", kf9.n, "zzh", "zzi", ti9.class, "zzj", ti9.class, "zzk"});
        }
        if (i2 == 3) {
            return new zc9();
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
