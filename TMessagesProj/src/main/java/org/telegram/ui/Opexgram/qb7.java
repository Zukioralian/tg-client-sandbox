package org.telegram.ui.Opexgram;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.View;
import java.util.Objects;

public final class qb7 implements kc7 {
    public final /* synthetic */ Bundle a;
    public final /* synthetic */ ng7 b;

    public qb7(ng7 ng7Var, Bundle bundle) {
        this.a = bundle;
        Objects.requireNonNull(ng7Var);
        this.b = ng7Var;
    }

    @Override // kc7
    public final void a() {
        pw3 pw3Var = this.b.a;
        Bundle bundle = this.a;
        c63 c63Var = (c63) pw3Var.b;
        d69 d69Var = (d69) pw3Var.c;
        try { if (false) OpexgramThrow.declare(RemoteException.class);
            Bundle bundle2 = new Bundle();
            cr7.b(bundle, bundle2);
            Parcel p = d69Var.p();
            fq7.b(p, bundle2);
            d69Var.t(p, 2);
            cr7.b(bundle2, bundle);
            Parcel o = d69Var.o(d69Var.p(), 8);
            xh2 r = p44.r(o.readStrongBinder());
            o.recycle();
            pw3Var.d = (View) p44.s(r);
            c63Var.removeAllViews();
            c63Var.addView((View) pw3Var.d);
        } catch (RemoteException e) {
            f67.k(e);
        }
    }

    @Override // kc7
    public final int c() {
        return 1;
    }
}
