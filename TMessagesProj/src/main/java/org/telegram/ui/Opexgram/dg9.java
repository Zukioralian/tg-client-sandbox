package org.telegram.ui.Opexgram;

public final class dg9 extends vo9 {
    private static final dg9 zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        dg9 dg9Var = new dg9();
        zzb = dg9Var;
        vo9.e(dg9.class, dg9Var);
    }

    public static bg9 l() {
        return (bg9) zzb.j();
    }

    public static /* synthetic */ void m(dg9 dg9Var, String str) {
        str.getClass();
        dg9Var.zzd |= 1;
        dg9Var.zze = str;
    }

    @Override // vo9
    public final Object h(int i, vo9 vo9Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new tq9(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new dg9();
        }
        if (i2 == 4) {
            return new bg9(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
