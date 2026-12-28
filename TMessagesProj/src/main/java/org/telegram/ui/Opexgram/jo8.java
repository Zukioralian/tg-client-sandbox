package org.telegram.ui.Opexgram;
import java.io.IOException;

public final class jo8 extends IOException {
    public jo8(String message) {
        super(message);
    }
    public jo8(Exception exc) {
        super("Error in decoding CborValue from bytes", exc);
    }
}
