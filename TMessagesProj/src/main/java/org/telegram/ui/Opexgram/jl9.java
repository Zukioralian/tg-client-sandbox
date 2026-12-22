package org.telegram.ui.Opexgram;

public final class jl9 {
    public static final jl9 c;
    public static final jl9 d;
    public final boolean a;
    public final RuntimeException b;

    static {
        if (rl9.d) {
            d = null;
            c = null;
        } else {
            d = new jl9(false, null);
            c = new jl9(true, null);
        }
    }

    public jl9(boolean z, RuntimeException runtimeException) {
        this.a = z;
        this.b = runtimeException;
    }
}
