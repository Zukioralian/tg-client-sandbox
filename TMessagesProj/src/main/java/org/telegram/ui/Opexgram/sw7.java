package org.telegram.ui.Opexgram;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

public final class sw7 extends p87 {
    public sw7(IBinder binder, String descriptor, byte discriminator) {
        super(binder, descriptor, discriminator);
    }

    public final Parcel label(Parcel request) throws RemoteException {
        return r(request, 1);
    }

    public final void release() throws RemoteException {
        t(p(), 2);
    }
}
