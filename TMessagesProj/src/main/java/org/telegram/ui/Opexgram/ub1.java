package org.telegram.ui.Opexgram;
import android.os.Handler;

public final class ub1 implements il1 {
    public final gl1 a;
    public dl1 b;
    public boolean c;
    public final /* synthetic */ vb1 d;

    public ub1(vb1 vb1Var, gl1 gl1Var) {
        this.d = vb1Var;
        this.a = gl1Var;
    }

    @Override // il1
    public final void release() {
        Handler handler = this.d.F;
        handler.getClass();
        et6.X(handler, new i31(this, (byte) 7));
    }
}
