package org.telegram.ui.Opexgram;
import android.app.PendingIntent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

public final class ly7 extends x2 {
    public static final Parcelable.Creator<ly7> CREATOR = new py7((byte) 1);
    public final int a;
    public final ay7 b;
    public final hp9 c;
    public final xk9 d;
    public final PendingIntent e;
    public final z19 f;
    public final String h;

    public ly7(int i, ay7 ay7Var, IBinder iBinder, IBinder iBinder2, PendingIntent pendingIntent, IBinder iBinder3, String str) {
        hp9 hp9Var;
        xk9 xk9Var;
        this.a = i;
        this.b = ay7Var;
        z19 z19Var = null;
        if (iBinder != null) {
            int i2 = io9.b;
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.ILocationListener");
            hp9Var = queryLocalInterface instanceof hp9 ? (hp9) queryLocalInterface : new tm9(iBinder, "com.google.android.gms.location.ILocationListener", (byte) 5);
        } else {
            hp9Var = null;
        }
        this.c = hp9Var;
        this.e = pendingIntent;
        if (iBinder2 != null) {
            int i3 = tv7.c;
            IInterface queryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
            xk9Var = queryLocalInterface2 instanceof xk9 ? (xk9) queryLocalInterface2 : new gh9(iBinder2, "com.google.android.gms.location.ILocationCallback", (byte) 5);
        } else {
            xk9Var = null;
        }
        this.d = xk9Var;
        if (iBinder3 != null) {
            IInterface queryLocalInterface3 = iBinder3.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
            z19Var = queryLocalInterface3 instanceof z19 ? (z19) queryLocalInterface3 : new qr8(iBinder3, "com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 5);
        }
        this.f = z19Var;
        this.h = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        d09.k(parcel, 2, this.b, i);
        hp9 hp9Var = this.c;
        d09.f(parcel, 3, hp9Var == null ? null : hp9Var.asBinder());
        d09.k(parcel, 4, this.e, i);
        xk9 xk9Var = this.d;
        d09.f(parcel, 5, xk9Var == null ? null : xk9Var.asBinder());
        z19 z19Var = this.f;
        d09.f(parcel, 6, z19Var != null ? z19Var.asBinder() : null);
        d09.l(parcel, 8, this.h);
        d09.s(parcel, r);
    }
}
