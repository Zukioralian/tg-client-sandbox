package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class n97 extends x2 {
    public static final Parcelable.Creator<n97> CREATOR = new ji3((byte) 22);
    public final int a;
    public final String b;
    public final int c;

    public n97(int i, int i2, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
        this.c = i2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = d09.r(parcel, 20293);
        d09.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        d09.l(parcel, 2, this.b);
        d09.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        d09.s(parcel, r);
    }
}
