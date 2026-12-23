package org.telegram.ui.Opexgram;

public final class sn9 extends wn9 {
    public sn9(byte[] bArr) {
        super(bArr);
    }

    @Override // wn9
    public final byte g(int i) {
        if (((47 - (i + 1)) | i) >= 0) {
            return this.b[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(rq5.o(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(nv1.j(i, "Index > length: ", ", 47"));
    }

    @Override // wn9
    public final byte i(int i) {
        return this.b[i];
    }

    @Override // wn9
    public final int j() {
        return 47;
    }
}
