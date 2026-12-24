package org.telegram.ui.Opexgram;

public final class ng8 extends od8 {
    public final transient Object[] n;
    public final transient boolean p;
    public final transient int r;

    /* JADX WARN: Multi-variable type inference failed */
    public ng8(int i, int i2, Object[] objArr) {
        super((byte) 5);
        this.n = objArr;
        this.p = i != 0;
        this.r = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        o79.a(i, this.r);
        Object obj = this.n[(i << 1) + (this.p ? 1 : 0)];
        obj.getClass();
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.r;
    }

    @Override
    public final int w(Object[] objArr) {
        throw new AbstractMethodError();
    }
}
