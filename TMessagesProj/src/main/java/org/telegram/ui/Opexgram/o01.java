package org.telegram.ui.Opexgram;

import org.telegram.ui.ContactAddActivity;

public final class o01 implements Runnable {
    public final byte a;
    public final ContactAddActivity b;

    public o01(ContactAddActivity owner, byte kind) {
        this.a = kind;
        this.b = owner;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                ContactAddActivity.w(this.b);
                break;
            case 1:
                ContactAddActivity.q(this.b);
                break;
            default:
                ContactAddActivity.C(this.b);
        }
    }
}
