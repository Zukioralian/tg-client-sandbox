package org.telegram.ui.Opexgram;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;

public final class n88 extends ee7 {
    public final IBinder g;
    public final /* synthetic */ uu h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n88(uu uuVar, int i, IBinder iBinder, Bundle bundle) {
        super(uuVar, i, bundle);
        this.h = uuVar;
        this.g = iBinder;
    }

    @Override // ee7
    public final boolean a() {
        IBinder iBinder = this.g;
        try {
            vy8.h(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            uu uuVar = this.h;
            String l = uuVar.l();
            j95 j95Var = uuVar.t;
            if (!l.equals(interfaceDescriptor)) {
                String l2 = uuVar.l();
                StringBuilder sb = new StringBuilder(l2.length() + 34 + String.valueOf(interfaceDescriptor).length());
                sb.append("service descriptor mismatch: ");
                sb.append(l2);
                sb.append(" vs. ");
                sb.append(interfaceDescriptor);
                Log.w("GmsClient", sb.toString());
                return false;
            }
            IInterface b = uuVar.b(iBinder);
            if (b == null || !(uuVar.y(2, 4, b) || uuVar.y(3, 4, b))) {
                return false;
            }
            uuVar.z = null;
            Bundle g = uuVar.g();
            if (j95Var == null) {
                return true;
            }
            ((l82) j95Var.b).onConnected(g);
            return true;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }

    @Override // ee7
    public final void b(sz0 sz0Var) {
        uu uuVar = this.h;
        k95 k95Var = uuVar.u;
        if (k95Var != null) {
            ((m82) k95Var.b).onConnectionFailed(sz0Var);
        }
        uuVar.s(sz0Var);
    }
}
