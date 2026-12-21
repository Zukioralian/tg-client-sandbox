package org.telegram.ui.Opexgram;

public final class xo extends Exception {
    public final int a;
    public final boolean b;
    public final t02 c;

    public xo(int i, t02 t02Var, boolean z) {
        super(rq5.o(i, "AudioTrack write failed: "));
        this.b = z;
        this.a = i;
        this.c = t02Var;
    }
}
