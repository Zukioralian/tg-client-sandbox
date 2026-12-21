package org.telegram.ui.Opexgram;

public final class nj9 extends vo9 {
    private static final nj9 zzb;
    private int zzd;
    private dp9 zze;
    private dp9 zzf;
    private ck9 zzg;

    static {
        nj9 nj9Var = new nj9();
        zzb = nj9Var;
        vo9.e(nj9.class, nj9Var);
    }

    public nj9() {
        sq9 sq9Var = sq9.d;
        this.zze = sq9Var;
        this.zzf = sq9Var;
    }

    @Override // vo9
    public final Object h(int i, vo9 vo9Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new tq9(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001\u001b\u0002\u001b\u0003ဉ\u0000", new Object[]{"zzd", "zze", lk9.class, "zzf", yf9.class, "zzg"});
        }
        if (i2 == 3) {
            return new nj9();
        }
        if (i2 == 4) {
            return new ri9(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
