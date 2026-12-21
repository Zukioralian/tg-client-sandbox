package org.telegram.ui.Opexgram;

public final class ez8 extends wb8 {
    private static final ez8 zzb;
    private int zzd;
    private int zzf;
    private uc8 zze = ik8.e;
    private String zzg = "";

    static {
        ez8 ez8Var = new ez8();
        zzb = ez8Var;
        wb8.k(ez8.class, ez8Var);
    }

    @Override // wb8
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ok8(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001a\u0002င\u0000\u0003ဈ\u0001", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new ez8();
        }
        if (i2 == 4) {
            return new yy7(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
