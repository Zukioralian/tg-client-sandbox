package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class eu6 extends x2 {
    public static final Parcelable.Creator<eu6> CREATOR = new ji3((byte) 23);
    public final int a;
    public final String b;
    public final int c;

    public eu6(int i, int i2, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eu6)) {
            return false;
        }
        eu6 eu6Var = (eu6) obj;
        return this.a == eu6Var.a && em2.a(this.b, eu6Var.b) && this.c == eu6Var.c;
    }

    public final int hashCode() {
        return xu0.n(this.a * 31, 31, this.b) + this.c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = d09.r(parcel, 20293);
        d09.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        d09.l(parcel, 2, this.b);
        d09.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        d09.s(parcel, r);
    }
}
