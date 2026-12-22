package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class k88 extends x2 {
    public static final Parcelable.Creator<k88> CREATOR = new z68((byte) 10);
    public final String a;

    public k88(String str) {
        this.a = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.l(parcel, 2, this.a);
        d09.s(parcel, r);
    }
}
