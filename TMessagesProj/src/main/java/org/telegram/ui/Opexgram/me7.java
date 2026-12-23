package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class me7 extends x2 {
    public static final Parcelable.Creator<me7> CREATOR = new yi7((byte) 15);
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String h;
    public String l;
    public String n;
    public boolean p;
    public String r;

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
        boolean z = this.p;
        d09.q(parcel, 11, 4);
        parcel.writeInt(z ? 1 : 0);
        d09.l(parcel, 12, this.r);
        d09.s(parcel, r);
    }
}
