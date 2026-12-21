package org.telegram.ui.Opexgram;
import java.util.List;
import java.util.RandomAccess;

public final class u1 extends v1 implements RandomAccess {
    public final v1 a;
    public final int b;
    public final int c;

    public u1(v1 v1Var, int i, int i2) {
        this.a = v1Var;
        this.b = i;
        zt7.a(i, i2, v1Var.g());
        this.c = i2 - i;
    }

    @Override // v1
    public final int g() {
        return this.c;
    }

    @Override // java.util.List
    public final Object get(int i) {
        int i2 = this.c;
        if (i < 0 || i >= i2) {
            cn1.h(yz4.h(i, i2, "index: ", ", size: "));
            return null;
        }
        return this.a.get(this.b + i);
    }

    @Override // v1, java.util.List
    public final List subList(int i, int i2) {
        zt7.a(i, i2, this.c);
        int i3 = this.b;
        return new u1(this.a, i + i3, i3 + i2);
    }
}
