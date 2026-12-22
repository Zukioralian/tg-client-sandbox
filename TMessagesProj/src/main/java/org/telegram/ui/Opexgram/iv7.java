package org.telegram.ui.Opexgram;
import java.util.Iterator;

public final class iv7 extends as7 {
    public static final Object[] w;
    public static final iv7 x;
    public final transient Object[] p;
    public final transient int r;
    public final transient Object[] s;
    public final transient int t;
    public final transient int v;

    static {
        Object[] objArr = new Object[0];
        w = objArr;
        x = new iv7(0, 0, 0, objArr, objArr);
    }

    public iv7(int i, int i2, int i3, Object[] objArr, Object[] objArr2) {
        super((byte) 4);
        this.p = objArr;
        this.r = i;
        this.s = objArr2;
        this.t = i2;
        this.v = i3;
    }

    @Override // as7
    public final lr7 B() {
        return lr7.A(this.v, this.p);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj == null) {
            return false;
        }
        Object[] objArr = this.s;
        if (objArr.length == 0) {
            return false;
        }
        int rotateLeft = (int) (Integer.rotateLeft((int) (obj.hashCode() * (-862048943)), 15) * 461845907);
        while (true) {
            int i = rotateLeft & this.t;
            Object obj2 = objArr[i];
            if (obj2 == null) {
                return false;
            }
            if (obj2.equals(obj)) {
                return true;
            }
            rotateLeft = i + 1;
        }
    }

    @Override // as7, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.r;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return A().listIterator(0);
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
    public final tr6 u() {
        return A().listIterator(0);
    }

    @Override // w87
    public final Object[] v() {
        return this.p;
    }
}
