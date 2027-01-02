package org.telegram.ui.Opexgram;
import java.io.BufferedInputStream;
import java.io.FilterInputStream;

public final class gk extends FilterInputStream {
    public long a;

    public gk(BufferedInputStream bufferedInputStream, long j) {
        super(bufferedInputStream);
        this.a = j;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        try {
        long j = this.a;
        if (j <= 0) {
            return -1;
        }
        int read = super.read(bArr, i, (int) Math.min(i2, j));
        if (read > 0) {
            this.a -= read;
        }
        return read;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() {
        try {
        if (this.a <= 0) {
            return -1;
        }
        int read = super.read();
        if (read >= 0) {
            this.a--;
        }
        return read;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}
}
