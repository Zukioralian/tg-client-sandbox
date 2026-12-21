package org.telegram.ui.Opexgram;

public final class e1 {
    public static final e1 c;
    public static final e1 d;
    public final boolean a;
    public final RuntimeException b;

    static {
        if (q1.d) {
            d = null;
            c = null;
        } else {
            d = new e1(false, null);
            c = new e1(true, null);
        }
    }

    public e1(boolean z, RuntimeException runtimeException) {
        this.a = z;
        this.b = runtimeException;
    }
}
