package org.telegram.ui.Opexgram;

public final class sa8 extends hx8 {
    private static final sa8 zzf;
    private static volatile w59 zzg;
    private int zzc;
    private String zzd = "";
    private String zze = "";

    static {
        sa8 sa8Var = new sa8();
        zzf = sa8Var;
        hx8.g(sa8.class, sa8Var);
    }

    public static ra8 k() {
        return (ra8) ((dx8) zzf.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, w59] */
    @Override // hx8
    public final Object d(int i) {
        w59 w59Var;
        switch (fc8.a[i - 1]) {
            case 1:
                return new sa8();
            case 2:
                return new ra8(zzf);
            case 3:
                return new l69(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                w59 w59Var2 = zzg;
                if (w59Var2 != null) {
                    return w59Var2;
                }
                synchronized (sa8.class) {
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

    public final void j(String str) {
        str.getClass();
        this.zzc |= 1;
        this.zzd = str;
    }

    public final void m(String str) {
        this.zzc |= 2;
        this.zze = str;
    }
}
