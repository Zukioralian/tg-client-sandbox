package org.telegram.ui.Opexgram;

public final class pb8 extends hx8 {
    private static final pb8 zzh;
    private static volatile w59 zzi;
    private int zzc;
    private wa8 zzd;
    private int zze;
    private gb8 zzf;
    private va8 zzg;

    static {
        pb8 pb8Var = new pb8();
        zzh = pb8Var;
        hx8.g(pb8.class, pb8Var);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, w59] */
    @Override // hx8
    public final Object d(int i) {
        w59 w59Var;
        switch (fc8.a[i - 1]) {
            case 1:
                return new pb8();
            case 2:
                return new ta8(zzh);
            case 3:
                return new l69(zzh, "\u0001\u0004\u0000\u0001\u0001\u0011\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002င\u0001\u0010ဉ\u0002\u0011ဉ\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                w59 w59Var2 = zzi;
                if (w59Var2 != null) {
                    return w59Var2;
                }
                synchronized (pb8.class) {
                    w59 w59Var3 = zzi;
                    w59Var = w59Var3;
                    if (w59Var3 == null) {
                        cx8 cx8Var = new cx8();
                        zzi = cx8Var;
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
