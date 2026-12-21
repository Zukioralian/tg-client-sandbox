package org.telegram.ui.Opexgram;

public final class zx8 extends wb8 {
    private static final zx8 zzb;
    private int zzd;
    private uc8 zze = ik8.e;
    private String zzf = "";
    private boolean zzg;

    static {
        zx8 zx8Var = new zx8();
        zzb = zx8Var;
        wb8.k(zx8.class, zx8Var);
    }

    public static /* synthetic */ void n(zx8 zx8Var, boolean z) {
        zx8Var.zzd |= 2;
        zx8Var.zzg = z;
    }

    public static zx8 o() {
        return zzb;
    }

    @Override // wb8
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ok8(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဇ\u0001", new Object[]{"zzd", "zze", px8.class, "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new zx8();
        }
        if (i2 == 4) {
            return new zw8(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
