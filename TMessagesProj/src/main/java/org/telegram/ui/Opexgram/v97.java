package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class v97 extends x2 {
    public static final Parcelable.Creator<v97> CREATOR = new ji3((byte) 25);
    public final String a;

    public v97(String str) {
        str.getClass();
        this.a = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = d09.r(parcel, 20293);
        d09.l(parcel, 1, this.a);
        d09.s(parcel, r);
    }
}
