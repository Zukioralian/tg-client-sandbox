package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class bm8 extends x2 {
    public static final Parcelable.Creator<bm8> CREATOR = new vn8((byte) 3);
    public final int a;
    public final boolean b;

    public bm8(int i, boolean z) {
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
