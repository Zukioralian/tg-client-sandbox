package org.telegram.ui.Opexgram;

public final class cc9 extends vo9 {
    private static final zo9 zzb = new wf8((byte) 28);
    private static final cc9 zzd;
    private int zze;
    private String zzf = "";
    private String zzg = "";
    private yo9 zzh = wo9.d;

    static {
        cc9 cc9Var = new cc9();
        zzd = cc9Var;
        vo9.e(cc9.class, cc9Var);
    }

    @Override // vo9
    public final Object h(int i, vo9 vo9Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new tq9(zzd, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ࠞ", new Object[]{"zze", "zzf", "zzg", "zzh", ke2.t});
        }
        if (i2 == 3) {
            return new cc9();
        }
        if (i2 == 4) {
            return new oi8(zzd);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }
}
