package org.telegram.ui.Opexgram;
import java.util.Iterator;

public final class lh8 extends ke8 {
    public final transient Object p;

    public lh8(Object obj) {
        super((byte) 5);
        this.p = obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.p.equals(obj);
    }

    @Override // ke8, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.p.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return new pe8(this.p);
    }

    @Override // w87
    public final int p(Object[] objArr) {
        objArr[0] = this.p;
        return 1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return x93.j("[", this.p.toString(), "]");
    }
}
