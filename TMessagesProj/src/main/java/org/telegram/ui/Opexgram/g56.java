package org.telegram.ui.Opexgram;

public final class g56 {
    public static final g56 f = new g56(jh6.b, 0, 0, 0);
    public final int a;
    public final jh6 b;
    public final int c;
    public final int d;
    public final byte e;

    public g56(jh6 jh6Var, int i, int i2, int i3) {
        this.b = jh6Var;
        this.a = i;
        this.c = i2;
        this.d = i3;
        this.e = i2 > 62 ? (byte) 21 : i2 > 31 ? (byte) 20 : i2 > 0 ? (byte) 10 : (byte) 0;
    }

    public final g56 a(int i) {
        jh6 jh6Var = this.b;
        int i2 = this.a;
        int i3 = this.d;
        if (i2 == 4 || i2 == 2) {
            int[] iArr = bf2.b[i2];
            i2 = 0;
            int i4 = iArr[0];
            int i5 = 65535 & i4;
            int i6 = i4 >> 16;
            jh6Var.getClass();
            i3 += i6;
            jh6Var = new tv5(jh6Var, i5, i6);
        }
        int i7 = this.c;
        int i8 = (i7 == 0 || i7 == 31) ? 18 : i7 == 62 ? 9 : 8;
        int i9 = i7 + 1;
        g56 g56Var = new g56(jh6Var, i2, i9, i3 + i8);
        return i9 == 2078 ? g56Var.b(i + 1) : g56Var;
    }

    public final g56 b(int i) {
        int i2 = this.c;
        if (i2 == 0) {
            return this;
        }
        jh6 jh6Var = this.b;
        jh6Var.getClass();
        return new g56(new rw(jh6Var, i - i2, i2), this.a, 0, this.d);
    }

    public final boolean c(g56 g56Var) {
        int i = this.d + (bf2.b[this.a][g56Var.a] >> 16);
        int i2 = g56Var.c;
        int i3 = this.c;
        if (i3 < i2) {
            i += g56Var.e - this.e;
        } else if (i3 > i2 && i2 > 0) {
            i += 10;
        }
        return i <= g56Var.d;
    }

    public final g56 d(int i, int i2) {
        int i3 = this.d;
        jh6 jh6Var = this.b;
        int i4 = this.a;
        if (i != i4) {
            int i5 = bf2.b[i4][i];
            int i6 = 65535 & i5;
            int i7 = i5 >> 16;
            jh6Var.getClass();
            i3 += i7;
            jh6Var = new tv5(jh6Var, i6, i7);
        }
        int i8 = i == 2 ? 4 : 5;
        jh6Var.getClass();
        return new g56(new tv5(jh6Var, i2, i8), i, 0, i3 + i8);
    }

    public final g56 e(int i, int i2) {
        int i3 = this.a;
        int i4 = i3 == 2 ? 4 : 5;
        int i5 = bf2.d[i3][i];
        jh6 jh6Var = this.b;
        jh6Var.getClass();
        return new g56(new tv5(new tv5(jh6Var, i5, i4), i2, 5), i3, 0, this.d + i4 + 5);
    }

    public final String toString() {
        return String.format("%s bits=%d bytes=%d", bf2.a[this.a], Integer.valueOf(this.d), Integer.valueOf(this.c));
    }
}
