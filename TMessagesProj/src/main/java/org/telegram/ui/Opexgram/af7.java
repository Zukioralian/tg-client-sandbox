package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.RemoteException;

public final class af7 {
    public final /* synthetic */ sa0 a;

    public af7(sa0 sa0Var) {
        this.a = sa0Var;
    }

    public final void a() {
        sa0 sa0Var = this.a;
        vh7 vh7Var = sa0Var.e;
        if (vh7Var != null) {
            try {
                sb5 sb5Var = sa0Var.j;
                if (sb5Var != null) {
                    sb5Var.u();
                }
                jh7 jh7Var = (jh7) vh7Var;
                Parcel p = jh7Var.p();
                int i = wp7.a;
                p.writeInt(0);
                CastSdkAdapter.call(jh7Var, p, 1);
            } catch (RemoteException e) {
                sa0.m.a(e, "Unable to call %s on %s.", "onConnected", vh7.class.getSimpleName());
            }
            j95 j95Var = sa0Var.l;
            if (j95Var != null) {
                wv0.r((wv0) j95Var.b, new xr9(new uq7(3)));
            }
        }
    }
}
