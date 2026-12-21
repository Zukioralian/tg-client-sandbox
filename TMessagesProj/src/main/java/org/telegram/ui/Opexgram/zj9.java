package org.telegram.ui.Opexgram;

public final class zj9 extends vo9 {
    private static final zj9 zzb;
    private int zzd;
    private String zze = "";
    private dp9 zzf;
    private dp9 zzg;
    private boolean zzh;

    static {
        zj9 zj9Var = new zj9();
        zzb = zj9Var;
        vo9.e(zj9.class, zj9Var);
    }

    public zj9() {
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
            return new tq9(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဈ\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001", new Object[]{"zzd", "zze", "zzf", ah9.class, "zzg", dg9.class, "zzh"});
        }
        if (i2 == 3) {
            return new zj9();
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
