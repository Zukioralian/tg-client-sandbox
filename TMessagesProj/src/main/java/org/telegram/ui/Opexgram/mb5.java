package org.telegram.ui.Opexgram;

public final class mb5 extends ck2 {
    public static final mb5 l;
    public final transient i44 e;
    public final transient int f;
    public transient bk2 h;

    static {
        i44 i44Var = new i44();
        i44Var.d(3);
        l = new mb5(i44Var);
    }

    public mb5(i44 i44Var) {
        this.e = i44Var;
        long j = 0;
        int i = 0;
        while (true) {
            int i2 = i44Var.c;
            if (i >= i2) {
                this.f = wr8.d(j);
                return;
            } else {
                wy8.j(i, i2);
                j += i44Var.b[i];
                i++;
            }
        }
    }

    @Override // mj2
    public final boolean m() {
        throw null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f;
    }
}
