package org.telegram.ui.Opexgram;

import java.util.Arrays;

public abstract class n33 {
    public static final byte[] a;

    static {
        byte[] digits = new byte[128];
        Arrays.fill(digits, (byte) -1);
        for (int i = 0; i < 10; i++) {
            digits['0' + i] = (byte) i;
        }
        for (int i = 0; i < 26; i++) {
            digits['A' + i] = digits['a' + i] = (byte) (i + 10);
        }
        a = digits;
    }
}
