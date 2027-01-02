package org.telegram.ui.Opexgram;

public abstract class wm7 {
    public static final byte[] a = {0, 0, 0, 0, 16, 0, Byte.MIN_VALUE, 0, 0, -86, 0, 56, -101, 113};
    public static final byte[] b = {0, 0, 33, 7, -45, 17, -122, 68, -56, -63, -54, 0, 0, 0};

    public static boolean a(ys1 ys1Var) {
        try {
        sr4 sr4Var = new sr4(8);
        int i = l37.a(ys1Var, sr4Var).a;
        if (i != 1380533830 && i != 1380333108) {
            return false;
        }
        ys1Var.a(0, 4, sr4Var.a);
        sr4Var.N(0);
        int m = sr4Var.m();
        if (m == 1463899717) {
            return true;
        }
        ak7.c("WavHeaderReader", "Unsupported form type: " + m);
        return false;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public static l37 b(int i, ys1 ys1Var, sr4 sr4Var) {
        try {
        l37 a2 = l37.a(ys1Var, sr4Var);
        while (true) {
            int i2 = a2.a;
            if (i2 == i) {
                return a2;
            }
            yz4.t(i2, "Ignoring unknown WAV chunk: ", "WavHeaderReader");
            long j = a2.b;
            long j2 = 8 + j;
            if (j % 2 != 0) {
                j2 = 9 + j;
            }
            if (j2 > 2147483647L) {
                throw wr4.d("Chunk is too large (~2GB+) to skip; id: " + i2);
            }
            ys1Var.k((int) j2);
            a2 = l37.a(ys1Var, sr4Var);
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}
}
