package org.telegram.ui.Opexgram;

public final class nb5 extends ek2 {
    public static final Object[] n;
    public static final nb5 p;
    public final transient Object[] d;
    public final transient int e;
    public final transient Object[] f;
    public final transient int h;
    public final transient int l;

    static {
        Object[] objArr = new Object[0];
        n = objArr;
        p = new nb5(0, 0, 0, objArr, objArr);
    }

    public nb5(int i, int i2, int i3, Object[] objArr, Object[] objArr2) {
        this.d = objArr;
        this.e = i;
        this.f = objArr2;
        this.h = i2;
        this.l = i3;
    }

    @Override // mj2, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj != null) {
            Object[] objArr = this.f;
            if (objArr.length != 0) {
                int b = yo8.b(obj);
                while (true) {
                    int i = b & this.h;
                    Object obj2 = objArr[i];
                    if (obj2 == null) {
                        return false;
                    }
                    if (obj2.equals(obj)) {
                        return true;
                    }
                    b = i + 1;
                }
            }
        }
        return false;
    }

    @Override // ek2, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.e;
    }

    @Override // mj2
    public final int i(int i, Object[] objArr) {
        Object[] objArr2 = this.d;
        int i2 = this.l;
        System.arraycopy(objArr2, 0, objArr, i, i2);
        return i + i2;
    }

    @Override // mj2
    public final Object[] j() {
        return this.d;
    }

    @Override // mj2
    public final int k() {
        return this.l;
    }

    @Override // mj2
    public final int l() {
        return 0;
    }

    @Override // mj2
    public final boolean m() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final tr6 iterator() {
        return n();
    }

    @Override
    public final tr6 n() {
        return g().listIterator(0);
    }

    @Override // ek2
    public final sj2 r() {
        return sj2.o(this.l, this.d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.l;
    }
}
