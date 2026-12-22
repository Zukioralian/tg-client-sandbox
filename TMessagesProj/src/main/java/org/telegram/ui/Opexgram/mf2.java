package org.telegram.ui.Opexgram;
import android.net.Uri;
import java.util.Objects;
import java.util.ArrayList;

public final class mf2 {
    public final String a;
    public final Uri b;
    public final Uri c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;
    public final ArrayList h;
    public final boolean i;
    public final long j;
    public final long k;
    public final sj2 l;
    public final sj2 m;
    public final gb5 n;
    public final boolean o;
    public final String p;
    public final String q;
    public final long r;
    public final long s;
    public final String t;

    public mf2(String str, Uri uri, Uri uri2, long j, long j2, long j3, long j4, ArrayList arrayList, boolean z, long j5, long j6, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, boolean z2, String str2, String str3, long j7, long j8, String str4) {
        wy8.g(uri == null ? uri2 != null : uri2 == null);
        this.a = str;
        this.b = uri;
        this.c = uri2;
        this.d = j;
        this.e = j2;
        this.f = j3;
        this.g = j4;
        this.h = arrayList;
        this.i = z;
        this.j = j5;
        this.k = j6;
        this.l = sj2.q(arrayList2);
        this.m = sj2.q(arrayList3);
        this.n = sj2.w(new me1((byte) 13), arrayList4);
        this.o = z2;
        this.p = str2;
        this.q = str3;
        this.r = j7;
        this.s = j8;
        this.t = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mf2)) {
            return false;
        }
        mf2 mf2Var = (mf2) obj;
        return this.d == mf2Var.d && this.e == mf2Var.e && this.f == mf2Var.f && this.g == mf2Var.g && this.i == mf2Var.i && this.j == mf2Var.j && this.k == mf2Var.k && this.o == mf2Var.o && this.r == mf2Var.r && this.s == mf2Var.s && this.a.equals(mf2Var.a) && Objects.equals(this.b, mf2Var.b) && Objects.equals(this.c, mf2Var.c) && this.h.equals(mf2Var.h) && Objects.equals(this.l, mf2Var.l) && Objects.equals(this.m, mf2Var.m) && Objects.equals(this.n, mf2Var.n) && Objects.equals(this.p, mf2Var.p) && Objects.equals(this.q, mf2Var.q) && Objects.equals(this.t, mf2Var.t);
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{this.a, this.b, this.c, Long.valueOf(this.d), Long.valueOf(this.e), Long.valueOf(this.f), Long.valueOf(this.g), this.h, Boolean.valueOf(this.i), Long.valueOf(this.j), Long.valueOf(this.k), this.l, this.m, this.n, Boolean.valueOf(this.o), this.p, this.q, Long.valueOf(this.r), Long.valueOf(this.s), this.t});
    }
}
