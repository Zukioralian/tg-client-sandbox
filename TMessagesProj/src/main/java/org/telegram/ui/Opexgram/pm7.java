package org.telegram.ui.Opexgram;
import java.io.Serializable;
import java.util.Iterator;

public final class pm7 implements Serializable, Iterable {
    public static final pm7 c = new pm7(new byte[0]);
    public static final cm7 d;
    public int a = 0;
    public final byte[] b;

    static {
        d = do8.a() ? new do9() : new dc9((byte) 25);
    }

    public pm7(byte[] bArr) {
        this.b = bArr;
    }

    public static pm7 i(int i, int i2, byte[] bArr) {
        return new pm7(d.d(i, i2, bArr));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof pm7) || size() != ((pm7) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (!(obj instanceof pm7)) {
            return obj.equals(this);
        }
        pm7 pm7Var = (pm7) obj;
        int i = this.a;
        int i2 = pm7Var.a;
        if (i != 0 && i2 != 0 && i != i2) {
            return false;
        }
        int size = size();
        if (size > pm7Var.size()) {
            int size2 = size();
            StringBuilder sb = new StringBuilder(40);
            sb.append("Length too large: ");
            sb.append(size);
            sb.append(size2);
            throw new IllegalArgumentException(sb.toString());
        }
        if (size > pm7Var.size()) {
            int size3 = pm7Var.size();
            StringBuilder sb2 = new StringBuilder(59);
            sb2.append("Ran off end of other: 0, ");
            sb2.append(size);
            sb2.append(", ");
            sb2.append(size3);
            throw new IllegalArgumentException(sb2.toString());
        }
        byte[] bArr = pm7Var.b;
        int g = g() + size;
        int g2 = g();
        int g3 = pm7Var.g();
        while (g2 < g) {
            if (this.b[g2] != bArr[g3]) {
                return false;
            }
            g2++;
            g3++;
        }
        return true;
    }

    public final int g() {
        return 0;
    }

    public final int hashCode() {
        int i = this.a;
        if (i != 0) {
            return i;
        }
        int size = size();
        int g = g();
        int i2 = size;
        for (int i3 = g; i3 < g + size; i3++) {
            i2 = (i2 * 31) + this.b[i3];
        }
        if (i2 == 0) {
            i2 = 1;
        }
        this.a = i2;
        return i2;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new q60(this);
    }

    public final byte j(int i) {
        return this.b[i];
    }

    public final int size() {
        return this.b.length;
    }

    public final String toString() {
        return String.format("<ByteString@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()));
    }
}
