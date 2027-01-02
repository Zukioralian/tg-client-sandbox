package org.telegram.ui.Opexgram;
import java.util.ArrayList;
import java.util.Arrays;

public final class g83 implements su3 {
    public final String a;
    public final byte[] b;
    public final int c;
    public final int d;

    public g83(String str, byte[] bArr, int i, int i2) {
        boolean z = false;
        byte b;
        str.getClass();
        switch (str) {
            case "com.android.capture.fps":
                if (i2 == 23 && bArr.length == 4) {
                    z = true;
                }
                wy8.g(z);
                break;
            case "auxiliary.tracks.interleaved":
                if (i2 == 75 && bArr.length == 1 && ((b = bArr[0]) == 0 || b == 1)) {
                    z = true;
                }
                wy8.g(z);
                break;
            case "auxiliary.tracks.length":
            case "auxiliary.tracks.offset":
                if (i2 == 78 && bArr.length == 8) {
                    z = true;
                }
                wy8.g(z);
                break;
            case "auxiliary.tracks.map":
                wy8.g(i2 == 0);
                break;
        }
        this.a = str;
        this.b = bArr;
        this.c = i;
        this.d = i2;
    }

    @Override // su3
    public final t02 a() {
        return null;
    }

    @Override // su3
    public final void b(fe3 fe3Var) {
    }

    @Override // su3
    public final byte[] c() {
        return null;
    }

    public final ArrayList d() {
        wy8.o("Metadata is not an auxiliary tracks map", this.a.equals("auxiliary.tracks.map"));
        byte[] bArr = this.b;
        byte b = bArr[1];
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < b; i = nv1.d(bArr[i + 2] & 255, i, 1, arrayList)) {
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || g83.class != obj.getClass()) {
            return false;
        }
        g83 g83Var = (g83) obj;
        return this.a.equals(g83Var.a) && Arrays.equals(this.b, g83Var.b) && this.c == g83Var.c && this.d == g83Var.d;
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.b) + xu0.n(527, 31, this.a)) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        String sb;
        String str = this.a;
        byte[] bArr = this.b;
        int i = this.d;
        if (i == 0) {
            if (str.equals("auxiliary.tracks.map")) {
                ArrayList d = d();
                StringBuilder n = nv1.n("track types = ");
                new gp2(String.valueOf(','), (byte) 0).c(n, d.iterator());
                sb = n.toString();
            }
            sb = et6.g0(bArr);
        } else if (i == 1) {
            sb = et6.r(bArr);
        } else if (i == 23) {
            wy8.c(bArr.length, "array too small: %s < %s", bArr.length >= 4, 4);
            sb = String.valueOf(Float.intBitsToFloat(wr8.c(bArr[0], bArr[1], bArr[2], bArr[3])));
        } else if (i == 67) {
            wy8.c(bArr.length, "array too small: %s < %s", bArr.length >= 4, 4);
            sb = String.valueOf(wr8.c(bArr[0], bArr[1], bArr[2], bArr[3]));
        } else if (i != 75) {
            if (i == 78) {
                sb = String.valueOf(new sr4(bArr).G());
            }
            sb = et6.g0(bArr);
        } else {
            sb = String.valueOf(bArr[0] & 255);
        }
        return nv1.m("mdta: key=", str, ", value=", sb);
    }
}
