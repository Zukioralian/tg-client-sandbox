package org.telegram.ui.Opexgram;

public class od3 {
    public static final od3 i = new od3(new nd3());
    public static final String j = "0";
    public static final String k = "1";
    public static final String l = "2";
    public static final String m = "3";
    public static final String n = "4";
    public static final String o = "5";
    public static final String p = "6";
    public static final String q = "7";
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;

    public od3(nd3 nd3Var) {
        this.a = et6.i0(nd3Var.a);
        this.c = et6.i0(nd3Var.b);
        this.b = nd3Var.a;
        this.d = nd3Var.b;
        this.e = nd3Var.c;
        this.f = nd3Var.d;
        this.g = nd3Var.e;
        this.h = nd3Var.f;
    }

    public final nd3 a() {
        nd3 nd3Var = new nd3();
        nd3Var.a = this.b;
        nd3Var.b = this.d;
        nd3Var.c = this.e;
        nd3Var.d = this.f;
        nd3Var.e = this.g;
        nd3Var.f = this.h;
        return nd3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof od3)) {
            return false;
        }
        od3 od3Var = (od3) obj;
        return this.b == od3Var.b && this.d == od3Var.d && this.e == od3Var.e && this.f == od3Var.f && this.g == od3Var.g && this.h == od3Var.h;
    }

    public final int hashCode() {
        long j2 = this.b;
        int i2 = ((int) (j2 ^ (j2 >>> 32))) * 31;
        long j3 = this.d;
        return ((((((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.e ? 1 : 0)) * 31) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + (this.h ? 1 : 0);
    }
}
