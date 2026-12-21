package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class u33 extends x2 {
    public static final Parcelable.Creator<u33> CREATOR = new vn8((byte) 5);
    public int a;
    public String b;
    public double c;
    public String d;
    public long e;
    public int f;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        int i2 = this.a;
        d09.q(parcel, 2, 4);
        parcel.writeInt(i2);
        d09.l(parcel, 3, this.b);
        double d = this.c;
        d09.q(parcel, 4, 8);
        parcel.writeDouble(d);
        d09.l(parcel, 5, this.d);
        long j = this.e;
        d09.q(parcel, 6, 8);
        parcel.writeLong(j);
        int i3 = this.f;
        d09.q(parcel, 7, 4);
        parcel.writeInt(i3);
        d09.s(parcel, r);
    }
}
