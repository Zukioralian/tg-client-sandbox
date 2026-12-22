package org.telegram.ui.Opexgram;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

public class tj2 extends vu implements Serializable {
    public final transient lb5 e;
    public final transient int f;

    public tj2(lb5 lb5Var, int i) {
        this.e = lb5Var;
        this.f = i;
    }

    @Override // n2
    public final boolean c(Object obj) {
        return obj != null && super.c(obj);
    }

    @Override // n2
    public final Collection e() {
        return new yj2(this);
    }

    @Override // n2
    public final Collection g() {
        return (mj2) super.g();
    }

    @Override // n2
    public final Iterator h() {
        return new xj2(this);
    }

    @Override // n2
    public final Collection i(Object obj) {
        sj2 sj2Var = (sj2) this.e.get(obj);
        if (sj2Var != null) {
            return sj2Var;
        }
        qj2 qj2Var = sj2.b;
        return gb5.e;
    }

    @Override // n2
    public final Set j() {
        lb5 lb5Var = this.e;
        ek2 ek2Var = lb5Var.b;
        if (ek2Var != null) {
            return ek2Var;
        }
        jb5 c = lb5Var.c();
        lb5Var.b = c;
        return c;
    }

    @Override // n2
    public final boolean k(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // n2
    public final int l() {
        return this.f;
    }

    @Override // n2
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public wj2 a() {
        return this.e;
    }
}
