package org.telegram.ui.Opexgram;

public final class dz7 extends wb8 {
    private static final dz7 zzb;
    private int zzd;
    private f08 zze;
    private f08 zzf;
    private int zzg;

    static {
        dz7 dz7Var = new dz7();
        zzb = dz7Var;
        wb8.k(dz7.class, dz7Var);
    }

    @Override // wb8
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ok8(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003᠌\u0002", new Object[]{"zzd", "zze", "zzf", "zzg", q08.b});
        }
        if (i2 == 3) {
            return new dz7();
        }
        if (i2 == 4) {
            return new yy7(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
