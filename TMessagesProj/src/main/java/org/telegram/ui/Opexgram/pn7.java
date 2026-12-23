package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.Iterator;

public final /* synthetic */ class pn7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fo7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ pn7(fo7 fo7Var, int i, byte b) {
        this.a = b;
        this.b = fo7Var;
        this.c = i;
    }

    private final void a() {
        fo7 fo7Var = this.b;
        mo7 mo7Var = fo7Var.c;
        mo7Var.y = -1;
        mo7Var.z = -1;
        mo7Var.u = null;
        mo7Var.v = null;
        mo7Var.w = 0.0d;
        mo7Var.j();
        mo7Var.x = false;
        mo7Var.A = null;
        mo7 mo7Var2 = fo7Var.c;
        mo7Var2.G = (byte) 1;
        int i = this.c;
        synchronized (mo7Var2.F) {
            Iterator it = fo7Var.c.F.iterator();
            while (it.hasNext()) {
                vh7 vh7Var = ((af7) it.next()).a.e;
                if (vh7Var != null) {
                    try {
                        sz0 sz0Var = new sz0(i, null, null);
                        jh7 jh7Var = (jh7) vh7Var;
                        Parcel p = jh7Var.p();
                        wp7.c(p, sz0Var);
                        CastSdkAdapter.call(jh7Var, p, 3);
                    } catch (RemoteException e) {
                        sa0.m.a(e, "Unable to call %s on %s.", "onDisconnected", vh7.class.getSimpleName());
                    }
                }
            }
        }
        fo7Var.c.h();
        mo7 mo7Var3 = fo7Var.c;
        ix2 ix2Var = vg5.i(mo7Var3.g, mo7Var3.l, "castDeviceControllerListenerKey").b;
        vy8.i(ix2Var, "Key must not be null");
        mo7Var3.c(ix2Var, 8415);
    }

    private final void b() {
        fo7 fo7Var = this.b;
        int i = this.c;
        mo7 mo7Var = fo7Var.c;
        if (i == 0) {
            mo7Var.G = (byte) 2;
            mo7Var.n = true;
            mo7Var.o = true;
            synchronized (mo7Var.F) {
                Iterator it = fo7Var.c.F.iterator();
                while (it.hasNext()) {
                    ((af7) it.next()).a();
                }
            }
            return;
        }
        mo7Var.G = (byte) 1;
        synchronized (mo7Var.F) {
            Iterator it2 = fo7Var.c.F.iterator();
            while (it2.hasNext()) {
                vh7 vh7Var = ((af7) it2.next()).a.e;
                if (vh7Var != null) {
                    try {
                        sz0 sz0Var = new sz0(i, null, null);
                        jh7 jh7Var = (jh7) vh7Var;
                        Parcel p = jh7Var.p();
                        wp7.c(p, sz0Var);
                        CastSdkAdapter.call(jh7Var, p, 3);
                    } catch (RemoteException e) {
                        sa0.m.a(e, "Unable to call %s on %s.", "onConnectionFailed", vh7.class.getSimpleName());
                    }
                }
            }
        }
        fo7Var.c.h();
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                a();
                return;
            case 1:
                b();
                return;
            case 2:
                this.b.c.E.b(this.c);
                return;
            default:
                fo7 fo7Var = this.b;
                mo7 mo7Var = fo7Var.c;
                mo7Var.G = (byte) 3;
                int i = this.c;
                synchronized (mo7Var.F) {
                    Iterator it = fo7Var.c.F.iterator();
                    while (it.hasNext()) {
                        vh7 vh7Var = ((af7) it.next()).a.e;
                        if (vh7Var != null) {
                            try {
                                jh7 jh7Var = (jh7) vh7Var;
                                Parcel p = jh7Var.p();
                                p.writeInt(i);
                                CastSdkAdapter.call(jh7Var, p, 2);
                            } catch (RemoteException e) {
                                sa0.m.a(e, "Unable to call %s on %s.", "onConnectionSuspended", vh7.class.getSimpleName());
                            }
                        }
                    }
                }
                return;
        }
    }
}
