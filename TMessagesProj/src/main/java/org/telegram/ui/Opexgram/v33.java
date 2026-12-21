package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

public final class v33 extends x2 {
    public static final Parcelable.Creator<v33> CREATOR = new t99((byte) 23);
    public ArrayList E;
    public ArrayList F;
    public ArrayList G;
    public t33 H;
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String h;
    public String l;
    public String n;
    public String p;
    public int r;
    public ArrayList s;
    public ag6 t;
    public ArrayList v;
    public String w;
    public String x;
    public ArrayList y;
    public boolean z;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.l(parcel, 2, this.a);
        d09.l(parcel, 3, this.b);
        d09.l(parcel, 4, this.c);
        d09.l(parcel, 5, this.d);
        d09.l(parcel, 6, this.e);
        d09.l(parcel, 7, this.f);
        d09.l(parcel, 8, this.h);
        d09.l(parcel, 9, this.l);
        d09.l(parcel, 10, this.n);
        d09.l(parcel, 11, this.p);
        int i2 = this.r;
        d09.q(parcel, 12, 4);
        parcel.writeInt(i2);
        d09.p(parcel, 13, this.s);
        d09.k(parcel, 14, this.t, i);
        d09.p(parcel, 15, this.v);
        d09.l(parcel, 16, this.w);
        d09.l(parcel, 17, this.x);
        d09.p(parcel, 18, this.y);
        boolean z = this.z;
        d09.q(parcel, 19, 4);
        parcel.writeInt(z ? 1 : 0);
        d09.p(parcel, 20, this.E);
        d09.p(parcel, 21, this.F);
        d09.p(parcel, 22, this.G);
        d09.k(parcel, 23, this.H, i);
        d09.s(parcel, r);
    }
}
