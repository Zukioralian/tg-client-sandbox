package org.telegram.ui.Opexgram;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

public final class dh7 extends p87 {
    public dh7(IBinder binder, String descriptor, byte kind) {
        super(binder, descriptor, kind);
    }

    public final rr8 A(p44 p44Var, if7 if7Var, int i, int i2) throws android.os.RemoteException {
        rr8 vf8Var;
        Parcel p = p();
        wp7.d(p, p44Var);
        wp7.d(p, if7Var);
        p.writeInt(i);
        p.writeInt(i2);
        p.writeInt(0);
        p.writeLong(2097152L);
        p.writeInt(5);
        p.writeInt(333);
        p.writeInt(10000);
        Parcel r = r(p, 6);
        IBinder readStrongBinder = r.readStrongBinder();
        int i3 = cm8.b;
        if (readStrongBinder == null) {
            vf8Var = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            vf8Var = queryLocalInterface instanceof rr8 ? (rr8) queryLocalInterface : new vf8(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
        }
        r.recycle();
        return vf8Var;
    }

    public final rr8 B(p44 p44Var, p44 p44Var2, if7 if7Var, int i, int i2) throws android.os.RemoteException {
        rr8 vf8Var;
        Parcel p = p();
        wp7.d(p, p44Var);
        wp7.d(p, p44Var2);
        wp7.d(p, if7Var);
        p.writeInt(i);
        p.writeInt(i2);
        p.writeInt(0);
        p.writeLong(2097152L);
        p.writeInt(5);
        p.writeInt(333);
        p.writeInt(10000);
        Parcel r = r(p, 7);
        IBinder readStrongBinder = r.readStrongBinder();
        int i3 = cm8.b;
        if (readStrongBinder == null) {
            vf8Var = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            vf8Var = queryLocalInterface instanceof rr8 ? (rr8) queryLocalInterface : new vf8(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
        }
        r.recycle();
        return vf8Var;
    }

    public final vh7 x(ra0 ra0Var, xh2 xh2Var, if7 if7Var) throws android.os.RemoteException {
        vh7 jh7Var;
        Parcel p = p();
        wp7.c(p, ra0Var);
        wp7.d(p, xh2Var);
        wp7.d(p, if7Var);
        Parcel r = r(p, 3);
        IBinder readStrongBinder = r.readStrongBinder();
        int i = oh7.b;
        if (readStrongBinder == null) {
            jh7Var = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastSession");
            jh7Var = queryLocalInterface instanceof vh7 ? (vh7) queryLocalInterface : new jh7(readStrongBinder, "com.google.android.gms.cast.framework.ICastSession", (byte) 3);
        }
        r.recycle();
        return jh7Var;
    }

    public final cj7 y(p44 p44Var, xh2 xh2Var, xh2 xh2Var2) throws android.os.RemoteException {
        cj7 ri7Var;
        Parcel p = p();
        wp7.d(p, p44Var);
        wp7.d(p, xh2Var);
        wp7.d(p, xh2Var2);
        Parcel r = r(p, 5);
        IBinder readStrongBinder = r.readStrongBinder();
        int i = ti7.b;
        if (readStrongBinder == null) {
            ri7Var = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IReconnectionService");
            ri7Var = queryLocalInterface instanceof cj7 ? (cj7) queryLocalInterface : new ri7(readStrongBinder, "com.google.android.gms.cast.framework.IReconnectionService", (byte) 3);
        }
        r.recycle();
        return ri7Var;
    }

    public final vj7 z(String str, String str2, if7 if7Var) throws android.os.RemoteException {
        vj7 ij7Var;
        Parcel p = p();
        p.writeString(str);
        p.writeString(str2);
        wp7.d(p, if7Var);
        Parcel r = r(p, 2);
        IBinder readStrongBinder = r.readStrongBinder();
        int i = rj7.b;
        if (readStrongBinder == null) {
            ij7Var = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ISession");
            ij7Var = queryLocalInterface instanceof vj7 ? (vj7) queryLocalInterface : new ij7(readStrongBinder, "com.google.android.gms.cast.framework.ISession", (byte) 3);
        }
        r.recycle();
        return ij7Var;
    }
}
