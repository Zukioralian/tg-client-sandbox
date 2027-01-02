package org.telegram.ui.Opexgram;

public final class kz0 extends l40 {
    public final j40 x;

    public kz0(int i, j40 j40Var) {
        super(i);
        this.x = j40Var;
        if (j40Var != j40.a) {
            if (i >= 1) {
                return;
            }
            eu4.g(nv1.j(i, "Buffered channel capacity must be at least 1, but ", " was specified"));
            throw null;
        }
        throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + ga5.a(l40.class).b() + " instead").toString());
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x00b2, code lost:

        return r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object G(Object obj, boolean z) {
        j40 j40Var = this.x;
        j40 j40Var2 = j40.c;
        kr6 kr6Var = kr6.a;
        if (j40Var == j40Var2) {
            Object d = super.d(obj);
            return (!(d instanceof td0) || (d instanceof sd0)) ? d : kr6Var;
        }
        Object obj2 = n40.d;
        ud0 ud0Var = (ud0) ak.a.getObjectVolatile(this, l40.v);
        while (true) {
            long andIncrement = l40.b.getAndIncrement(this);
            long j = 1152921504606846975L & andIncrement;
            boolean r = r(andIncrement, false);
            int i = n40.b;
            long j2 = i;
            long j3 = j / j2;
            int i2 = (int) (j % j2);
            if (ud0Var.d != j3) {
                ud0 i3 = i(j3, ud0Var);
                if (i3 != null) {
                    ud0Var = i3;
                } else if (r) {
                    return new sd0(n());
                }
            }
            int D = D(ud0Var, i2, obj, j, obj2, r);
            if (D == 0) {
                ud0Var.b();
                return kr6Var;
            }
            if (D == 1) {
                break;
            }
            if (D != 2) {
                if (D == 3) {
                    le6.f("unexpected");
                    return null;
                }
                if (D == 4) {
                    if (j < m()) {
                        ud0Var.b();
                    }
                    return new sd0(n());
                }
                if (D == 5) {
                    ud0Var.b();
                }
            } else {
                if (r) {
                    ud0Var.i();
                    return new sd0(n());
                }
                e07 e07Var = obj2 instanceof e07 ? (e07) obj2 : null;
                if (e07Var != null) {
                    e07Var.a(ud0Var, i2 + i);
                }
                f((ud0Var.d * j2) + i2);
            }
        }

        return null;
}

    @Override // l40, jo5
    public final Object a(j21 j21Var, Object obj) {
        try {
        if (G(obj, true) instanceof sd0) {
            throw n();
        }
        return kr6.a;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // l40, jo5
    public final Object d(Object obj) {
        return G(obj, false);
    }

    @Override // l40
    public final boolean u() {
        return this.x == j40.b;
    }
}
