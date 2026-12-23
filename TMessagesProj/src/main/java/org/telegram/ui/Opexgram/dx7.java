package org.telegram.ui.Opexgram;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;

public final class dx7 extends o87 {
    public uu b;
    public final int c;

    public dx7(uu uuVar, int i) {
        super("com.google.android.gms.common.internal.IGmsCallbacks", (byte) 6);
        this.b = uuVar;
        this.c = i;
    }

    @Override
    public boolean b(int code, Parcel request, Parcel reply) {
        throw new AbstractMethodError();
    }

    @Override
    public boolean c(int code, Parcel request, Parcel reply) {
        throw new AbstractMethodError();
    }

    @Override
    public boolean e(Parcel request, int code) {
        throw new AbstractMethodError();
    }

    @Override
    public void f(com.google.android.gms.common.api.Status status, qq1 value) {
        throw new AbstractMethodError();
    }

    @Override
    public void n(com.google.android.gms.common.api.Status status, pk2 value) {
        throw new AbstractMethodError();
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x004d, code lost:

        if (r5.a >= r9.a) goto L24;
     */
    @Override // o87
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            int readInt = parcel.readInt();
            IBinder readStrongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) zp7.a(parcel, Bundle.CREATOR);
            zp7.c(parcel);
            vy8.i(this.b, "onPostInitComplete can be called only once per call to getRemoteService");
            this.b.u(readInt, readStrongBinder, bundle, this.c);
            this.b = null;
        } else if (i == 2) {
            parcel.readInt();
            zp7.c(parcel);
            Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
        } else {
            if (i != 3) {
                return false;
            }
            int readInt2 = parcel.readInt();
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            rw8 rw8Var = (rw8) zp7.a(parcel, rw8.CREATOR);
            zp7.c(parcel);
            uu uuVar = this.b;
            vy8.i(uuVar, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
            vy8.h(rw8Var);
            uuVar.B = rw8Var;
            if (uuVar.x()) {
                uz0 uz0Var = rw8Var.d;
                vg5 n = vg5.n();
                wg5 wg5Var = uz0Var == null ? null : uz0Var.a;
                synchronized (n) {
                    if (wg5Var == null) {
                        wg5Var = vg5.d;
                    } else {
                        wg5 wg5Var2 = (wg5) n.b;
                        if (wg5Var2 != null) {
                        }
                    }
                    n.b = wg5Var;
                }
            }
            Bundle bundle2 = rw8Var.a;
            vy8.i(this.b, "onPostInitComplete can be called only once per call to getRemoteService");
            this.b.u(readInt2, readStrongBinder2, bundle2, this.c);
            this.b = null;
        }
        parcel2.writeNoException();
        return true;
    }
}
