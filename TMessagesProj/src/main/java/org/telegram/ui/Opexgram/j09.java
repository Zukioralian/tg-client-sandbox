package org.telegram.ui.Opexgram;

public final class j09 extends wb8 {
    private static final j09 zzb;
    private int zzd;
    private int zze;

    static {
        j09 j09Var = new j09();
        zzb = j09Var;
        wb8.k(j09.class, j09Var);
    }

    public static j09 n() {
        return zzb;
    }

    @Override // wb8
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ok8(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", q08.i});
        }
        if (i2 == 3) {
            return new j09();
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
