package org.telegram.ui.Opexgram;
import java.util.Iterator;

public final class jp7 extends nm7 {
    public final transient tp7 h;
    public final transient np7 l;

    public jp7(tp7 tp7Var, np7 np7Var) {
        super((byte) 1);
        this.h = tp7Var;
        this.l = np7Var;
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
