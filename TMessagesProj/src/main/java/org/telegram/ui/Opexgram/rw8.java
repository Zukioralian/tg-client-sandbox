package org.telegram.ui.Opexgram;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

public final class rw8 extends x2 {
    public static final Parcelable.Creator<rw8> CREATOR = new vn8((byte) 19);
    public Bundle a;
    public nt1[] b;
    public int c;
    public uz0 d;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.b(parcel, 1, this.a);
        d09.o(parcel, 2, this.b, i);
        int i2 = this.c;
        d09.q(parcel, 3, 4);
        parcel.writeInt(i2);
        d09.k(parcel, 4, this.d, i);
        d09.s(parcel, r);
    }
}
