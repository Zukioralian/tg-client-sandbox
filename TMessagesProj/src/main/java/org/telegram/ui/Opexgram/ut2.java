package org.telegram.ui.Opexgram;

public final class ut2 implements a55 {
    public static final Object c = new Object();
    public volatile Object a = c;
    public volatile a55 b;

    public ut2(a55 a55Var) {
        this.b = a55Var;
    }

    @Override // a55
    public final Object get() {
        Object obj;
        Object obj2 = this.a;
        Object obj3 = c;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            obj = this.a;
            if (obj == obj3) {
                obj = this.b.get();
                this.a = obj;
                this.b = null;
            }
        }
        return obj;
    }
}
