package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class ui2 extends x2 {
    public static final Parcelable.Creator<ui2> CREATOR = new z68((byte) 23);
    public final int a;
    public final int b;
    public final int c;

    public ui2(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        d09.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        d09.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        d09.s(parcel, r);
    }
}
