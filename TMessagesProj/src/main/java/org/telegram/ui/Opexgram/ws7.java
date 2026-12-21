package org.telegram.ui.Opexgram;

public final class ws7 {
    public static final ws7 c;
    public static final ws7 d;
    public final boolean a;
    public final RuntimeException b;

    static {
        if (ot7.f) {
            d = null;
            c = null;
        } else {
            d = new ws7(false, null);
            c = new ws7(true, null);
        }
    }

    public ws7(boolean z, RuntimeException runtimeException) {
        this.a = z;
        this.b = runtimeException;
    }
}
