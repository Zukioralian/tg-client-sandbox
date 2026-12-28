package org.telegram.ui.Opexgram;

public final class cw5 extends ek2 {
    public final transient Object d;

    public cw5(Object obj) {
        obj.getClass();
        this.d = obj;
    }

    @Override // mj2, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.d.equals(obj);
    }

    @Override // ek2, mj2
    public final sj2 g() {
        return sj2.u(this.d);
    }

    @Override // ek2, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.d.hashCode();
    }

    @Override // mj2
    public final int i(int i, Object[] objArr) {
        objArr[i] = this.d;
        return i + 1;
    }

    @Override // mj2
    public final boolean m() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final tr6 iterator() {
        return n();
    }

    @Override
    public final tr6 n() {
        return new rn2(this.d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return "[" + this.d.toString() + ']';
    }
}
