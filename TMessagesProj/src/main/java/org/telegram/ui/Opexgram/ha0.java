package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

public final class ha0 extends x2 {
    public static final Parcelable.Creator<ha0> CREATOR = new z68((byte) 12);
    public ArrayList a;
    public boolean b;
    public boolean c;
    public int d;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.h(parcel, 1, this.a);
        boolean z = this.b;
        d09.q(parcel, 2, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.c;
        d09.q(parcel, 3, 4);
        parcel.writeInt(z2 ? 1 : 0);
        int i2 = this.d;
        d09.q(parcel, 4, 4);
        parcel.writeInt(i2);
        d09.s(parcel, r);
    }
}
