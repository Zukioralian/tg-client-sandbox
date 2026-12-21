package org.telegram.ui.Opexgram;

public final class x38 extends s48 {
    public final int d;

    public x38(byte[] bArr, int i) {
        super(bArr);
        s48.k(0, i, bArr.length);
        this.d = i;
    }

    @Override // s48
    public final byte g(int i) {
        int i2 = this.d;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(rq5.o(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(yz4.h(i, i2, "Index > length: ", ", "));
    }

    @Override // s48
    public final byte i(int i) {
        return this.b[i];
    }

    @Override // s48
    public final int j() {
        return this.d;
    }
}
