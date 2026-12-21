package org.telegram.ui.Opexgram;
import android.os.IBinder;
import android.os.IInterface;

public final class fm8 implements IInterface {
    public final IBinder a;

    public fm8(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.a;
    }
}
