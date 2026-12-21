package org.telegram.ui.Opexgram;

public final class ly4 extends f12 {
    public final jg6 f;

    public ly4(kg6 kg6Var) {
        super(kg6Var);
        this.f = new jg6();
    }

    @Override // f12, kg6
    public final hg6 f(int i, hg6 hg6Var, boolean z) {
        kg6 kg6Var = this.e;
        hg6 f = kg6Var.f(i, hg6Var, z);
        if (!kg6Var.m(f.c, this.f, 0L).a()) {
            f.f = true;
            return f;
        }
        Object obj = hg6Var.a;
        Object obj2 = hg6Var.b;
        int i2 = hg6Var.c;
        long j = hg6Var.d;
        long j2 = hg6Var.e;
        t6 t6Var = t6.c;
        f.h(obj, obj2, i2, j, j2, true);
        return f;
    }
}
