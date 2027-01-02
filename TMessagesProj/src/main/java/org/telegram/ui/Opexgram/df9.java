package org.telegram.ui.Opexgram;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import android.os.StrictMode;
import java.util.HashMap;
import java.util.Iterator;

public final class df9 implements ServiceConnection {
    public final HashMap a = new HashMap();
    public byte b = 2;
    public boolean c;
    public IBinder d;
    public final sc9 e;
    public ComponentName f;
    public final /* synthetic */ gj9 h;

    public df9(gj9 gj9Var, sc9 sc9Var) {
        this.h = gj9Var;
        this.e = sc9Var;
    }

    public final sz0 a(String str) {
        try { if (false) OpexgramThrow.declare(cg7.class);
            Intent a = og7.a(this.h.b, this.e);
            this.b = (byte) 3;
            StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
            if (Build.VERSION.SDK_INT >= 31) {
                StrictMode.setVmPolicy(vq7.a(new StrictMode.VmPolicy.Builder(vmPolicy)).build());
            }
            try {
                gj9 gj9Var = this.h;
                w72 w72Var = gj9Var.d;
                Context context = gj9Var.b;
                sc9 sc9Var = this.e;
                boolean d0 = w72Var.d0(context, str, a, this, 4225);
                this.c = d0;
                if (d0) {
                    gj9Var.c.sendMessageDelayed(gj9Var.c.obtainMessage(1, sc9Var), gj9Var.f);
                    return sz0.f;
                }
                this.b = (byte) 2;
                try {
                    gj9Var.d.b0(gj9Var.b, this);
                } catch (IllegalArgumentException unused) {
                }
                return new sz0(16, null, null);
            } finally {
                StrictMode.setVmPolicy(vmPolicy);
            }
        } catch (cg7 e) {
            return e.a;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        gj9 gj9Var = this.h;
        synchronized (gj9Var.a) {
            gj9Var.c.removeMessages(1, this.e);
            this.d = iBinder;
            this.f = componentName;
            Iterator it = this.a.values().iterator();
            while (it.hasNext()) {
                ((ServiceConnection) it.next()).onServiceConnected(componentName, iBinder);
            }
            this.b = (byte) 1;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        gj9 gj9Var = this.h;
        synchronized (gj9Var.a) {
            gj9Var.c.removeMessages(1, this.e);
            this.d = null;
            this.f = componentName;
            Iterator it = this.a.values().iterator();
            while (it.hasNext()) {
                ((ServiceConnection) it.next()).onServiceDisconnected(componentName);
            }
            this.b = (byte) 2;
        }
    }
}
