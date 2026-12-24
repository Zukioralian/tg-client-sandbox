package org.telegram.ui.Opexgram;
import java.util.Iterator;

public final class vr7 extends kp7 {
    public final transient es7 c;
    public final transient yr7 d;

    public vr7(es7 es7Var, yr7 yr7Var) {
        this.c = es7Var;
        this.d = yr7Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.c.get(obj) != null;
    }

    @Override // zn7
    public final int g(Object[] objArr) {
        return this.d.g(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.d.listIterator(0);
    }

    @Override // kp7, zn7
    public final qo7 k() {
        return this.d;
    }

    @Override // zn7
    public final boolean l() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.c.h;
    }
}
