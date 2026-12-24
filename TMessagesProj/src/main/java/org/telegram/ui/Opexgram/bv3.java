package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class bv3 extends x2 {
    public static final Parcelable.Creator<bv3> CREATOR = new na7((byte) (13));
    public final int a;
    public final int b;
    public final int c;
    public final long d;
    public final long e;
    public final String f;
    public final String h;
    public final int l;
    public final int n;

    public bv3(int i, int i2, int i3, long j, long j2, String str, String str2, int i4, int i5) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = j;
        this.e = j2;
        this.f = str;
        this.h = str2;
        this.l = i4;
        this.n = i5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        d09.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        d09.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        d09.q(parcel, 4, 8);
        parcel.writeLong(this.d);
        d09.q(parcel, 5, 8);
        parcel.writeLong(this.e);
        d09.l(parcel, 6, this.f);
        d09.l(parcel, 7, this.h);
        d09.q(parcel, 8, 4);
        parcel.writeInt(this.l);
        d09.q(parcel, 9, 4);
        parcel.writeInt(this.n);
        d09.s(parcel, r);
    }
}
