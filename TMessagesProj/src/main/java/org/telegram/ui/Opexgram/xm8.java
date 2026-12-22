package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class xm8 extends x2 {
    public static final Parcelable.Creator<xm8> CREATOR = new z68((byte) 29);
    public final int a;
    public final int b;

    public xm8(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        d09.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        d09.s(parcel, r);
    }
}
