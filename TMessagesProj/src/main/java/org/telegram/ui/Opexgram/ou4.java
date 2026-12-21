package org.telegram.ui.Opexgram;
import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

public final class ou4 extends x2 {
    public static final Parcelable.Creator<ou4> CREATOR = new ji3((byte) 8);
    public final PendingIntent a;

    public ou4(PendingIntent pendingIntent) {
        pendingIntent.getClass();
        this.a = pendingIntent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = d09.r(parcel, 20293);
        d09.k(parcel, 1, this.a, i);
        d09.s(parcel, r);
    }
}
