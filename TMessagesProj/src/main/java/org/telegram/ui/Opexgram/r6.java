package org.telegram.ui.Opexgram;
import android.net.Uri;
import java.util.Arrays;

public final class r6 {
    public static final String h;
    public static final String i;
    public static final String j;
    public static final String k;
    public static final String l;
    public static final String m;
    public static final String n;
    public static final String o;
    public static final String p;
    public static final String q;
    public static final String r;
    public static final String s;
    public final int a;
    public final Uri[] b;
    public final zd3[] c;
    public final int[] d;
    public final long[] e;
    public final String[] f;
    public final s6[] g;

    static {
        String str = et6.a;
        h = "0";
        i = "1";
        j = "2";
        k = "3";
        l = "4";
        m = "5";
        n = "6";
        o = "7";
        p = "8";
        q = "9";
        r = "a";
        s = "b";
    }

    public r6(int i2, int[] iArr, zd3[] zd3VarArr, long[] jArr, String[] strArr, s6[] s6VarArr) {
        Uri uri;
        int i3 = 0;
        wy8.g(iArr.length == zd3VarArr.length);
        wy8.g(iArr.length == s6VarArr.length);
        this.a = i2;
        this.d = iArr;
        this.c = zd3VarArr;
        this.e = jArr;
        this.b = new Uri[zd3VarArr.length];
        while (true) {
            Uri[] uriArr = this.b;
            if (i3 >= uriArr.length) {
                this.f = strArr;
                this.g = s6VarArr;
                return;
            }
            zd3 zd3Var = zd3VarArr[i3];
            if (zd3Var == null) {
                uri = null;
            } else {
                ud3 ud3Var = zd3Var.b;
                ud3Var.getClass();
                uri = ud3Var.a;
            }
            uriArr[i3] = uri;
            i3++;
        }
    }

    public final int a(int i2) {
        int i3;
        int i4 = i2 + 1;
        while (true) {
            int[] iArr = this.d;
            if (i4 >= iArr.length || (i3 = iArr[i4]) == 0 || i3 == 1) {
                break;
            }
            i4++;
        }
        return i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || r6.class != obj.getClass()) {
            return false;
        }
        r6 r6Var = (r6) obj;
        return this.a == r6Var.a && Arrays.equals(this.c, r6Var.c) && Arrays.equals(this.d, r6Var.d) && Arrays.equals(this.e, r6Var.e) && Arrays.equals(this.f, r6Var.f) && Arrays.equals(this.g, r6Var.g);
    }

    public final int hashCode() {
        return (Arrays.hashCode(this.g) + ((((Arrays.hashCode(this.e) + ((Arrays.hashCode(this.d) + ((Arrays.hashCode(this.c) + (((this.a * 31) - 1) * 961)) * 31)) * 31)) * 29791) + Arrays.hashCode(this.f)) * 31)) * 31;
    }
}
