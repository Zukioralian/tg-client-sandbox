package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;

public final class jt0 extends x2 {
    public static final Parcelable.Creator<jt0> CREATOR = new vp7((byte) 2);
    public LatLng a;
    public double b;
    public float c;
    public int d;
    public int e;
    public float f;
    public boolean h;
    public boolean l;
    public ArrayList n;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.k(parcel, 2, this.a, i);
        double d = this.b;
        d09.q(parcel, 3, 8);
        parcel.writeDouble(d);
        float f = this.c;
        d09.q(parcel, 4, 4);
        parcel.writeFloat(f);
        int i2 = this.d;
        d09.q(parcel, 5, 4);
        parcel.writeInt(i2);
        int i3 = this.e;
        d09.q(parcel, 6, 4);
        parcel.writeInt(i3);
        float f2 = this.f;
        d09.q(parcel, 7, 4);
        parcel.writeFloat(f2);
        boolean z = this.h;
        d09.q(parcel, 8, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.l;
        d09.q(parcel, 9, 4);
        parcel.writeInt(z2 ? 1 : 0);
        d09.p(parcel, 10, this.n);
        d09.s(parcel, r);
    }
}
