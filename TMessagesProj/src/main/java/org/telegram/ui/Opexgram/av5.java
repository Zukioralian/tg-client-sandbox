package org.telegram.ui.Opexgram;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

public final class av5 extends x2 {
    public static final Parcelable.Creator<av5> CREATOR = new na7((byte) 24);
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final Uri e;
    public final String f;
    public final String h;
    public final String l;
    public final m55 n;

    public av5(String str, String str2, String str3, String str4, Uri uri, String str5, String str6, String str7, m55 m55Var) {
        vy8.h(str);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = uri;
        this.f = str5;
        this.h = str6;
        this.l = str7;
        this.n = m55Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof av5)) {
            return false;
        }
        av5 av5Var = (av5) obj;
        return rx8.a(this.a, av5Var.a) && rx8.a(this.b, av5Var.b) && rx8.a(this.c, av5Var.c) && rx8.a(this.d, av5Var.d) && rx8.a(this.e, av5Var.e) && rx8.a(this.f, av5Var.f) && rx8.a(this.h, av5Var.h) && rx8.a(this.l, av5Var.l) && rx8.a(this.n, av5Var.n);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e, this.f, this.h, this.l, this.n});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.l(parcel, 1, this.a);
        d09.l(parcel, 2, this.b);
        d09.l(parcel, 3, this.c);
        d09.l(parcel, 4, this.d);
        d09.k(parcel, 5, this.e, i);
        d09.l(parcel, 6, this.f);
        d09.l(parcel, 7, this.h);
        d09.l(parcel, 8, this.l);
        d09.k(parcel, 9, this.n, i);
        d09.s(parcel, r);
    }
}
