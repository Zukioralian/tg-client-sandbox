package org.telegram.ui.Opexgram;
import java.util.concurrent.CancellationException;

public final class p2 {
    public static final p2 c;
    public static final p2 d;
    public final boolean a;
    public final CancellationException b;

    static {
        if (w2.d) {
            d = null;
            c = null;
        } else {
            d = new p2(false, null);
            c = new p2(true, null);
        }
    }

    public p2(boolean z, CancellationException cancellationException) {
        this.a = z;
        this.b = cancellationException;
    }
}
