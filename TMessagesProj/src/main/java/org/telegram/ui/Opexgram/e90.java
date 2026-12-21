package org.telegram.ui.Opexgram;
import android.os.CancellationSignal;

public final class e90 {
    public boolean a;
    public d90 b;
    public CancellationSignal c;
    public boolean d;

    public final void a() {
        synchronized (this) {
            if (this.a) {
                return;
            }
            this.a = true;
            this.d = true;
            d90 d90Var = this.b;
            CancellationSignal cancellationSignal = this.c;
            if (d90Var != null) {
                try {
                    d90Var.onCancel();
                } catch (Throwable th) {
                    synchronized (this) {
                        this.d = false;
                        notifyAll();
                        throw th;
                    }
                }
            }
            if (cancellationSignal != null) {
                cancellationSignal.cancel();
            }
            synchronized (this) {
                this.d = false;
                notifyAll();
            }
        }
    }

    public final void b(d90 d90Var) {
        synchronized (this) {
            while (this.d) {
                try {
                    wait();
                } catch (InterruptedException unused) {
                }
            }
            if (this.b == d90Var) {
                return;
            }
            this.b = d90Var;
            if (this.a) {
                d90Var.onCancel();
            }
        }
    }
}
