package org.telegram.ui.Opexgram;

import java.io.Serializable;
import java.util.Arrays;

public final class gd2 {
    public static final byte[] e = {0, 0, 1};
    public int a = -1;
    public int b = -1;
    public boolean c = false;
    public Serializable d;

    public gd2(v0... v0VarArr) {
        this.d = v0VarArr;
    }

    public final void a(int i, int i2, byte[] bArr) {
        if (!this.c) {
            return;
        }
        int i3 = i2 - i;
        byte[] bArr2 = (byte[]) this.d;
        int i4 = this.a + i3;
        if (bArr2.length < i4) {
            bArr2 = Arrays.copyOf(bArr2, i4 << 1);
            this.d = bArr2;
        }
        System.arraycopy(bArr, i, bArr2, this.a, i3);
        this.a += i3;
    }
}
