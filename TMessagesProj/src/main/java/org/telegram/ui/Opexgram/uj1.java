package org.telegram.ui.Opexgram;
import java.util.concurrent.Executor;

public enum uj1 implements Executor {
    a;

    @Override
    public final void execute(Runnable runnable) {
        runnable.run();
    }

    @Override
    public final String toString() {
        return "MoreExecutors.directExecutor()";
    }
}
