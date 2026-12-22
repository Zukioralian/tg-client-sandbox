package org.telegram.ui.Opexgram;
import java.util.Arrays;

public final class iy1 extends d96 {
    public jy1 n;
    public t30 o;

    @Override // d96
    public final boolean c(sr4 sr4Var, long j, by5 by5Var) {
        byte[] bArr = sr4Var.a;
        jy1 jy1Var = this.n;
        if (jy1Var == null) {
            jy1 jy1Var2 = new jy1(bArr, 17);
            this.n = jy1Var2;
            s02 a = jy1Var2.c(Arrays.copyOfRange(bArr, 9, sr4Var.c), null).a();
            a.r = ev3.n("audio/ogg");
            by5Var.b = new t02(a);
            return true;
        }
        byte b = bArr[0];
        if ((b & Byte.MAX_VALUE) != 3) {
            if (b != -1) {
                return true;
            }
            t30 t30Var = this.o;
            if (t30Var != null) {
                t30Var.a = j;
                by5Var.c = t30Var;
            }
            ((t02) by5Var.b).getClass();
            return false;
        }
        pr1 b2 = rn8.b(sr4Var);
        jy1 jy1Var3 = new jy1(jy1Var.a, jy1Var.b, jy1Var.c, jy1Var.d, jy1Var.e, jy1Var.g, jy1Var.h, jy1Var.j, b2, jy1Var.l);
        this.n = jy1Var3;
        t30 t30Var2 = new t30();
        t30Var2.c = jy1Var3;
        t30Var2.d = b2;
        t30Var2.a = -1L;
        t30Var2.b = -1L;
        this.o = t30Var2;
        return true;
    }

    @Override // d96
    public final void d(boolean z) {
        super.d(z);
        if (z) {
            this.n = null;
            this.o = null;
        }
    }
}
