package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class om6 extends x2 {
    public static final Parcelable.Creator<om6> CREATOR = new ke7((byte) 25);
    public int a;
    public String b;
    public String c;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        int i2 = this.a;
        d09.q(parcel, 1, 4);
        parcel.writeInt(i2);
        d09.l(parcel, 2, this.b);
        d09.l(parcel, 3, this.c);
        d09.s(parcel, r);
    }
}
