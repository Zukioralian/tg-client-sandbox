package org.telegram.ui.Opexgram;
import java.io.ByteArrayInputStream;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

public class jk8 implements Iterable, Serializable {
    public static final jk8 c = new jk8(sm8.a);
    public int a = 0;
    public final byte[] b;

    static {
        int i = ui8.a;
    }

    public jk8(byte[] bArr) {
        bArr.getClass();
        this.b = bArr;
    }

    public static int n(int i, int i2, int i3) {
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

    public static jk8 o(int i, byte[] bArr) {
        n(0, i, bArr.length);
        byte[] bArr2 = new byte[i];
        System.arraycopy(bArr, 0, bArr2, 0, i);
        return new jk8(bArr2);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof jk8) && k() == ((jk8) obj).k()) {
            if (k() == 0) {
                return true;
            }
            if (!(obj instanceof jk8)) {
                return obj.equals(this);
            }
            jk8 jk8Var = (jk8) obj;
            int i = this.a;
            int i2 = jk8Var.a;
            if (i == 0 || i2 == 0 || i == i2) {
                int k = k();
                if (k > jk8Var.k()) {
                    f67.d(k, k());
                    return false;
                }
                if (k > jk8Var.k()) {
                    bq2.j(yz4.h(k, jk8Var.k(), "Ran off end of other: 0, ", ", "));
                    return false;
                }
                byte[] bArr = jk8Var.b;
                int j = j() + k;
                int j2 = j();
                int j3 = jk8Var.j();
                while (j2 < j) {
                    if (this.b[j2] == bArr[j3]) {
                        j2++;
                        j3++;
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
        int k = k();
        int j = j();
        byte[] bArr = sm8.a;
        int i2 = k;
        for (int i3 = j; i3 < j + k; i3++) {
            i2 = (i2 * 31) + this.b[i3];
        }
        if (i2 == 0) {
            i2 = 1;
        }
        this.a = i2;
        return i2;
    }

    public byte i(int i) {
        return this.b[i];
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new q60(this);
    }

    public int j() {
        return 0;
    }

    public int k() {
        return this.b.length;
    }

    public void l(int i, byte[] bArr) {
        System.arraycopy(this.b, 0, bArr, 0, i);
    }

    public final ByteArrayInputStream m() {
        return new ByteArrayInputStream(this.b, j(), k());
    }

    public final byte[] p() {
        int k = k();
        if (k == 0) {
            return sm8.a;
        }
        byte[] bArr = new byte[k];
        l(k, bArr);
        return bArr;
    }

    public final String toString() {
        jk8 sj8Var;
        String concat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int k = k();
        if (k() <= 50) {
            concat = k89.a(this);
        } else {
            int n = n(0, 47, k());
            if (n == 0) {
                sj8Var = c;
            } else {
                sj8Var = new sj8(this.b, j(), n);
            }
            concat = k89.a(sj8Var).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(k);
        sb.append(" contents=\"");
        return w80.m(sb, concat, "\">");
    }
}
