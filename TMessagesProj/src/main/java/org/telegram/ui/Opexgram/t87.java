package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

public final class t87 {
    public static final HashMap o = new HashMap();
    public final Context a;
    public final ca7 b;
    public final String c;
    public boolean g;
    public final Intent h;
    public final ka7 i;
    public s87 m;
    public IInterface n;
    public final ArrayList d = new ArrayList();
    public final HashSet e = new HashSet();
    public final Object f = new Object();
    public final ga7 k = new IBinder.DeathRecipient() { // from class: ga7
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            t87 t87Var = t87.this;
            int i = 0;
            t87Var.b.b("reportBinderDeath", new Object[0]);
            if (t87Var.j.get() != null) {
                be4.c();
                return;
            }
            t87Var.b.b("%s : Binder has died.", t87Var.c);
            ArrayList arrayList = t87Var.d;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((ea7) obj).a(new RemoteException(String.valueOf(t87Var.c).concat(" : Binder has died.")));
            }
            t87Var.d.clear();
            synchronized (t87Var.f) {
                t87Var.e();
            }
        }
    };
    public final AtomicInteger l = new AtomicInteger(0);
    public final WeakReference j = new WeakReference(null);

    /* JADX WARN: Type inference failed for: r0v3, types: [ga7] */
    public t87(Context context, ca7 ca7Var, String str, Intent intent, ka7 ka7Var) {
        this.a = context;
        this.b = ca7Var;
        this.c = str;
        this.h = intent;
        this.i = ka7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void b(t87 t87Var, ea7 ea7Var) {
        IInterface iInterface = t87Var.n;
        ca7 ca7Var = t87Var.b;
        ArrayList arrayList = t87Var.d;
        int i = 0;
        Object[] objArr = 0;
        if (iInterface != null || t87Var.g) {
            if (!t87Var.g) {
                ea7Var.run();
                return;
            } else {
                ca7Var.b("Waiting to bind to the service.", new Object[0]);
                arrayList.add(ea7Var);
                return;
            }
        }
        ca7Var.b("Initiate binding to the service.", new Object[0]);
        arrayList.add(ea7Var);
        s87 s87Var = new s87(t87Var, objArr == true ? 1 : 0);
        t87Var.m = s87Var;
        t87Var.g = true;
        if (t87Var.a.bindService(t87Var.h, s87Var, 1)) {
            return;
        }
        ca7Var.b("Failed to bind to the service.", new Object[0]);
        t87Var.g = false;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ea7) obj).a(new u87("Failed to bind to the service."));
        }
        arrayList.clear();
    }

    public final Handler a() {
        Handler handler;
        HashMap hashMap = o;
        synchronized (hashMap) {
            if (!hashMap.containsKey(this.c)) {
                HandlerThread handlerThread = new HandlerThread(this.c, 10);
                handlerThread.start();
                hashMap.put(this.c, new Handler(handlerThread.getLooper()));
            }
            handler = (Handler) hashMap.get(this.c);
        }
        return handler;
    }

    public final void c(ea7 ea7Var, TaskCompletionSource taskCompletionSource) {
        a().post(new ia7(this, ea7Var.c(), taskCompletionSource, ea7Var));
    }

    public final void d(TaskCompletionSource taskCompletionSource) {
        synchronized (this.f) {
            this.e.remove(taskCompletionSource);
        }
        a().post(new r87(this, (byte) 1));
    }

    public final void e() {
        HashSet hashSet = this.e;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((TaskCompletionSource) it.next()).trySetException(new RemoteException(String.valueOf(this.c).concat(" : Binder has died.")));
        }
        hashSet.clear();
    }
}
