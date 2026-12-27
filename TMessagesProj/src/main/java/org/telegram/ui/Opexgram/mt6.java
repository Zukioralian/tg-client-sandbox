package org.telegram.ui.Opexgram;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.MessageDigest;

public final class mt6 {
    public static final long[] d = {128, 64, 32, 16, 8, 4, 2, 1};
    public int a;
    public boolean b;
    public Object c;

    public mt6(MessageDigest messageDigest, int i) {
        ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN);
        this.c = messageDigest;
        this.a = i;
    }

    public static long a(int i, boolean z, byte[] bArr) {
        long j = bArr[0] & 255;
        if (z) {
            j &= ~d[i - 1];
        }
        for (int i2 = 1; i2 < i; i2++) {
            j = (j << 8) | (bArr[i2] & 255);
        }
        return j;
    }

    public final long b(ys1 ys1Var, boolean z, boolean z2, int i) throws IOException {
        int i2;
        byte[] bArr = (byte[]) this.c;
        if (!this.b) {
            if (!ys1Var.c(bArr, 0, 1, z)) {
                return -1L;
            }
            int i3 = bArr[0] & 255;
            int i4 = 0;
            while (true) {
                if (i4 >= 8) {
                    i2 = -1;
                    break;
                }
                if ((d[i4] & i3) != 0) {
                    i2 = i4 + 1;
                    break;
                }
                i4++;
            }
            this.a = i2;
            if (i2 == -1) {
                le6.f("No valid varint length mask found");
                return 0L;
            }
            this.b = true;
        }
        int i5 = this.a;
        if (i5 > i) {
            this.b = false;
            return -2L;
        }
        if (i5 != 1) {
            ys1Var.readFully(bArr, 1, i5 - 1);
        }
        this.b = false;
        return a(this.a, z2, bArr);
    }

    public mt6() {
        this.c = new byte[8];
    }
}
