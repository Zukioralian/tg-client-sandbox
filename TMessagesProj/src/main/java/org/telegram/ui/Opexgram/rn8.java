package org.telegram.ui.Opexgram;
import java.util.Arrays;

public abstract class rn8 {
    public static tu3 a(ys1 ys1Var, boolean z, boolean z2) {
        tu3 r = new vg5((byte) 23).r(ys1Var, !z ? li2.b : z2 ? li2.c : null, 0);
        if (r == null || r.a.length == 0) {
            return null;
        }
        return r;
    }

    public static pr1 b(sr4 sr4Var) {
        sr4Var.O(1);
        int D = sr4Var.D();
        long j = sr4Var.b + D;
        int i = D / 18;
        long[] jArr = new long[i];
        long[] jArr2 = new long[i];
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                break;
            }
            long u = sr4Var.u();
            if (u == -1) {
                jArr = Arrays.copyOf(jArr, i2);
                jArr2 = Arrays.copyOf(jArr2, i2);
                break;
            }
            jArr[i2] = u;
            jArr2[i2] = sr4Var.u();
            sr4Var.O(2);
            i2++;
        }
        sr4Var.O((int) (j - sr4Var.b));
        return new pr1(jArr, jArr2, (byte) 4);
    }
}
