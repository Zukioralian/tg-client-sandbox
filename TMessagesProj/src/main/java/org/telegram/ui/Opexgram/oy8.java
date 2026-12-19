package org.telegram.ui.Opexgram;

public final class oy8 extends wb8 {
    private static final oy8 zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private ev8 zzg;
    private rv8 zzh;

    static {
        oy8 oy8Var = new oy8();
        zzb = oy8Var;
        wb8.k(oy8.class, oy8Var);
    }

    public static /* synthetic */ void n(oy8 oy8Var, ar8 ar8Var) {
        oy8Var.zzf = ar8Var;
        oy8Var.zze = 2;
    }

    public static /* synthetic */ void o(oy8 oy8Var, zr8 zr8Var) {
        oy8Var.zzf = zr8Var;
        oy8Var.zze = 3;
    }

    public static /* synthetic */ void p(oy8 oy8Var, pt8 pt8Var) {
        pt8Var.getClass();
        oy8Var.zzf = pt8Var;
        oy8Var.zze = 7;
    }

    public static /* synthetic */ void q(oy8 oy8Var, ev8 ev8Var) {
        ev8Var.getClass();
        oy8Var.zzg = ev8Var;
        oy8Var.zzd |= 1;
    }

    public static /* synthetic */ void r(oy8 oy8Var, uz8 uz8Var) {
        oy8Var.zzf = uz8Var;
        oy8Var.zze = 8;
    }

    public static /* synthetic */ void s(oy8 oy8Var, j09 j09Var) {
        oy8Var.zzf = j09Var;
        oy8Var.zze = 4;
    }

    public static fy8 t() {
        return (fy8) zzb.f();
    }

    @Override // wb8
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ok8(zzb, "\u0004\b\u0001\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဉ\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006ဉ\u0001\u0007<\u0000\b<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", ar8.class, zr8.class, j09.class, pu8.class, "zzh", pt8.class, uz8.class});
        }
        if (i2 == 3) {
            return new oy8();
        }
        if (i2 == 4) {
            return new fy8(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
