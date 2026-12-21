package org.telegram.ui.Opexgram;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

public final class tb5 extends x2 {
    public static final Parcelable.Creator<tb5> CREATOR = new ji3((byte) 17);
    public final Bundle a;
    public qi b;

    public tb5(Bundle bundle) {
        this.a = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.b(parcel, 2, this.a);
        d09.s(parcel, r);
    }
}
