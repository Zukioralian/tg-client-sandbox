package org.telegram.ui.Opexgram;

public final class ob8 extends hx8 {
    private static final ob8 zzf;
    private static volatile w59 zzg;
    private int zzc;
    private int zzd;
    private int zze;

    static {
        ob8 ob8Var = new ob8();
        zzf = ob8Var;
        hx8.g(ob8.class, ob8Var);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, w59] */
    @Override // hx8
    public final Object d(int i) {
        w59 w59Var;
        switch (fc8.a[i - 1]) {
            case 1:
                return new ob8();
            case 2:
                return new ta8(zzf);
            case 3:
                return new l69(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                w59 w59Var2 = zzg;
                if (w59Var2 != null) {
                    return w59Var2;
                }
                synchronized (ob8.class) {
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
