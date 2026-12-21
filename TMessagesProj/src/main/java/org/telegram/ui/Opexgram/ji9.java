package org.telegram.ui.Opexgram;

public final class ji9 extends vo9 {
    private static final ji9 zzb;
    private int zzd;
    private long zze;
    private bp9 zzf;
    private bp9 zzg;

    static {
        ji9 ji9Var = new ji9();
        zzb = ji9Var;
        vo9.e(ji9.class, ji9Var);
    }

    public ji9() {
        aq9 aq9Var = aq9.d;
        this.zzf = aq9Var;
        this.zzg = aq9Var;
    }

    @Override // vo9
    public final Object h(int i, vo9 vo9Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new tq9(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001စ\u0000\u0002\u0017\u0003\u0017", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new ji9();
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
