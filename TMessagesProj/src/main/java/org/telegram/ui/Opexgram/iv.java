package org.telegram.ui.Opexgram;
import java.nio.ByteBuffer;

public final class iv extends la1 {
    public iv(int i, int i2) {
        super(i, i2);
    }

    public long n;
    public int p;
    public byte r;

    @Override // la1, i40
    public final void clear() {
        super.clear();
        this.p = 0;
    }

    public final boolean d(la1 la1Var) {
        ByteBuffer byteBuffer;
        wy8.g(!la1Var.getFlag(1073741824));
        wy8.g(!la1Var.hasSupplementalData());
        wy8.g(!la1Var.isEndOfStream());
        if (f()) {
            if (this.p >= this.r) {
                return false;
            }
            ByteBuffer byteBuffer2 = la1Var.c;
            if (byteBuffer2 != null && (byteBuffer = this.c) != null) {
                if (byteBuffer2.remaining() + byteBuffer.position() > 3072000) {
                    return false;
                }
            }
        }
        int i = this.p;
        this.p = i + 1;
        if (i == 0) {
            this.e = la1Var.e;
            if (la1Var.isKeyFrame()) {
                setFlags(1);
            }
        }
        ByteBuffer byteBuffer3 = la1Var.c;
        if (byteBuffer3 != null) {
            b(byteBuffer3.remaining());
            this.c.put(byteBuffer3);
        }
        this.n = la1Var.e;
        return true;
    }

    public final boolean f() {
        return this.p > 0;
    }
}
