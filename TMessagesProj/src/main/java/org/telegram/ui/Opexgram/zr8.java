package org.telegram.ui.Opexgram;

public final class zr8 extends wb8 {
    private static final zr8 zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private int zzh;

    static {
        zr8 zr8Var = new zr8();
        zzb = zr8Var;
        wb8.k(zr8.class, zr8Var);
    }

    public static void o(zr8 zr8Var, xt8 xt8Var) {
        zr8Var.zzh = xt8Var.a;
        zr8Var.zzd |= 2;
    }

    public static /* synthetic */ void p(zr8 zr8Var, zx8 zx8Var) {
        zr8Var.zzf = zx8Var;
        zr8Var.zze = 4;
    }

    public static /* synthetic */ void q(zr8 zr8Var, x09 x09Var) {
        zr8Var.zzf = x09Var;
        zr8Var.zze = 3;
    }

    public static /* synthetic */ void r(zr8 zr8Var, int i) {
        zr8Var.zzg = i - 1;
        zr8Var.zzd |= 1;
    }

    public static ir8 s() {
        return (ir8) zzb.f();
    }

    @Override // wb8
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ok8(zzb, "\u0004\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005᠌\u0001", new Object[]{"zzf", "zze", "zzd", "zzg", q08.c, fw8.class, x09.class, zx8.class, "zzh", q08.e});
        }
        if (i2 == 3) {
            return new zr8();
        }
        if (i2 == 4) {
            return new ir8(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }

    public final zx8 n() {
        return this.zze == 4 ? (zx8) this.zzf : zx8.o();
    }
}
