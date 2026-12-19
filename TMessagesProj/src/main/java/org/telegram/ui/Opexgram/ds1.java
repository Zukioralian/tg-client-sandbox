package org.telegram.ui.Opexgram;

public final class ds1 {
    public boolean a;
    public ix4 b;
    public int c;
    public boolean d;
    public byte e;

    public ds1(ix4 ix4Var) {
        this.b = ix4Var;
    }

    public final void a(int i) {
        this.a |= i > 0;
        this.c += i;
    }
}
