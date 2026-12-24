package org.telegram.ui.Opexgram;
import java.io.FilterOutputStream;
import java.io.OutputStream;

public final class xy3 extends FilterOutputStream {
    public xy3(OutputStream outputStream) {
        super(outputStream);
    }

    public final void a() {
        this.out.write("0\r\n\r\n".getBytes());
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return;
        }
        this.out.write(String.format("%x\r\n", Integer.valueOf(i2)).getBytes());
        this.out.write(bArr, i, i2);
        this.out.write("\r\n".getBytes());
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr) {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(int i) {
        write(new byte[]{(byte) i}, 0, 1);
    }
}
