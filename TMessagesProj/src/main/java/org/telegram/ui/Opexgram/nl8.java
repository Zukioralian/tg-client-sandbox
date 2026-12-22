package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class nl8 extends x2 {
    public static final Parcelable.Creator<nl8> CREATOR = new z68((byte) 20);
    public final int a;

    public nl8(int i) {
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
