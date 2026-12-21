package org.telegram.ui.Opexgram;

public final class qa6 implements Comparable {
    public final long a;
    public final byte[] b;

    public qa6(long j, byte[] bArr) {
        this.a = j;
        this.b = bArr;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Long.compare(this.a, ((qa6) obj).a);
    }
}
