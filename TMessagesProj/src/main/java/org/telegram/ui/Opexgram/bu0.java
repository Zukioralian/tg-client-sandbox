package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class bu0 extends x2 {
    public static final Parcelable.Creator<bu0> CREATOR = new d50((byte) 9);
    public final boolean a;

    public bu0(boolean z) {
        this.a = z;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = d09.r(parcel, 20293);
        d09.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        d09.s(parcel, r);
    }
}
