package org.telegram.ui.Opexgram;

public final class pd1 extends rq1 {
    public static final pd1 d;
    public a31 c;

    static {
        int i = ud6.c;
        int i2 = ud6.d;
        long j = ud6.e;
        String str = ud6.a;
        pd1 pd1Var = new pd1();
        pd1Var.c = new a31(i, i2, j, str);
        d = pd1Var;
    }

    @Override // w21
    public final void c(t21 t21Var, Runnable runnable) {
        this.c.b(runnable, false);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // w21
    public final String toString() {
        return "Dispatchers.Default";
    }
}
