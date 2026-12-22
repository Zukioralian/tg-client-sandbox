package org.telegram.ui.Opexgram;
import java.util.Objects;

public final class bv7 extends lr7 {
    public static final bv7 r = new bv7(0, new Object[0]);
    public final transient Object[] n;
    public final transient int p;

    public bv7(int i, Object[] objArr) {
        super((byte) 4);
        this.n = objArr;
        this.p = i;
    }

    @Override // java.util.List
    public final Object get(int i) {
        d59.a(i, this.p);
        Object obj = this.n[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // lr7, w87
    public final int p(Object[] objArr) {
        Object[] objArr2 = this.n;
        int i = this.p;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // w87
    public final int q() {
        return this.p;
    }

    @Override // w87
    public final int s() {
        return 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.p;
    }

    @Override // w87
    public final Object[] v() {
        return this.n;
    }
}
