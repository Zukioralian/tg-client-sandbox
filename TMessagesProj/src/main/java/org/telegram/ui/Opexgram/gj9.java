package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.HashMap;

public final class gj9 {
    public static final Object g = new Object();
    public static gj9 h;
    public static HandlerThread i;
    public final HashMap a = new HashMap();
    public final Context b;
    public volatile ya5 c;
    public final w72 d;
    public final short e;
    public final int f;

    public gj9(Context context, Looper looper) {
        bf9 bf9Var = new bf9(this, (byte) 1);
        this.b = context.getApplicationContext();
        ya5 ya5Var = new ya5(looper, bf9Var);
        Looper.getMainLooper();
        this.c = ya5Var;
        this.d = w72.P();
        this.e = (short) 5000;
        this.f = 300000;
    }

    public static HandlerThread a() {
        synchronized (g) {
            HandlerThread handlerThread = i;
            if (handlerThread != null) {
                return handlerThread;
            }
            HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", 9);
            i = handlerThread2;
            handlerThread2.start();
            return i;
        }
    }

    public final sz0 b(sc9 sc9Var, g38 g38Var, String str) {
        sz0 sz0Var;
        HashMap hashMap = this.a;
        synchronized (hashMap) {
            df9 df9Var = (df9) hashMap.get(sc9Var);
            if (df9Var == null) {
                df9Var = new df9(this, sc9Var);
                df9Var.a.put(g38Var, g38Var);
                sz0Var = df9Var.a(str);
                hashMap.put(sc9Var, df9Var);
            } else {
                this.c.removeMessages(0, sc9Var);
                if (df9Var.a.containsKey(g38Var)) {
                    String sc9Var2 = sc9Var.toString();
                    StringBuilder sb = new StringBuilder(sc9Var2.length() + 81);
                    sb.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                    sb.append(sc9Var2);
                    throw new IllegalStateException(sb.toString());
                }
                df9Var.a.put(g38Var, g38Var);
                byte b = df9Var.b;
                if (b == 1) {
                    g38Var.onServiceConnected(df9Var.f, df9Var.d);
                } else if (b == 2) {
                    sz0Var = df9Var.a(str);
                }
                sz0Var = null;
            }
            if (df9Var.c) {
                return sz0.f;
            }
            if (sz0Var == null) {
                sz0Var = new sz0(-1, null, null);
            }
            return sz0Var;
        }
    }

    public final void c(String str, String str2, ServiceConnection serviceConnection, boolean z) {
        sc9 sc9Var = new sc9(str, str2, z);
        vy8.i(serviceConnection, "ServiceConnection must not be null");
        HashMap hashMap = this.a;
        synchronized (hashMap) {
            df9 df9Var = (df9) hashMap.get(sc9Var);
            if (df9Var == null) {
                String sc9Var2 = sc9Var.toString();
                StringBuilder sb = new StringBuilder(sc9Var2.length() + 50);
                sb.append("Nonexistent connection status for service config: ");
                sb.append(sc9Var2);
                throw new IllegalStateException(sb.toString());
            }
            if (!df9Var.a.containsKey(serviceConnection)) {
                String sc9Var3 = sc9Var.toString();
                StringBuilder sb2 = new StringBuilder(sc9Var3.length() + 76);
                sb2.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                sb2.append(sc9Var3);
                throw new IllegalStateException(sb2.toString());
            }
            df9Var.a.remove(serviceConnection);
            if (df9Var.a.isEmpty()) {
                this.c.sendMessageDelayed(this.c.obtainMessage(0, sc9Var), this.e);
            }
        }
    }
}
