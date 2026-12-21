package org.telegram.ui.Opexgram;
import java.util.Objects;

public final class x63 extends f12 {
    public static final Object h = new Object();
    public final Object f;
    public final Object g;

    public x63(kg6 kg6Var, Object obj, Object obj2) {
        super(kg6Var);
        this.f = obj;
        this.g = obj2;
    }

    @Override // f12, kg6
    public final int b(Object obj) {
        Object obj2;
        if (h == obj && (obj2 = this.g) != null) {
            obj = obj2;
        }
        return this.e.b(obj);
    }

    @Override // f12, kg6
    public final hg6 f(int i, hg6 hg6Var, boolean z) {
        this.e.f(i, hg6Var, z);
        if (Objects.equals(hg6Var.b, this.g) && z) {
            hg6Var.b = h;
        }
        return hg6Var;
    }

    @Override // f12, kg6
    public final Object l(int i) {
        Object l = this.e.l(i);
        return Objects.equals(l, this.g) ? h : l;
    }

    @Override // f12, kg6
    public final jg6 m(int i, jg6 jg6Var, long j) {
        this.e.m(i, jg6Var, j);
        if (Objects.equals(jg6Var.a, this.f)) {
            jg6Var.a = jg6.p;
        }
        return jg6Var;
    }
}
