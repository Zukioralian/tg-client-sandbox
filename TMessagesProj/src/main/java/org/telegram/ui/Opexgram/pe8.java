package org.telegram.ui.Opexgram;

public final class pe8 extends tr6 {
    public boolean b;
    public final /* synthetic */ Object c;

    public pe8(Object obj) {
        super((byte) 12);
        this.c = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.b;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.b) {
            bq2.h();
            return null;
        }
        this.b = true;
        return this.c;
    }
}
