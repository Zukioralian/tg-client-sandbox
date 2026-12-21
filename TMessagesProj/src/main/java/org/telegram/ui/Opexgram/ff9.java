package org.telegram.ui.Opexgram;
import android.os.IBinder;
import android.os.IInterface;

public final class ff9 implements IInterface {
    public final IBinder a;

    public ff9(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.a;
    }
}
