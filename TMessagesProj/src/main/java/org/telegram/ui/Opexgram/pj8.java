package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class pj8 extends x2 {
    public static final Parcelable.Creator<pj8> CREATOR = new z68((byte) 17);
    public final String a;
    public final String b;
    public final long c;

    public pj8(long j, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.l(parcel, 2, this.a);
        d09.l(parcel, 3, this.b);
        d09.q(parcel, 4, 8);
        parcel.writeLong(this.c);
        d09.s(parcel, r);
    }
}
