package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class st extends x2 {
    public static final Parcelable.Creator<st> CREATOR = new z68((byte) 3);
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public rt f;
    public rt h;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.l(parcel, 2, this.a);
        d09.l(parcel, 3, this.b);
        d09.l(parcel, 4, this.c);
        d09.l(parcel, 5, this.d);
        d09.l(parcel, 6, this.e);
        d09.k(parcel, 7, this.f, i);
        d09.k(parcel, 8, this.h, i);
        d09.s(parcel, r);
    }
}
