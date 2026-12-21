package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class vw8 extends x2 {
    public static final Parcelable.Creator<vw8> CREATOR = new vn8((byte) 21);
    public final boolean a;

    public vw8(boolean z) {
        this.a = z;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.q(parcel, 2, 4);
        parcel.writeInt(this.a ? 1 : 0);
        d09.s(parcel, r);
    }
}
