package org.telegram.ui.Opexgram;

public final class rv8 extends wb8 {
    private static final rv8 zzb;
    private int zzd;
    private boolean zze;
    private boolean zzf;

    static {
        rv8 rv8Var = new rv8();
        zzb = rv8Var;
        wb8.k(rv8.class, rv8Var);
    }

    @Override // wb8
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ok8(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new rv8();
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
