package org.telegram.ui.Opexgram;
import java.util.Objects;

public final class br7 extends qo7 {
    public static final br7 e = new br7(0, new Object[0]);
    public final transient Object[] c;
    public final transient int d;

    public br7(int i, Object[] objArr) {
        this.c = objArr;
        this.d = i;
    }

    @Override // qo7, zn7
    public final int g(Object[] objArr) {
        Object[] objArr2 = this.c;
        int i = this.d;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // java.util.List
    public final Object get(int i) {
        x49.a(i, this.d);
        Object obj = this.c[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // zn7
    public final int i() {
        return this.d;
    }

    @Override // zn7
    public final int j() {
        return 0;
    }

    @Override // zn7
    public final boolean l() {
        return false;
    }

    @Override // zn7
    public final Object[] m() {
        return this.c;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
