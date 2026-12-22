package org.telegram.ui.Opexgram;
import java.util.List;
import java.util.ListIterator;

public final class yf7 extends z1 implements ListIterator {
    public final /* synthetic */ i2 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yf7(i2 i2Var, int i) {
        super(i2Var, ((List) i2Var.c).listIterator(i), (byte) 0);
        this.e = i2Var;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        i2 i2Var = this.e;
        boolean isEmpty = i2Var.isEmpty();
        b();
        ((ListIterator) this.b).add(obj);
        ((yg7) i2Var.h).d++;
        if (isEmpty) {
            i2Var.k();
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        b();
        return ((ListIterator) this.b).hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        b();
        return ((ListIterator) this.b).nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        b();
        return ((ListIterator) this.b).previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        b();
        return ((ListIterator) this.b).previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        b();
        ((ListIterator) this.b).set(obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yf7(i2 i2Var) {
        super(i2Var, (byte) 0);
        this.e = i2Var;
    }
}
