package org.telegram.ui.Opexgram;
import android.os.Bundle;
import java.util.HashSet;

public final class ph3 {
    public static final mr5 f;
    public static final mr5 g;
    public static final vx4 h;
    public static final vx4 i;
    public final mr5 a;
    public final vx4 b;
    public final sj2 c;
    public final sj2 d;
    public final Bundle e;

    static {
        int i2;
        HashSet hashSet = new HashSet();
        gb5 gb5Var = lr5.d;
        int i3 = 0;
        while (true) {
            int i4 = gb5Var.d;
            i2 = gb5Var.d;
            if (i3 >= i4) {
                break;
            }
            hashSet.add(new lr5(((Integer) gb5Var.get(i3)).intValue()));
            i3++;
        }
        gb5 gb5Var2 = lr5.e;
        for (int i5 = 0; i5 < gb5Var2.d; i5++) {
            hashSet.add(new lr5(((Integer) gb5Var2.get(i5)).intValue()));
        }
        f = new mr5(hashSet);
        HashSet hashSet2 = new HashSet();
        for (int i6 = 0; i6 < i2; i6++) {
            hashSet2.add(new lr5(((Integer) gb5Var.get(i6)).intValue()));
        }
        g = new mr5(hashSet2);
        j95 j95Var = new j95((byte) 2);
        gb5 gb5Var3 = lr5.f;
        j95Var.a(gb5Var3);
        j95Var.a(lr5.g);
        j95Var.a(lr5.d);
        j95Var.a(lr5.e);
        new mr5((HashSet) j95Var.b);
        HashSet hashSet3 = new HashSet();
        for (int i7 = 0; i7 < gb5Var3.d; i7++) {
            hashSet3.add(new lr5(((Integer) gb5Var3.get(i7)).intValue()));
        }
        for (int i8 = 0; i8 < i2; i8++) {
            hashSet3.add(new lr5(((Integer) gb5Var.get(i8)).intValue()));
        }
        new mr5(hashSet3);
        ux4 ux4Var = new ux4();
        ny1 ny1Var = ux4.b;
        k50 k50Var = ux4Var.a;
        k50Var.c(ny1Var);
        k50Var.c(ux4.c);
        h = ux4Var.b();
        ux4 ux4Var2 = new ux4();
        ux4Var2.a.c(ny1Var);
        i = ux4Var2.b();
    }

    public ph3(mr5 mr5Var, vx4 vx4Var, sj2 sj2Var, sj2 sj2Var2, Bundle bundle) {
        this.a = mr5Var;
        this.b = vx4Var;
        this.c = sj2Var;
        this.d = sj2Var2;
        this.e = bundle;
    }
}
