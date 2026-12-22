package org.telegram.ui.Opexgram;
import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

public final class ct4 extends x2 {
    public static final Parcelable.Creator<ct4> CREATOR = new up9((byte) 18);
    public PendingIntent a;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.k(parcel, 1, this.a, i);
        d09.s(parcel, r);
    }
}
