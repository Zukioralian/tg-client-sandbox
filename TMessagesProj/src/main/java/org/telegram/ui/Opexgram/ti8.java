package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class ti8 extends x2 implements o14 {
    public static final Parcelable.Creator<ti8> CREATOR = new z68((byte) 15);
    public final String a;
    public final String b;
    public final int c;
    public final boolean d;

    public ti8(int i, String str, String str2, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ti8) {
            return ((ti8) obj).a.equals(this.a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        StringBuilder s = rq5.s("Node{", this.b, ", id=", this.a, ", hops=");
        s.append(this.c);
        s.append(", isNearby=");
        s.append(this.d);
        s.append("}");
        return s.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.l(parcel, 2, this.a);
        d09.l(parcel, 3, this.b);
        d09.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        d09.q(parcel, 5, 4);
        parcel.writeInt(this.d ? 1 : 0);
        d09.s(parcel, r);
    }
}
