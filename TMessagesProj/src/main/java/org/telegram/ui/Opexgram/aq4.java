package org.telegram.ui.Opexgram;
import java.util.ArrayList;
import java.util.Arrays;

public final class aq4 extends d96 {
    public static final byte[] o = {79, 112, 117, 115, 72, 101, 97, 100};
    public static final byte[] p = {79, 112, 117, 115, 84, 97, 103, 115};
    public boolean n;

    public static boolean e(sr4 sr4Var, byte[] bArr) {
        if (sr4Var.a() < bArr.length) {
            return false;
        }
        int i = sr4Var.b;
        byte[] bArr2 = new byte[bArr.length];
        sr4Var.k(0, bArr.length, bArr2);
        sr4Var.N(i);
        return Arrays.equals(bArr2, bArr);
    }

    @Override // d96
    public final long b(sr4 sr4Var) {
        byte[] bArr = sr4Var.a;
        return (this.i * jy8.b(bArr[0], bArr.length > 1 ? bArr[1] : (byte) 0)) / 1000000;
    }

    @Override // d96
    public final boolean c(sr4 sr4Var, long j, by5 by5Var) {
        if (e(sr4Var, o)) {
            byte[] copyOf = Arrays.copyOf(sr4Var.a, sr4Var.c);
            int i = copyOf[9] & 255;
            ArrayList a = jy8.a(copyOf);
            if (((t02) by5Var.b) == null) {
                s02 s02Var = new s02();
                s02Var.r = ev3.n("audio/ogg");
                s02Var.s = ev3.n("audio/opus");
                s02Var.M = i;
                s02Var.O = 48000;
                s02Var.v = a;
                by5Var.b = new t02(s02Var);
                return true;
            }
        } else {
            boolean e = e(sr4Var, p);
            t02 t02Var = (t02) by5Var.b;
            if (!e) {
                t02Var.getClass();
                return false;
            }
            t02Var.getClass();
            if (!this.n) {
                this.n = true;
                sr4Var.O(8);
                tu3 a2 = d07.a(sj2.r(r39.b(sr4Var, false, false).a));
                if (a2 != null) {
                    s02 a3 = ((t02) by5Var.b).a();
                    a3.l = a2.b(((t02) by5Var.b).m);
                    by5Var.b = new t02(a3);
                    return true;
                }
            }
        }
        return true;
    }

    @Override // d96
    public final void d(boolean z) {
        super.d(z);
        if (z) {
            this.n = false;
        }
    }
}
