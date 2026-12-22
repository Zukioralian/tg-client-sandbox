package org.telegram.ui.Opexgram;

public final class ut7 extends tr6 {
    public static final Object c = new Object();
    public Object b;

    public ut7(Object obj) {
        super((byte) 10);
        this.b = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b != c;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object obj = this.b;
        Object obj2 = c;
        if (obj != obj2) {
            this.b = obj2;
            return obj;
        }
        bq2.h();
        return null;
    }
}
