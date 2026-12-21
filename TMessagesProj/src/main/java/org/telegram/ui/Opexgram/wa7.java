package org.telegram.ui.Opexgram;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.util.concurrent.locks.ReentrantLock;

public final class wa7 extends ya5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wa7(Object obj, Looper looper, byte b) {
        super(looper, (byte) 1);
        this.a = b;
        this.b = obj;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        switch (this.a) {
            case 0:
                ya7 ya7Var = (ya7) this.b;
                int i = message.what;
                if (i == 1) {
                    ReentrantLock reentrantLock = ya7Var.b;
                    reentrantLock.lock();
                    try {
                        if (ya7Var.f()) {
                            ya7Var.j();
                        }
                        return;
                    } finally {
                        reentrantLock.unlock();
                    }
                }
                if (i == 2) {
                    ya7Var.h();
                    return;
                }
                StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 20);
                sb.append("Unknown message id: ");
                sb.append(i);
                Log.w("GoogleApiClientImpl", sb.toString());
                return;
            default:
                int i2 = message.what;
                if (i2 != 1) {
                    if (i2 == 2) {
                        throw ((RuntimeException) message.obj);
                    }
                    StringBuilder sb2 = new StringBuilder(String.valueOf(i2).length() + 20);
                    sb2.append("Unknown message id: ");
                    sb2.append(i2);
                    Log.w("GACStateManager", sb2.toString());
                    return;
                }
                cb7 cb7Var = (cb7) message.obj;
                db7 db7Var = (db7) this.b;
                cb7Var.getClass();
                db7Var.a.lock();
                try {
                    if (db7Var.m == cb7Var.a) {
                        cb7Var.a();
                    }
                    return;
                } finally {
                    db7Var.a.unlock();
                }
        }
    }
}
