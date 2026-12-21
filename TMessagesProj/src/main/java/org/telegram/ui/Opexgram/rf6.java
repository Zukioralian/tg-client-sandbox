package org.telegram.ui.Opexgram;

public abstract class rf6 {
    public static final ThreadLocal a = new ThreadLocal();

    public static dq1 a() {
        ThreadLocal threadLocal = a;
        dq1 dq1Var = (dq1) threadLocal.get();
        if (dq1Var != null) {
            return dq1Var;
        }
        hy hyVar = new hy(Thread.currentThread());
        threadLocal.set(hyVar);
        return hyVar;
    }
}
