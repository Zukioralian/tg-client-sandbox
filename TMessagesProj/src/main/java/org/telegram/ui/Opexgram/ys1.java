package org.telegram.ui.Opexgram;
import java.io.IOException;

public interface ys1 extends j81 {
    void a(int i, int i2, byte[] bArr) throws IOException;

    boolean c(byte[] bArr, int i, int i2, boolean z) throws IOException;

    int d(int i, int i2, byte[] bArr) throws IOException;

    boolean e(int i, boolean z) throws IOException;

    boolean f(byte[] bArr, int i, int i2, boolean z) throws IOException;

    long g();

    long getLength();

    long getPosition();

    void h(int i) throws IOException;

    void j();

    void k(int i) throws IOException;

    boolean l(int i, boolean z) throws IOException;

    void readFully(byte[] bArr, int i, int i2) throws IOException;

    int skip(int i) throws IOException;
}
