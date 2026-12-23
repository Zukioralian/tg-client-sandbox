package org.telegram.ui.Opexgram;
import java.util.Objects;

public final class dk2 extends kj2 {
    public dk2(int initialCapacity) {
        super(initialCapacity);
    }

    @Override // lj2
    public final /* bridge */ /* synthetic */ lj2 a(Object obj) {
        f(obj);
        return this;
    }

    public final void f(Object obj) {
        obj.getClass();
        c(obj);
    }

    public final ek2 g() {
        int i = this.b;
        if (i == 0) {
            int i2 = ek2.c;
            return nb5.p;
        }
        Object[] objArr = this.a;
        if (i != 1) {
            ek2 p = ek2.p(i, objArr);
            this.b = p.size();
            this.c = true;
            return p;
        }
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        int i3 = ek2.c;
        return new cw5(obj);
    }
}
