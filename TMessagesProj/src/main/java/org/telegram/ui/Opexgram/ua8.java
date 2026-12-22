package org.telegram.ui.Opexgram;

public final class ua8 extends hx8 {
    private static final py8 zzd = new do9();
    private static final ua8 zze;
    private static volatile w59 zzf;
    private uy8 zzc = hx8.i();

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, py8] */
    static {
        ua8 ua8Var = new ua8();
        zze = ua8Var;
        hx8.g(ua8.class, ua8Var);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, w59] */
    @Override // hx8
    public final Object d(int i) {
        w59 w59Var;
        switch (fc8.a[i - 1]) {
            case 1:
                return new ua8();
            case 2:
                return new ta8(zze);
            case 3:
                return new l69(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001e", new Object[]{"zzc", vc8.h});
            case 4:
                return zze;
            case 5:
                w59 w59Var2 = zzf;
                if (w59Var2 != null) {
                    return w59Var2;
                }
                synchronized (ua8.class) {
                    w59 w59Var3 = zzf;
                    w59Var = w59Var3;
                    if (w59Var3 == null) {
                        cx8 cx8Var = new cx8();
                        zzf = cx8Var;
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
