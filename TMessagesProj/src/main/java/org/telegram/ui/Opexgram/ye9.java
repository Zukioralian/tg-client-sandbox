package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

public final class ye9 extends x2 {
    public static final Parcelable.Creator<ye9> CREATOR = new t99((byte) 16);
    public final String a;
    public final String b;
    public final tv8 c;
    public final String d;
    public final String e;
    public final Float f;
    public final vm9 h;

    public ye9(String str, String str2, tv8 tv8Var, String str3, String str4, Float f, vm9 vm9Var) {
        this.a = str;
        this.b = str2;
        this.c = tv8Var;
        this.d = str3;
        this.e = str4;
        this.f = f;
        this.h = vm9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ye9.class == obj.getClass()) {
            ye9 ye9Var = (ye9) obj;
            if (l99.a(this.a, ye9Var.a) && l99.a(this.b, ye9Var.b) && l99.a(this.c, ye9Var.c) && l99.a(this.d, ye9Var.d) && l99.a(this.e, ye9Var.e) && l99.a(this.f, ye9Var.f) && l99.a(this.h, ye9Var.h)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e, this.f, this.h});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.h);
        String valueOf2 = String.valueOf(this.c);
        StringBuilder s = rq5.s("AppParcelable{title='", this.b, "', developerName='", this.d, "', formattedPrice='");
        s.append(this.e);
        s.append("', starRating=");
        s.append(this.f);
        s.append(", wearDetails=");
        of4.v(s, valueOf, ", deepLinkUri='", this.a, "', icon=");
        return w80.m(s, valueOf2, "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.l(parcel, 1, this.a);
        d09.l(parcel, 2, this.b);
        d09.k(parcel, 3, this.c, i);
        d09.l(parcel, 4, this.d);
        d09.l(parcel, 5, this.e);
        d09.e(parcel, 6, this.f);
        d09.k(parcel, 7, this.h, i);
        d09.s(parcel, r);
    }
}
