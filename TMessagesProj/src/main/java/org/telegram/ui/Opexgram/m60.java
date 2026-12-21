package org.telegram.ui.Opexgram;
import java.lang.reflect.Array;

public final class m60 {
    public final byte[][] a;
    public final int b;
    public final int c;

    public m60(int i, int i2) {
        this.a = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, i2, i);
        this.b = i;
        this.c = i2;
    }

    public final byte a(int i, int i2) {
        return this.a[i2][i];
    }

    public final void b(int i, int i2, int i3) {
        this.a[i2][i] = (byte) i3;
    }

    public final String toString() {
        int i = this.b;
        int i2 = this.c;
        StringBuilder sb = new StringBuilder(((i << 1) * i2) + 2);
        for (int i3 = 0; i3 < i2; i3++) {
            byte[] bArr = this.a[i3];
            for (int i4 = 0; i4 < i; i4++) {
                byte b = bArr[i4];
                if (b == 0) {
                    sb.append(" 0");
                } else if (b != 1) {
                    sb.append("  ");
                } else {
                    sb.append(" 1");
                }
            }
            sb.append('\n');
        }
        return sb.toString();
    }
}
