package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class i03 extends x2 {
    public static final Parcelable.Creator<i03> CREATOR = new ke7((byte) 8);
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;

    public i03(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = z5;
        this.f = z6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        d09.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        d09.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        d09.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        d09.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        d09.q(parcel, 6, 4);
        parcel.writeInt(this.f ? 1 : 0);
        d09.s(parcel, r);
    }
}
