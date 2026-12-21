package org.telegram.ui.Opexgram;

public final class ed9 extends vo9 {
    private static final ed9 zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        ed9 ed9Var = new ed9();
        zzb = ed9Var;
        vo9.e(ed9.class, ed9Var);
    }

    public static bd9 l() {
        return (bd9) zzb.j();
    }

    public static /* synthetic */ void m(ed9 ed9Var, String str) {
        str.getClass();
        ed9Var.zzd |= 1;
        ed9Var.zze = str;
    }

    public static /* synthetic */ void n(ed9 ed9Var, String str) {
        str.getClass();
        ed9Var.zzd |= 2;
        ed9Var.zzf = str;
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
            return new ed9();
        }
        if (i2 == 4) {
            return new bd9(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
