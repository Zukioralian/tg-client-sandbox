package org.telegram.ui.Opexgram;

public final class gl implements uw5 {
    public final int a;
    public final long b;
    public final byte c;

    /* JADX WARN: Multi-variable type inference failed */
    public gl(int i, int i2, long j) {
        this.a = i;
        this.b = j;
        this.c = (byte) (i2);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AtomSizeTooSmall{type=");
        sb.append(et6.f0(this.a));
        sb.append(", size=");
        sb.append(this.b);
        sb.append(", minHeaderSize=");
        return rq5.p(this.c, "}", sb);
    }
}
