package org.telegram.ui.Opexgram;

public enum ah8 {
    DEFAULT(0),
    UNMETERED_ONLY(1),
    UNMETERED_OR_DAILY(2),
    FAST_IF_RADIO_AWAKE(3),
    NEVER(4);

    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    ah8(int i) {
        this.a = (byte) i;
    }
}
