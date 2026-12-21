package org.telegram.ui.Opexgram;

public final class x09 extends wb8 {
    private static final x09 zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private long zzg;
    private boolean zzh;
    private int zzi;

    static {
        x09 x09Var = new x09();
        zzb = x09Var;
        wb8.k(x09.class, x09Var);
    }

    public static /* synthetic */ void n(x09 x09Var, boolean z) {
        x09Var.zzd |= 8;
        x09Var.zzh = z;
    }

    public static /* synthetic */ void o(x09 x09Var) {
        x09Var.zzd |= 16;
        x09Var.zzi = 0;
    }

    public static /* synthetic */ void p(x09 x09Var, long j) {
        x09Var.zzd |= 4;
        x09Var.zzg = j;
    }

    public static /* synthetic */ void q(x09 x09Var) {
        x09Var.zzd |= 2;
        x09Var.zzf = true;
    }

    public static p09 r() {
        return (p09) zzb.f();
    }

    @Override // wb8
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ok8(zzb, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003ဂ\u0002\u0004ဇ\u0003\u0005င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new x09();
        }
        if (i2 == 4) {
            return new p09(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
