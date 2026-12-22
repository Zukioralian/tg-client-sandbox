package org.telegram.ui.Opexgram;
import java.util.Iterator;

public final class pw7 extends as7 {
    public final transient Object p;

    public pw7(Object obj) {
        super((byte) 4);
        this.p = obj;
    }

    @Override // as7
    public final lr7 A() {
        Object[] objArr = {this.p};
        for (int i = 0; i < 1; i++) {
            qp7 qp7Var = lr7.l;
            if (objArr[i] == null) {
                f67.j(rq5.o(i, "at index "));
                return null;
            }
        }
        return lr7.A(1, objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.p.equals(obj);
    }

    @Override // as7, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.p.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return new ut7(this.p);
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

    @Override // w87
    public final tr6 u() {
        return new ut7(this.p);
    }
}
