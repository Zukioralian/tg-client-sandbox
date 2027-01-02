package org.telegram.ui.Opexgram;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

public final class ai2 implements ci2, IInterface {
    public final IBinder a;

    public ai2(IBinder iBinder) {
        this.a = iBinder;
    }

    public final Parcel a(Parcel parcel, int i) {
        try {
        Parcel obtain = Parcel.obtain();
        try {
            try {
                this.a.transact(i, parcel, obtain, 0);
                obtain.readException();
                return obtain;
            } catch (RuntimeException e) {
                obtain.recycle();
                throw e;
            }
        } finally {
            parcel.recycle();
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.a;
    }
}
