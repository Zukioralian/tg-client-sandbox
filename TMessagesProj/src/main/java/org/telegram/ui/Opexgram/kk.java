package org.telegram.ui.Opexgram;

public final class kk {
    public final String a;
    public final String b;
    public final byte c;
    public final byte d;
    public final byte e;
    public final lk[] f;

    public kk(String a, String b, int c, int d, int e, lk... f) {
        this.a = a;
        this.b = b;
        this.c = (byte) c;
        this.d = (byte) d;
        this.e = (byte) e;
        this.f = f;
    }

    public final long a() {
        long j = 0;
        for (lk item : this.f) {
            j += item.a;
        }
        return j;
    }
}
