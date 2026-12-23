package org.telegram.ui.Opexgram;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import org.telegram.tgnet.ConnectionsManager;

public final class y47 extends BufferedOutputStream {
    public y47(OutputStream output) {
        super(output);
    }

    public final void a(w47 w47Var) throws IOException {
        byte[] bArr;
        write((w47Var.a ? 128 : 0) | (w47Var.b ? 64 : 0) | (w47Var.c ? 32 : 0) | (w47Var.d ? 16 : 0) | (w47Var.e & 15));
        byte[] bArr2 = w47Var.g;
        int length = bArr2 == null ? 0 : bArr2.length;
        write(length <= 125 ? length | ConnectionsManager.RequestFlagNeedQuickAck : length <= 65535 ? 254 : 255);
        byte[] bArr3 = w47Var.g;
        int length2 = bArr3 == null ? 0 : bArr3.length;
        if (length2 > 125) {
            if (length2 <= 65535) {
                bArr = new byte[]{(byte) ((length2 >> 8) & 255), (byte) (length2 & 255)};
            } else {
                bArr = new byte[8];
                for (int i = 7; i >= 0; i--) {
                    bArr[i] = (byte) (length2 & 255);
                    length2 >>>= 8;
                }
            }
            write(bArr);
        }
        byte[] bArr4 = new byte[4];
        nv3.a.nextBytes(bArr4);
        write(bArr4);
        byte[] bArr5 = w47Var.g;
        if (bArr5 == null) {
            return;
        }
        byte[] bArr6 = new byte[bArr5.length];
        for (int i2 = 0; i2 < bArr5.length; i2++) {
            bArr6[i2] = (byte) ((bArr5[i2] ^ bArr4[i2 % 4]) & 255);
        }
        write(bArr6);
    }
}
