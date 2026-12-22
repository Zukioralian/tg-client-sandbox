package org.telegram.ui.Opexgram;

public final class l18 extends f18 {
    public static final l18 e = new l18(0, new Object[0]);
    public final transient Object[] c;
    public final transient int d;

    public l18(int i, Object[] objArr) {
        this.c = objArr;
        this.d = i;
    }

    @Override // f18, s08
    public final int g(Object[] objArr) {
        Object[] objArr2 = this.c;
        int i = this.d;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // java.util.List
    public final Object get(int i) {
        c79.a(i, this.d);
        Object obj = this.c[i];
        obj.getClass();
        return obj;
    }

    @Override // s08
    public final int i() {
        return this.d;
    }

    @Override // s08
    public final boolean k() {
        return false;
    }

    @Override // s08
    public final Object[] l() {
        return this.c;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
