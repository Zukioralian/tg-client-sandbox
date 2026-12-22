package org.telegram.ui.Opexgram;

public final class px8 extends wb8 {
    private static final px8 zzb;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        px8 px8Var = new px8();
        zzb = px8Var;
        wb8.k(px8.class, px8Var);
    }

    @Override // wb8
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ok8(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", q08.h, "zzf"});
        }
        if (i2 == 3) {
            return new px8();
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
