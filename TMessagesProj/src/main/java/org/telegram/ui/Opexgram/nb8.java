package org.telegram.ui.Opexgram;

public final class nb8 extends hx8 {
    private static final nb8 zzf;
    private static volatile w59 zzg;
    private int zzc;
    private long zzd;
    private long zze;

    static {
        nb8 nb8Var = new nb8();
        zzf = nb8Var;
        hx8.g(nb8.class, nb8Var);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, w59] */
    @Override // hx8
    public final Object d(int i) {
        w59 w59Var;
        switch (fc8.a[i - 1]) {
            case 1:
                return new nb8();
            case 2:
                return new ta8(zzf);
            case 3:
                return new l69(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                w59 w59Var2 = zzg;
                if (w59Var2 != null) {
                    return w59Var2;
                }
                synchronized (nb8.class) {
                    w59 w59Var3 = zzg;
                    w59Var = w59Var3;
                    if (w59Var3 == null) {
                        cx8 cx8Var = new cx8();
                        zzg = cx8Var;
                        w59Var = cx8Var;
                    }
                }
                return w59Var;
            case 6:
                return (byte) 1;
            default:
                f67.c();
            case 7:
                return null;
        }
    }
}
