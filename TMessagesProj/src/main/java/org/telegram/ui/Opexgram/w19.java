package org.telegram.ui.Opexgram;
import java.util.Arrays;

public final class w19 extends qw8 {
    public final byte[] c;

    public w19(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.c = bArr;
    }

    @Override // qw8
    public final byte[] r() {
        return this.c;
    }
}
