package org.telegram.ui.Opexgram;
import java.util.Objects;

public final class yr7 extends qo7 {
    public final transient Object[] c;
    public final transient boolean d;
    public final transient int e;

    /* JADX WARN: Multi-variable type inference failed */
    public yr7(int i, int i2, Object[] objArr) {
        this.c = objArr;
        this.d = i != 0;
        this.e = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        x49.a(i, this.e);
        Object obj = this.c[(i << 1) + (this.d ? 1 : 0)];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // zn7
    public final boolean l() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.e;
    }
}
