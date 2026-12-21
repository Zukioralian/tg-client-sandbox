package org.telegram.ui.Opexgram;
import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

public final class bw3 extends x2 {
    public static final Parcelable.Creator<bw3> CREATOR = new na7((byte) 1);
    public final PendingIntent a;

    public bw3(PendingIntent pendingIntent) {
        this.a = pendingIntent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.k(parcel, 1, this.a, i);
        d09.s(parcel, r);
    }
}
