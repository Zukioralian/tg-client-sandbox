package org.telegram.ui.Opexgram;

public final class wa8 extends hx8 {
    private static final wa8 zzd;
    private static volatile w59 zze;
    private fz8 zzc = n69.d;

    static {
        wa8 wa8Var = new wa8();
        zzd = wa8Var;
        hx8.g(wa8.class, wa8Var);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, w59] */
    @Override // hx8
    public final Object d(int i) {
        w59 w59Var;
        switch (fc8.a[i - 1]) {
            case 1:
                return new wa8();
            case 2:
                return new ta8(zzd);
            case 3:
                return new l69(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzc", ob8.class});
            case 4:
                return zzd;
            case 5:
                w59 w59Var2 = zze;
                if (w59Var2 != null) {
                    return w59Var2;
                }
                synchronized (wa8.class) {
                    w59 w59Var3 = zze;
                    w59Var = w59Var3;
                    if (w59Var3 == null) {
                        cx8 cx8Var = new cx8();
                        zze = cx8Var;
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
