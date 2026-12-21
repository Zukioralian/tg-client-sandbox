package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class wt extends x2 {
    public static final Parcelable.Creator<wt> CREATOR = new vn8((byte) 11);
    public double a;
    public double b;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        double d = this.a;
        d09.q(parcel, 2, 8);
        parcel.writeDouble(d);
        double d2 = this.b;
        d09.q(parcel, 3, 8);
        parcel.writeDouble(d2);
        d09.s(parcel, r);
    }
}
