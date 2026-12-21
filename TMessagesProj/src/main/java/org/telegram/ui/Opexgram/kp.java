package org.telegram.ui.Opexgram;
import android.os.Handler;

public final class kp {
    public final Handler a;
    public final jp b;
    public final /* synthetic */ lp c;

    public kp(lp lpVar) {
        this.c = lpVar;
        Handler q = et6.q(null);
        this.a = q;
        jp jpVar = new jp(this);
        this.b = jpVar;
        lpVar.a.registerStreamEventCallback(new ip(q, (byte) 0), jpVar);
    }

    public final void a() {
        this.c.a.unregisterStreamEventCallback(this.b);
        this.a.removeCallbacksAndMessages(null);
    }
}
