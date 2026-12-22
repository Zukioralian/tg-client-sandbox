package org.telegram.ui.Opexgram;

public final class rb8 extends hx8 {
    private static final rb8 zzi;
    private static volatile w59 zzj;
    private int zzc;
    private ya8 zzd;
    private mb8 zze;
    private ib8 zzf;
    private int zzg;
    private boolean zzh;

    static {
        rb8 rb8Var = new rb8();
        zzi = rb8Var;
        hx8.g(rb8.class, rb8Var);
    }

    public static qb8 k() {
        return (qb8) ((dx8) zzi.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, w59] */
    @Override // hx8
    public final Object d(int i) {
        w59 w59Var;
        switch (fc8.a[i - 1]) {
            case 1:
                return new rb8();
            case 2:
                return new qb8(zzi);
            case 3:
                return new l69(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004င\u0003\u0005ဇ\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                w59 w59Var2 = zzj;
                if (w59Var2 != null) {
                    return w59Var2;
                }
                synchronized (rb8.class) {
                    w59 w59Var3 = zzj;
                    w59Var = w59Var3;
                    if (w59Var3 == null) {
                        cx8 cx8Var = new cx8();
                        zzj = cx8Var;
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

    public final void j(ib8 ib8Var) {
        this.zzf = ib8Var;
        this.zzc |= 4;
    }
}
