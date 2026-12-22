package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class wg5 extends x2 {
    public static final Parcelable.Creator<wg5> CREATOR = new ke7((byte) 17);
    public final int a;
    public final boolean b;
    public final boolean c;
    public final int d;
    public final int e;

    public wg5(int i, int i2, int i3, boolean z, boolean z2) {
        this.a = i;
        this.b = z;
        this.c = z2;
        this.d = i2;
        this.e = i3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        d09.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        d09.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        d09.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        d09.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        d09.s(parcel, r);
    }
}
