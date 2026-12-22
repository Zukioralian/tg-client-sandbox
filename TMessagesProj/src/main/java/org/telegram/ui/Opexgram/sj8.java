package org.telegram.ui.Opexgram;

public final class sj8 extends jk8 {
    public final int d;
    public final int e;

    public sj8(byte[] bArr, int i, int i2) {
        super(bArr);
        jk8.n(i, i + i2, bArr.length);
        this.d = i;
        this.e = i2;
    }

    @Override // jk8
    public final byte g(int i) {
        int i2 = this.e;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[this.d + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(rq5.o(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(yz4.h(i, i2, "Index > length: ", ", "));
    }

    @Override // jk8
    public final byte i(int i) {
        return this.b[this.d + i];
    }

    @Override // jk8
    public final int j() {
        return this.d;
    }

    @Override // jk8
    public final int k() {
        return this.e;
    }

    @Override // jk8
    public final void l(int i, byte[] bArr) {
        System.arraycopy(this.b, this.d, bArr, 0, i);
    }
}
