package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class t33 extends x2 {
    public static final Parcelable.Creator<t33> CREATOR = new vn8((byte) 12);
    public String a;
    public u33 b;
    public ag6 c;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.l(parcel, 2, this.a);
        d09.k(parcel, 3, this.b, i);
        d09.k(parcel, 5, this.c, i);
        d09.s(parcel, r);
    }
}
