package org.telegram.ui.Opexgram;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Locale;

public class wn9 implements Iterable, Serializable {
    public static final wn9 c = new wn9(ep9.b);
    public int a = 0;
    public final byte[] b;

    static {
        int i = mn9.a;
    }

    public wn9(byte[] bArr) {
        bArr.getClass();
        this.b = bArr;
    }

    public static void k(int i) {
        if ((47 | (i - 47)) >= 0) {
            return;
        }
        cn1.h(rq5.o(i, "End index: 47 >= "));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof wn9) && j() == ((wn9) obj).j()) {
            if (j() == 0) {
                return true;
            }
            if (!(obj instanceof wn9)) {
                return obj.equals(this);
            }
            wn9 wn9Var = (wn9) obj;
            int i = this.a;
            int i2 = wn9Var.a;
            if (i == 0 || i2 == 0 || i == i2) {
                int j = j();
                if (j > wn9Var.j()) {
                    f67.d(j, j());
                    return false;
                }
                if (j > wn9Var.j()) {
                    bq2.j(yz4.h(j, wn9Var.j(), "Ran off end of other: 0, ", ", "));
                    return false;
                }
                byte[] bArr = wn9Var.b;
                int i3 = 0;
                int i4 = 0;
                while (i3 < j) {
                    if (this.b[i3] == bArr[i4]) {
                        i3++;
                        i4++;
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
        int j = j();
        Charset charset = ep9.a;
        int i2 = j;
        for (int i3 = 0; i3 < j; i3++) {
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
        return this.b.length;
    }

    public final String toString() {
        String concat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int j = j();
        if (j() <= 50) {
            concat = ma9.a(this);
        } else {
            k(j());
            byte[] bArr = this.b;
            sn9 sn9Var = new sn9(bArr);
            k(bArr.length);
            concat = ma9.a(sn9Var).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(j);
        sb.append(" contents=\"");
        return w80.m(sb, concat, "\">");
    }
}
