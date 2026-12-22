package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class n28 extends x2 {
    public static final Parcelable.Creator<n28> CREATOR = new py7((byte) 13);
    public final int a;
    public final boolean b;
    public final boolean c;

    public n28(int i, boolean z, boolean z2) {
        this.a = i;
        this.b = z;
        this.c = z2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        d09.q(parcel, 3, 4);
        parcel.writeInt(this.b ? 1 : 0);
        d09.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        d09.s(parcel, r);
    }
}
