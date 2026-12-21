package org.telegram.ui.Opexgram;
import java.util.concurrent.Executor;

public final class h1 {
    public static final h1 d = new h1();
    public final Runnable a;
    public final Executor b;
    public h1 c;

    public h1() {
        this.a = null;
        this.b = null;
    }

    public h1(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
