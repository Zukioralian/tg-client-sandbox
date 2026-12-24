package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

public final class nm9 extends x2 {
    public static final Parcelable.Creator<nm9> CREATOR = new t99((byte) 28);
    public final String a;
    public final String b;
    public final boolean c;
    public final int d;
    public final boolean e;
    public final String f;
    public final o99[] h;
    public final String l;
    public final jp9 n;

    public nm9(String str, String str2, boolean z, int i, boolean z2, String str3, o99[] o99VarArr, String str4, jp9 jp9Var) {
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = i;
        this.e = z2;
        this.f = str3;
        this.h = o99VarArr;
        this.l = str4;
        this.n = jp9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nm9)) {
            return false;
        }
        nm9 nm9Var = (nm9) obj;
        return this.c == nm9Var.c && this.d == nm9Var.d && this.e == nm9Var.e && rx8.a(this.a, nm9Var.a) && rx8.a(this.b, nm9Var.b) && rx8.a(this.f, nm9Var.f) && rx8.a(this.l, nm9Var.l) && rx8.a(this.n, nm9Var.n) && Arrays.equals(this.h, nm9Var.h);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Boolean.valueOf(this.c), Integer.valueOf(this.d), Boolean.valueOf(this.e), this.f, Integer.valueOf(Arrays.hashCode(this.h)), this.l, this.n});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.l(parcel, 1, this.a);
        d09.l(parcel, 2, this.b);
        d09.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        d09.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        d09.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        d09.l(parcel, 6, this.f);
        d09.o(parcel, 7, this.h, i);
        d09.l(parcel, 11, this.l);
        d09.k(parcel, 12, this.n, i);
        d09.s(parcel, r);
    }
}
