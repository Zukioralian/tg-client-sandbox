package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class h69 extends x2 {
    public static final Parcelable.Creator<h69> CREATOR = new t99((byte) 5);
    public final int a;

    public h69(int i) {
        this.a = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        d09.s(parcel, r);
    }
}
