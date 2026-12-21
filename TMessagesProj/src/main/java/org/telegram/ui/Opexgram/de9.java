package org.telegram.ui.Opexgram;

public final class de9 extends vo9 {
    private static final de9 zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private boolean zzh;

    static {
        de9 de9Var = new de9();
        zzb = de9Var;
        vo9.e(de9.class, de9Var);
    }

    public static be9 l() {
        return (be9) zzb.j();
    }

    public static /* synthetic */ void m(de9 de9Var, int i) {
        de9Var.zzd |= 2;
        de9Var.zzf = i;
    }

    public static /* synthetic */ void n(de9 de9Var, int i) {
        de9Var.zzd |= 4;
        de9Var.zzg = i;
    }

    public static /* synthetic */ void o(de9 de9Var, boolean z) {
        de9Var.zzd |= 8;
        de9Var.zzh = z;
    }

    public static /* synthetic */ void p(de9 de9Var, int i) {
        de9Var.zze = i - 1;
        de9Var.zzd |= 1;
    }

    @Override // vo9
    public final Object h(int i, vo9 vo9Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new tq9(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004ဇ\u0003", new Object[]{"zzd", "zze", kf9.s, "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new de9();
        }
        if (i2 == 4) {
            return new be9(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
