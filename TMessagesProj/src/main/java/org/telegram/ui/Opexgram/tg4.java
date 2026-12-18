package org.telegram.ui.Opexgram;

public final class tg4 extends Exception {
    public final byte a;

    public tg4(int i) {
        super("font file rejected: " + i);
        this.a = (byte) i;
    }
}
