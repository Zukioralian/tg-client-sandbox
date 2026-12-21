package org.telegram.ui.Opexgram;
import java.util.concurrent.CancellationException;

public final class p0 extends CancellationException {
    public final transient cz1 a;

    public p0(cz1 cz1Var) {
        super("Flow was aborted, no more elements needed");
        this.a = cz1Var;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
