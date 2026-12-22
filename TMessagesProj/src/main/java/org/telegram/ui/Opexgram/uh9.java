package org.telegram.ui.Opexgram;

public final class uh9 extends vo9 {
    private static final uh9 zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        uh9 uh9Var = new uh9();
        zzb = uh9Var;
        vo9.e(uh9.class, uh9Var);
    }

    @Override // vo9
    public final Object h(int i, vo9 vo9Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new tq9(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001", new Object[]{"zzd", "zze", dc9.l, "zzf"});
        }
        if (i2 == 3) {
            return new uh9();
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
