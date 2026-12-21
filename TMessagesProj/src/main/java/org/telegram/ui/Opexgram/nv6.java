package org.telegram.ui.Opexgram;
import android.os.Handler;
import android.os.SystemClock;

public final class nv6 {
    public final Handler a;
    public final ov6 b;

    public nv6(Handler handler, ov6 ov6Var) {
        if (ov6Var != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.a = handler;
        this.b = ov6Var;
    }

    public final void a(ia1 ia1Var) {
        synchronized (ia1Var) {
        }
        Handler handler = this.a;
        if (handler != null) {
            handler.post(new mv6(this, ia1Var, (byte) 1));
        }
    }

    public final void b(Object obj) {
        Handler handler = this.a;
        if (handler != null) {
            handler.post(new ou6(this, obj, SystemClock.elapsedRealtime(), (byte) 3));
        }
    }

    public final void c(uv6 uv6Var) {
        Handler handler = this.a;
        if (handler != null) {
            handler.post(new os6(this, uv6Var, (byte) 15));
        }
    }
}
