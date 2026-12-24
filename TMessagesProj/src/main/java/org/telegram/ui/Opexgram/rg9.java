package org.telegram.ui.Opexgram;

public final class rg9 extends vo9 {
    private static final zo9 zzb = new dc9((byte) (28));
    private static final rg9 zzd;
    private int zze;
    private boolean zzg;
    private boolean zzh;
    private el9 zzi;
    private boolean zzj;
    private long zzl;
    private long zzm;
    private String zzf = "";
    private yo9 zzk = wo9.d;

    static {
        rg9 rg9Var = new rg9();
        zzd = rg9Var;
        vo9.e(rg9.class, rg9Var);
    }

    @Override // vo9
    public final Object h(int i, vo9 vo9Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new tq9(zzd, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဉ\u0003\u0004ဇ\u0004\u0005ࠬ\u0006ဇ\u0002\u0007ဂ\u0005\bဂ\u0006", new Object[]{"zze", "zzf", "zzg", "zzi", "zzj", "zzk", cp9.t, "zzh", "zzl", "zzm"});
        }
        if (i2 == 3) {
            return new rg9();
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
