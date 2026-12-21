package org.telegram.ui.Opexgram;
import java.util.Arrays;

public final class id2 {
    public static final byte[] f = {0, 0, 1};
    public boolean a;
    public byte b;
    public int c;
    public int d;
    public byte[] e;

    public final void a(int i, int i2, byte[] bArr) {
        if (this.a) {
            int i3 = i2 - i;
            byte[] bArr2 = this.e;
            int length = bArr2.length;
            int i4 = this.c + i3;
            if (length < i4) {
                bArr2 = Arrays.copyOf(bArr2, i4 << 1);
                this.e = bArr2;
            }
            System.arraycopy(bArr, i, bArr2, this.c, i3);
            this.c += i3;
        }
    }
}
