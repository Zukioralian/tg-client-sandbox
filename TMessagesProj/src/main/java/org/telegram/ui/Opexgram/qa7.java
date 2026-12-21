package org.telegram.ui.Opexgram;
import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.ReentrantLock;

public final class qa7 implements su {
    public final WeakReference a;
    public final ve b;
    public final boolean c;

    public qa7(va7 va7Var, ve veVar, boolean z) {
        this.a = new WeakReference(va7Var);
        this.b = veVar;
        this.c = z;
    }

    @Override // su
    public final void a(sz0 sz0Var) {
        va7 va7Var = (va7) this.a.get();
        if (va7Var == null) {
            return;
        }
        ReentrantLock reentrantLock = va7Var.b;
        vy8.j("onReportServiceBinding must be called on the GoogleApiClient handler thread", Looper.myLooper() == va7Var.a.o.h);
        reentrantLock.lock();
        try {
            if (va7Var.k(0)) {
                if (!sz0Var.c()) {
                    va7Var.f(sz0Var, this.b, this.c);
                }
                if (va7Var.l()) {
                    va7Var.d();
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
