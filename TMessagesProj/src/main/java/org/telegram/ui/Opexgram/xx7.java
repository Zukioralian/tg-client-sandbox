package org.telegram.ui.Opexgram;
import java.util.concurrent.TimeoutException;

public final class xx7 extends TimeoutException {
    @Override // java.lang.Throwable
    public final synchronized Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
