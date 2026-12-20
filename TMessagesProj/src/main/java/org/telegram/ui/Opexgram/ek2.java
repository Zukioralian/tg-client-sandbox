package org.telegram.ui.Opexgram;
import java.util.Objects;
import java.util.Arrays;
import java.util.Collection;
import java.util.Set;
import java.util.SortedSet;

public abstract class ek2 extends mj2 implements Set, java.util.Set {
    public static final /* synthetic */ int c = 0;
    public transient sj2 b;

    public static int o(int i) {
        int max = Math.max(i, 2);
        if (max >= 751619276) {
            wy8.f("collection too large", max < 1073741824);
            return 1073741824;
        }
        int highestOneBit = Integer.highestOneBit(max - 1) << 1;
        while (highestOneBit * 0.7d < max) {
            highestOneBit <<= 1;
        }
        return highestOneBit;
    }

    public static ek2 p(int i, Object... objArr) {
        if (i == 0) {
            return nb5.p;
        }
        if (i == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return new cw5(obj);
        }
        int o = o(i);
        Object[] objArr2 = new Object[o];
        int i2 = o - 1;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            Object obj2 = objArr[i5];
            if (obj2 == null) {
                f67.j(rq5.o(i5, "at index "));
                return null;
            }
            int hashCode = obj2.hashCode();
            int a = yo8.a(hashCode);
            while (true) {
                int i6 = a & i2;
                Object obj3 = objArr2[i6];
                if (obj3 == null) {
                    objArr[i4] = obj2;
                    objArr2[i6] = obj2;
                    i3 += hashCode;
                    i4++;
                    break;
                }
                if (obj3.equals(obj2)) {
                    break;
                }
                a++;
            }
        }
        Arrays.fill(objArr, i4, i, (Object) null);
        if (i4 == 1) {
            Object obj4 = objArr[0];
            Objects.requireNonNull(obj4);
            return new cw5(obj4);
        }
        if (o(i4) < o / 2) {
            return p(i4, objArr);
        }
        int length = objArr.length;
        if (i4 < (length >> 1) + (length >> 2)) {
            objArr = Arrays.copyOf(objArr, i4);
        }
        return new nb5(i3, i2, i4, objArr, objArr2);
    }

    public static ek2 q(Collection collection) {
        if ((collection instanceof ek2) && !(collection instanceof SortedSet)) {
            ek2 ek2Var = (ek2) collection;
            if (!ek2Var.m()) {
                return ek2Var;
            }
        }
        Object[] array = collection.toArray();
        return p(array.length, array);
    }

    public static ek2 s(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object... objArr) {
        wy8.f("the total number of elements must fit in an int", objArr.length <= 2147483641);
        int length = objArr.length + 6;
        Object[] objArr2 = new Object[length];
        objArr2[0] = obj;
        objArr2[1] = obj2;
        objArr2[2] = obj3;
        objArr2[3] = obj4;
        objArr2[4] = obj5;
        objArr2[5] = obj6;
        System.arraycopy(objArr, 0, objArr2, 6, objArr.length);
        return p(length, objArr2);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof ek2) && (this instanceof nb5) && (((ek2) obj) instanceof nb5) && ((nb5) this).e != obj.hashCode()) {
            return false;
        }
        return r09.a(this, obj);
    }

    @Override // mj2
    public sj2 g() {
        sj2 sj2Var = this.b;
        if (sj2Var != null) {
            return sj2Var;
        }
        sj2 r = r();
        this.b = r;
        return r;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return r09.c(this);
    }

    public sj2 r() {
        Object[] array = toArray(mj2.a);
        qj2 qj2Var = sj2.b;
        return sj2.o(array.length, array);
    }
}
