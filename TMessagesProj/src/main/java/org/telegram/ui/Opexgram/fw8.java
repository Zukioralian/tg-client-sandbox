package org.telegram.ui.Opexgram;

public final class fw8 extends wb8 {
    private static final fw8 zzb;
    private int zzd;
    private int zze;

    static {
        fw8 fw8Var = new fw8();
        zzb = fw8Var;
        wb8.k(fw8.class, fw8Var);
    }

    @Override // wb8
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ok8(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", q08.g});
        }
        if (i2 == 3) {
            return new fw8();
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
