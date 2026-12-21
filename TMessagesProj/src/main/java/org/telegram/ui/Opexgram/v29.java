package org.telegram.ui.Opexgram;

public abstract class v29 {
    public static long a(sr4 sr4Var, int i, int i2) {
        sr4Var.N(i);
        if (sr4Var.a() < 5) {
            return -9223372036854775807L;
        }
        int m = sr4Var.m();
        if ((8388608 & m) != 0 || ((2096896 & m) >> 8) != i2 || (m & 32) == 0 || sr4Var.A() < 7 || sr4Var.a() < 7 || (sr4Var.A() & 16) != 16) {
            return -9223372036854775807L;
        }
        sr4Var.k(0, 6, new byte[6]);
        return ((r0[0] & 255) << 25) | ((r0[1] & 255) << 17) | ((r0[2] & 255) << 9) | ((r0[3] & 255) << 1) | ((r0[4] & 255) >> 7);
    }
}
