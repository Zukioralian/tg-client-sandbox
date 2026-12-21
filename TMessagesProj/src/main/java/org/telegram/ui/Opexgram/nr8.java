package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class nr8 extends x2 implements ne7 {
    public static final Parcelable.Creator<nr8> CREATOR = new vn8((byte) 13);
    public final byte a;
    public final byte b;
    public final String c;

    public nr8(byte b, byte b2, String str) {
        this.a = b;
        this.b = b2;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || nr8.class != obj.getClass()) {
            return false;
        }
        nr8 nr8Var = (nr8) obj;
        return this.a == nr8Var.a && this.b == nr8Var.b && this.c.equals(nr8Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((((this.a + 31) * 31) + this.b) * 31);
    }

    public final String toString() {
        return w80.m(xu0.s("AmsEntityUpdateParcelable{, mEntityId=", this.a, ", mAttributeId=", this.b, ", mValue='"), this.c, "'}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        d09.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        d09.l(parcel, 4, this.c);
        d09.s(parcel, r);
    }
}
