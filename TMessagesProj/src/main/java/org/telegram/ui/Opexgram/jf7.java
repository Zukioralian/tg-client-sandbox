package org.telegram.ui.Opexgram;

public final class jf7 extends kp9 {
    public final transient Object[] h;
    public final transient boolean l;
    public final transient boolean n;

    /* JADX WARN: Multi-variable type inference failed */
    public jf7(int i, Object[] objArr) {
        super((byte) 3);
        this.h = objArr;
        this.l = i != 0;
        this.n = true;
    }

    @Override // java.util.List
    public final Object get(int i) {
        z89.a(i, this.n ? 1 : 0);
        Object obj = this.h[(i << 1) + (this.l ? 1 : 0)];
        obj.getClass();
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n ? 1 : 0;
    }
}
