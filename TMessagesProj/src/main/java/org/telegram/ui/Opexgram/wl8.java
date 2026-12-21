package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class wl8 extends x2 {
    public static final Parcelable.Creator<wl8> CREATOR = new vn8((byte) 1);
    public final String a;
    public final String b;
    public final float c;
    public final int d;

    public wl8(float f, int i, String str, String str2) {
        this.b = str2;
        this.c = f;
        this.a = str;
        this.d = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.l(parcel, 2, this.b);
        d09.q(parcel, 3, 4);
        parcel.writeFloat(this.c);
        d09.l(parcel, 4, this.a);
        d09.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        d09.s(parcel, r);
    }
}
