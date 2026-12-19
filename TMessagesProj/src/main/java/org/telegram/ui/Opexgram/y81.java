package org.telegram.ui.Opexgram;
import android.net.Uri;
import java.util.DesugarCollections;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public final class y81 {
    public static final /* synthetic */ int i = 0;
    public final Uri a;
    public final byte b;
    public final byte[] c;
    public final Map d;
    public final long e;
    public final long f;
    public final String g;
    public final byte h;

    static {
        ae3.a("media3.datasource");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public y81(Uri uri, int i2, byte[] bArr, Map map, long j, long j2, String str, int i3) {
        wy8.g(j >= 0);
        wy8.g(j >= 0);
        wy8.g(j2 > 0 || j2 == -1);
        uri.getClass();
        this.a = uri;
        this.b = i2;
        this.c = (bArr == null || bArr.length == 0) ? null : bArr;
        this.d = DesugarCollections.unmodifiableMap(new HashMap(map));
        this.e = j;
        this.f = j2;
        this.g = str;
        this.h = i3;
    }

    public final x81 a() {
        x81 x81Var = new x81();
        x81Var.a = this.a;
        x81Var.b = this.b;
        x81Var.c = this.c;
        x81Var.d = this.d;
        x81Var.e = this.e;
        x81Var.f = this.f;
        x81Var.g = this.g;
        x81Var.h = this.h;
        return x81Var;
    }

    public final y81 b(long j) {
        long j2 = this.f;
        long j3 = j2 != -1 ? j2 - j : -1L;
        if (j == 0 && j2 == j3) {
            return this;
        }
        return new y81(this.a, this.b, this.c, this.d, this.e + j, j3, this.g, this.h);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("DataSpec[");
        byte b = this.b;
        if (b == 1) {
            str = "GET";
        } else if (b == 2) {
            str = "POST";
        } else {
            if (b != 3) {
                le6.d();
                return null;
            }
            str = "HEAD";
        }
        sb.append(str);
        sb.append(" ");
        sb.append(this.a);
        sb.append(", ");
        sb.append(this.e);
        sb.append(", ");
        sb.append(this.f);
        sb.append(", ");
        sb.append(this.g);
        sb.append(", ");
        return rq5.p(this.h, "]", sb);
    }

    public y81(Uri uri, long j) {
        this(uri, 1, null, Collections.EMPTY_MAP, j, -1L, null, 0);
    }
}
