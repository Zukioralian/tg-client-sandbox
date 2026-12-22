package org.telegram.ui.Opexgram;
import java.util.ListIterator;

public final class vf7 extends tr6 implements ListIterator {
    public final int b;
    public int c;
    public final pg7 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vf7(pg7 pg7Var, int i) {
        super((byte) 5);
        int size = pg7Var.size();
        if (i < 0 || i > size) {
            cn1.h(aa9.c(i, size, "index"));
            throw null;
        }
        this.b = size;
        this.c = i;
        this.d = pg7Var;
    }

    public final Object a(int i) {
        return this.d.get(i);
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.c < this.b;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.c > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            bq2.h();
            return null;
        }
        int i = this.c;
        this.c = i + 1;
        return a(i);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.c;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            bq2.h();
            return null;
        }
        int i = this.c - 1;
        this.c = i;
        return a(i);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.c - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
