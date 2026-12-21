package org.telegram.ui.Opexgram;
import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

public final class qv extends x2 {
    public static final Parcelable.Creator<qv> CREATOR = new na7((byte) 18);
    public final PendingIntent a;

    public qv(PendingIntent pendingIntent) {
        vy8.h(pendingIntent);
        this.a = pendingIntent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.k(parcel, 1, this.a, i);
        d09.s(parcel, r);
    }
}
