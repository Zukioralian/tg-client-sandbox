package org.telegram.ui.Opexgram;

import android.os.IBinder;

public final class xj3 implements Runnable {
    public final byte a;
    public final rk3 b;
    public final IBinder c;

    public xj3(rk3 owner, IBinder binder, byte kind) {
        this.a = kind;
        this.b = owner;
        this.c = binder;
    }

    @Override
    public final void run() {
        if (this.a == 0) {
            di manager = this.b.b;
            manager.Z();
            rh3 controller = manager.A(this.c);
            if (controller != null) {
                manager.S(controller);
            }
        } else {
            di manager = this.b.b;
            rh3 controller = manager.A(this.c);
            if (controller != null) {
                manager.w(controller);
            }
        }
    }
}
