package org.telegram.ui.Opexgram;

public final class of9 extends vo9 {
    private static final of9 zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        of9 of9Var = new of9();
        zzb = of9Var;
        vo9.e(of9.class, of9Var);
    }

    @Override // vo9
    public final Object h(int i, vo9 vo9Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new tq9(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zzd", "zze", wv3.l, "zzf", su0.l});
        }
        if (i2 == 3) {
            return new of9();
        }
        if (i2 == 4) {
            return new oi8(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
