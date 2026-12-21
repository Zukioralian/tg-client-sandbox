package org.telegram.ui.Opexgram;
import java.util.concurrent.Executor;

public final class pc1 extends rq1 implements Executor {
    public static final pc1 c = new pc1();
    public static final w21 d;

    static {
        sr6 sr6Var = sr6.c;
        int i = fc6.a;
        if (64 >= i) {
            i = 64;
        }
        d = sr6Var.e(a29.b(i, 12, "kotlinx.coroutines.io.parallelism"));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        c(zo1.a, runnable);
    }

    @Override // w21
    public final String toString() {
        return "Dispatchers.IO";
    }
}
