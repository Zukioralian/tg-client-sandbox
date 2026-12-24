package org.telegram.ui.Opexgram;
import java.lang.reflect.Method;

public final class rt0 {
    public final byte a;
    public final Method b;

    /* JADX WARN: Multi-variable type inference failed */
    public rt0(int i, Method method) {
        this.a = (byte) (i);
        this.b = method;
        method.setAccessible(true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rt0)) {
            return false;
        }
        rt0 rt0Var = (rt0) obj;
        return this.a == rt0Var.a && this.b.getName().equals(rt0Var.b.getName());
    }

    public final int hashCode() {
        return this.b.getName().hashCode() + (this.a * 31);
    }
}
