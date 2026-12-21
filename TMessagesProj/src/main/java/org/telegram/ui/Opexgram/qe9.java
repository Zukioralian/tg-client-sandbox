package org.telegram.ui.Opexgram;

public final class qe9 extends vo9 {
    private static final qe9 zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        qe9 qe9Var = new qe9();
        zzb = qe9Var;
        vo9.e(qe9.class, qe9Var);
    }

    public static oe9 l() {
        return (oe9) zzb.j();
    }

    public static /* synthetic */ void m(qe9 qe9Var, int i) {
        qe9Var.zzd |= 2;
        qe9Var.zzf = i;
    }

    public static /* synthetic */ void n(qe9 qe9Var, int i) {
        qe9Var.zze = i - 1;
        qe9Var.zzd |= 1;
    }

    @Override // vo9
    public final Object h(int i, vo9 vo9Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new tq9(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001", new Object[]{"zzd", "zze", wf8.s, "zzf"});
        }
        if (i2 == 3) {
            return new qe9();
        }
        if (i2 == 4) {
            return new oe9(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
