package org.telegram.ui.Opexgram;

public final class zs8 extends wb8 {
    private static final zs8 zzb;
    private int zzd;
    private int zze;
    private int zzg;
    private int zzi;
    private String zzf = "";
    private String zzh = "";

    static {
        zs8 zs8Var = new zs8();
        zzb = zs8Var;
        wb8.k(zs8.class, zs8Var);
    }

    public static /* synthetic */ void n(zs8 zs8Var, String str) {
        zs8Var.zzd |= 8;
        zs8Var.zzh = str;
    }

    public static /* synthetic */ void o(zs8 zs8Var, String str) {
        str.getClass();
        zs8Var.zzd |= 2;
        zs8Var.zzf = str;
    }

    public static /* synthetic */ void p(zs8 zs8Var, int i) {
        zs8Var.zzd |= 16;
        zs8Var.zzi = i;
    }

    public static void q(zs8 zs8Var, int i) {
        zs8Var.zzg = s47.c(i);
        zs8Var.zzd |= 4;
    }

    public static /* synthetic */ void r(zs8 zs8Var, int i) {
        zs8Var.zzd |= 1;
        zs8Var.zze = i;
    }

    public static gs8 s() {
        return (gs8) zzb.f();
    }

    @Override // wb8
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ok8(zzb, "\u0004\u0005\u0000\u0001\u0001\u0007\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0004᠌\u0002\u0005ဈ\u0003\u0007င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", q08.d, "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new zs8();
        }
        if (i2 == 4) {
            return new gs8(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
