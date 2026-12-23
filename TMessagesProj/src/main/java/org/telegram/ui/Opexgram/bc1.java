package org.telegram.ui.Opexgram;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;

public final class bc1 implements ys1 {
    public final j81 b;
    public final long c;
    public long d;
    public int f;
    public int h;
    public byte[] e = new byte[ConnectionsManager.RequestFlagFailOnServerErrorsExceptFloodWait];
    public final byte[] a = new byte[4096];

    static {
        ae3.a("media3.extractor");
    }

    public bc1(j81 j81Var, long j, long j2) {
        this.b = j81Var;
        this.d = j;
        this.c = j2;
    }

    @Override // ys1
    public final void a(int i, int i2, byte[] bArr) throws IOException {
        f(bArr, i, i2, false);
    }

    public final void b(int i) {
        int i2 = this.f + i;
        byte[] bArr = this.e;
        if (i2 > bArr.length) {
            this.e = Arrays.copyOf(this.e, et6.i(bArr.length << 1, ConnectionsManager.RequestFlagFailOnServerErrorsExceptFloodWait + i2, i2 + 524288));
        }
    }

    @Override // ys1
    public final boolean c(byte[] bArr, int i, int i2, boolean z) throws IOException {
        int min;
        int i3 = this.h;
        if (i3 == 0) {
            min = 0;
        } else {
            min = Math.min(i3, i2);
            System.arraycopy(this.e, 0, bArr, i, min);
            m(min);
        }
        int i4 = min;
        while (i4 < i2 && i4 != -1) {
            i4 = i(bArr, i, i2, i4, z);
        }
        if (i4 != -1) {
            this.d += i4;
        }
        return i4 != -1;
    }

    @Override // ys1
    public final int d(int i, int i2, byte[] bArr) throws IOException {
        bc1 bc1Var;
        int min;
        b(i2);
        int i3 = this.h;
        int i4 = this.f;
        int i5 = i3 - i4;
        if (i5 == 0) {
            bc1Var = this;
            min = bc1Var.i(this.e, i4, i2, 0, true);
            if (min == -1) {
                return -1;
            }
            bc1Var.h += min;
        } else {
            bc1Var = this;
            min = Math.min(i2, i5);
        }
        System.arraycopy(bc1Var.e, bc1Var.f, bArr, i, min);
        bc1Var.f += min;
        return min;
    }

    @Override // ys1
    public final boolean e(int i, boolean z) throws IOException {
        int min = Math.min(this.h, i);
        m(min);
        int i2 = min;
        while (i2 < i && i2 != -1) {
            byte[] bArr = this.a;
            i2 = i(bArr, -i2, Math.min(i, bArr.length + i2), i2, z);
        }
        if (i2 != -1) {
            this.d += i2;
        }
        return i2 != -1;
    }

    @Override // ys1
    public final boolean f(byte[] bArr, int i, int i2, boolean z) throws IOException {
        if (!l(i2, z)) {
            return false;
        }
        System.arraycopy(this.e, this.f - i2, bArr, i, i2);
        return true;
    }

    @Override // ys1
    public final long g() {
        return this.d + this.f;
    }

    @Override // ys1
    public final long getLength() {
        return this.c;
    }

    @Override // ys1
    public final long getPosition() {
        return this.d;
    }

    @Override // ys1
    public final void h(int i) throws IOException {
        l(i, false);
    }

    public final int i(byte[] bArr, int i, int i2, int i3, boolean z) throws IOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException();
        }
        int read = this.b.read(bArr, i + i3, i2 - i3);
        if (read != -1) {
            return i3 + read;
        }
        if (i3 == 0 && z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // ys1
    public final void j() {
        this.f = 0;
    }

    @Override // ys1
    public final void k(int i) throws IOException {
        e(i, false);
    }

    @Override // ys1
    public final boolean l(int i, boolean z) throws IOException {
        b(i);
        int i2 = this.h - this.f;
        while (i2 < i) {
            i2 = i(this.e, this.f, i, i2, z);
            if (i2 == -1) {
                return false;
            }
            this.h = this.f + i2;
        }
        this.f += i;
        return true;
    }

    public final void m(int i) {
        int i2 = this.h - i;
        this.h = i2;
        this.f = 0;
        byte[] bArr = this.e;
        byte[] bArr2 = i2 < bArr.length - 524288 ? new byte[ConnectionsManager.RequestFlagFailOnServerErrorsExceptFloodWait + i2] : bArr;
        System.arraycopy(bArr, i, bArr2, 0, i2);
        this.e = bArr2;
    }

    @Override // j81
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        bc1 bc1Var;
        int i3 = this.h;
        int i4 = 0;
        if (i3 != 0) {
            int min = Math.min(i3, i2);
            System.arraycopy(this.e, 0, bArr, i, min);
            m(min);
            i4 = min;
        }
        if (i4 == 0) {
            bc1Var = this;
            i4 = bc1Var.i(bArr, i, i2, 0, true);
        } else {
            bc1Var = this;
        }
        if (i4 != -1) {
            bc1Var.d += i4;
        }
        return i4;
    }

    @Override // ys1
    public final void readFully(byte[] bArr, int i, int i2) throws IOException {
        c(bArr, i, i2, false);
    }

    @Override // ys1
    public final int skip(int i) throws IOException {
        bc1 bc1Var;
        int min = Math.min(this.h, i);
        m(min);
        if (min == 0) {
            byte[] bArr = this.a;
            bc1Var = this;
            min = bc1Var.i(bArr, 0, Math.min(i, bArr.length), 0, true);
        } else {
            bc1Var = this;
        }
        if (min != -1) {
            bc1Var.d += min;
        }
        return min;
    }
}
