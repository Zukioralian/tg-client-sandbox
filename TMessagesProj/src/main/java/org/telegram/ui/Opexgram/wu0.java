package org.telegram.ui.Opexgram;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;

public final class wu0 extends x2 {
    public static final Parcelable.Creator<wu0> CREATOR = new ke7((byte) 1);
    public final Intent a;

    public wu0(Intent intent) {
        this.a = intent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.k(parcel, 1, this.a, i);
        d09.s(parcel, r);
    }
}
