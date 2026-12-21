package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class za7 extends x2 {
    public static final Parcelable.Creator<za7> CREATOR = new na7((byte) 4);
    public final int a;
    public final String b;
    public final long c;
    public final int d;
    public final boolean e;

    public za7(int i, String str, boolean z, long j, int i2) {
        this.a = i;
        this.b = str;
        this.c = j;
        this.d = i2;
        this.e = z;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        d09.l(parcel, 2, this.b);
        d09.q(parcel, 3, 8);
        parcel.writeLong(this.c);
        d09.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        d09.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        d09.s(parcel, r);
    }
}
