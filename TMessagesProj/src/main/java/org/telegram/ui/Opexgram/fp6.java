package org.telegram.ui.Opexgram;

public class fp6 extends zo6 {
    @Override // zo6
    public final void write(cq2 cq2Var, Object obj) {
        Number number = (Number) obj;
        if (number == null) {
            cq2Var.i();
        } else {
            cq2Var.n(number.doubleValue());
        }
    }
}
