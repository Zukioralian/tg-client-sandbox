package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class cw3 extends x2 {
    public static final Parcelable.Creator<cw3> CREATOR = new na7((byte) 5);
    public final int a;
    public final boolean b;

    public cw3(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        d09.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        d09.s(parcel, r);
    }
}
