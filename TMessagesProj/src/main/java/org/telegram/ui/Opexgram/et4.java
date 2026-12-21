package org.telegram.ui.Opexgram;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

public final class et4 extends x2 {
    public static final Parcelable.Creator<et4> CREATOR = new ke7((byte) 9);
    public boolean a;
    public boolean b;
    public ha0 c;
    public boolean d;
    public nu5 e;
    public ArrayList f;
    public ot4 h;
    public om6 l;
    public boolean n;
    public String p;
    public Bundle r;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        boolean z = this.a;
        d09.q(parcel, 1, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.b;
        d09.q(parcel, 2, 4);
        parcel.writeInt(z2 ? 1 : 0);
        d09.k(parcel, 3, this.c, i);
        boolean z3 = this.d;
        d09.q(parcel, 4, 4);
        parcel.writeInt(z3 ? 1 : 0);
        d09.k(parcel, 5, this.e, i);
        d09.h(parcel, 6, this.f);
        d09.k(parcel, 7, this.h, i);
        d09.k(parcel, 8, this.l, i);
        boolean z4 = this.n;
        d09.q(parcel, 9, 4);
        parcel.writeInt(z4 ? 1 : 0);
        d09.l(parcel, 10, this.p);
        d09.b(parcel, 11, this.r);
        d09.s(parcel, r);
    }
}
