package org.telegram.ui.Opexgram;
import java.util.Iterator;
import java.util.ListIterator;

public final class rj2 extends sj2 {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ sj2 e;

    public rj2(sj2 sj2Var, int i, int i2) {
        this.e = sj2Var;
        this.c = i;
        this.d = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        wy8.j(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // sj2, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // mj2
    public final Object[] j() {
        return this.e.j();
    }

    @Override // mj2
    public final int k() {
        return this.e.l() + this.c + this.d;
    }

    @Override // mj2
    public final int l() {
        return this.e.l() + this.c;
    }

    @Override // sj2, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // mj2
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }

    @Override // sj2, java.util.List
    /* renamed from: x */
    public final sj2 subList(int i, int i2) {
        wy8.n(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // sj2, java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int i) {
        return listIterator(i);
    }
}
