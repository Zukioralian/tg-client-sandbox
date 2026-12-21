package org.telegram.ui.Opexgram;
import java.util.List;
import java.util.ListIterator;

public final class h2 extends z1 implements ListIterator {
    public final /* synthetic */ i2 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h2(i2 i2Var, int i) {
        super(i2Var, ((List) i2Var.c).listIterator(i));
        this.e = i2Var;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        i2 i2Var = this.e;
        boolean isEmpty = i2Var.isEmpty();
        c().add(obj);
        ((sx3) i2Var.h).f++;
        if (isEmpty) {
            i2Var.g();
        }
    }

    public final ListIterator c() {
        a();
        return (ListIterator) this.b;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return c().hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return c().nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return c().previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return c().previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        c().set(obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h2(i2 i2Var) {
        super(i2Var);
        this.e = i2Var;
    }
}
