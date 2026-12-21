package org.telegram.ui.Opexgram;

public final class r60 extends t60 {
    public final int e;
    public final int f;

    public r60(byte[] bArr, int i, int i2) {
        super(bArr);
        t60.i(i, i + i2, bArr.length);
        this.e = i;
        this.f = i2;
    }

    @Override // t60
    public final byte g(int i) {
        int i2 = this.f;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[this.e + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(rq5.o(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(yz4.h(i, i2, "Index > length: ", ", "));
    }

    @Override // t60
    public final void k(int i, byte[] bArr) {
        System.arraycopy(this.b, this.e, bArr, 0, i);
    }

    @Override // t60
    public final int l() {
        return this.e;
    }

    @Override // t60
    public final byte m(int i) {
        return this.b[this.e + i];
    }

    @Override // t60
    public final int size() {
        return this.f;
    }
}
