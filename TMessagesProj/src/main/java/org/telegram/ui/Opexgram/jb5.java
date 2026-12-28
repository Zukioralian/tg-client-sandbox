package org.telegram.ui.Opexgram;

public final class jb5 extends ek2 {
    public final transient wj2 d;
    public final transient kb5 e;

    public jb5(wj2 wj2Var, kb5 kb5Var) {
        this.d = wj2Var;
        this.e = kb5Var;
    }

    @Override // mj2, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.d.get(obj) != null;
    }

    @Override // ek2, mj2
    public final sj2 g() {
        return this.e;
    }

    @Override // mj2
    public final int i(int i, Object[] objArr) {
        return this.e.i(i, objArr);
    }

    @Override // mj2
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final tr6 iterator() {
        return n();
    }

    @Override
    public final tr6 n() {
        return this.e.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.d.size();
    }
}
