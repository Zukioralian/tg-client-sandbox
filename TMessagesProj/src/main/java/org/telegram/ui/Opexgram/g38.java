package org.telegram.ui.Opexgram;
import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;

public final class g38 implements ServiceConnection {
    public final int a;
    public final /* synthetic */ uu b;

    public g38(uu uuVar, int i) {
        this.b = uuVar;
        this.a = i;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        uu uuVar = this.b;
        if (iBinder == null) {
            uuVar.z();
            return;
        }
        synchronized (uuVar.m) {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
            uuVar.n = (queryLocalInterface == null || !(queryLocalInterface instanceof we7)) ? new we7(iBinder) : (we7) queryLocalInterface;
        }
        uu uuVar2 = this.b;
        int i = this.a;
        zf8 zf8Var = new zf8(uuVar2, 0, null);
        el7 el7Var = uuVar2.k;
        el7Var.sendMessage(el7Var.obtainMessage(7, i, -1, zf8Var));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        uu uuVar = this.b;
        synchronized (uuVar.m) {
            uuVar.n = null;
        }
        uu uuVar2 = this.b;
        int i = this.a;
        el7 el7Var = uuVar2.k;
        el7Var.sendMessage(el7Var.obtainMessage(6, i, 1));
    }
}
