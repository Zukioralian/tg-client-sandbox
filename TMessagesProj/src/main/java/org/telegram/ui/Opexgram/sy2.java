package org.telegram.ui.Opexgram;
import java.io.IOException;

public final class sy2 extends IOException {
    public sy2(Throwable th) {
        super("Unexpected " + th.getClass().getSimpleName()
                + (th.getMessage() != null ? ": " + th.getMessage() : ""), th);
    }
}
