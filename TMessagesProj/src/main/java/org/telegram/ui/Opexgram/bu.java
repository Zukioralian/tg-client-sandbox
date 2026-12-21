package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class bu extends x2 {
    public static final Parcelable.Creator<bu> CREATOR = new vn8((byte) 29);
    public String a;
    public String b;
    public int c;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.l(parcel, 2, this.a);
        d09.l(parcel, 3, this.b);
        int i2 = this.c;
        d09.q(parcel, 4, 4);
        parcel.writeInt(i2);
        d09.s(parcel, r);
    }
}
