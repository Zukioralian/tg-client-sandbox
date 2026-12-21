package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class vt extends x2 {
    public static final Parcelable.Creator<vt> CREATOR = new z68((byte) 11);
    public int a;
    public String b;
    public String c;
    public String d;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        int i2 = this.a;
        d09.q(parcel, 2, 4);
        parcel.writeInt(i2);
        d09.l(parcel, 3, this.b);
        d09.l(parcel, 4, this.c);
        d09.l(parcel, 5, this.d);
        d09.s(parcel, r);
    }
}
