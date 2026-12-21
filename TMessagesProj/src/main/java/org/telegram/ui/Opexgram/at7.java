package org.telegram.ui.Opexgram;
import java.util.concurrent.Executor;

public final class at7 {
    public static final at7 d = new at7();
    public final Runnable a;
    public final Executor b;
    public at7 c;

    public at7() {
        this.a = null;
        this.b = null;
    }

    public at7(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
