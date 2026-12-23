package org.telegram.ui.Opexgram;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class lc9 extends vo9 {
    private static final zo9 zzb = new b99((byte) 28);
    private static final lc9 zzd;
    private int zze;
    private ed9 zzf;
    private ai9 zzg;
    private dp9 zzh = sq9.d;
    private yo9 zzi = wo9.d;

    static {
        lc9 lc9Var = new lc9();
        zzd = lc9Var;
        vo9.e(lc9.class, lc9Var);
    }

    public static ic9 l() {
        return (ic9) zzd.j();
    }

    public static /* synthetic */ void m(lc9 lc9Var, ed9 ed9Var) {
        lc9Var.zzf = ed9Var;
        lc9Var.zze |= 1;
    }

    public static void n(lc9 lc9Var, ArrayList arrayList) {
        List list = lc9Var.zzi;
        if (!((kn9) list).a) {
            int size = list.size();
            int i = size == 0 ? 10 : size << 1;
            wo9 wo9Var = (wo9) list;
            if (i < wo9Var.c) {
                eu4.f();
                return;
            }
            lc9Var.zzi = new wo9(Arrays.copyOf(wo9Var.b, i), wo9Var.c, true);
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList.get(i2);
            i2++;
            ((wo9) lc9Var.zzi).zzh(((eb9) obj).a);
        }
    }

    @Override // vo9
    public final Object h(int i, vo9 vo9Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new tq9(zzd, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b\u0004ࠞ", new Object[]{"zze", "zzf", "zzg", "zzh", uh9.class, "zzi", ke2.t});
        }
        if (i2 == 3) {
            return new lc9();
        }
        if (i2 == 4) {
            return new ic9(zzd);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }
}
