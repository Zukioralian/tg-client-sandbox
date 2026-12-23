package org.telegram.ui.Opexgram;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

public final class z28 extends p87 implements sf8 {
    public z28(IBinder binder, String descriptor, byte discriminator) {
        super(binder, descriptor, discriminator);
    }

    public final sw7 x(p44 p44Var, kw8 kw8Var) throws RemoteException {
        sw7 sw7Var;
        Parcel p = p();
        int i = iq7.a;
        p.writeStrongBinder(p44Var);
        p.writeInt(1);
        kw8Var.writeToParcel(p, 0);
        Parcel r = r(p, 1);
        IBinder readStrongBinder = r.readStrongBinder();
        if (readStrongBinder == null) {
            sw7Var = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabeler");
            sw7Var = queryLocalInterface instanceof sw7 ? (sw7) queryLocalInterface : new sw7(readStrongBinder, "com.google.android.gms.vision.label.internal.client.INativeImageLabeler", (byte) 7);
        }
        r.recycle();
        return sw7Var;
    }
}
