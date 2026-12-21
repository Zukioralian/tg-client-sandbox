package org.telegram.ui.Opexgram;
import android.os.Bundle;
import java.util.concurrent.locks.ReentrantLock;

public final class ua7 implements l82, m82 {
    public final /* synthetic */ va7 a;

    public /* synthetic */ ua7(va7 va7Var) {
        this.a = va7Var;
    }

    @Override // l82
    public final void onConnected(Bundle bundle) {
        va7 va7Var = this.a;
        vy8.h(va7Var.z);
        zu5 zu5Var = va7Var.r;
        vy8.h(zu5Var);
        zu5Var.B(new ta7(va7Var));
    }

    @Override // m82
    public final void onConnectionFailed(sz0 sz0Var) {
        va7 va7Var = this.a;
        ReentrantLock reentrantLock = va7Var.b;
        reentrantLock.lock();
        try {
            if (va7Var.s && !sz0Var.b()) {
                va7Var.g();
                va7Var.d();
            } else {
                va7Var.i(sz0Var);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // l82
    public final void onConnectionSuspended(int i) {
    }
}
