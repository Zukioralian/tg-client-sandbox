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
        byte[] bytes = new byte[6];
        sr4Var.k(0, 6, bytes);
        return ((bytes[0] & 255L) << 25) | ((bytes[1] & 255L) << 17) | ((bytes[2] & 255L) << 9)
                | ((bytes[3] & 255L) << 1) | ((bytes[4] & 255L) >> 7);
    }
}
