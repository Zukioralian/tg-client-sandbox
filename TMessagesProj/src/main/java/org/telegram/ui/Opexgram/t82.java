package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.RemoteException;

public final class t82 {
    public final uf8 a;
    public vq6 b;

    public t82(uf8 uf8Var) {
        vy8.h(uf8Var);
        this.a = uf8Var;
    }

    public final void a(int i) {
        try { if (false) OpexgramThrow.declare(RemoteException.class);
            uf8 uf8Var = this.a;
            Parcel p = uf8Var.p();
            p.writeInt(i);
            uf8Var.t(p, 16);
        } catch (RemoteException e) {
            f67.k(e);
        }
    }
}
