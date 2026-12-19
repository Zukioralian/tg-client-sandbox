package org.telegram.ui.Opexgram;
import java.util.Objects;

public final class gb5 extends sj2 {
    public static final gb5 e = new gb5(0, new Object[0]);
    public final transient Object[] c;
    public final transient int d;

    public gb5(int i, Object[] objArr) {
        this.c = objArr;
        this.d = i;
    }

    @Override // java.util.List
    public final Object get(int i) {
        wy8.j(i, this.d);
        Object obj = this.c[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // sj2, mj2
    public final int i(int i, Object[] objArr) {
        Object[] objArr2 = this.c;
        int i2 = this.d;
        System.arraycopy(objArr2, 0, objArr, i, i2);
        return i + i2;
    }

    @Override // mj2
    public final Object[] j() {
        return this.c;
    }

    @Override // mj2
    public final int k() {
        return this.d;
    }

    @Override // mj2
    public final int l() {
        return 0;
    }

    @Override // mj2
    public final boolean m() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
