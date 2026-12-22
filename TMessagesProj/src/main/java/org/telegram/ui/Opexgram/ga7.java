package org.telegram.ui.Opexgram;
import android.os.IBinder;
import android.os.RemoteException;
import java.util.ArrayList;

public final class ga7 implements IBinder.DeathRecipient {
    public final t87 a;

    public ga7(t87 t87Var) {
        this.a = t87Var;
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        t87 t87Var = this.a;
        int i = 0;
        t87Var.b.b("reportBinderDeath", new Object[0]);
        if (t87Var.j.get() != null) {
            be4.c();
            return;
        }
        t87Var.b.b("%s : Binder has died.", new Object[]{t87Var.c});
        ArrayList arrayList = t87Var.d;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ea7) obj).a(new RemoteException(String.valueOf(t87Var.c).concat(" : Binder has died.")));
        }
        t87Var.d.clear();
        synchronized (t87Var.f) {
            t87Var.e();
        }
    }
}
