package org.telegram.ui.Opexgram;

public final class pt8 extends wb8 {
    private static final pt8 zzb;

    static {
        pt8 pt8Var = new pt8();
        zzb = pt8Var;
        wb8.k(pt8.class, pt8Var);
    }

    public static pt8 n() {
        return zzb;
    }

    @Override // wb8
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ok8(zzb, "\u0004\u0000", null);
        }
        if (i2 == 3) {
            return new pt8();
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
