package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class tt extends x2 {
    public static final Parcelable.Creator<tt> CREATOR = new py7((byte) 18);
    public xt a;
    public String b;
    public String c;
    public yt[] d;
    public vt[] e;
    public String[] f;
    public qt[] h;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.k(parcel, 2, this.a, i);
        d09.l(parcel, 3, this.b);
        d09.l(parcel, 4, this.c);
        d09.o(parcel, 5, this.d, i);
        d09.o(parcel, 6, this.e, i);
        d09.m(parcel, 7, this.f);
        d09.o(parcel, 8, this.h, i);
        d09.s(parcel, r);
    }
}
