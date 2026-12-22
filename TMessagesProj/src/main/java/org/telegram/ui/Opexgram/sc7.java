package org.telegram.ui.Opexgram;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

public final class sc7 implements Handler.Callback {
    public final a76 a;
    public final ya5 l;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public volatile boolean e = false;
    public final AtomicInteger f = new AtomicInteger(0);
    public boolean h = false;
    public final Object n = new Object();

    public sc7(Looper looper, a76 a76Var) {
        this.a = a76Var;
        this.l = new ya5(looper, this);
    }

    public final void a(m82 m82Var) {
        vy8.h(m82Var);
        synchronized (this.n) {
            ArrayList arrayList = this.d;
            if (arrayList.contains(m82Var)) {
                String valueOf = String.valueOf(m82Var);
                StringBuilder sb = new StringBuilder(valueOf.length() + 67);
                sb.append("registerConnectionFailedListener(): listener ");
                sb.append(valueOf);
                sb.append(" is already registered");
                Log.w("GmsClientEvents", sb.toString());
            } else {
                arrayList.add(m82Var);
            }
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i = message.what;
        if (i != 1) {
            Log.wtf("GmsClientEvents", xu0.r(i, "Don't know how to handle message: ", new StringBuilder(String.valueOf(i).length() + 34)), new Exception());
            return false;
        }
        l82 l82Var = (l82) message.obj;
        synchronized (this.n) {
            if (this.e && this.a.f() && this.b.contains(l82Var)) {
                l82Var.onConnected(null);
            }
        }
        return true;
    }
}
