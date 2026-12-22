package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class a63 extends x2 {
    public static final Parcelable.Creator<a63> CREATOR = new z68((byte) 24);
    public final String a;

    public a63(String str) {
        vy8.i(str, "json must not be null");
        this.a = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.l(parcel, 2, this.a);
        d09.s(parcel, r);
    }
}
