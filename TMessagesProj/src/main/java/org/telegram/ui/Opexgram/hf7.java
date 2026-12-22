package org.telegram.ui.Opexgram;
import java.util.Iterator;

public final class hf7 extends jr9 {
    public final transient sf7 h;
    public final transient jf7 l;

    public hf7(sf7 sf7Var, jf7 jf7Var) {
        super((byte) 3);
        this.h = sf7Var;
        this.l = jf7Var;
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
