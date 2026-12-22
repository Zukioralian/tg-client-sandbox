package org.telegram.ui.Opexgram;
import java.util.Iterator;

public final class di7 extends gh7 {
    public final transient ki7 n;
    public final transient hi7 p;

    public di7(ki7 ki7Var, hi7 hi7Var) {
        super((byte) 2);
        this.n = ki7Var;
        this.p = hi7Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.n.get(obj) != null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.p.listIterator(0);
    }

    @Override // w87
    public final int p(Object[] objArr) {
        return this.p.p(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.n.h;
    }
}
