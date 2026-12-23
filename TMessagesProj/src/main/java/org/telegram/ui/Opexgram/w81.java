package org.telegram.ui.Opexgram;
import java.io.InputStream;

public final class w81 extends InputStream {
    public final s81 a;
    public final y81 b;
    public boolean d = false;
    public boolean e = false;
    public final byte[] c = new byte[1];

    public w81(s81 s81Var, y81 y81Var) {
        this.a = s81Var;
        this.b = y81Var;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws java.io.IOException {
        if (this.e) {
            return;
        }
        this.a.close();
        this.e = true;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws java.io.IOException {
        wy8.p(!this.e);
        boolean z = this.d;
        s81 s81Var = this.a;
        if (!z) {
            s81Var.open(this.b);
            this.d = true;
        }
        int read = s81Var.read(bArr, i, i2);
        if (read == -1) {
            return -1;
        }
        return read;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) throws java.io.IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public final int read() throws java.io.IOException {
        byte[] bArr = this.c;
        if (read(bArr, 0, bArr.length) == -1) {
            return -1;
        }
        return bArr[0] & 255;
    }
}
