package org.telegram.ui.Opexgram;
import java.util.Collections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

public final class m99 extends AbstractList implements y09, RandomAccess {
    public final k09 a;

    public m99(k09 k09Var) {
        this.a = k09Var;
    }

    @Override // y09
    public final Object d(int i) {
        return this.a.b.get(i);
    }

    @Override // y09
    public final void e(ms8 ms8Var) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        sl7 sl7Var = new sl7((byte) 3);
        sl7Var.b = this.a.iterator();
        return sl7Var;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        y88 y88Var = new y88((byte) 1);
        y88Var.b = this.a.listIterator(i);
        return y88Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.size();
    }

    @Override // y09
    public final List zzd() {
        return Collections.unmodifiableList(this.a.b);
    }

    @Override // y09
    public final y09 zze() {
        return this;
    }
}
