package org.telegram.ui.Opexgram;
import java.util.Arrays;

public final class wd0 extends mi2 implements vd0 {
    public final String b;
    public final int c;
    public final int d;
    public final long e;
    public final long f;
    public final mi2[] g;

    public wd0(String str, int i, int i2, long j, long j2, mi2[] mi2VarArr) {
        super("CHAP");
        String str2;
        wy8.g(i <= i2);
        this.b = str;
        this.c = i;
        this.d = i2;
        int length = mi2VarArr.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                str2 = null;
                break;
            }
            mi2 mi2Var = mi2VarArr[i3];
            if (mi2Var instanceof ie6) {
                ie6 ie6Var = (ie6) mi2Var;
                sj2 sj2Var = ie6Var.c;
                if (ie6Var.a.equals("TIT2") && !sj2Var.isEmpty()) {
                    str2 = (String) sj2Var.get(0);
                    break;
                }
            }
            i3++;
        }
        if (str2 != null) {
            new cr2(null, str2);
        }
        this.e = j;
        this.f = j2;
        this.g = mi2VarArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || wd0.class != obj.getClass()) {
            return false;
        }
        wd0 wd0Var = (wd0) obj;
        return this.c == wd0Var.c && this.d == wd0Var.d && this.e == wd0Var.e && this.f == wd0Var.f && this.b.equals(wd0Var.b) && Arrays.equals(this.g, wd0Var.g);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((((((((527 + this.c) * 31) + this.d) * 31) + ((int) this.e)) * 31) + ((int) this.f)) * 31);
    }
}
