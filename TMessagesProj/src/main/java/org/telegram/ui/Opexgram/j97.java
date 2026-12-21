package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class j97 extends x2 {
    public static final Parcelable.Creator<j97> CREATOR = new ji3((byte) 21);
    public final String a;

    public j97(String str) {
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
