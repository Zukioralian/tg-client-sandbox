package org.telegram.ui.Opexgram;
import java.util.Iterator;

public final class sn7 extends kk7 {
    public final transient yn7 h;
    public final transient vn7 l;

    public sn7(yn7 yn7Var, vn7 vn7Var) {
        super((byte) 0);
        this.h = yn7Var;
        this.l = vn7Var;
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
