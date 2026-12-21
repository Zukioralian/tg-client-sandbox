package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class zt extends x2 {
    public static final Parcelable.Creator<zt> CREATOR = new vn8((byte) 17);
    public String a;
    public String b;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.l(parcel, 2, this.a);
        d09.l(parcel, 3, this.b);
        d09.s(parcel, r);
    }
}
