package org.telegram.ui.Opexgram;
import java.util.concurrent.atomic.AtomicReference;

public final class iq9 extends zf7 {
    @Override
    public boolean b(int code, android.os.Parcel data, android.os.Parcel reply) {
        throw new AbstractMethodError();
    }

    @Override
    public boolean c(int code, android.os.Parcel data, android.os.Parcel reply) {
        throw new AbstractMethodError();
    }

    @Override
    public boolean e(android.os.Parcel data, int code) {
        throw new AbstractMethodError();
    }

    @Override
    public void f(com.google.android.gms.common.api.Status status, qq1 result) {
        throw new AbstractMethodError();
    }

    @Override
    public void n(com.google.android.gms.common.api.Status status, pk2 result) {
        throw new AbstractMethodError();
    }

    @Override
    public void s(android.os.Bundle bundle) {
        throw new AbstractMethodError();
    }
    public final AtomicReference c;
    public final ya5 d;

    public iq9(zq9 zq9Var) {
        super((byte) 1);
        this.c = new AtomicReference(zq9Var);
        this.d = new ya5(zq9Var.i, (byte) 3);
    }

    @Override // zf7
    public final void A(df7 df7Var) {
        zq9 zq9Var = (zq9) this.c.get();
        if (zq9Var == null) {
            return;
        }
        zq9.X.b("onDeviceStatusChanged", new Object[0]);
        this.d.post(new z42(zq9Var, df7Var, (byte) 21));
    }

    @Override // zf7
    public final void B(int i) {
        zq9 zq9Var = null;
        zq9 zq9Var2 = (zq9) this.c.getAndSet(null);
        if (zq9Var2 != null) {
            zq9Var2.R = -1;
            zq9Var2.S = -1;
            zq9Var2.F = null;
            zq9Var2.L = null;
            zq9Var2.P = 0.0d;
            zq9Var2.E();
            zq9Var2.M = false;
            zq9Var2.Q = null;
            zq9Var = zq9Var2;
        }
        if (zq9Var != null) {
            zq9.X.b("ICastDeviceControllerListener.onDisconnected: %d", Integer.valueOf(i));
            if (i != 0) {
                int i2 = zq9Var.C.get();
                el7 el7Var = zq9Var.k;
                el7Var.sendMessage(el7Var.obtainMessage(6, i2, 2));
            }
        }
    }

    @Override // zf7
    public final void C(long j) {
        zq9 zq9Var = (zq9) this.c.get();
        if (zq9Var == null) {
            return;
        }
        zq9Var.C(0, j);
    }

    @Override // zf7
    public final void D(int i, long j) {
        zq9 zq9Var = (zq9) this.c.get();
        if (zq9Var == null) {
            return;
        }
        zq9Var.C(i, j);
    }

    @Override // zf7
    public final void E() {
        zq9.X.b("Deprecated callback: \"onStatusreceived\"", new Object[0]);
    }

    @Override // zf7
    public final void G(String str, String str2) {
        zq9 zq9Var = (zq9) this.c.get();
        if (zq9Var == null) {
            return;
        }
        zq9.X.b("Receive (type=text, ns=%s) %s", str, str2);
        this.d.post(new ad5(zq9Var, str, str2, false, (byte) 10));
    }

    @Override // zf7
    public final void r(gi giVar, String str, String str2, boolean z) {
        zq9 zq9Var = (zq9) this.c.get();
        if (zq9Var == null) {
            return;
        }
        zq9Var.F = giVar;
        zq9Var.T = giVar.a;
        zq9Var.U = str2;
        zq9Var.L = str;
        synchronized (zq9.Y) {
        }
    }

    @Override // zf7
    public final void t(int i) {
        if (((zq9) this.c.get()) == null) {
            return;
        }
        synchronized (zq9.Y) {
        }
    }

    @Override // zf7
    public final void u(int i) {
        zq9 zq9Var = (zq9) this.c.get();
        if (zq9Var != null) {
            zq9Var.T = null;
            zq9Var.U = null;
            zq9Var.D(i);
            if (zq9Var.H != null) {
                this.d.post(new gb7(zq9Var, i, (byte) 1));
            }
        }
    }

    @Override // zf7
    public final void v(int i) {
        zq9 zq9Var = (zq9) this.c.get();
        if (zq9Var == null) {
            return;
        }
        zq9Var.D(i);
    }

    @Override // zf7
    public final void w(re7 re7Var) {
        zq9 zq9Var = (zq9) this.c.get();
        if (zq9Var == null) {
            return;
        }
        zq9.X.b("onApplicationStatusChanged", new Object[0]);
        this.d.post(new gv7(zq9Var, re7Var, (byte) 22));
    }

    @Override // zf7
    public final void x(int i) {
        zq9 zq9Var = (zq9) this.c.get();
        if (zq9Var == null) {
            return;
        }
        zq9Var.D(i);
    }

    @Override // zf7
    public final void y(String str, byte[] bArr) {
        if (((zq9) this.c.get()) == null) {
            return;
        }
        zq9.X.b("IGNORING: Receive (type=binary, ns=%s) <%d bytes>", str, Integer.valueOf(bArr.length));
    }
}
