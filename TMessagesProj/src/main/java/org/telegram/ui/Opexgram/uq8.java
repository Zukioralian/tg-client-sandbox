package org.telegram.ui.Opexgram;

public final class uq8 extends ms8 {
    public final int e;
    public final int f;

    public uq8(byte[] bArr, int i, int i2) {
        super(bArr);
        ms8.l(i, i + i2, bArr.length);
        this.e = i;
        this.f = i2;
    }

    @Override // ms8
    public final byte g(int i) {
        int i2 = this.f;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[this.e + i];
        }
        if (i < 0) {
            StringBuilder sb = new StringBuilder(22);
            sb.append("Index < 0: ");
            sb.append(i);
            throw new ArrayIndexOutOfBoundsException(sb.toString());
        }
        StringBuilder sb2 = new StringBuilder(40);
        sb2.append("Index > length: ");
        sb2.append(i);
        sb2.append(", ");
        sb2.append(i2);
        throw new ArrayIndexOutOfBoundsException(sb2.toString());
    }

    @Override // ms8
    public final int i() {
        return this.f;
    }

    @Override // ms8
    public final byte k(int i) {
        return this.b[this.e + i];
    }

    @Override // ms8
    public final int m() {
        return this.e;
    }
}
