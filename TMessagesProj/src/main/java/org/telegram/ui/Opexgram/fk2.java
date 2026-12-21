package org.telegram.ui.Opexgram;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

public final class fk2 extends x2 {
    public static final Parcelable.Creator<fk2> CREATOR = new d50((byte) 22);
    public final Bundle a;

    public fk2(Bundle bundle) {
        bundle.getClass();
        this.a = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = d09.r(parcel, 20293);
        d09.b(parcel, 1, this.a);
        d09.s(parcel, r);
    }
}
