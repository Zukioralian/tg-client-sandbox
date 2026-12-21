package org.telegram.ui.Opexgram;
import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */

public final class uj1 implements Executor {
    public static final uj1 a;
    public static final /* synthetic */ uj1[] b;

    static {
        uj1 uj1Var = new uj1("INSTANCE", 0);
        a = uj1Var;
        b = new uj1[]{uj1Var};
    }

    public static uj1 valueOf(String str) {
        return (uj1) Enum.valueOf(uj1.class, str);
    }

    public static uj1[] values() {
        return (uj1[]) b.clone();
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
