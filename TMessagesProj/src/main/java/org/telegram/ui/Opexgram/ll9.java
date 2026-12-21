package org.telegram.ui.Opexgram;
import java.util.concurrent.Executor;

public final class ll9 {
    public static final ll9 d = new ll9();
    public final Runnable a;
    public final Executor b;
    public ll9 c;

    public ll9() {
        this.a = null;
        this.b = null;
    }

    public ll9(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
