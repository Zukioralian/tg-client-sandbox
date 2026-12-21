package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class f27 extends x2 {
    public static final Parcelable.Creator<f27> CREATOR = new t99((byte) 11);
    public String a;
    public String b;
    public ag6 c;
    public ls6 d;
    public ls6 e;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.l(parcel, 2, this.a);
        d09.l(parcel, 3, this.b);
        d09.k(parcel, 4, this.c, i);
        d09.k(parcel, 5, this.d, i);
        d09.k(parcel, 6, this.e, i);
        d09.s(parcel, r);
    }
}
