package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class zf9 extends x2 {
    public static final Parcelable.Creator<zf9> CREATOR = new t99((byte) 12);
    public final String a;
    public final float b;
    public final String c;
    public final int d;

    public zf9(float f, int i, String str, String str2) {
        this.a = str;
        this.b = f;
        this.c = str2;
        this.d = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.l(parcel, 1, this.a);
        d09.q(parcel, 2, 4);
        parcel.writeFloat(this.b);
        d09.l(parcel, 3, this.c);
        d09.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        d09.s(parcel, r);
    }
}
