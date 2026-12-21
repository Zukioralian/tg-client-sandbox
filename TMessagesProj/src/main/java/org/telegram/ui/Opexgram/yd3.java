package org.telegram.ui.Opexgram;
import android.net.Uri;
import java.util.Objects;

public class yd3 {
    public static final String h;
    public static final String i;
    public static final String j;
    public static final String k;
    public static final String l;
    public static final String m;
    public static final String n;
    public final Uri a;
    public final String b;
    public final String c;
    public final int d;
    public final int e;
    public final String f;
    public final String g;

    static {
        String str = et6.a;
        h = "0";
        i = "1";
        j = "2";
        k = "3";
        l = "4";
        m = "5";
        n = "6";
    }

    public yd3(xd3 xd3Var) {
        this.a = xd3Var.a;
        this.b = xd3Var.b;
        this.c = xd3Var.c;
        this.d = xd3Var.d;
        this.e = xd3Var.e;
        this.f = xd3Var.f;
        this.g = xd3Var.g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yd3)) {
            return false;
        }
        yd3 yd3Var = (yd3) obj;
        return this.a.equals(yd3Var.a) && Objects.equals(this.b, yd3Var.b) && Objects.equals(this.c, yd3Var.c) && this.d == yd3Var.d && this.e == yd3Var.e && Objects.equals(this.f, yd3Var.f) && Objects.equals(this.g, yd3Var.g);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        String str = this.b;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int hashCode3 = (((((hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.d) * 31) + this.e) * 31;
        String str3 = this.f;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.g;
        return hashCode4 + (str4 != null ? str4.hashCode() : 0);
    }
}
