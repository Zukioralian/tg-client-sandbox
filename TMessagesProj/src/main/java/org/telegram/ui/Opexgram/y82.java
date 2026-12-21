package org.telegram.ui.Opexgram;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

public final class y82 extends x2 {
    public static final Parcelable.Creator<y82> CREATOR = new ji3((byte) 27);
    public final int a;
    public final int b;
    public final Bundle c;

    public y82(int i, int i2, Bundle bundle) {
        this.a = i;
        this.b = i2;
        this.c = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        d09.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        d09.b(parcel, 3, this.c);
        d09.s(parcel, r);
    }
}
