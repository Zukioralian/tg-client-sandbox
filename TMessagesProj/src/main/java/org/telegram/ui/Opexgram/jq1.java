package org.telegram.ui.Opexgram;
import java.util.Objects;
import java.util.Arrays;

public final class jq1 implements su3 {
    public static final t02 g;
    public static final t02 h;
    public final String a;
    public final String b;
    public final long c;
    public final long d;
    public final byte[] e;
    public int f;

    static {
        s02 s02Var = new s02();
        s02Var.s = ev3.n("application/id3");
        g = new t02(s02Var);
        s02 s02Var2 = new s02();
        s02Var2.s = ev3.n("application/x-scte35");
        h = new t02(s02Var2);
    }

    public jq1(String str, String str2, long j, long j2, byte[] bArr) {
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = j2;
        this.e = bArr;
    }

    @Override // su3
    public final t02 a() {
        String str = this.a;
        str.getClass();
        switch (str) {
            case "urn:scte:scte35:2014:bin":
                return h;
            case "https://aomedia.org/emsg/ID3":
            case "https://developer.apple.com/streaming/emsg-id3":
                return g;
            default:
                return null;
        }
    }

    @Override // su3
    public final void b(fe3 fe3Var) {
    }

    @Override // su3
    public final byte[] c() {
        if (a() != null) {
            return this.e;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || jq1.class != obj.getClass()) {
            return false;
        }
        jq1 jq1Var = (jq1) obj;
        return this.c == jq1Var.c && this.d == jq1Var.d && Objects.equals(this.a, jq1Var.a) && this.b.equals(jq1Var.b) && Arrays.equals(this.e, jq1Var.e);
    }

    public final int hashCode() {
        int i = this.f;
        if (i != 0) {
            return i;
        }
        String str = this.a;
        int n = xu0.n((527 + (str != null ? str.hashCode() : 0)) * 31, 31, this.b);
        long j = this.c;
        int i2 = (n + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.d;
        int hashCode = Arrays.hashCode(this.e) + ((i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31);
        this.f = hashCode;
        return hashCode;
    }

    public final String toString() {
        return "EMSG: scheme=" + this.a + ", id=" + this.d + ", durationMs=" + this.c + ", value=" + this.b;
    }
}
