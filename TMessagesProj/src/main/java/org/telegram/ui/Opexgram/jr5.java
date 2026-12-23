package org.telegram.ui.Opexgram;
import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;

public abstract class jr5 {
    public static final y03 b = new y03("Session", null);
    public final vj7 a;

    public jr5(Context context, String str, String str2) {
        vj7 vj7Var;
        try {
            vj7Var = hg7.b(context).z(str, str2, new if7(this));
        } catch (RemoteException | ew3 e) {
            hg7.a.a(e, "Unable to call %s on %s.", "newSessionImpl", dh7.class.getSimpleName());
            vj7Var = null;
        }
        this.a = vj7Var;
    }

    public final String a() {
        vy8.e("Must be called from the main thread.");
        vj7 vj7Var = this.a;
        if (vj7Var != null) {
            try {
                ij7 ij7Var = (ij7) vj7Var;
                Parcel r = CastSdkAdapter.query(ij7Var, ij7Var.p(), 3);
                String readString = r.readString();
                r.recycle();
                return readString;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getSessionId", vj7.class.getSimpleName());
            }
        }
        return null;
    }

    public final boolean b() {
        vy8.e("Must be called from the main thread.");
        vj7 vj7Var = this.a;
        if (vj7Var != null) {
            try {
                ij7 ij7Var = (ij7) vj7Var;
                Parcel r = CastSdkAdapter.query(ij7Var, ij7Var.p(), 5);
                int i = wp7.a;
                boolean z = r.readInt() != 0;
                r.recycle();
                return z;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "isConnected", vj7.class.getSimpleName());
            }
        }
        return false;
    }

    public final boolean c() {
        vy8.e("Must be called from the main thread.");
        vj7 vj7Var = this.a;
        if (vj7Var != null) {
            try {
                ij7 ij7Var = (ij7) vj7Var;
                Parcel r = CastSdkAdapter.query(ij7Var, ij7Var.p(), 6);
                int i = wp7.a;
                boolean z = r.readInt() != 0;
                r.recycle();
                return z;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "isConnecting", vj7.class.getSimpleName());
            }
        }
        return false;
    }

    public final void d(int i) {
        vj7 vj7Var = this.a;
        if (vj7Var == null) {
            return;
        }
        try {
            ij7 ij7Var = (ij7) vj7Var;
            Parcel p = ij7Var.p();
            p.writeInt(i);
            CastSdkAdapter.call(ij7Var, p, 13);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "notifySessionEnded", vj7.class.getSimpleName());
        }
    }

    public final int e() {
        vy8.e("Must be called from the main thread.");
        vj7 vj7Var = this.a;
        if (vj7Var != null) {
            try {
                ij7 ij7Var = (ij7) vj7Var;
                Parcel r = CastSdkAdapter.query(ij7Var, ij7Var.p(), 17);
                int readInt = r.readInt();
                r.recycle();
                if (readInt >= 211100000) {
                    ij7 ij7Var2 = (ij7) vj7Var;
                    Parcel r2 = CastSdkAdapter.query(ij7Var2, ij7Var2.p(), 18);
                    int readInt2 = r2.readInt();
                    r2.recycle();
                    return readInt2;
                }
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getSessionStartType", vj7.class.getSimpleName());
            }
        }
        return 0;
    }

    public final xh2 f() {
        vj7 vj7Var = this.a;
        if (vj7Var != null) {
            try {
                ij7 ij7Var = (ij7) vj7Var;
                Parcel r = CastSdkAdapter.query(ij7Var, ij7Var.p(), 1);
                xh2 r2 = p44.r(r.readStrongBinder());
                r.recycle();
                return r2;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getWrappedObject", vj7.class.getSimpleName());
            }
        }
        return null;
    }
}
