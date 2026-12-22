package org.telegram.ui.Opexgram;
import java.util.concurrent.CancellationException;

public final class a38 {
    public static final a38 b;
    public static final a38 c;
    public final CancellationException a;

    static {
        if (ue9.d) {
            c = null;
            b = null;
        } else {
            c = new a38(null);
            b = new a38(null);
        }
    }

    public a38(CancellationException cancellationException) {
        this.a = cancellationException;
    }
}
