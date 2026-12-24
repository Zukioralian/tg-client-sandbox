package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class dr2 extends x2 {
    public static final Parcelable.Creator<dr2> CREATOR = new vp7((byte) (22));
    public String a;
    public String b;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.l(parcel, 2, this.a);
        d09.l(parcel, 3, this.b);
        d09.s(parcel, r);
    }
}
