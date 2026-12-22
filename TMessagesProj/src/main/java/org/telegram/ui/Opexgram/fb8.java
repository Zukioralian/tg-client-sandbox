package org.telegram.ui.Opexgram;

public final class fb8 extends hx8 {
    private static final fb8 zzj;
    private static volatile w59 zzk;
    private int zzc;
    private int zzd;
    private int zze;
    private int zzf;
    private boolean zzg;
    private boolean zzh;
    private float zzi;

    static {
        fb8 fb8Var = new fb8();
        zzj = fb8Var;
        hx8.g(fb8.class, fb8Var);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, w59] */
    @Override // hx8
    public final Object d(int i) {
        w59 w59Var;
        switch (fc8.a[i - 1]) {
            case 1:
                return new fb8();
            case 2:
                return new ta8(zzj);
            case 3:
                return new l69(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဌ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ခ\u0005", new Object[]{"zzc", "zzd", vc8.f, "zze", vc8.e, "zzf", vc8.d, "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                w59 w59Var2 = zzk;
                if (w59Var2 != null) {
                    return w59Var2;
                }
                synchronized (fb8.class) {
                    w59 w59Var3 = zzk;
                    w59Var = w59Var3;
                    if (w59Var3 == null) {
                        cx8 cx8Var = new cx8();
                        zzk = cx8Var;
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
