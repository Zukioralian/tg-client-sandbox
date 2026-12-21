package org.telegram.ui.Opexgram;

public final class xh9 extends vo9 {
    private static final xh9 zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private byte zzh = 2;

    static {
        xh9 xh9Var = new xh9();
        zzb = xh9Var;
        vo9.e(xh9.class, xh9Var);
    }

    @Override // vo9
    public final Object h(int i, vo9 vo9Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzh);
        }
        if (i2 == 2) {
            return new tq9(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0001\u0001ᴌ\u0000\u0002င\u0001\u0003᠌\u0002", new Object[]{"zzd", "zze", do9.n, "zzf", "zzg", dc9.t});
        }
        if (i2 == 3) {
            return new xh9();
        }
        if (i2 == 4) {
            return new oi8(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzh = vo9Var == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
