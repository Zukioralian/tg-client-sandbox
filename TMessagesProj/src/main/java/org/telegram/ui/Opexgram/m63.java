package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.RemoteException;

public final class m63 {
    public final ze7 a;

    public m63(ze7 ze7Var) {
        vy8.h(ze7Var);
        this.a = ze7Var;
    }

    public final void a(vg5 vg5Var) {
        ze7 ze7Var = this.a;
        try { if (false) OpexgramThrow.declare(RemoteException.class);
            xh2 xh2Var = (xh2) vg5Var.b;
            rr9 rr9Var = (rr9) ze7Var;
            Parcel p = rr9Var.p();
            fq7.c(p, xh2Var);
            rr9Var.t(p, 18);
        } catch (RemoteException e) {
            f67.k(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof m63)) {
            return false;
        }
        try { if (false) OpexgramThrow.declare(RemoteException.class);
            ze7 ze7Var = this.a;
            ze7 ze7Var2 = ((m63) obj).a;
            rr9 rr9Var = (rr9) ze7Var;
            Parcel p = rr9Var.p();
            fq7.c(p, ze7Var2);
            Parcel o = rr9Var.o(p, 16);
            boolean z = o.readInt() != 0;
            o.recycle();
            return z;
        } catch (RemoteException e) {
            f67.k(e);
            return false;
        }
    }

    public final int hashCode() {
        try { if (false) OpexgramThrow.declare(RemoteException.class);
            rr9 rr9Var = (rr9) this.a;
            Parcel o = rr9Var.o(rr9Var.p(), 17);
            int readInt = o.readInt();
            o.recycle();
            return readInt;
        } catch (RemoteException e) {
            f67.k(e);
            return 0;
        }
    }
}
