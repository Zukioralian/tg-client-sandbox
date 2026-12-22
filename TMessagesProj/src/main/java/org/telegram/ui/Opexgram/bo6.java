package org.telegram.ui.Opexgram;

public final class bo6 {
    public final String a;
    public final int b;
    public final short c;
    public int d;
    public String e;

    /* JADX WARN: Multi-variable type inference failed */
    public bo6(int i, int i2, int i3) {
        this.a = i != Integer.MIN_VALUE ? xu0.q(i, "/") : "";
        this.b = i2;
        this.c = (short) i3;
        this.d = Integer.MIN_VALUE;
        this.e = "";
    }

    public final void a() {
        int i = this.d;
        this.d = i == Integer.MIN_VALUE ? this.b : i + this.c;
        this.e = this.a + this.d;
    }

    public final void b() {
        if (this.d != Integer.MIN_VALUE) {
            return;
        }
        le6.f("generateNewId() must be called before retrieving ids.");
    }

    public bo6(int i, int i2) {
        this(Integer.MIN_VALUE, i, i2);
    }
}
