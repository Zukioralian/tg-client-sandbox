package org.telegram.ui.Opexgram;

public final class nd9 extends vo9 {
    private static final nd9 zzb;
    private int zzd;
    private int zze;

    static {
        nd9 nd9Var = new nd9();
        zzb = nd9Var;
        vo9.e(nd9.class, nd9Var);
    }

    @Override // vo9
    public final Object h(int i, vo9 vo9Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new tq9(zzb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", dc9.h});
        }
        if (i2 == 3) {
            return new nd9();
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
