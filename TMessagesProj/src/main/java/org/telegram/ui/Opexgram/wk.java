package org.telegram.ui.Opexgram;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

public final class wk implements Runnable {
    public static Handler f;
    public final /* synthetic */ md7 e;
    public volatile int b = 1;
    public final AtomicBoolean c = new AtomicBoolean();
    public final AtomicBoolean d = new AtomicBoolean();
    public final zv3 a = new zv3(this, new yv3(this, (byte) 0));

    public wk(md7 md7Var) {
        this.e = md7Var;
    }

    public final void a() {
        md7 md7Var = this.e;
        Iterator it = md7Var.j.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (((n82) it.next()).c(md7Var)) {
                i++;
            }
        }
        try {
            md7Var.i.tryAcquire(i, 5L, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            Log.i("GACSignInLoader", "Unexpected InterruptedException", e);
            Thread.currentThread().interrupt();
        }
    }

    public final void b(Object obj) {
        Handler handler;
        synchronized (wk.class) {
            handler = f;
            if (handler == null) {
                handler = new Handler(Looper.getMainLooper());
                f = handler;
            }
        }
        handler.post(new gv7((Object) this, obj, false, (byte) 8));
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.e.a();
    }
}
