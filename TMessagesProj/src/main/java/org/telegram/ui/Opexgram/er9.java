package org.telegram.ui.Opexgram;
import java.util.Collections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

public final class er9 extends AbstractList implements RandomAccess, tp9 {
    public final rp9 a;

    public er9(rp9 rp9Var) {
        this.a = rp9Var;
    }

    @Override // tp9
    public final Object b(int i) {
        return this.a.b.get(i);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        return this.a.get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new sl7(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        return new y88(this, i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.b.size();
    }

    @Override // tp9
    public final List zzh() {
        return Collections.unmodifiableList(this.a.b);
    }

    @Override // tp9
    public final tp9 zzd() {
        return this;
    }
}
