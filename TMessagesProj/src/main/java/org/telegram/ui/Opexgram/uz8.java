package org.telegram.ui.Opexgram;

public final class uz8 extends wb8 {
    private static final uz8 zzb;
    private int zzd;
    private zs8 zze;
    private long zzf;

    static {
        uz8 uz8Var = new uz8();
        zzb = uz8Var;
        wb8.k(uz8.class, uz8Var);
    }

    public static /* synthetic */ void n(uz8 uz8Var, zs8 zs8Var) {
        uz8Var.zze = zs8Var;
        uz8Var.zzd |= 1;
    }

    public static /* synthetic */ void o(uz8 uz8Var, long j) {
        uz8Var.zzd |= 2;
        uz8Var.zzf = j;
    }

    public static jz8 p() {
        return (jz8) zzb.f();
    }

    @Override // wb8
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ok8(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new uz8();
        }
        if (i2 == 4) {
            return new jz8(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
