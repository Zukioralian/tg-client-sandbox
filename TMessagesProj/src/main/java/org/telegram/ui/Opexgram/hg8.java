package org.telegram.ui.Opexgram;
import java.util.Iterator;

public final class hg8 extends ke8 {
    public final transient tg8 p;
    public final transient ng8 r;

    public hg8(tg8 tg8Var, ng8 ng8Var) {
        super((byte) 5);
        this.p = tg8Var;
        this.r = ng8Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.p.get(obj) != null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.r.listIterator(0);
    }

    @Override // w87
    public final int p(Object[] objArr) {
        return this.r.p(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.p.h;
    }
}
