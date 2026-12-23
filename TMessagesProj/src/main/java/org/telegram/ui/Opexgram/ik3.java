package org.telegram.ui.Opexgram;

public final class ik3 implements pz0 {
    public final ok3 a;
    public final wi3 b;
    public final rh3 c;
    public final int d;

    public ik3(ok3 callback, wi3 session, rh3 controller, int sequence) {
        this.a = callback;
        this.b = session;
        this.c = controller;
        this.d = sequence;
    }

    @Override
    public final hx2 run() {
        return (hx2) this.a.e(this.b, this.c, this.d);
    }
}
