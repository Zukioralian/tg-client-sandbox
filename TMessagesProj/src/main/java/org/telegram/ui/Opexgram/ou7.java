package org.telegram.ui.Opexgram;
import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */

public final class ou7 implements Executor {
    public static final ou7 a;
    public static final /* synthetic */ ou7[] b;

    static {
        ou7 ou7Var = new ou7("INSTANCE", 0);
        a = ou7Var;
        b = new ou7[]{ou7Var};
    }

    public static ou7[] values() {
        return (ou7[]) b.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "MoreExecutors.directExecutor()";
    }
}
