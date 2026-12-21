package org.telegram.ui.Opexgram;
import android.os.IBinder;
import android.os.IInterface;

public final class mm9 implements IInterface {
    public final IBinder a;
    public final String b;

    public mm9(IBinder iBinder, String str) {
        this.a = iBinder;
        this.b = str;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.a;
    }
}
