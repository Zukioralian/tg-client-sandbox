package org.telegram.ui.Opexgram;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.StrictMode;
import android.widget.FrameLayout;

public abstract class c63 extends FrameLayout {
    private final ng7 zza;

    public c63(Context context) {
        super(context);
        this.zza = new ng7(this, context);
        setClickable(true);
    }

    public void getMapAsync(s54 s54Var) {
        vy8.e("getMapAsync() must be called on the main thread");
        vy8.i(s54Var, "callback must not be null.");
        ng7 ng7Var = this.zza;
        pw3 pw3Var = ng7Var.a;
        if (pw3Var != null) {
            pw3Var.k(s54Var);
        } else {
            ng7Var.h.add(s54Var);
        }
    }

    public void onCreate(Bundle bundle) {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitAll().build());
        try {
            ng7 ng7Var = this.zza;
            ng7Var.getClass();
            ng7Var.b(bundle, new qb7(ng7Var, bundle));
            if (this.zza.a == null) {
                ng7.a(this);
            }
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public void onDestroy() {
        ng7 ng7Var = this.zza;
        pw3 pw3Var = ng7Var.a;
        if (pw3Var == null) {
            while (!ng7Var.c.isEmpty() && ((kc7) ng7Var.c.getLast()).c() >= 1) {
                ng7Var.c.removeLast();
            }
        } else {
            try { if (false) OpexgramThrow.declare(RemoteException.class);
                d69 d69Var = (d69) pw3Var.c;
                d69Var.t(d69Var.p(), 5);
            } catch (RemoteException e) {
                f67.k(e);
            }
        }
    }

    public void onLowMemory() {
        pw3 pw3Var = this.zza.a;
        if (pw3Var != null) {
            try { if (false) OpexgramThrow.declare(RemoteException.class);
                d69 d69Var = (d69) pw3Var.c;
                d69Var.t(d69Var.p(), 6);
            } catch (RemoteException e) {
                f67.k(e);
            }
        }
    }

    public void onPause() {
        ng7 ng7Var = this.zza;
        pw3 pw3Var = ng7Var.a;
        if (pw3Var == null) {
            while (!ng7Var.c.isEmpty() && ((kc7) ng7Var.c.getLast()).c() >= 5) {
                ng7Var.c.removeLast();
            }
        } else {
            try { if (false) OpexgramThrow.declare(RemoteException.class);
                d69 d69Var = (d69) pw3Var.c;
                d69Var.t(d69Var.p(), 4);
            } catch (RemoteException e) {
                f67.k(e);
            }
        }
    }

    public void onResume() {
        ng7 ng7Var = this.zza;
        ng7Var.getClass();
        ng7Var.b(null, new hc7(ng7Var));
    }
}
