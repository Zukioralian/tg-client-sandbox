package org.telegram.ui.Opexgram;
import java.io.EOFException;

public final class x44 {
    public final y44 a = new y44();
    public final sr4 b = new sr4(new byte[65025], 0);
    public int c = -1;
    public int d;
    public boolean e;

    public final int a(int i) {
        int i2;
        int i3 = 0;
        this.d = 0;
        do {
            int i4 = this.d;
            int i5 = i + i4;
            y44 y44Var = this.a;
            if (i5 >= y44Var.c) {
                break;
            }
            int[] iArr = y44Var.f;
            this.d = i4 + 1;
            i2 = iArr[i5];
            i3 += i2;
        } while (i2 == 255);
        return i3;
    }

    public final boolean b(ys1 ys1Var) {
        try {
        int i;
        wy8.p(ys1Var != null);
        boolean z = this.e;
        sr4 sr4Var = this.b;
        if (z) {
            this.e = false;
            sr4Var.K(0);
        }
        while (!this.e) {
            int i2 = this.c;
            y44 y44Var = this.a;
            if (i2 < 0) {
                if (y44Var.b(ys1Var, -1L) && y44Var.a(ys1Var, true)) {
                    int i3 = y44Var.d;
                    if ((y44Var.a & 1) == 1 && sr4Var.c == 0) {
                        i3 += a(0);
                        i = this.d;
                    } else {
                        i = 0;
                    }
                    try {
                        ys1Var.k(i3);
                        this.c = i;
                        i2 = i;
                    } catch (EOFException unused) {
                    }
                }
                return false;
            }
            int a = a(i2);
            int i4 = this.c + this.d;
            if (a > 0) {
                sr4Var.c(sr4Var.c + a);
                try {
                    ys1Var.readFully(sr4Var.a, sr4Var.c, a);
                    sr4Var.M(sr4Var.c + a);
                    this.e = y44Var.f[i4 + (-1)] != 255;
                } catch (EOFException unused2) {
                    return false;
                }
            }
            if (i4 == y44Var.c) {
                i4 = -1;
            }
            this.c = i4;
        }
        return true;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}
}
