package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class c28 extends x2 {
    public static final Parcelable.Creator<c28> CREATOR = new py7((byte) 12);
    public final int a;
    public final boolean b;

    public c28(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        d09.q(parcel, 3, 4);
        parcel.writeInt(this.b ? 1 : 0);
        d09.s(parcel, r);
    }
}
