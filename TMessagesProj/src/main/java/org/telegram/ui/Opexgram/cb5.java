package org.telegram.ui.Opexgram;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;

public final class cb5 extends vg3 implements ServiceConnection {
    public static final /* synthetic */ int y = 0;
    public final ComponentName n;
    public final ya5 p;
    public final ArrayList r;
    public boolean s;
    public boolean t;
    public wa5 v;
    public boolean w;
    public gs4 x;

    static {
        Log.isLoggable("MediaRouteProviderProxy", 3);
    }

    public cb5(Context context, ComponentName componentName) {
        super(context, new vg5((Object) componentName, (byte) 26));
        this.r = new ArrayList();
        this.n = componentName;
        this.p = new ya5(android.os.Looper.getMainLooper(), (byte) 0);
    }

    @Override
    public final Object i(mm1 mm1Var, Context context) {
        throw new AbstractMethodError();
    }

    @Override // vg3
    public final tg3 c(String str) {
        if (str == null) {
            bq2.j("initialMemberRouteId cannot be null.");
            return null;
        }
        q02 q02Var = (q02) this.l;
        if (q02Var != null) {
            List list = q02Var.b;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (((xf3) list.get(i)).d().equals(str)) {
                    ab5 ab5Var = new ab5(this, str);
                    this.r.add(ab5Var);
                    if (this.w) {
                        ab5Var.b(this.v);
                    }
                    r();
                    return ab5Var;
                }
            }
        }
        return null;
    }

    @Override // vg3
    public final ug3 d(String str) {
        if (str != null) {
            return o(str, null);
        }
        bq2.j("routeId cannot be null");
        return null;
    }

    @Override // vg3
    public final ug3 e(String str, String str2) {
        if (str == null) {
            bq2.j("routeId cannot be null");
            return null;
        }
        if (str2 != null) {
            return o(str, str2);
        }
        bq2.j("routeGroupId cannot be null");
        return null;
    }

    @Override // vg3
    public final void f(zf3 zf3Var) {
        if (this.w) {
            wa5 wa5Var = this.v;
            int i = wa5Var.d;
            wa5Var.d = i + 1;
            wa5Var.b(10, i, 0, zf3Var != null ? zf3Var.a : null, null);
        }
        r();
    }

    @Override // vg3
    public final void j() {
        throw new AbstractMethodError();
    }

    public final void n() {
        if (this.t) {
            return;
        }
        Intent intent = new Intent("android.media.MediaRouteProviderService");
        intent.setComponent(this.n);
        try {
            this.t = this.a.bindService(intent, this, Build.VERSION.SDK_INT >= 29 ? 4097 : 1);
        } catch (SecurityException unused) {
        }
    }

    public final bb5 o(String str, String str2) {
        q02 q02Var = (q02) this.l;
        if (q02Var == null) {
            return null;
        }
        List list = q02Var.b;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (((xf3) list.get(i)).d().equals(str)) {
                bb5 bb5Var = new bb5(this, str, str2);
                this.r.add(bb5Var);
                if (this.w) {
                    bb5Var.b(this.v);
                }
                r();
                return bb5Var;
            }
        }
        return null;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (this.t) {
            p();
            Messenger messenger = iBinder != null ? new Messenger(iBinder) : null;
            if (messenger != null) {
                try {
                    if (messenger.getBinder() != null) {
                        wa5 wa5Var = new wa5(this, messenger);
                        int i = wa5Var.d;
                        wa5Var.d = i + 1;
                        wa5Var.h = i;
                        if (wa5Var.b(1, i, 4, null, null)) {
                            try {
                                wa5Var.a.getBinder().linkToDeath(wa5Var, 0);
                                this.v = wa5Var;
                                return;
                            } catch (RemoteException unused) {
                                wa5Var.binderDied();
                                return;
                            }
                        }
                        return;
                    }
                } catch (NullPointerException unused2) {
                }
            }
            Log.e("MediaRouteProviderProxy", this + ": Service returned invalid messenger binder");
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        p();
    }

    public final void p() {
        if (this.v != null) {
            g(null);
            this.w = false;
            ArrayList arrayList = this.r;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((xa5) arrayList.get(i)).c();
            }
            wa5 wa5Var = this.v;
            wa5Var.b(2, 0, 0, null, null);
            wa5Var.b.b.clear();
            wa5Var.a.getBinder().unlinkToDeath(wa5Var, 0);
            wa5Var.n.p.post(new va5(wa5Var, (byte) 0));
            this.v = null;
        }
    }

    public final void q() {
        if (this.t) {
            this.t = false;
            p();
            try {
                this.a.unbindService(this);
            } catch (IllegalArgumentException e) {
                Log.e("MediaRouteProviderProxy", this + ": unbindService failed", e);
            }
        }
    }

    public final void r() {
        if (!this.s || (((zf3) this.h) == null && this.r.isEmpty())) {
            q();
        } else {
            n();
        }
    }

    public final String toString() {
        return "Service connection " + this.n.flattenToShortString();
    }
}
