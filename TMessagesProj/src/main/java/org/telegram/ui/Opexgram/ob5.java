package org.telegram.ui.Opexgram;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

public final class ob5 implements Executor {
    public final /* synthetic */ ExecutorService a;
    public final /* synthetic */ bq2 b;

    public ob5(ExecutorService executorService, bq2 bq2Var) {
        this.a = executorService;
        this.b = bq2Var;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.a.execute(runnable);
    }
}
