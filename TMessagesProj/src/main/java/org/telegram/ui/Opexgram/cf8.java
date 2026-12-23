package org.telegram.ui.Opexgram;

public final class cf8 extends od8 {
    public static final cf8 r = new cf8(0, new Object[0]);
    public final transient Object[] n;
    public final transient int p;

    public cf8(int i, Object[] objArr) {
        super((byte) 5);
        this.n = objArr;
        this.p = i;
    }

    @Override
    public int g(Object[] values) {
        throw new AbstractMethodError();
    }

    @Override
    public Object[] k() {
        throw new AbstractMethodError();
    }

    @Override
    public int l(Object[] values) {
        throw new AbstractMethodError();
    }

    @Override
    public int m() {
        throw new AbstractMethodError();
    }

    @Override
    public Object[] o() {
        throw new AbstractMethodError();
    }

    @Override
    public tr6 u() {
        throw new AbstractMethodError();
    }

    @Override
    public int w(Object[] values) {
        throw new AbstractMethodError();
    }

    @Override // java.util.List
    public final Object get(int i) {
        o79.a(i, this.p);
        Object obj = this.n[i];
        obj.getClass();
        return obj;
    }

    @Override // od8, w87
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
    public final Object[] x() {
        return this.n;
    }
}
