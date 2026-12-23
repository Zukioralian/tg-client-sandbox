package org.telegram.ui.Opexgram;

public final class ak3 implements nk3 {
    public final byte a;
    public final rk3 b;

    public ak3(rk3 owner, byte kind) {
        this.a = kind;
        this.b = owner;
    }

    @Override
    public final void a(rh3 controller, int sequence) {
        switch (this.a) {
            case 0:
                this.b.q(controller, sequence, 11, rk3.v(new wb3((byte) 28)));
                return;
            case 1:
                this.b.o(controller, sequence);
                return;
            case 2:
                this.b.q(controller, sequence, 3, rk3.v(new gk3((byte) 3)));
                return;
            case 3:
                this.b.q(controller, sequence, 12, rk3.v(new gk3((byte) 1)));
                return;
            case 4:
                this.b.q(controller, sequence, 1, rk3.v(new wb3((byte) 27)));
                return;
            case 5:
                this.b.q(controller, sequence, 9, rk3.v(new gk3((byte) 2)));
                return;
            default:
                this.b.q(controller, sequence, 7, rk3.v(new wb3((byte) 29)));
        }
    }
}
