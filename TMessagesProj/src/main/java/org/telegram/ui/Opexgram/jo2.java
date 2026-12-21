package org.telegram.ui.Opexgram;
import java.util.concurrent.CancellationException;

public final class jo2 extends CancellationException {
    public final transient io2 a;

    public jo2(String str, Throwable th, io2 io2Var) {
        super(str);
        this.a = io2Var;
        if (th != null) {
            initCause(th);
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof jo2)) {
            return false;
        }
        jo2 jo2Var = (jo2) obj;
        return em2.a(jo2Var.getMessage(), getMessage()) && em2.a(jo2Var.a, this.a) && em2.a(jo2Var.getCause(), getCause());
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public final int hashCode() {
        String message = getMessage();
        message.getClass();
        int hashCode = (this.a.hashCode() + (message.hashCode() * 31)) * 31;
        Throwable cause = getCause();
        return hashCode + (cause != null ? cause.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return super.toString() + "; job=" + this.a;
    }
}
