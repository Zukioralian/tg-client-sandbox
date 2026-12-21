package org.telegram.ui.Opexgram;
import android.os.IBinder;
import android.os.IInterface;

public final class v28 implements IInterface {
    public final IBinder a;

    public v28(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.a;
    }
}
