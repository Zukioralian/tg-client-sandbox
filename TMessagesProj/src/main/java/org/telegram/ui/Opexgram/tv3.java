package org.telegram.ui.Opexgram;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.io.Closeable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

public abstract class tv3 implements Closeable, pu2 {
    public static final d4 e = new d4("MobileVisionBase", "", (byte) 2);
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final i53 b;
    public final CancellationTokenSource c;
    public final Executor d;

    public tv3(i53 i53Var, Executor executor) {
        this.b = i53Var;
        CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        this.c = cancellationTokenSource;
        this.d = executor;
        i53Var.b.incrementAndGet();
        i53Var.a(executor, bl7.a, cancellationTokenSource.getToken()).addOnFailureListener(wv3.e);
    }

    public final synchronized Task c(kl2 kl2Var) {
        if (this.a.get()) {
            return Tasks.forException(new pv3("This detector is already closed!", 14));
        }
        if (kl2Var.b < 32 || kl2Var.c < 32) {
            return Tasks.forException(new pv3("InputImage width and height should be at least 32!", 3));
        }
        return this.b.a(this.d, new uu5(this, kl2Var), this.c.getToken());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    @r54(gu2.ON_DESTROY)
    public synchronized void close() {
        if (!this.a.getAndSet(true)) {
            this.c.cancel();
            this.b.d(this.d);
        }
    }
}
