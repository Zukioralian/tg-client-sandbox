package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;

public final class n63 extends x2 {
    public static final Parcelable.Creator<n63> CREATOR = new vn8((byte) 2);
    public LatLng a;
    public String b;
    public String c;
    public vg5 d;
    public float e;
    public float f;
    public boolean h;
    public boolean l;
    public boolean n;
    public float p;
    public float r;
    public float s;
    public float t;
    public float v;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.k(parcel, 2, this.a, i);
        d09.l(parcel, 3, this.b);
        d09.l(parcel, 4, this.c);
        vg5 vg5Var = this.d;
        d09.f(parcel, 5, vg5Var == null ? null : ((xh2) vg5Var.b).asBinder());
        float f = this.e;
        d09.q(parcel, 6, 4);
        parcel.writeFloat(f);
        float f2 = this.f;
        d09.q(parcel, 7, 4);
        parcel.writeFloat(f2);
        boolean z = this.h;
        d09.q(parcel, 8, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.l;
        d09.q(parcel, 9, 4);
        parcel.writeInt(z2 ? 1 : 0);
        boolean z3 = this.n;
        d09.q(parcel, 10, 4);
        parcel.writeInt(z3 ? 1 : 0);
        float f3 = this.p;
        d09.q(parcel, 11, 4);
        parcel.writeFloat(f3);
        float f4 = this.r;
        d09.q(parcel, 12, 4);
        parcel.writeFloat(f4);
        float f5 = this.s;
        d09.q(parcel, 13, 4);
        parcel.writeFloat(f5);
        float f6 = this.t;
        d09.q(parcel, 14, 4);
        parcel.writeFloat(f6);
        float f7 = this.v;
        d09.q(parcel, 15, 4);
        parcel.writeFloat(f7);
        d09.s(parcel, r);
    }
}
