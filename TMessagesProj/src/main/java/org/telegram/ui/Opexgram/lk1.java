package org.telegram.ui.Opexgram;

public final class lk1 implements z45 {
    public static final Object c = new Object();
    public volatile z45 a;
    public volatile Object b;

    public static z45 a(z45 z45Var) {
        if (z45Var instanceof lk1) {
            return z45Var;
        }
        lk1 lk1Var = new lk1();
        lk1Var.b = c;
        lk1Var.a = z45Var;
        return lk1Var;
    }

    @Override // z45
    public final Object get() {
        Object obj;
        Object obj2 = this.b;
        Object obj3 = c;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            obj = this.b;
            if (obj == obj3) {
                obj = this.a.get();
                Object obj4 = this.b;
                if (obj4 != obj3 && obj4 != obj) {
                    throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj4 + " & " + obj + ". This is likely due to a circular dependency.");
                }
                this.b = obj;
                this.a = null;
            }
        }
        return obj;
    }
}
