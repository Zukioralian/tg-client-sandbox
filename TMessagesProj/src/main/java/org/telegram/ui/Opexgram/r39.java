package org.telegram.ui.Opexgram;
import java.nio.charset.StandardCharsets;

public abstract class r39 {
    public static int a(int i) {
        int i2 = 0;
        while (i > 0) {
            i2++;
            i >>>= 1;
        }
        return i2;
    }

    public static b07 b(sr4 sr4Var, boolean z, boolean z2) {
        try {
        if (z) {
            c(3, sr4Var, false);
        }
        sr4Var.y((int) sr4Var.r(), StandardCharsets.UTF_8);
        long r = sr4Var.r();
        String[] strArr = new String[(int) r];
        for (int i = 0; i < r; i++) {
            strArr[i] = sr4Var.y((int) sr4Var.r(), StandardCharsets.UTF_8);
        }
        if (z2 && (sr4Var.A() & 1) == 0) {
            throw wr4.a("framing bit expected to be set", null);
        }
        return new b07(strArr);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public static boolean c(int i, sr4 sr4Var, boolean z) {
        try {
        if (sr4Var.a() < 7) {
            if (z) {
                return false;
            }
            throw wr4.a("too short header: " + sr4Var.a(), null);
        }
        if (sr4Var.A() != i) {
            if (z) {
                return false;
            }
            throw wr4.a("expected header type " + Integer.toHexString(i), null);
        }
        if (sr4Var.A() == 118 && sr4Var.A() == 111 && sr4Var.A() == 114 && sr4Var.A() == 98 && sr4Var.A() == 105 && sr4Var.A() == 115) {
            return true;
        }
        if (z) {
            return false;
        }
        throw wr4.a("expected characters 'vorbis'", null);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}
}
