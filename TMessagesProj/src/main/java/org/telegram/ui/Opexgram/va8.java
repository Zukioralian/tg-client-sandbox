package org.telegram.ui.Opexgram;

public final class va8 extends hx8 {
    private static final va8 zzg;
    private static volatile w59 zzh;
    private int zzc;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        va8 va8Var = new va8();
        zzg = va8Var;
        hx8.g(va8.class, va8Var);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, w59] */
    @Override // hx8
    public final Object d(int i) {
        w59 w59Var;
        switch (fc8.a[i - 1]) {
            case 1:
                return new va8();
            case 2:
                return new ta8(zzg);
            case 3:
                return new l69(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဈ\u0002", new Object[]{"zzc", "zzd", vc8.h, "zze", vc8.i, "zzf"});
            case 4:
                return zzg;
            case 5:
                w59 w59Var2 = zzh;
                if (w59Var2 != null) {
                    return w59Var2;
                }
                synchronized (va8.class) {
                    w59 w59Var3 = zzh;
                    w59Var = w59Var3;
                    if (w59Var3 == null) {
                        cx8 cx8Var = new cx8();
                        zzh = cx8Var;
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
