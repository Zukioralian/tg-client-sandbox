package org.telegram.ui.Opexgram;
import java.util.Objects;

public final class hi7 extends fg7 {
    public final transient Object[] n;
    public final transient boolean p;
    public final transient int r;

    /* JADX WARN: Multi-variable type inference failed */
    public hi7(int i, int i2, Object[] objArr) {
        super((byte) 2);
        this.n = objArr;
        this.p = i;
        this.r = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        ha9.a(i, this.r);
        Object obj = this.n[(i << 1) + (this.p ? 1 : 0)];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.r;
    }
}
