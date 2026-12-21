package org.telegram.ui.Opexgram;

public final class sr9 extends kp9 {
    public static final sr9 n = new sr9(0, new Object[0]);
    public final transient Object[] h;
    public final transient int l;

    public sr9(int i, Object[] objArr) {
        super((byte) 3);
        this.h = objArr;
        this.l = i;
    }

    @Override // kp9, mi7
    public final int g(Object[] objArr) {
        Object[] objArr2 = this.h;
        int i = this.l;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // java.util.List
    public final Object get(int i) {
        z89.a(i, this.l);
        Object obj = this.h[i];
        obj.getClass();
        return obj;
    }

    @Override // mi7
    public final int i() {
        return this.l;
    }

    @Override // mi7
    public final int j() {
        return 0;
    }

    @Override // mi7
    public final Object[] k() {
        return this.h;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.l;
    }
}
