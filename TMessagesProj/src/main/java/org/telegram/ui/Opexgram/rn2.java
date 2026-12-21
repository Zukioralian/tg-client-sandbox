package org.telegram.ui.Opexgram;

public final class rn2 extends tr6 {
    public final Object b;
    public boolean c;

    public rn2(Object obj) {
        super((byte) 0);
        this.b = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.c;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.c) {
            bq2.h();
            return null;
        }
        this.c = true;
        return this.b;
    }
}
