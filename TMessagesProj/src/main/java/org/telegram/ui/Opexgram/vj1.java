package org.telegram.ui.Opexgram;

public enum vj1 implements java.util.concurrent.Executor {
    INSTANCE;

    public static final vj1 a = INSTANCE;
    public static final vj1[] b = values();

    @Override
    public void execute(Runnable runnable) {
        runnable.run();
    }

    @Override
    public String toString() {
        return "DirectExecutor";
    }
}
