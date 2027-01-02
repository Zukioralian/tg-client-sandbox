package org.telegram.ui.Opexgram;
import android.os.RemoteException;
import java.util.Objects;

public final class hc7 implements kc7 {
    public final /* synthetic */ ng7 a;

    public hc7(ng7 ng7Var) {
        Objects.requireNonNull(ng7Var);
        this.a = ng7Var;
    }

    @Override // kc7
    public final void a() {
        pw3 pw3Var = this.a.a;
        pw3Var.getClass();
        try { if (false) OpexgramThrow.declare(RemoteException.class);
            d69 d69Var = (d69) pw3Var.c;
            d69Var.t(d69Var.p(), 3);
        } catch (RemoteException e) {
            f67.k(e);
        }
    }

    @Override // kc7
    public final int c() {
        return 5;
    }
}
