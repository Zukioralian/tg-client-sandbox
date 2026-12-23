package org.telegram.ui.Opexgram;
import java.util.Set;

public final class ij2 extends gg {
    public ij2(int initialCapacity) {
        super(initialCapacity);
    }

    public final void A(Set set) {
        super.v(set);
    }

    @Override // gg
    public final wj2 d() {
        throw new UnsupportedOperationException("Not supported for bimaps");
    }

    @Override // gg
    public final gg u(Object obj, Object obj2) {
        super.u(obj, obj2);
        return this;
    }

    @Override // gg
    public final gg v(Set set) {
        super.v(set);
        return this;
    }

    public final fb5 y() {
        if (this.b == 0) {
            return fb5.n;
        }
        return new fb5(this.b, (Object[]) this.c);
    }

    public final void z(bm6 bm6Var, String str) {
        super.u(bm6Var, str);
    }
}
