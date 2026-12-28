package org.telegram.ui.Opexgram;
import java.util.Collection;
import java.util.Arrays;

public abstract class ck2 extends mj2 implements Collection {
    public static final /* synthetic */ int d = 0;
    public transient gb5 b;
    public transient ek2 c;

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ck2)) {
            return false;
        }
        ck2 ck2Var = (ck2) obj;
        mb5 mb5Var = (mb5) this;
        if (mb5Var.size() != ck2Var.size() || o().size() != ck2Var.o().size()) {
            return false;
        }
        for (Object o : ck2Var.o()) {
            h44 h44Var = (h44) o;
            if (mb5Var.e.b(h44Var.a) != h44Var.a()) {
                return false;
            }
        }
        return true;
    }

    @Override // mj2
    public final sj2 g() {
        gb5 gb5Var = this.b;
        if (gb5Var != null) {
            return gb5Var;
        }
        sj2 g = super.g();
        this.b = (gb5) g;
        return g;
    }

    @Override // java.util.Collection
    public final int hashCode() {
        return r09.c(o());
    }

    @Override // mj2
    public final int i(int i, Object[] objArr) {
        java.util.Iterator it = o().iterator();
        while (it.hasNext()) {
            h44 h44Var = (h44) it.next();
            Arrays.fill(objArr, i, h44Var.a() + i, h44Var.a);
            i += h44Var.a();
        }
        return i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final tr6 iterator() {
        return n();
    }

    @Override
    public final tr6 n() {
        return new zj2(o().n());
    }

    public final ek2 o() {
        ek2 ek2Var = this.c;
        if (ek2Var == null) {
            ek2Var = isEmpty() ? nb5.p : new bk2(this, (byte) 0);
            this.c = ek2Var;
        }
        return ek2Var;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return o().toString();
    }
}
