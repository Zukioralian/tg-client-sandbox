package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class ah7 extends x2 {
    public static final Parcelable.Creator<ah7> CREATOR = new ke7((byte) (20));
    public final String a;
    public final String b;
    public final int c;
    public final int d;

    public ah7(String str, String str2, int i, int i2) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = i2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.l(parcel, 2, this.a);
        d09.l(parcel, 3, this.b);
        d09.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        d09.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        d09.s(parcel, r);
    }
}
