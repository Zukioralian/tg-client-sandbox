package org.telegram.ui.Opexgram;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Looper;
import android.os.Messenger;
import android.util.Log;
import android.util.SparseArray;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public final class hh9 implements ServiceConnection {
    public byte a = 0;
    public final Messenger b;
    public fj9 c;
    public final ArrayDeque d;
    public final SparseArray e;
    public final /* synthetic */ jq9 f;

    public hh9(jq9 jq9Var) {
        this.f = jq9Var;
        ya5 ya5Var = new ya5(Looper.getMainLooper(), new bf9(this, (byte) 0));
        Looper.getMainLooper();
        this.b = new Messenger(ya5Var);
        this.d = new ArrayDeque();
        this.e = new SparseArray();
    }

    public final synchronized boolean a(al9 al9Var) {
        Exception e = null;
        Throwable th;
        hh9 hh9Var;
        w72 P;
        jq9 jq9Var;
        Context context;
        try {
            try {
                byte b = this.a;
                byte b2 = 0;
                try {
                    if (b != 0) {
                        if (b == 1) {
                            this.d.add(al9Var);
                            return true;
                        }
                        if (b != 2) {
                            return false;
                        }
                        this.d.add(al9Var);
                        ((ScheduledExecutorService) this.f.c).execute(new nw8(this, (byte) 1));
                        return true;
                    }
                    this.d.add(al9Var);
                    vy8.k(this.a == 0);
                    if (Log.isLoggable("MessengerIpcClient", 2)) {
                        Log.v("MessengerIpcClient", "Starting bind to GmsCore");
                    }
                    this.a = (byte) 1;
                    Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
                    intent.setPackage("com.google.android.gms");
                    try {
                        P = w72.P();
                        jq9Var = this.f;
                        try {
                            context = (Context) jq9Var.b;
                            hh9Var = this;
                        } catch (Throwable th2) {
                            th = th2;
                            hh9Var = this;
                        }
                    } catch (SecurityException e$1) {{
                        e = e$1;
                        hh9Var = this;
                    }
                    try {
                        try {
                            if (P.d0(context, context.getClass().getName(), intent, hh9Var, 1)) {
                                ((ScheduledExecutorService) jq9Var.c).schedule(new nw8(hh9Var, b2), 30L, TimeUnit.SECONDS);
                            } else {
                                hh9Var.b("Unable to bind to service");
                            }
                        } catch (SecurityException e2) {
                            e = e2;
                            hh9Var.c("Unable to bind to service", e);
                            return true;
                        }
                        return true;
                    } catch (Throwable th3) {
                        th = th3;
                        th = e$1;
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    hh9Var = this;
                }
            } catch (Throwable th5) {
                th = th5;
                hh9Var = this;
                th = th5;
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
        }
    }

    public final synchronized void b(String str) {
        c(str, null);
    }

    public final synchronized void c(String str, SecurityException securityException) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            Log.d("MessengerIpcClient", "Disconnected: ".concat(String.valueOf(str)));
        }
        byte b = this.a;
        if (b == 0) {
            throw new IllegalStateException();
        }
        if (b != 1 && b != 2) {
            if (b != 3) {
                return;
            }
            this.a = (byte) 4;
            return;
        }
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Unbinding service");
        }
        this.a = (byte) 4;
        w72.P().b0((Context) this.f.b, this);
        wo woVar = new wo(str, securityException);
        ArrayDeque arrayDeque = this.d;
        Iterator it = arrayDeque.iterator();
        while (it.hasNext()) {
            ((al9) it.next()).c(woVar);
        }
        arrayDeque.clear();
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.e;
            if (i >= sparseArray.size()) {
                sparseArray.clear();
                return;
            } else {
                ((al9) sparseArray.valueAt(i)).c(woVar);
                i++;
            }
        }
    }

    public final synchronized void d() {
        if (this.a == 2 && this.d.isEmpty() && this.e.size() == 0) {
            if (Log.isLoggable("MessengerIpcClient", 2)) {
                Log.v("MessengerIpcClient", "Finished handling requests, unbinding");
            }
            this.a = (byte) 3;
            w72.P().b0((Context) this.f.b, this);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service connected");
        }
        ((ScheduledExecutorService) this.f.c).execute(new z42(this, iBinder, (byte) 18));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service disconnected");
        }
        ((ScheduledExecutorService) this.f.c).execute(new nw8(this, (byte) 2));
    }
}
