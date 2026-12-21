package org.telegram.ui.Opexgram;

public class r50 extends Exception {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public r50(String str, q50 q50Var) {
        super(r2.toString());
        StringBuilder l = yz4.l(str, ", frames: ");
        l.append(q50Var.a());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public r50(String str, q50 q50Var, Exception exc) {
        super(r2.toString(), exc);
        StringBuilder l = yz4.l(str, ", frames: ");
        l.append(q50Var.a());
    }
}
