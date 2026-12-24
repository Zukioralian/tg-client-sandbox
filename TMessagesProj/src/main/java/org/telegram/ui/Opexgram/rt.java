package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class rt extends x2 {
    public static final Parcelable.Creator<rt> CREATOR = new vp7((byte) (20));
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public boolean h;
    public String l;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        int i2 = this.a;
        d09.q(parcel, 2, 4);
        parcel.writeInt(i2);
        int i3 = this.b;
        d09.q(parcel, 3, 4);
        parcel.writeInt(i3);
        int i4 = this.c;
        d09.q(parcel, 4, 4);
        parcel.writeInt(i4);
        int i5 = this.d;
        d09.q(parcel, 5, 4);
        parcel.writeInt(i5);
        int i6 = this.e;
        d09.q(parcel, 6, 4);
        parcel.writeInt(i6);
        int i7 = this.f;
        d09.q(parcel, 7, 4);
        parcel.writeInt(i7);
        boolean z = this.h;
        d09.q(parcel, 8, 4);
        parcel.writeInt(z ? 1 : 0);
        d09.l(parcel, 9, this.l);
        d09.s(parcel, r);
    }
}
