package org.telegram.ui.Opexgram;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.BinderWrapper;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicLong;
import org.telegram.tgnet.ConnectionsManager;

public final class zq9 extends f82 {
    public static final y03 X = new y03("CastClientImpl", null);
    public static final Object Y = new Object();
    public static final Object Z = new Object();
    public gi F;
    public final CastDevice G;
    public final ur9 H;
    public final HashMap I;
    public final Bundle J;
    public iq9 K;
    public String L;
    public boolean M;
    public boolean N;
    public boolean O;
    public double P;
    public qj7 Q;
    public int R;
    public int S;
    public String T;
    public String U;
    public Bundle V;
    public final HashMap W;

    public zq9(Context context, Looper looper, ny0 ny0Var, CastDevice castDevice, ur9 ur9Var, Bundle bundle, l82 l82Var, m82 m82Var) {
        super(10, ny0Var, l82Var, m82Var, context, looper);
        this.G = castDevice;
        this.H = ur9Var;
        this.J = bundle;
        this.I = new HashMap();
        new AtomicLong(0L);
        this.W = new HashMap();
        this.R = -1;
        this.S = -1;
        this.F = null;
        this.L = null;
        this.P = 0.0d;
        E();
        this.M = false;
        this.Q = null;
        E();
    }

    public final void B() {
        X.b("removing all MessageReceivedCallbacks", new Object[0]);
        synchronized (this.I) {
            this.I.clear();
        }
    }

    public final void C(int i, long j) {
        xu xuVar;
        synchronized (this.W) {
            xuVar = (xu) this.W.remove(Long.valueOf(j));
        }
        if (xuVar != null) {
            xuVar.a(new Status(i));
        }
    }

    public final void D(int i) {
        synchronized (Z) {
        }
    }

    public final void E() {
        CastDevice castDevice = this.G;
        vy8.i(castDevice, "device should not be null");
        if (castDevice.hasCapability(ConnectionsManager.RequestFlagListenAfterCancel) || !castDevice.hasCapability(4) || castDevice.hasCapability(1)) {
            return;
        }
        "Chromecast Audio".equals(castDevice.getModelName());
    }

    @Override // uu
    public final /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.internal.ICastDeviceController");
        return queryLocalInterface instanceof lg7 ? (lg7) queryLocalInterface : new lg7(iBinder);
    }

    @Override // uu
    public final void c() {
        Object[] objArr = {this.K, Boolean.valueOf(q())};
        y03 y03Var = X;
        y03Var.b("disconnect(); ServiceListener=%s, isConnected=%b", objArr);
        iq9 iq9Var = this.K;
        zq9 zq9Var = null;
        this.K = null;
        if (iq9Var != null) {
            zq9 zq9Var2 = (zq9) iq9Var.c.getAndSet(null);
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
                B();
                try { if (false) OpexgramThrow.declare(RemoteException.class);
                    try {
                        ((lg7) k()).x();
                    } finally {
                        super.c();
                    }
                } catch (RemoteException | IllegalStateException e) {
                    y03Var.a(e, "Error while disconnecting the controller interface", new Object[0]);
                }
                return;
            }
        }
        y03Var.b("already disposed, so short-circuiting", new Object[0]);
    }

    @Override // uu
    public final Bundle g() {
        Bundle bundle = this.V;
        if (bundle == null) {
            return null;
        }
        this.V = null;
        return bundle;
    }

    @Override // uu
    public final Bundle h() {
        Bundle bundle = new Bundle();
        X.b("getRemoteService(): mLastApplicationId=%s, mLastSessionId=%s", this.T, this.U);
        CastDevice castDevice = this.G;
        castDevice.getClass();
        bundle.putParcelable("com.google.android.gms.cast.EXTRA_CAST_DEVICE", castDevice);
        bundle.putLong("com.google.android.gms.cast.EXTRA_CAST_FLAGS", 0L);
        Bundle bundle2 = this.J;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        iq9 iq9Var = new iq9(this);
        this.K = iq9Var;
        bundle.putParcelable("listener", new BinderWrapper(iq9Var));
        String str = this.T;
        if (str != null) {
            bundle.putString("last_application_id", str);
            String str2 = this.U;
            if (str2 != null) {
                bundle.putString("last_session_id", str2);
            }
        }
        return bundle;
    }

    @Override // uu
    public final int i() {
        return 12800000;
    }

    @Override // uu
    public final String l() {
        return "com.google.android.gms.cast.internal.ICastDeviceController";
    }

    @Override // uu
    public final String n() {
        return "com.google.android.gms.cast.service.BIND_CAST_DEVICE_CONTROLLER_SERVICE";
    }

    @Override // uu
    public final void s(sz0 sz0Var) {
        super.s(sz0Var);
        B();
    }

    @Override // uu
    public final void u(int i, IBinder iBinder, Bundle bundle, int i2) {
        X.b("in onPostInitHandler; statusCode=%d", Integer.valueOf(i));
        if (i == 0 || i == 2300) {
            this.N = true;
            this.O = true;
        }
        if (i == 2300) {
            Bundle bundle2 = new Bundle();
            this.V = bundle2;
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_APP_NO_LONGER_RUNNING", true);
            i = 0;
        }
        super.u(i, iBinder, bundle, i2);
    }
}
