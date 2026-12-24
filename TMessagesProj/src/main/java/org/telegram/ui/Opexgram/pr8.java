package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class pr8 extends x2 {
    public static final Parcelable.Creator<pr8> CREATOR = new vn8((byte) 15);
    public final String a;
    public final String b;
    public final String c;

    public pr8(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final String toString() {
        return w80.m(rq5.s("DocumentId[packageName=", this.a, ", corpusName=", this.b, ", uri="), this.c, "]");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.l(parcel, 1, this.a);
        d09.l(parcel, 2, this.b);
        d09.l(parcel, 3, this.c);
        d09.s(parcel, r);
    }
}
