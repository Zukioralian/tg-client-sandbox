package org.telegram.ui.Opexgram;

public final class le9 extends vo9 {
    private static final le9 zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;

    static {
        le9 le9Var = new le9();
        zzb = le9Var;
        vo9.e(le9.class, le9Var);
    }

    public static je9 l() {
        return (je9) zzb.j();
    }

    public static /* synthetic */ void m(le9 le9Var, int i) {
        le9Var.zzd |= 2;
        le9Var.zzf = i;
    }

    public static /* synthetic */ void n(le9 le9Var, int i) {
        le9Var.zzd |= 4;
        le9Var.zzg = i;
    }

    public static /* synthetic */ void o(le9 le9Var, int i) {
        le9Var.zzd |= 8;
        le9Var.zzh = i;
    }

    public static /* synthetic */ void p(le9 le9Var, int i) {
        le9Var.zze = i - 1;
        le9Var.zzd |= 1;
    }

    @Override // vo9
    public final Object h(int i, vo9 vo9Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new tq9(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"zzd", "zze", do9.r, "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new le9();
        }
        if (i2 == 4) {
            return new je9(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
