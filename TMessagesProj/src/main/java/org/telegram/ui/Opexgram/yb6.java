package org.telegram.ui.Opexgram;
import java.io.Serializable;

public final class yb6 implements tt2, Serializable {
    public t32 a;
    public volatile Object b;
    public final Object c;

    public yb6(t32 t32Var) {
        t32Var.getClass();
        this.a = t32Var;
        this.b = do9.c;
        this.c = this;
    }

    public final Object a() {
        Object obj;
        Object obj2 = this.b;
        do9 do9Var = do9.c;
        if (obj2 != do9Var) {
            return obj2;
        }
        synchronized (this.c) {
            obj = this.b;
            if (obj == do9Var) {
                t32 t32Var = this.a;
                t32Var.getClass();
                obj = t32Var.invoke();
                this.b = obj;
                this.a = null;
            }
        }
        return obj;
    }

    public final String toString() {
        return this.b != do9.c ? String.valueOf(a()) : "Lazy value not initialized yet.";
    }
}
