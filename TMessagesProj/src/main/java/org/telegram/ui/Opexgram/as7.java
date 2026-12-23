package org.telegram.ui.Opexgram;
import java.util.Objects;
import java.util.Arrays;
import java.util.Set;

public abstract class as7 extends w87 implements Set {

    public as7(byte discriminator) {
        super(discriminator);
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

    public static final /* synthetic */ int n = 0;
    public transient lr7 l;

    public static as7 y(int i, Object... objArr) {
        if (i == 0) {
            return iv7.x;
        }
        if (i == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return new pw7(obj);
        }
        int z = z(i);
        Object[] objArr2 = new Object[z];
        int i2 = z - 1;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            Object obj2 = objArr[i5];
            if (obj2 == null) {
                f67.j(rq5.o(i5, "at index "));
                return null;
            }
            int hashCode = obj2.hashCode();
            int rotateLeft = (int) (Integer.rotateLeft((int) (hashCode * (-862048943)), 15) * 461845907);
            while (true) {
                int i6 = rotateLeft & i2;
                Object obj3 = objArr2[i6];
                if (obj3 == null) {
                    objArr[i4] = obj2;
                    objArr2[i6] = obj2;
                    i3 += hashCode;
                    i4++;
                    break;
                }
                if (!obj3.equals(obj2)) {
                    rotateLeft++;
                }
            }
        }
        Arrays.fill(objArr, i4, i, (Object) null);
        if (i4 == 1) {
            Object obj4 = objArr[0];
            Objects.requireNonNull(obj4);
            return new pw7(obj4);
        }
        if (z(i4) < z / 2) {
            return y(i4, objArr);
        }
        if (i4 <= 0) {
            objArr = Arrays.copyOf(objArr, i4);
        }
        return new iv7(i3, i2, i4, objArr, objArr2);
    }

    public static int z(int i) {
        int max = Math.max(i, 2);
        if (max < 751619276) {
            int highestOneBit = Integer.highestOneBit(max - 1);
            do {
                highestOneBit <<= 1;
            } while (highestOneBit * 0.7d < max);
            return highestOneBit;
        }
        if (max < 1073741824) {
            return 1073741824;
        }
        bq2.j("collection too large");
        return 0;
    }

    public lr7 A() {
        lr7 lr7Var = this.l;
        if (lr7Var != null) {
            return lr7Var;
        }
        lr7 B = B();
        this.l = B;
        return B;
    }

    public lr7 B() {
        Object[] array = toArray(w87.f);
        qp7 qp7Var = lr7.l;
        return lr7.A(array.length, array);
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof as7) && (this instanceof iv7) && (((as7) obj) instanceof iv7) && ((iv7) this).r != obj.hashCode()) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set = (Set) obj;
        try {
            if (size() == set.size()) {
                return containsAll(set);
            }
            return false;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return o69.a(this);
    }
}
