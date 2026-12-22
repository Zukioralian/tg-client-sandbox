package org.telegram.ui.Opexgram;
import java.util.List;

public final class bb8 extends hx8 {
    private static final bb8 zzl;
    private static volatile w59 zzm;
    private int zzc;
    private String zzd = "";
    private String zze = "";
    private fz8 zzf;
    private int zzg;
    private String zzh;
    private long zzi;
    private long zzj;
    private fz8 zzk;

    static {
        bb8 bb8Var = new bb8();
        zzl = bb8Var;
        hx8.g(bb8.class, bb8Var);
    }

    public bb8() {
        n69 n69Var = n69.d;
        this.zzf = n69Var;
        this.zzh = "";
        this.zzk = n69Var;
    }

    public static ab8 m() {
        return (ab8) ((dx8) zzl.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, w59] */
    @Override // hx8
    public final Object d(int i) {
        w59 w59Var;
        switch (fc8.a[i - 1]) {
            case 1:
                return new bb8();
            case 2:
                return new ab8(zzl);
            case 3:
                return new l69(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0002\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003\u001a\u0004ဌ\u0002\u0005ဈ\u0003\u0006ဂ\u0004\u0007ဂ\u0005\b\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", vc8.c, "zzh", "zzi", "zzj", "zzk", pb8.class});
            case 4:
                return zzl;
            case 5:
                w59 w59Var2 = zzm;
                if (w59Var2 != null) {
                    return w59Var2;
                }
                synchronized (bb8.class) {
                    w59 w59Var3 = zzm;
                    w59Var = w59Var3;
                    if (w59Var3 == null) {
                        cx8 cx8Var = new cx8();
                        zzm = cx8Var;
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

    public final void j(long j) {
        this.zzc |= 16;
        this.zzi = j;
    }

    public final void k(List list) {
        fz8 fz8Var = this.zzk;
        if (!fz8Var.zza()) {
            int size = fz8Var.size();
            this.zzk = fz8Var.zza(size == 0 ? 10 : size << 1);
        }
        jn8.a(list, this.zzk);
    }

    public final void l(String str) {
        str.getClass();
        this.zzc |= 1;
        this.zzd = str;
    }

    public final void n(long j) {
        this.zzc |= 32;
        this.zzj = j;
    }
}
