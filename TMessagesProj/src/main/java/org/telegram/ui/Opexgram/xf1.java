package org.telegram.ui.Opexgram;

public final class xf1 extends RuntimeException {
    public final transient t21 a;

    public xf1(t21 t21Var) {
        this.a = t21Var;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    public final String getLocalizedMessage() {
        return this.a.toString();
    }
}
