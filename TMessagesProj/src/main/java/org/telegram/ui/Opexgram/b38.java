package org.telegram.ui.Opexgram;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

public final class b38 extends p87 {
    public b38(IBinder binder, String descriptor, byte discriminator) {
        super(binder, descriptor, discriminator);
    }

    public final wk7 x() {
        wk7 wk7Var;
        Parcel o = o(p(), 4);
        IBinder readStrongBinder = o.readStrongBinder();
        if (readStrongBinder == null) {
            wk7Var = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate");
            wk7Var = queryLocalInterface instanceof wk7 ? (wk7) queryLocalInterface : new wk7(readStrongBinder, "com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate", (byte) 6);
        }
        o.recycle();
        return wk7Var;
    }

    public final d69 y(p44 p44Var) {
        d69 d69Var;
        Parcel p = p();
        fq7.c(p, p44Var);
        p.writeInt(0);
        Parcel o = o(p, 3);
        IBinder readStrongBinder = o.readStrongBinder();
        if (readStrongBinder == null) {
            d69Var = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IMapViewDelegate");
            d69Var = queryLocalInterface instanceof d69 ? (d69) queryLocalInterface : new d69(readStrongBinder, "com.google.android.gms.maps.internal.IMapViewDelegate", (byte) 6);
        }
        o.recycle();
        return d69Var;
    }

    public final kr8 z() {
        kr8 rf8Var;
        Parcel o = o(p(), 5);
        IBinder readStrongBinder = o.readStrongBinder();
        if (readStrongBinder == null) {
            rf8Var = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate");
            rf8Var = queryLocalInterface instanceof kr8 ? (kr8) queryLocalInterface : new rf8(readStrongBinder, "com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate", (byte) 6);
        }
        o.recycle();
        return rf8Var;
    }
}
