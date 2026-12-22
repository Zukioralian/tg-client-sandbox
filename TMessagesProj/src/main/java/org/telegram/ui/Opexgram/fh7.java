package org.telegram.ui.Opexgram;
import java.util.Objects;

public final class fh7 extends pg7 {
    public static final fh7 r = new fh7(0, new Object[0]);
    public final transient Object[] n;
    public final transient int p;

    public fh7(int i, Object[] objArr) {
        super((byte) 3);
        this.n = objArr;
        this.p = i;
    }

    @Override // java.util.List
    public final Object get(int i) {
        aa9.a(i, this.p);
        Object obj = this.n[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // w87
    public final Object[] r() {
        return this.n;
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
    public final int t() {
        return this.p;
    }

    @Override // pg7, w87
    public final int w(Object[] objArr) {
        Object[] objArr2 = this.n;
        int i = this.p;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }
}
