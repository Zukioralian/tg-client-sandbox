package org.telegram.ui.Opexgram;

public final class gb6 implements db6 {
    public static final mp d = new mp((byte) (7));
    public final Object a = new Object();
    public volatile db6 b;
    public Object c;

    public gb6(db6 db6Var) {
        this.b = db6Var;
    }

    @Override // db6
    public final Object get() {
        db6 db6Var = this.b;
        mp mpVar = d;
        if (db6Var != mpVar) {
            synchronized (this.a) {
                if (this.b != mpVar) {
                    Object obj = this.b.get();
                    this.c = obj;
                    this.b = mpVar;
                    return obj;
                }
            }
        }
        return this.c;
    }

    public final String toString() {
        Object obj = this.b;
        StringBuilder sb = new StringBuilder("Suppliers.memoize(");
        if (obj == d) {
            obj = "<supplier that returned " + this.c + ">";
        }
        sb.append(obj);
        sb.append(")");
        return sb.toString();
    }
}
