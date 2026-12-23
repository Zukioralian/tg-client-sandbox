package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class fp9 extends x2 {
    public static final Parcelable.Creator<fp9> CREATOR = new t99((byte) 29);
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final long e;

    public fp9(int i, int i2, int i3, long j, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        d09.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        d09.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        d09.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        d09.q(parcel, 5, 8);
        parcel.writeLong(this.e);
        d09.s(parcel, r);
    }
}
