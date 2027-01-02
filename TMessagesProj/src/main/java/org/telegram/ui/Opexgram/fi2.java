package org.telegram.ui.Opexgram;
import android.net.Uri;
import java.util.Map;

public final class fi2 implements s81 {
    public final s81 a;
    public final int b;
    public final f45 c;
    public final byte[] d;
    public int e;

    public fi2(s81 s81Var, int i, f45 f45Var) {
        wy8.g(i > 0);
        this.a = s81Var;
        this.b = i;
        this.c = f45Var;
        this.d = new byte[1];
        this.e = i;
    }

    @Override // s81
    public final void addTransferListener(um6 um6Var) {
        um6Var.getClass();
        this.a.addTransferListener(um6Var);
    }

    @Override // s81
    public final void close() {
        throw new UnsupportedOperationException();
    }

    @Override // s81
    public final Map getResponseHeaders() {
        return this.a.getResponseHeaders();
    }

    @Override // s81
    public final Uri getUri() {
        return this.a.getUri();
    }

    @Override // s81
    public final long open(y81 y81Var) {
        throw new UnsupportedOperationException();
    }

    @Override // j81
    public final int read(byte[] bArr, int i, int i2) {
        try {
        int i3 = this.e;
        s81 s81Var = this.a;
        if (i3 == 0) {
            byte[] bArr2 = this.d;
            int i4 = 0;
            if (s81Var.read(bArr2, 0, 1) != -1) {
                int i5 = (bArr2[0] & 255) << 4;
                if (i5 != 0) {
                    byte[] bArr3 = new byte[i5];
                    int i6 = i5;
                    while (i6 > 0) {
                        int read = s81Var.read(bArr3, i4, i6);
                        if (read != -1) {
                            i4 += read;
                            i6 -= read;
                        }
                    }
                    while (true) {
                        if (i5 <= 0) {
                            break;
                        }
                        if (bArr3[i5 - 1] == 0) {
                            i5--;
                        } else {
                            sr4 sr4Var = new sr4(bArr3, i5);
                            f45 f45Var = this.c;
                            long max = !f45Var.t ? f45Var.p : Math.max(f45Var.v.n(true), f45Var.p);
                            int a = sr4Var.a();
                            fm6 fm6Var = f45Var.s;
                            fm6Var.getClass();
                            fm6Var.sampleData(sr4Var, a);
                            fm6Var.sampleMetadata(max, 1, a, 0, null);
                            f45Var.t = true;
                        }
                    }
                }
                i3 = this.b;
                this.e = i3;
            }
            return -1;
        }
        int read2 = s81Var.read(bArr, i, Math.min(i3, i2));
        if (read2 != -1) {
            this.e -= read2;
        }
        return read2;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}
}
