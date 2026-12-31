package org.telegram.ui.Opexgram;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;

public final class x51 implements v32 {
    public final CancellationSignal a;
    public final Executor b;
    public final a51 c;

    public x51(CancellationSignal cancellationSignal, Executor executor, a51 a51Var) {
        this.a = cancellationSignal;
        this.b = executor;
        this.c = a51Var;
    }

    public final Object invoke(Object obj) {
        if (!y51.a(this.a)) {
            this.b.execute(() -> this.c.onResult(null));
        }
        return kr6.a;
    }
}
