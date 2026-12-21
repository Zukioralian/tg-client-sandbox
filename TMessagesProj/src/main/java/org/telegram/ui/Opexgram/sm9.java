package org.telegram.ui.Opexgram;
import android.os.IBinder;
import android.os.IInterface;

public final class sm9 implements IInterface {
    public final IBinder a;

    public sm9(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.a;
    }
}
