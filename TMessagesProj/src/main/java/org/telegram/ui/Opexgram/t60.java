package org.telegram.ui.Opexgram;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

public class t60 implements Iterable, Serializable {
    public static final t60 c = new t60(zl2.b);
    public static final s60 d;
    public int a = 0;
    public final byte[] b;

    static {
        d = yc.a() ? new su0((byte) 14) : new cp9((byte) 13);
    }

    public t60(byte[] bArr) {
        bArr.getClass();
        this.b = bArr;
    }

    public static int i(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            cn1.h(nv1.j(i, "Beginning index: ", " < 0"));
            return 0;
        }
        if (i2 < i) {
            cn1.h(yz4.h(i, i2, "Beginning index larger than ending index: ", ", "));
            return 0;
        }
        cn1.h(yz4.h(i2, i3, "End index: ", " >= "));
        return 0;
    }

    public static t60 j(int i, int i2, byte[] bArr) {
        i(i, i + i2, bArr.length);
        return new t60(d.a(i, i2, bArr));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof t60) && size() == ((t60) obj).size()) {
            if (size() == 0) {
                return true;
            }
            if (!(obj instanceof t60)) {
                return obj.equals(this);
            }
            t60 t60Var = (t60) obj;
            int i = this.a;
            int i2 = t60Var.a;
            if (i == 0 || i2 == 0 || i == i2) {
                int size = size();
                if (size > t60Var.size()) {
                    f67.d(size, size());
                    return false;
                }
                if (size > t60Var.size()) {
                    f67.h(t60Var.size(), rq5.r(size, "Ran off end of other: 0, ", ", "));
                    return false;
                }
                byte[] bArr = t60Var.b;
                int l = l() + size;
                int l2 = l();
                int l3 = t60Var.l();
                while (l2 < l) {
                    if (this.b[l2] == bArr[l3]) {
                        l2++;
                        l3++;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public byte g(int i) {
        return this.b[i];
    }

    public final int hashCode() {
        int i = this.a;
        if (i != 0) {
            return i;
        }
        int size = size();
        int l = l();
        int i2 = size;
        for (int i3 = l; i3 < l + size; i3++) {
            i2 = (i2 * 31) + this.b[i3];
        }
        if (i2 == 0) {
            i2 = 1;
        }
        this.a = i2;
        return i2;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new q60(this);
    }

    public void k(int i, byte[] bArr) {
        System.arraycopy(this.b, 0, bArr, 0, i);
    }

    public int l() {
        return 0;
    }

    public byte m(int i) {
        return this.b[i];
    }

    public int size() {
        return this.b.length;
    }

    public final String toString() {
        String concat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            concat = e29.a(this);
        } else {
            int i = i(0, 47, size());
            concat = e29.a(i == 0 ? c : new r60(this.b, l(), i)).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(size);
        sb.append(" contents=\"");
        return w80.m(sb, concat, "\">");
    }
}
