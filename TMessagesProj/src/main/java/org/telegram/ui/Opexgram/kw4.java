package org.telegram.ui.Opexgram;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

public final class kw4 implements su3 {
    public final int a;
    public final String b;
    public final String c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final byte[] h;

    public kw4(int i, String str, String str2, int i2, int i3, int i4, int i5, byte[] bArr) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = i5;
        this.h = bArr;
    }

    public static kw4 d(sr4 sr4Var) {
        int m = sr4Var.m();
        String n = ev3.n(sr4Var.y(sr4Var.m(), StandardCharsets.US_ASCII));
        String y = sr4Var.y(sr4Var.m(), StandardCharsets.UTF_8);
        int m2 = sr4Var.m();
        int m3 = sr4Var.m();
        int m4 = sr4Var.m();
        int m5 = sr4Var.m();
        int m6 = sr4Var.m();
        byte[] bArr = new byte[m6];
        sr4Var.k(0, m6, bArr);
        return new kw4(m, n, y, m2, m3, m4, m5, bArr);
    }

    @Override // su3
    public final t02 a() {
        return null;
    }

    @Override // su3
    public final void b(fe3 fe3Var) {
        fe3Var.a(this.a, this.h);
    }

    @Override // su3
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || kw4.class != obj.getClass()) {
            return false;
        }
        kw4 kw4Var = (kw4) obj;
        return this.a == kw4Var.a && this.b.equals(kw4Var.b) && this.c.equals(kw4Var.c) && this.d == kw4Var.d && this.e == kw4Var.e && this.f == kw4Var.f && this.g == kw4Var.g && Arrays.equals(this.h, kw4Var.h);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.h) + ((((((((xu0.n(xu0.n((527 + this.a) * 31, 31, this.b), 31, this.c) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31);
    }

    public final String toString() {
        return "Picture: mimeType=" + this.b + ", description=" + this.c;
    }
}
