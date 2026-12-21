package org.telegram.ui.Opexgram;
import android.net.Uri;
import java.util.Objects;
import java.util.Arrays;
import java.util.UUID;

public final class rd3 {
    public static final String i;
    public static final String j;
    public static final String k;
    public static final String l;
    public static final String m;
    public static final String n;
    public static final String o;
    public static final String p;
    public final UUID a;
    public final Uri b;
    public final wj2 c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final sj2 g;
    public final byte[] h;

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

    public rd3(qd3 qd3Var) {
        wy8.p((qd3Var.f && qd3Var.b == null) ? false : true);
        UUID uuid = qd3Var.a;
        uuid.getClass();
        this.a = uuid;
        this.b = qd3Var.b;
        this.c = qd3Var.c;
        this.d = qd3Var.d;
        this.f = qd3Var.f;
        this.e = qd3Var.e;
        this.g = qd3Var.g;
        byte[] bArr = qd3Var.h;
        this.h = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rd3)) {
            return false;
        }
        rd3 rd3Var = (rd3) obj;
        return this.a.equals(rd3Var.a) && Objects.equals(this.b, rd3Var.b) && Objects.equals(this.c, rd3Var.c) && this.d == rd3Var.d && this.f == rd3Var.f && this.e == rd3Var.e && this.g.equals(rd3Var.g) && Arrays.equals(this.h, rd3Var.h);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        Uri uri = this.b;
        return Arrays.hashCode(this.h) + ((this.g.hashCode() + ((((((((this.c.hashCode() + ((hashCode + (uri != null ? uri.hashCode() : 0)) * 31)) * 31) + (this.d ? 1 : 0)) * 31) + (this.f ? 1 : 0)) * 31) + (this.e ? 1 : 0)) * 31)) * 31);
    }
}
