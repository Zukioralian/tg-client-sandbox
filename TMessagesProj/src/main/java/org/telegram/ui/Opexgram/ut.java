package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class ut extends x2 {
    public static final Parcelable.Creator<ut> CREATOR = new z68((byte) 26);
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String h;
    public String l;
    public String n;
    public String p;
    public String r;
    public String s;
    public String t;
    public String v;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.l(parcel, 2, this.a);
        d09.l(parcel, 3, this.b);
        d09.l(parcel, 4, this.c);
        d09.l(parcel, 5, this.d);
        d09.l(parcel, 6, this.e);
        d09.l(parcel, 7, this.f);
        d09.l(parcel, 8, this.h);
        d09.l(parcel, 9, this.l);
        d09.l(parcel, 10, this.n);
        d09.l(parcel, 11, this.p);
        d09.l(parcel, 12, this.r);
        d09.l(parcel, 13, this.s);
        d09.l(parcel, 14, this.t);
        d09.l(parcel, 15, this.v);
        d09.s(parcel, r);
    }
}
