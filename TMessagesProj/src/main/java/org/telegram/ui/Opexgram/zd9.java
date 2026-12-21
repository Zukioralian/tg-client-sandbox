package org.telegram.ui.Opexgram;

public final class zd9 extends vo9 {
    private static final zd9 zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;

    static {
        zd9 zd9Var = new zd9();
        zzb = zd9Var;
        vo9.e(zd9.class, zd9Var);
    }

    public static xd9 l() {
        return (xd9) zzb.j();
    }

    public static /* synthetic */ void m(zd9 zd9Var, int i) {
        zd9Var.zzd |= 2;
        zd9Var.zzf = i;
    }

    public static /* synthetic */ void n(zd9 zd9Var, int i) {
        zd9Var.zzd |= 4;
        zd9Var.zzg = i;
    }

    public static /* synthetic */ void o(zd9 zd9Var, int i) {
        zd9Var.zzd |= 8;
        zd9Var.zzh = i;
    }

    public static /* synthetic */ void p(zd9 zd9Var, int i) {
        zd9Var.zzd |= 16;
        zd9Var.zzi = i;
    }

    public static /* synthetic */ void q(zd9 zd9Var, int i) {
        zd9Var.zze = i - 1;
        zd9Var.zzd |= 1;
    }

    @Override // vo9
    public final Object h(int i, vo9 vo9Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new tq9(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004", new Object[]{"zzd", "zze", dc9.r, "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new zd9();
        }
        if (i2 == 4) {
            return new xd9(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
