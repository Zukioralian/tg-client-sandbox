package org.telegram.ui.Opexgram;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

public final class we7 implements IInterface {
    public final IBinder a;

    public we7(IBinder iBinder) {
        this.a = iBinder;
    }

    public final void a(dx7 dx7Var, n62 n62Var) {
        try {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.google.android.gms.common.internal.IGmsServiceBroker");
            obtain.writeStrongBinder(dx7Var);
            obtain.writeInt(1);
            t99.a(n62Var, obtain, 0);
            this.a.transact(46, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.a;
    }
}
