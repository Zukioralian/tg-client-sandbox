package org.telegram.ui.Opexgram;
import java.util.concurrent.CancellationException;

public final class sx0 {
    public final Object a;
    public final y80 b;
    public final l42 c;
    public final Object d;
    public final Throwable e;

    public /* synthetic */ sx0(Object obj, y80 y80Var, l42 l42Var, CancellationException cancellationException, int i) {
        this(obj, (i & 2) != 0 ? null : y80Var, (i & 4) != 0 ? null : l42Var, (Object) null, (i & 16) != 0 ? null : cancellationException);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Throwable] */
    public static sx0 a(sx0 sx0Var, y80 y80Var, CancellationException cancellationException, int i) {
        Object obj = sx0Var.a;
        if ((i & 2) != 0) {
            y80Var = sx0Var.b;
        }
        y80 y80Var2 = y80Var;
        l42 l42Var = sx0Var.c;
        Object obj2 = sx0Var.d;
        CancellationException cancellationException2 = cancellationException;
        if ((i & 16) != 0) {
            cancellationException2 = sx0Var.e;
        }
        return new sx0(obj, y80Var2, l42Var, obj2, cancellationException2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sx0)) {
            return false;
        }
        sx0 sx0Var = (sx0) obj;
        return em2.a(this.a, sx0Var.a) && em2.a(this.b, sx0Var.b) && em2.a(this.c, sx0Var.c) && em2.a(this.d, sx0Var.d) && em2.a(this.e, sx0Var.e);
    }

    public final int hashCode() {
        Object obj = this.a;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        y80 y80Var = this.b;
        int hashCode2 = (hashCode + (y80Var == null ? 0 : y80Var.hashCode())) * 31;
        l42 l42Var = this.c;
        int hashCode3 = (hashCode2 + (l42Var == null ? 0 : l42Var.hashCode())) * 31;
        Object obj2 = this.d;
        int hashCode4 = (hashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.e;
        return hashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.a + ", cancelHandler=" + this.b + ", onCancellation=" + this.c + ", idempotentResume=" + this.d + ", cancelCause=" + this.e + ')';
    }

    public sx0(Object obj, y80 y80Var, l42 l42Var, Object obj2, Throwable th) {
        this.a = obj;
        this.b = y80Var;
        this.c = l42Var;
        this.d = obj2;
        this.e = th;
    }
}
