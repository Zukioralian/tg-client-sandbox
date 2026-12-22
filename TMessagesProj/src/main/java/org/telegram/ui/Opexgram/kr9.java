package org.telegram.ui.Opexgram;
import java.util.Iterator;

public final class kr9 extends pm9 {
    public final transient bs9 h;
    public final transient tr9 l;

    public kr9(bs9 bs9Var, tr9 tr9Var) {
        super((byte) 2);
        this.h = bs9Var;
        this.l = tr9Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.h.get(obj) != null;
    }

    @Override // mi7
    public final int g(Object[] objArr) {
        return this.l.g(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.l.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        this.h.getClass();
        return 1;
    }
}
