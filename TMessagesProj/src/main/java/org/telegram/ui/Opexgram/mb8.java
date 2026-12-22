package org.telegram.ui.Opexgram;

public final class mb8 extends hx8 {
    private static final mb8 zzj;
    private static volatile w59 zzk;
    private int zzc;
    private long zze;
    private sa8 zzf;
    private fb8 zzh;
    private ua8 zzi;
    private String zzd = "";
    private String zzg = "";

    static {
        mb8 mb8Var = new mb8();
        zzj = mb8Var;
        hx8.g(mb8.class, mb8Var);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, w59] */
    @Override // hx8
    public final Object d(int i) {
        w59 w59Var;
        switch (fc8.a[i - 1]) {
            case 1:
                return new mb8();
            case 2:
                return new ta8(zzj);
            case 3:
                return new l69(zzj, "\u0001\u0006\u0000\u0001\u0001\u0011\u0006\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဉ\u0002\u0006ဈ\u0003\u0010ဉ\u0004\u0011ဉ\u0005", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                w59 w59Var2 = zzk;
                if (w59Var2 != null) {
                    return w59Var2;
                }
                synchronized (mb8.class) {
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
