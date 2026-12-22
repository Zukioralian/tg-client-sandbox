package org.telegram.ui.Opexgram;
import java.lang.ref.WeakReference;

public final class ta7 extends la7 {
    public final WeakReference c;

    public ta7(va7 va7Var) {
        super((byte) 1);
        this.c = new WeakReference(va7Var);
    }

    @Override // la7
    public final void s(rc7 rc7Var) {
        va7 va7Var = (va7) this.c.get();
        if (va7Var == null) {
            return;
        }
        ra7 ra7Var = new ra7(this, va7Var, va7Var, rc7Var);
        wa7 wa7Var = va7Var.a.e;
        wa7Var.sendMessage(wa7Var.obtainMessage(1, ra7Var));
    }
}
