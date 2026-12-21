package org.telegram.ui.Opexgram;

public final class ym extends Exception {
    public final int a;
    public final boolean b;

    public ym(int i, boolean z) {
        super(rq5.o(i, "AudioOutput write failed: "));
        this.b = z;
        this.a = i;
    }
}
