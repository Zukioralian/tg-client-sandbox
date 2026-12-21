package org.telegram.ui.Opexgram;
import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;

public final class cu extends x2 {
    public static final Parcelable.Creator<cu> CREATOR = new yi7((byte) 14);
    public int a;
    public String b;
    public String c;
    public int d;
    public Point[] e;
    public vt f;
    public yt h;
    public zt l;
    public bu n;
    public au p;
    public wt r;
    public st s;
    public tt t;
    public ut v;
    public byte[] w;
    public boolean x;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        int i2 = this.a;
        d09.q(parcel, 2, 4);
        parcel.writeInt(i2);
        d09.l(parcel, 3, this.b);
        d09.l(parcel, 4, this.c);
        int i3 = this.d;
        d09.q(parcel, 5, 4);
        parcel.writeInt(i3);
        d09.o(parcel, 6, this.e, i);
        d09.k(parcel, 7, this.f, i);
        d09.k(parcel, 8, this.h, i);
        d09.k(parcel, 9, this.l, i);
        d09.k(parcel, 10, this.n, i);
        d09.k(parcel, 11, this.p, i);
        d09.k(parcel, 12, this.r, i);
        d09.k(parcel, 13, this.s, i);
        d09.k(parcel, 14, this.t, i);
        d09.k(parcel, 15, this.v, i);
        d09.c(parcel, 16, this.w);
        boolean z = this.x;
        d09.q(parcel, 17, 4);
        parcel.writeInt(z ? 1 : 0);
        d09.s(parcel, r);
    }
}
