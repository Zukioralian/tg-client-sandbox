package org.telegram.ui.Opexgram;

public final class jf9 extends vo9 {
    private static final jf9 zzb;
    private int zzd;
    private String zze = "";
    private long zzf;

    static {
        jf9 jf9Var = new jf9();
        zzb = jf9Var;
        vo9.e(jf9.class, jf9Var);
    }

    @Override // vo9
    public final Object h(int i, vo9 vo9Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new tq9(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new jf9();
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
