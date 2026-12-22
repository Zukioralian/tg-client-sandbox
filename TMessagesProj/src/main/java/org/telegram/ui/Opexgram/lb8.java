package org.telegram.ui.Opexgram;

public final class lb8 extends hx8 {
    private static final lb8 zzi;
    private static volatile w59 zzj;
    private int zzc;
    private int zzd;
    private long zze;
    private long zzf;
    private long zzg;
    private long zzh;

    static {
        lb8 lb8Var = new lb8();
        zzi = lb8Var;
        hx8.g(lb8.class, lb8Var);
    }

    public static kb8 j() {
        return (kb8) ((dx8) zzi.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, w59] */
    @Override // hx8
    public final Object d(int i) {
        w59 w59Var;
        switch (fc8.a[i - 1]) {
            case 1:
                return new lb8();
            case 2:
                return new kb8(zzi);
            case 3:
                return new l69(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004ဂ\u0004\u0005ဂ\u0003", new Object[]{"zzc", "zzd", vc8.g, "zze", "zzf", "zzh", "zzg"});
            case 4:
                return zzi;
            case 5:
                w59 w59Var2 = zzj;
                if (w59Var2 != null) {
                    return w59Var2;
                }
                synchronized (lb8.class) {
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

    public final void k(long j) {
        this.zzc |= 2;
        this.zze = j;
    }

    public final void l(long j) {
        this.zzc |= 4;
        this.zzf = j;
    }

    public final void m(long j) {
        this.zzc |= 8;
        this.zzg = j;
    }

    public final void n(long j) {
        this.zzc |= 16;
        this.zzh = j;
    }
}
