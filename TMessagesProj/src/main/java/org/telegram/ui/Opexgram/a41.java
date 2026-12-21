package org.telegram.ui.Opexgram;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

public final class a41 extends x2 {
    public static final Parcelable.Creator<a41> CREATOR = new d50((byte) 12);
    public final String a;
    public final Bundle b;

    public a41(String str, Bundle bundle) {
        str.getClass();
        bundle.getClass();
        this.a = str;
        this.b = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = d09.r(parcel, 20293);
        d09.l(parcel, 1, this.a);
        d09.b(parcel, 2, this.b);
        d09.s(parcel, r);
    }
}
