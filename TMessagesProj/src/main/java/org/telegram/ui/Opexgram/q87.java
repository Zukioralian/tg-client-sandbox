package org.telegram.ui.Opexgram;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.ArrayList;

public final class q87 extends ea7 {
    public final /* synthetic */ IBinder h;
    public final /* synthetic */ s87 l;

    public q87(s87 s87Var, IBinder iBinder) {
        this.h = iBinder;
        this.l = s87Var;
    }

    @Override // ea7
    public final void b() {
        t87 t87Var = (t87) this.l.b;
        t87Var.n = (IInterface) t87Var.i.a(this.h);
        ca7 ca7Var = t87Var.b;
        int i = 0;
        ca7Var.b("linkToDeath", new Object[0]);
        try {
            t87Var.n.asBinder().linkToDeath(t87Var.k, 0);
        } catch (RemoteException e) {
            ca7Var.a(e, "linkToDeath failed", new Object[0]);
        }
        t87Var.g = false;
        ArrayList arrayList = t87Var.d;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
        t87Var.d.clear();
    }
}
