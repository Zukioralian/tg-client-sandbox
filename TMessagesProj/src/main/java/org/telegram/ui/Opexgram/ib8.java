package org.telegram.ui.Opexgram;
import java.util.ArrayList;

public final class ib8 extends hx8 {
    private static final ib8 zzg;
    private static volatile w59 zzh;
    private int zzc;
    private lb8 zzd;
    private nb8 zze;
    private fz8 zzf = n69.d;

    static {
        ib8 ib8Var = new ib8();
        zzg = ib8Var;
        hx8.g(ib8.class, ib8Var);
    }

    public static hb8 l() {
        return (hb8) ((dx8) zzg.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, w59] */
    @Override // hx8
    public final Object d(int i) {
        w59 w59Var;
        switch (fc8.a[i - 1]) {
            case 1:
                return new ib8();
            case 2:
                return new hb8(zzg);
            case 3:
                return new l69(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", bb8.class});
            case 4:
                return zzg;
            case 5:
                w59 w59Var2 = zzh;
                if (w59Var2 != null) {
                    return w59Var2;
                }
                synchronized (ib8.class) {
                    w59 w59Var3 = zzh;
                    w59Var = w59Var3;
                    if (w59Var3 == null) {
                        cx8 cx8Var = new cx8();
                        zzh = cx8Var;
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

    public final void j(lb8 lb8Var) {
        this.zzd = lb8Var;
        this.zzc |= 1;
    }

    public final void k(ArrayList arrayList) {
        fz8 fz8Var = this.zzf;
        if (!fz8Var.zza()) {
            int size = fz8Var.size();
            this.zzf = fz8Var.zza(size == 0 ? 10 : size << 1);
        }
        jn8.a(arrayList, this.zzf);
    }
}
