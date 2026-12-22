package org.telegram.ui.Opexgram;
import java.util.Iterator;

public final class zg8 extends ke8 {
    public static final Object[] w;
    public static final zg8 x;
    public final transient Object[] p;
    public final transient int r;
    public final transient Object[] s;
    public final transient int t;
    public final transient int v;

    static {
        Object[] objArr = new Object[0];
        w = objArr;
        x = new zg8(0, 0, 0, objArr, objArr);
    }

    public zg8(int i, int i2, int i3, Object[] objArr, Object[] objArr2) {
        super((byte) 5);
        this.p = objArr;
        this.r = i;
        this.s = objArr2;
        this.t = i2;
        this.v = i3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj != null) {
            Object[] objArr = this.s;
            if (objArr.length != 0) {
                int a = z79.a(obj.hashCode());
                while (true) {
                    int i = a & this.t;
                    Object obj2 = objArr[i];
                    if (obj2 == null) {
                        return false;
                    }
                    if (obj2.equals(obj)) {
                        return true;
                    }
                    a = i + 1;
                }
            }
        }
        return false;
    }

    @Override // ke8, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.r;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        od8 od8Var = this.l;
        if (od8Var == null) {
            od8Var = od8.z(this.v, this.p);
            this.l = od8Var;
        }
        return od8Var.listIterator(0);
    }

    @Override // w87
    public final int p(Object[] objArr) {
        Object[] objArr2 = this.p;
        int i = this.v;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // w87
    public final int q() {
        return this.v;
    }

    @Override // w87
    public final int s() {
        return 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.v;
    }

    @Override // w87
    public final Object[] x() {
        return this.p;
    }
}
