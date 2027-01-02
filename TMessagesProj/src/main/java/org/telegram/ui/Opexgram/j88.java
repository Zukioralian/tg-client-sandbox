package org.telegram.ui.Opexgram;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

public final class j88 implements IInterface {
    public final IBinder a;

    public j88(IBinder iBinder) {
        this.a = iBinder;
    }

    public final void a(Parcel parcel, int i) {
        try {
        Parcel obtain = Parcel.obtain();
        try {
            this.a.transact(i, parcel, obtain, 0);
            obtain.readException();
        } finally {
            parcel.recycle();
            obtain.recycle();
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.a;
    }
}
