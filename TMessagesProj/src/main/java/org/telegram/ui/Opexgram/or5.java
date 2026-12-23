package org.telegram.ui.Opexgram;
import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;

public final class or5 {
    public static final y03 c = new y03("SessionManager", null);
    public final ck7 a;
    public final Context b;

    public or5(ck7 ck7Var, Context context) {
        this.a = ck7Var;
        this.b = context;
    }

    public final void a(pr5 pr5Var) {
        vy8.e("Must be called from the main thread.");
        try {
            ck7 ck7Var = this.a;
            um7 um7Var = new um7(pr5Var);
            Parcel p = ck7Var.p();
            wp7.d(p, um7Var);
            CastSdkAdapter.call(ck7Var, p, 2);
        } catch (RemoteException e) {
            c.a(e, "Unable to call %s on %s.", "addSessionManagerListener", ck7.class.getSimpleName());
        }
    }

    public final void b(boolean z) {
        y03 y03Var = c;
        vy8.e("Must be called from the main thread.");
        try {
            Log.i(y03Var.a, y03Var.d("End session for %s", this.b.getPackageName()));
            ck7 ck7Var = this.a;
            Parcel p = ck7Var.p();
            int i = wp7.a;
            p.writeInt(1);
            p.writeInt(z ? 1 : 0);
            CastSdkAdapter.call(ck7Var, p, 6);
        } catch (RemoteException e) {
            y03Var.a(e, "Unable to call %s on %s.", "endCurrentSession", ck7.class.getSimpleName());
        }
    }

    public final sa0 c() {
        vy8.e("Must be called from the main thread.");
        jr5 d = d();
        if (d == null || !(d instanceof sa0)) {
            return null;
        }
        return (sa0) d;
    }

    public final jr5 d() {
        vy8.e("Must be called from the main thread.");
        try {
            ck7 ck7Var = this.a;
            Parcel r = CastSdkAdapter.query(ck7Var, ck7Var.p(), 1);
            xh2 r2 = p44.r(r.readStrongBinder());
            r.recycle();
            return (jr5) p44.s(r2);
        } catch (RemoteException e) {
            c.a(e, "Unable to call %s on %s.", "getWrappedCurrentSession", ck7.class.getSimpleName());
            return null;
        }
    }
}
