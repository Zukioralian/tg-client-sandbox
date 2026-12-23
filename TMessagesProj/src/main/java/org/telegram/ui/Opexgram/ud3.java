package org.telegram.ui.Opexgram;
import android.net.Uri;
import java.util.Objects;
import java.util.List;

public final class ud3 {
    public static final String i;
    public static final String j;
    public static final String k;
    public static final String l;
    public static final String m;
    public static final String n;
    public static final String o;
    public static final String p;
    public final Uri a;
    public final String b;
    public final rd3 c;
    public final ld3 d;
    public final List e;
    public final String f;
    public final sj2 g;
    public final long h;

    static {
        String str = et6.a;
        i = "0";
        j = "1";
        k = "2";
        l = "3";
        m = "4";
        n = "5";
        o = "6";
        p = "7";
    }

    public ud3(Uri uri, String str, rd3 rd3Var, ld3 ld3Var, List list, String str2, sj2 sj2Var, long j2) {
        this.a = uri;
        this.b = ev3.n(str);
        this.c = rd3Var;
        this.d = ld3Var;
        this.e = list;
        this.f = str2;
        this.g = sj2Var;
        pj2 p2 = sj2.p();
        for (int i2 = 0; i2 < sj2Var.size(); i2++) {
            yd3 yd3Var = (yd3) sj2Var.get(i2);
            xd3 xd3Var = new xd3();
            xd3Var.a = yd3Var.a;
            xd3Var.b = yd3Var.b;
            xd3Var.c = yd3Var.c;
            xd3Var.d = yd3Var.d;
            xd3Var.e = yd3Var.e;
            xd3Var.f = yd3Var.f;
            xd3Var.g = yd3Var.g;
            p2.c(new wd3(xd3Var));
        }
        p2.f();
        this.h = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ud3)) {
            return false;
        }
        ud3 ud3Var = (ud3) obj;
        return this.a.equals(ud3Var.a) && Objects.equals(this.b, ud3Var.b) && Objects.equals(this.c, ud3Var.c) && Objects.equals(this.d, ud3Var.d) && this.e.equals(ud3Var.e) && Objects.equals(this.f, ud3Var.f) && this.g.equals(ud3Var.g) && this.h == ud3Var.h;
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        String str = this.b;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        rd3 rd3Var = this.c;
        int hashCode3 = (hashCode2 + (rd3Var == null ? 0 : rd3Var.hashCode())) * 31;
        ld3 ld3Var = this.d;
        int hashCode4 = (this.e.hashCode() + ((hashCode3 + (ld3Var == null ? 0 : ld3Var.hashCode())) * 31)) * 31;
        int hashCode5 = (this.g.hashCode() + ((hashCode4 + (this.f != null ? this.f.hashCode() : 0)) * 31)) * 31;
        return (int) (((long) hashCode5 * 31) + this.h);
    }
}
