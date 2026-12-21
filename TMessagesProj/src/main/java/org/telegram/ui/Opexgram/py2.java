package org.telegram.ui.Opexgram;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import java.io.IOException;

public final class py2 extends Handler implements Runnable {
    public final int a;
    public final qy2 b;
    public final long c;
    public ny2 d;
    public IOException e;
    public int f;
    public Thread h;
    public boolean l;
    public volatile boolean n;
    public final /* synthetic */ di p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public py2(di diVar, Looper looper, qy2 qy2Var, ny2 ny2Var, int i, long j) {
        super(looper);
        this.p = diVar;
        this.b = qy2Var;
        this.d = ny2Var;
        this.a = i;
        this.c = j;
    }

    public final void a(boolean z) {
        this.n = z;
        this.e = null;
        if (hasMessages(1)) {
            this.l = true;
            removeMessages(1);
            if (!z) {
                sendEmptyMessage(2);
            }
        } else {
            synchronized (this) {
                this.l = true;
                this.b.j();
                Thread thread = this.h;
                if (thread != null) {
                    thread.interrupt();
                }
            }
        }
        if (z) {
            this.p.c = null;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            ny2 ny2Var = this.d;
            ny2Var.getClass();
            ny2Var.f(this.b, elapsedRealtime, elapsedRealtime - this.c, true);
            this.d = null;
        }
    }

    public final void b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - this.c;
        ny2 ny2Var = this.d;
        ny2Var.getClass();
        ny2Var.p(this.b, elapsedRealtime, j, this.f);
        this.e = null;
        di diVar = this.p;
        ob5 ob5Var = (ob5) diVar.b;
        py2 py2Var = (py2) diVar.c;
        py2Var.getClass();
        ob5Var.execute(py2Var);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (this.n) {
            return;
        }
        int i = message.what;
        if (i == 1) {
            b();
            return;
        }
        if (i == 4) {
            throw ((Error) message.obj);
        }
        this.p.c = null;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - this.c;
        ny2 ny2Var = this.d;
        ny2Var.getClass();
        if (this.l) {
            ny2Var.f(this.b, elapsedRealtime, j, false);
            return;
        }
        int i2 = message.what;
        if (i2 == 2) {
            try {
                ny2Var.j(this.b, elapsedRealtime, j);
                return;
            } catch (RuntimeException e) {
                ak7.d("LoadTask", "Unexpected exception handling load completed", e);
                this.p.d = new sy2(e);
                return;
            }
        }
        if (i2 == 3) {
            IOException iOException = (IOException) message.obj;
            this.e = iOException;
            int i3 = this.f + 1;
            this.f = i3;
            oy2 w = ny2Var.w(this.b, elapsedRealtime, j, iOException, i3);
            byte b = w.a;
            if (b == 3) {
                this.p.d = this.e;
                return;
            }
            if (b != 2) {
                if (b == 1) {
                    this.f = 1;
                }
                long j2 = w.b;
                if (j2 == -9223372036854775807L) {
                    j2 = Math.min((this.f - 1) * 1000, 5000);
                }
                di diVar = this.p;
                wy8.p(((py2) diVar.c) == null);
                diVar.c = this;
                if (j2 > 0) {
                    sendEmptyMessageDelayed(1, j2);
                } else {
                    b();
                }
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        try {
            synchronized (this) {
                z = this.l;
                this.h = Thread.currentThread();
            }
            if (!z) {
                Trace.beginSection("load:".concat(this.b.getClass().getSimpleName()));
                try {
                    this.b.load();
                    Trace.endSection();
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
            }
            synchronized (this) {
                this.h = null;
                Thread.interrupted();
            }
            if (this.n) {
                return;
            }
            sendEmptyMessage(2);
        } catch (IOException e) {
            if (this.n) {
                return;
            }
            obtainMessage(3, e).sendToTarget();
        } catch (Error e2) {
            if (!this.n) {
                ak7.d("LoadTask", "Unexpected error loading stream", e2);
                obtainMessage(4, e2).sendToTarget();
            }
            throw e2;
        } catch (Exception e3) {
            if (this.n) {
                return;
            }
            ak7.d("LoadTask", "Unexpected exception loading stream", e3);
            obtainMessage(3, new sy2(e3)).sendToTarget();
        } catch (OutOfMemoryError e4) {
            if (this.n) {
                return;
            }
            ak7.d("LoadTask", "OutOfMemory error loading stream", e4);
            obtainMessage(3, new sy2(e4)).sendToTarget();
        }
    }
}
