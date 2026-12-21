package org.telegram.ui.Opexgram;
import android.os.Handler;

public final class po {
    public final Handler a;
    public final qo b;

    public po(Handler handler, qo qoVar) {
        if (qoVar != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.a = handler;
        this.b = qoVar;
    }

    public final void a(ia1 ia1Var) {
        synchronized (ia1Var) {
        }
        Handler handler = this.a;
        if (handler != null) {
            handler.post(new lo(this, ia1Var, (byte) 0));
        }
    }
}
