package org.telegram.ui.Opexgram;
import java.io.FileOutputStream;
import java.io.OutputStream;

public final class yq6 extends OutputStream {
    public final FileOutputStream a;

    public yq6(FileOutputStream fileOutputStream) {
        this.a = fileOutputStream;
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() {
        try {
        this.a.flush();

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        try {
        bArr.getClass();
        this.a.write(bArr);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    @Override // java.io.OutputStream
    public final void write(int i) {
        try {
        this.a.write(i);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) {
        try {
        bArr.getClass();
        this.a.write(bArr, i, i2);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
