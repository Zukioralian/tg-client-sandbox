package org.telegram.ui.Opexgram;

public final class yf9 extends vo9 {
    private static final yf9 zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private wc9 zzg;

    static {
        yf9 yf9Var = new yf9();
        zzb = yf9Var;
        vo9.e(yf9.class, yf9Var);
    }

    @Override // vo9
    public final Object h(int i, vo9 vo9Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new tq9(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ဋ\u0001\u0003ဉ\u0002", new Object[]{"zzd", "zze", b99.l, "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new yf9();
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
