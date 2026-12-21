package org.telegram.ui.Opexgram;

public final class pu8 extends wb8 {
    private static final pu8 zzb;
    private int zzd;
    private int zzf;
    private zs8 zzi;
    private boolean zzj;
    private boolean zzk;
    private String zze = "";
    private qc8 zzg = bc8.e;
    private uc8 zzh = ik8.e;

    static {
        pu8 pu8Var = new pu8();
        zzb = pu8Var;
        wb8.k(pu8.class, pu8Var);
    }

    @Override // wb8
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ok8(zzb, "\u0004\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0002\u0000\u0001ဈ\u0000\u0002᠌\u0001\u0003ࠬ\u0004\u001b\u0005ဉ\u0002\u0006ဇ\u0003\u0007ဇ\u0004", new Object[]{"zzd", "zze", "zzf", q08.f, "zzg", q08.e, "zzh", ez8.class, "zzi", "zzj", "zzk"});
        }
        if (i2 == 3) {
            return new pu8();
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
