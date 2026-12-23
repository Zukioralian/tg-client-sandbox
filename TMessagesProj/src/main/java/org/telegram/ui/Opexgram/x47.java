package org.telegram.ui.Opexgram;
import java.io.BufferedInputStream;
import java.io.FilterInputStream;
import java.io.IOException;

public final class x47 extends FilterInputStream {
    public x47(BufferedInputStream bufferedInputStream) {
        super(bufferedInputStream);
    }

    public final void a(int i, byte[] bArr) throws IOException, sl2 {
        int i2 = 0;
        while (i2 < i) {
            int read = read(bArr, i2, i - i2);
            if (read <= 0) {
                throw new sl2(i2);
            }
            i2 += read;
        }
    }

    public final w47 b() throws IOException, t47 {
        byte[] bArr;
        byte[] bArr2 = new byte[8];
        try {
            a(2, bArr2);
            byte b = bArr2[0];
            boolean z = (b & 128) != 0;
            boolean z2 = (b & 64) != 0;
            boolean z3 = (b & 32) != 0;
            boolean z4 = (b & 16) != 0;
            int i = b & 15;
            byte b2 = bArr2[1];
            boolean z5 = (b2 & 128) != 0;
            long j = b2 & Byte.MAX_VALUE;
            if (j == 126) {
                a(2, bArr2);
                j = ((bArr2[0] & 255) << 8) | (bArr2[1] & 255);
            } else if (j == 127) {
                a(8, bArr2);
                byte b3 = bArr2[0];
                if ((b3 & 128) != 0) {
                    throw new t47(21, "The payload length of a frame is invalid.");
                }
                j = ((b3 & 255) << 56) | ((bArr2[1] & 255) << 48) | ((bArr2[2] & 255) << 40) | ((bArr2[3] & 255) << 32) | ((bArr2[4] & 255) << 24) | ((bArr2[5] & 255) << 16) | ((bArr2[6] & 255) << 8) | (bArr2[7] & 255);
            }
            byte[] bArr3 = null;
            if (z5) {
                bArr = new byte[4];
                a(4, bArr);
            } else {
                bArr = null;
            }
            if (2147483647L < j) {
                try {
                    skip(j);
                } catch (IOException unused) {
                }
                throw new t47(22, "The payload length of a frame exceeds the maximum array size in Java.");
            }
            if (j != 0) {
                int i2 = (int) j;
                try {
                    byte[] bArr4 = new byte[i2];
                    a(i2, bArr4);
                    if (z5 && bArr != null && bArr.length >= 4) {
                        for (int i3 = 0; i3 < i2; i3++) {
                            bArr4[i3] = (byte) (bArr4[i3] ^ bArr[i3 % 4]);
                        }
                    }
                    bArr3 = bArr4;
                } catch (OutOfMemoryError e) {
                    try {
                        skip(j);
                    } catch (IOException unused2) {
                    }
                    throw new t47(23, "OutOfMemoryError occurred during a trial to allocate a memory area for a frame's payload: " + e.getMessage(), e);
                }
            }
            w47 w47Var = new w47();
            w47Var.a = z;
            w47Var.b = z2;
            w47Var.c = z3;
            w47Var.d = z4;
            w47Var.e = i;
            w47Var.f = z5;
            w47Var.c(bArr3);
            return w47Var;
        } catch (sl2 e2) {
            if (e2.b == 0) {
                throw new m14(48, "No more WebSocket frame from the server.");
            }
            throw e2;
        }
    }
}
