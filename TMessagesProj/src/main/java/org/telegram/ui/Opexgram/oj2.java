package org.telegram.ui.Opexgram;
import java.io.Serializable;

public final class oj2 implements Serializable {
    public static final oj2 c = new oj2(0, new int[0]);
    public final int[] a;
    public final int b;

    public oj2(int i, int[] iArr) {
        this.a = iArr;
        this.b = i;
    }

    public static oj2 c(int... iArr) {
        wy8.f("the total number of elements must fit in an int", iArr.length <= 2147483646);
        int length = iArr.length + 1;
        int[] iArr2 = new int[length];
        iArr2[0] = 0;
        System.arraycopy(iArr, 0, iArr2, 1, iArr.length);
        return new oj2(length, iArr2);
    }

    public final boolean a(int i) {
        int i2 = 0;
        while (true) {
            if (i2 >= this.b) {
                i2 = -1;
                break;
            }
            if (this.a[i2] == i) {
                break;
            }
            i2++;
        }
        return i2 >= 0;
    }

    public final int b(int i) {
        wy8.j(i, this.b);
        return this.a[i];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof oj2) {
            oj2 oj2Var = (oj2) obj;
            int i = oj2Var.b;
            int i2 = this.b;
            if (i2 == i) {
                for (int i3 = 0; i3 < i2; i3++) {
                    if (b(i3) == oj2Var.b(i3)) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.b; i2++) {
            i = (i * 31) + this.a[i2];
        }
        return i;
    }

    public final String toString() {
        int i = this.b;
        if (i == 0) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder(i * 5);
        sb.append('[');
        int[] iArr = this.a;
        sb.append(iArr[0]);
        for (int i2 = 1; i2 < i; i2++) {
            sb.append(", ");
            sb.append(iArr[i2]);
        }
        sb.append(']');
        return sb.toString();
    }
}
