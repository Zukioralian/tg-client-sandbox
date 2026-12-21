package org.telegram.ui.Opexgram;
import java.util.Iterator;
import java.util.NoSuchElementException;

public final class yq5 implements Iterator, j21 {
    public byte a;
    public Object b;
    public j21 c;

    public final RuntimeException a() {
        byte b = this.a;
        if (b == 4) {
            return new NoSuchElementException();
        }
        if (b == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + ((int) this.a));
    }

    public final void c(Object obj, le5 le5Var) {
        this.b = obj;
        this.a = (byte) 3;
        this.c = le5Var;
    }

    @Override // j21
    public final t21 getContext() {
        return zo1.a;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b;
        while (true) {
            b = this.a;
            if (b != 0) {
                break;
            }
            this.a = (byte) 5;
            j21 j21Var = this.c;
            j21Var.getClass();
            this.c = null;
            j21Var.resumeWith(kr6.a);
        }
        if (b == 1) {
            throw null;
        }
        if (b == 2 || b == 3) {
            return true;
        }
        if (b == 4) {
            return false;
        }
        throw a();
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.a;
        if (b == 0 || b == 1) {
            if (hasNext()) {
                return next();
            }
            bq2.h();
            return null;
        }
        if (b == 2) {
            this.a = (byte) 1;
            throw null;
        }
        if (b != 3) {
            throw a();
        }
        this.a = (byte) 0;
        Object obj = this.b;
        this.b = null;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // j21
    public final void resumeWith(Object obj) {
        a09.b(obj);
        this.a = (byte) 4;
    }
}
