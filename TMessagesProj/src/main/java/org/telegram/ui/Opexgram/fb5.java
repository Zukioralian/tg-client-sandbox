package org.telegram.ui.Opexgram;

public final class fb5 extends jj2 {
    public static final fb5 n = new fb5();
    public final transient Object d;
    public final transient Object[] e;
    public final transient boolean f;
    public final transient int h;
    public final transient fb5 l;

    public fb5(int i, Object[] objArr) {
        this.e = objArr;
        this.h = i;
        this.f = false;
        int o = i >= 2 ? ek2.o(i) : 0;
        Object g = lb5.g(objArr, i, o, 0);
        if (g instanceof Object[]) {
            throw ((vj2) ((Object[]) g)[2]).a();
        }
        this.d = g;
        Object g2 = lb5.g(objArr, i, o, 1);
        if (g2 instanceof Object[]) {
            throw ((vj2) ((Object[]) g2)[2]).a();
        }
        this.l = new fb5(g2, objArr, i, this);
    }

    @Override // wj2
    public final ib5 b() {
        boolean z = this.f;
        return new ib5(this, this.e, z ? 1 : 0, this.h);
    }

    @Override // wj2
    public final jb5 c() {
        boolean z = this.f;
        return new jb5(this, new kb5(z ? 1 : 0, this.h, this.e));
    }

    @Override // wj2, java.util.Map
    public final Object get(Object obj) {
        Object h = lb5.h(this.d, this.e, this.h, this.f ? 1 : 0, obj);
        if (h == null) {
            return null;
        }
        return h;
    }

    @Override // java.util.Map
    public final int size() {
        return this.h;
    }

    public fb5() {
        this.d = null;
        this.e = new Object[0];
        this.f = false;
        this.h = 0;
        this.l = this;
    }

    public fb5(Object obj, Object[] objArr, int i, fb5 fb5Var) {
        this.d = obj;
        this.e = objArr;
        this.f = true;
        this.h = i;
        this.l = fb5Var;
    }
}
